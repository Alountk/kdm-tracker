package io.kdmtracker.core.content

import io.kdmtracker.core.domain.ContentEntry
import io.kdmtracker.core.domain.Gear
import io.kdmtracker.core.domain.GearId
import io.kdmtracker.core.domain.HuntEvent
import io.kdmtracker.core.domain.HuntEventKind
import io.kdmtracker.core.domain.HuntTableEvent
import io.kdmtracker.core.domain.Innovation
import io.kdmtracker.core.domain.LocalizedText
import io.kdmtracker.core.domain.Modifier
import io.kdmtracker.core.domain.MonsterCard
import io.kdmtracker.core.domain.QuarryDefinition
import io.kdmtracker.core.domain.ResourceDefinition
import io.kdmtracker.core.domain.SettlementEvent
import io.kdmtracker.core.domain.SettlementLocation
import io.kdmtracker.core.domain.TimelineEntry

sealed interface CatalogResult {
    data class Ok(
        val catalog: ContentCatalog,
    ) : CatalogResult

    data class MissingRequirement(
        val packId: String,
        val missing: String,
    ) : CatalogResult
}

/**
 * The merged content of the enabled [packs].
 *
 * The typed `*Definitions` accessors are the definitions the domain reads; the
 * `innovations`/`locations`/`resources`/`fightingArts`/`disorders`/`quarries`/`nemeses`
 * name lists are **derived** for display and are the deduped, sorted union across
 * packs, so composition is order-independent and deterministic.
 */
