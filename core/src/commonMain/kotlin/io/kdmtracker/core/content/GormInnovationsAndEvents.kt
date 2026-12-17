package io.kdmtracker.core.content

import io.kdmtracker.core.domain.ContentEntry
import io.kdmtracker.core.domain.Innovation
import io.kdmtracker.core.domain.InnovationId
import io.kdmtracker.core.domain.LocalizedText
import io.kdmtracker.core.domain.SettlementEvent
import io.kdmtracker.core.domain.TimelineEntry

/** Gorm innovations (Nigredo chain), fighting arts, settlement event, and timeline entry. */
object GormInnovationsAndEvents {
    val innovations: List<Innovation> =
        listOf(
            Innovation(
                id = InnovationId("gorm.nigredo"),
                names = LocalizedText(es = "Nigredo"),
                category = "Gormquimista",
                description =
                    "Límite de Supervivencia +1. Añade las consecuencias de Nigredo al mazo. " +
                        "Esfuerzo (1★, 1/AL): 1d10: 1-2 archiva 1 hueso; 3-10 gasta 3 huesos para ganar 1 Hueso Denso.",
                consequences = listOf("Albedo"),
                survivalLimitBonus = 1,
            ),
            Innovation(
                id = InnovationId("gorm.albedo"),
                names = LocalizedText(es = "Albedo"),
                category = "Gormquimista",
                description =
                    "Añade las consecuencias de Albedo al mazo. Esfuerzo (2★, 1/AL): 1d10: " +
                        "1-2 pierden 1 nivel de destreza; 3-9 gasta 4 órganos para ganar Cerebro de Gorm; " +
                        "10+ cambia 1 atributo negativo a 0.",
                consequences = listOf("Citrinitas"),
                survivalLimitBonus = 0,
            ),
            Innovation(
                id = InnovationId("gorm.citrinitas"),
                names = LocalizedText(es = "Citrinitas"),
                category = "Gormquimista",
                description =
                    "Límite de Supervivencia +1. Añade las consecuencias de Citrinitas al mazo. " +
                        "Esfuerzo (3★, 1/AL): 1d10: 1-2 sufren -1 permanente en Evasión; " +
                        "3-10 elimina 1 herida grave de tipo rotura.",
                consequences = listOf("Rubedo"),
                survivalLimitBonus = 1,
            ),
            Innovation(
                id = InnovationId("gorm.rubedo"),
                names = LocalizedText(es = "Rubedo"),
                category = "Gormquimista",
                description =
                    "Esfuerzo (4★, 1/AL): 1d10: 1-2 ganan Hemofobia; 3-8 ganan +1 Valor y se saltan la siguiente " +
                        "caza; 9+ invierten sus modificadores de atributos.",
                consequences = emptyList(),
                survivalLimitBonus = 0,
            ),
        )

    val fightingArts: List<ContentEntry> =
        listOf(
            ContentEntry(
                name = "Epilepsia del Cebo",
                description = "1/enfrentamiento: gasta ★ para sufrir un trauma cerebral aleatorio y caer derribado.",
            ),
            ContentEntry(
                name = "Caza Descomunal",
                description = "Ganas +1 de Fuerza cuando atacas desde una casilla adyacente al monstruo (flanco).",
            ),
            ContentEntry(
                name = "Objeto Inamovible",
                description =
                    "Arte de Combate Secreta. En casilla desocupada, no puedes ser derribado e ignoras el retroceso.",
            ),
        )

    val settlementEvents: List<SettlementEvent> =
        listOf(
            SettlementEvent(
                name = "Clima Gorm",
                text =
                    "Añade Clima Gorm al próximo Año Linterna y tira 1d10: 1-3: se pierden los recursos del almacén " +
                        "(evitable desmantelando 1 innovación). 4-7: con Choza, +2 en tiradas hogar; sin Choza, " +
                        "Locura a 0 y saltáis la próxima caza. 8-10: con Narración, 1 superviviente con 0 PE gana " +
                        "+1 Entendimiento; sin Narración, +1 Valor.",
            ),
        )

    val timeline: List<TimelineEntry> =
        listOf(
            TimelineEntry(lanternYear = 1, label = "Se Acerca la Tormenta"),
        )
}
