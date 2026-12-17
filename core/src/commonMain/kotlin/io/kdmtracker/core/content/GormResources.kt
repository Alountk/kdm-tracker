package io.kdmtracker.core.content

import io.kdmtracker.core.domain.LocalizedText
import io.kdmtracker.core.domain.ResourceCategory
import io.kdmtracker.core.domain.ResourceDefinition
import io.kdmtracker.core.domain.ResourceId
import io.kdmtracker.core.domain.ResourceMaterial

/** The 12 Gorm monster resources and 4 Gorm strange resources. */
object GormResources {
    private fun monster(
        slug: String,
        name: String,
        vararg materials: ResourceMaterial,
    ) = ResourceDefinition(
        id = ResourceId("gorm.$slug"),
        names = LocalizedText(es = name),
        category = ResourceCategory.MONSTER,
        materials = materials.toSet(),
        source = "Gorm",
    )

    private fun strange(
        slug: String,
        name: String,
        vararg materials: ResourceMaterial,
    ) = ResourceDefinition(
        id = ResourceId("gorm.$slug"),
        names = LocalizedText(es = name),
        category = ResourceCategory.SPECIAL,
        materials = materials.toSet(),
        source = "Gorm",
    )

    val resources: List<ResourceDefinition> =
        listOf(
            // Monster resources (12 distinct cards, 21 copies in deck)
            monster("calavera_de_gorm", "Calavera de Gorm", ResourceMaterial.BONE),
            monster("cerebro_de_gorm", "Cerebro de Gorm", ResourceMaterial.ORGAN),
            monster("corazon_gigante", "Corazón Gigante", ResourceMaterial.ORGAN),
            monster("costilla_carnosa", "Costilla Carnosa", ResourceMaterial.BONE, ResourceMaterial.ORGAN),
            monster("glandula_acida", "Glándula Ácida", ResourceMaterial.ORGAN),
            monster("grasa_oscilante", "Grasa Oscilante", ResourceMaterial.ORGAN, ResourceMaterial.HIDE),
            monster("hueso_denso", "Hueso Denso", ResourceMaterial.BONE),
            monster(
                "mano_descomunal",
                "Mano Descomunal",
                ResourceMaterial.BONE,
                ResourceMaterial.HIDE,
                ResourceMaterial.ORGAN,
            ),
            monster("ojo_lechoso", "Ojo Lechoso", ResourceMaterial.ORGAN),
            monster("piel_gigantesca", "Piel Gigantesca", ResourceMaterial.HIDE),
            monster("rinon_gigante", "Riñón Gigante", ResourceMaterial.ORGAN),
            monster("vertebras_gigantes", "Vértebras Gigantes", ResourceMaterial.BONE),
            // Strange resources (4)
            strange("gormite", "Gormite", ResourceMaterial.SCRAP),
            strange("lampara_natural", "Lámpara Natural", ResourceMaterial.ORGAN),
            strange("revestimiento_estomacal", "Revestimiento Estomacal", ResourceMaterial.ORGAN),
            strange("tiroides_activa", "Tiroides Activa", ResourceMaterial.ORGAN),
        )
}