data class ContentCatalog(
    val packs: List<ContentPack>,
    val nodeChoices: Map<MonsterNode, String> = emptyMap(),
) {
    val innovationDefinitions: List<Innovation> =
        mergeInnovationDefinitions(packs.flatMap { it.bundle.innovations })
    val locationDefinitions: List<SettlementLocation> =
        mergeLocationDefinitions(packs.flatMap { it.bundle.locations })
    val resourceDefinitions: List<ResourceDefinition> =
        mergeDefinition(packs.flatMap { it.bundle.resources }) { it.id.value }
    val fightingArtDefinitions: List<ContentEntry> =
        mergeDefinition(packs.flatMap { it.bundle.fightingArts }) { it.name }
    val disorderDefinitions: List<ContentEntry> =
        mergeDefinition(packs.flatMap { it.bundle.disorders }) { it.name }
    val settlementEventDefinitions: List<SettlementEvent> =
        mergeDefinition(packs.flatMap { it.bundle.settlementEvents }) { it.name }
    val huntEventDefinitions: List<HuntEvent> =
        mergeDefinition(packs.flatMap { it.bundle.huntEvents }) { it.name }
    val huntTableEvents: List<HuntTableEvent> =
        packs
            .flatMap { it.bundle.huntTableEvents }
            .distinctBy { it.number }
            .sortedBy { it.number }
    val monsterCardDefinitions: List<MonsterCard> =
        mergeDefinition(packs.flatMap { it.bundle.monsterCards }) { "${it.monster}|${it.kind}|${it.name}" }
    val gearDefinitions: List<Gear> =
        mergeDefinition(packs.flatMap { it.bundle.gear }) { it.id.value }
    val nodeMonsters: List<NodeMonster> = packs.flatMap { it.bundle.nodeMonsters }.distinct()

    /**
     * The monster that holds each node. A node with several candidates goes to the stored choice when it
     * names one of them, otherwise to the one the latest pack declares, so an expansion replaces the base.
     */
    val occupants: Map<MonsterNode, String> =
        nodeMonsters.groupBy({ it.node }, { it.name }).let { byNode ->
            MonsterNode.entries
                .mapNotNull { node ->
                    byNode[node]?.let { names -> node to (nodeChoices[node]?.takeIf { it in names } ?: names.last()) }
                }.toMap()
        }

    private val displaced: Set<String> = nodeMonsters.mapTo(mutableSetOf()) { it.name } - occupants.values.toSet()

    val timeline: List<TimelineEntry> =
        packs
            .flatMap { it.bundle.timeline }
            .distinct()
            .filterNot { entry -> displaced.any { it in entry.label } }
            .sortedWith(compareBy({ it.lanternYear }, { it.label }))

    val innovations: List<String> = innovationDefinitions.map { it.names.es }.sorted()
    val locations: List<String> = locationDefinitions.map { it.names.es }.sorted()
    val resources: List<String> = resourceDefinitions.map { it.names.es }.sorted()
    val fightingArts: List<String> = fightingArtDefinitions.map { it.name }.sorted()
    val disorders: List<String> = disorderDefinitions.map { it.name }.sorted()
    val settlementEvents: List<String> = settlementEventDefinitions.map { it.name }.sorted()
    val quarryDefinitions: List<QuarryDefinition> =
        mergeDefinition(packs.flatMap { it.bundle.quarryDefinitions }) { it.name }
    private val nodeMonsterNames: Set<String> = nodeMonsters.mapTo(mutableSetOf()) { it.name }
    val quarries: List<String> =
        (
            packs.flatMap { it.bundle.quarries } +
                quarryDefinitions.filter { !it.isNemesis && it.name !in nodeMonsterNames }.map { it.name } +
                occupants.filterKeys { it.quarry }.values
        ).distinct().sorted()
    val nemeses: List<String> =
        (packs.flatMap { it.bundle.nemeses } + occupants.filterKeys { !it.quarry }.values).distinct().sorted()

    /**
     * Quarries unlocked by [lanternYear]: node `NQ1` is available from year 1, `NQ2` from year 2
     * (Endless Screams), `NQ3` from year 3 and `NQ4` from year 4; quarries without a node are
     * available from year 1.
     */
    fun quarriesForYear(lanternYear: Int): List<String> {
        val nodeByQuarry = occupants.entries.filter { it.key.quarry }.associate { it.value to it.key }
        return quarries.filter { quarry ->
            val unlockYear = nodeByQuarry[quarry]?.unlockYear() ?: 1
            lanternYear >= unlockYear
        }
    }

    private fun <T> mergeDefinition(
        definitions: List<T>,
        name: (T) -> String,
    ): List<T> = definitions.sortedBy(name).distinctBy(name)

    /** The [QuarryDefinition] named [name], or `null` if no enabled pack declares it. */
    fun quarryDefinitionFor(name: String): QuarryDefinition? = quarryDefinitions.firstOrNull { it.name == name }

    /**
     * The definition whose Spanish **or** English name is [name], or `null`.
     *
     * A transitional lookup, and deliberately language-tolerant: gear recipes, location build costs
     * and settlement-action costs still name their resources, and the 1.6 seed names the basic four
     * in English (`"Bone"`) while the 1.5 pack names them in Spanish (`"Hueso de Monstruo"`). Once
     * those costs are re-keyed to [ResourceId] this goes away and nothing resolves names again.
     */
    fun resourceDefinitionFor(name: String): ResourceDefinition? =
        resourceDefinitions.firstOrNull { it.names.es == name || it.names.en == name }

    /**
     * The modifiers of every gear keyed by [gearKeys]; unknown keys are ignored. A key is either
     * a stable [GearId] value (the settlement's crafted-gear list) or a display name in either
     * language (a survivor's equipment list), resolved against the definitions either way.
     */
    fun gearModifiersFor(gearKeys: Collection<String>): List<Modifier> =
        gearKeys.flatMap { key ->
            gearDefinitions
                .firstOrNull { it.id.value == key || it.names.es == key || it.names.en == key }
                ?.modifiers
                ?: emptyList()
        }

    /**
     * The resource definitions grouped by their [ResourceDefinition.source] (falling back to
     * [ResourceSources.sourceOf] when a definition carries no source), sorted by source then name.
     * Every resource appears in exactly one group — nothing is dropped.
     */
    fun resourceGroups(): Map<String, List<ResourceDefinition>> =
        resourceDefinitions
            .groupBy { it.source.ifBlank { ResourceSources.sourceOf(it.names.es) } }
            .toList()
            .sortedBy { (source, _) -> source }
            .associate { (source, definitions) -> source to definitions.sortedBy { it.names.es } }

    /**
     * The hunt events [quarry] draws on a hunt: every basic and special event plus the monster
     * events whose [HuntEvent.monster] is [quarry].
     */
    fun huntEventsFor(quarry: String): List<HuntEvent> =
        huntEventDefinitions.filter { it.kind != HuntEventKind.MONSTER || it.monster == quarry }

    /** The showdown cards (AI, Basic Action, hit locations) for [monster]. */
    fun monsterCardsFor(monster: String): List<MonsterCard> = monsterCardDefinitions.filter { it.monster == monster }

    /** The d100 Hunt Event Table entry for [roll] (`1..100`), or `null` when not present. */
    fun huntTableEventFor(roll: Int): HuntTableEvent? = huntTableEvents.firstOrNull { it.number == roll }
}

/**
 * Merges [locations] by id, combining the fields of same-id definitions so separate
 * packs can contribute different aspects (one the build data, another the recipes). Two
 * packs naming the same location in different languages — `Lantern Hoard` and
 * `Cúmulo de Linternas` — therefore collapse into one definition. The result is
 * deterministic: fields keep the first non-empty value in pack order, names fall back to
 * the other pack's translation, and lists are de-duplicated.
 */
private fun mergeLocationDefinitions(locations: List<SettlementLocation>): List<SettlementLocation> =
    locations
        .groupBy { it.id }
        .map { (_, sameId) -> sameId.reduce(::combineLocations) }
        .sortedBy { it.names.es }

private fun combineLocations(
    current: SettlementLocation,
    candidate: SettlementLocation,
): SettlementLocation =
    SettlementLocation(
        id = current.id,
        names = LocalizedText(es = current.names.es, en = current.names.en ?: candidate.names.en),
        requires = (current.requires + candidate.requires).distinct(),
        buildEndeavors = if (current.buildEndeavors != 0) current.buildEndeavors else candidate.buildEndeavors,
        buildCost = if (current.buildCost.isNotEmpty()) current.buildCost else candidate.buildCost,
        actions = (current.actions + candidate.actions).distinctBy { it.kind },
        recipes = (current.recipes + candidate.recipes).distinctBy { it.gearId },
        description = current.description ?: candidate.description,
    )

/**
 * Merges [innovations] by id, combining the fields of same-id definitions so separate
 * packs can contribute different aspects — the unlock **tree** is the union of both packs'
 * consequences, so `Language` (1.6 seed) and `Lenguaje` (1.5) unlock the same branches.
 * The result is deterministic: fields keep the first non-empty value in pack order, names
 * fall back to the other pack's translation, and consequence lists are de-duplicated.
 */
private fun mergeInnovationDefinitions(innovations: List<Innovation>): List<Innovation> =
    innovations
        .groupBy { it.id }
        .map { (_, sameId) -> sameId.reduce(::combineInnovations) }
        .sortedBy { it.names.es }

private fun combineInnovations(
    current: Innovation,
    candidate: Innovation,
): Innovation =
    Innovation(
        id = current.id,
        names = LocalizedText(es = current.names.es, en = current.names.en ?: candidate.names.en),
        description = current.description.ifBlank { candidate.description },
        category = current.category.ifBlank { candidate.category },
        consequences = (current.consequences + candidate.consequences).distinct(),
        survivalLimitBonus =
            if (current.survivalLimitBonus != 0) current.survivalLimitBonus else candidate.survivalLimitBonus,
    )

object ContentCatalogComposer {
    fun compose(
        packs: List<ContentPack>,
        nodeChoices: Map<MonsterNode, String> = emptyMap(),
    ): CatalogResult {
        val available = packs.mapTo(mutableSetOf()) { it.id }
        for (pack in packs) {
            val missing = pack.requires.firstOrNull { it !in available } ?: continue
            return CatalogResult.MissingRequirement(packId = pack.id, missing = missing)
        }
        return CatalogResult.Ok(ContentCatalog(packs, nodeChoices))
    }
}

private fun MonsterNode.unlockYear(): Int =
    when (this) {
        MonsterNode.NQ1 -> 1
        MonsterNode.NQ2 -> 2
        MonsterNode.NQ3 -> 7
        MonsterNode.NQ4 -> 4
        else -> 1
    }
