package io.kdmtracker.core.content

import io.kdmtracker.core.domain.Gear
import io.kdmtracker.core.domain.GearId
import io.kdmtracker.core.domain.GearRecipe
import io.kdmtracker.core.domain.LocalizedText
import io.kdmtracker.core.domain.ResourceId

/** The 20 Gorm gear cards and 15 Gormery crafting recipes. */
object GormGear {
    private fun g(
        slug: String,
        name: String,
        keywords: List<String>,
        rules: String,
    ) = Gear(
        id = GearId("gorm.$slug"),
        names = LocalizedText(es = name),
        keywords = keywords,
        rules = rules,
    )

    private fun r(
        slug: String,
        vararg cost: Pair<String, Int>,
    ) = GearRecipe(
        gearId = GearId("gorm.$slug"),
        resourceCost = cost.associate { (res, qty) -> ResourceId(res) to qty },
    )

    val gear: List<Gear> =
        listOf(
            // Weapons (7)
            g(
                "daga_de_diente_acido",
                "Daga de Diente Ácido",
                listOf("arma", "melé", "daga", "hueso"),
                "Vel 2 | Prec 7+ | Fue 2. Duales. Con Impacto Perfecto, la tirada para herir se supera automáticamente.",
            ),
            g(
                "hacha_de_gorm",
                "Hacha de Gorm",
                listOf("arma", "melé", "hacha", "hueso"),
                "Vel 1 | Prec 6+ | Fue 4. Primera herida crítica: -1 Evasión al monstruo. Afinidad [1 Rojo]: +1 Velocidad y Salvaje.",
            ),
            g(
                "gran_hacha",
                "Gran Hacha",
                listOf("arma", "melé", "hacha", "a dos manos", "pesada"),
                "Vel 2 | Prec 6+ | Fue 4. Letal. A Distancia 2. Afinidad [1 Verde + 1 Rojo]: Impacto Perfecto da +4 Fuerza.",
            ),
            g(
                "espada_negra",
                "Espada Negra",
                listOf("arma", "melé", "espada", "pesada"),
                "Vel 3 | Prec 5+ | Fue 10. Impacto Perfecto: +1 Supervivencia. Con Maestría con la Espada: +20 Fuerza.",
            ),
            g(
                "escudo_de_nudillos",
                "Escudo de Nudillos",
                listOf("arma", "melé", "escudo", "piel de gorm"),
                "Vel 3 | Prec 7+ | Fue 1. Bloqueo 1. Una vez por ronda, tras herida crítica con este arma, Bloqueo 1 gratis.",
            ),
            g(
                "hoja_de_costilla",
                "Hoja de Costilla",
                listOf("arma", "melé", "grande", "hueso"),
                "Vel 1 | Prec 6+ | Fue 5. Lenta. Letal.",
            ),
            g(
                "maza_antidisturbios",
                "Maza Antidisturbios",
                listOf("arma", "melé", "garrote"),
                "Vel 2 | Prec 5+ | Fue 5. Letal. Herida crítica: el próximo robo de IA ejecuta la Acción Básica.",
            ),
            // Armor & Accessories (6)
            g(
                "mascara_gormiana",
                "Máscara Gormiana",
                listOf("armadura", "conjunto", "piel de gorm", "pesado"),
                "2 Armadura en Cabeza. Puzle [1 Azul + 1 Verde]: si Valor > ★, ignora Intimidación.",
            ),
            g(
                "mangas_gormianas",
                "Mangas Gormianas",
                listOf("armadura", "conjunto", "piel de gorm", "pesado"),
                "2 Armadura en Brazos. Afinidad [2 Verdes]: puedes ponerte en Guardia sin gastar supervivencia.",
            ),
            g(
                "traje_gormiano",
                "Traje Gormiano",
                listOf("armadura", "conjunto", "piel de gorm", "pesado"),
                "2 Armadura en Torso y Cintura. Puzle [1 Azul + 1 Verde + 1 Rojo]: Guardia tras atacar con escudo.",
            ),
            g(
                "botas_gormianas",
                "Botas Gormianas",
                listOf("armadura", "conjunto", "piel de gorm", "pesado"),
                "2 Armadura en Piernas. Otros supervivientes pueden mover por tu casilla, sin acabar ahí.",
            ),
            g(
                "traje_de_regeneracion",
                "Traje de Regeneración",
                listOf("objeto", "gorm"),
                "2 Armadura en Torso. Accesorio. Puzle [3 Verdes]: elimina lesiones permanentes sufridas hasta fin del enfrentamiento.",
            ),
            g(
                "armadura_de_pinchos",
                "Armadura de Pinchos",
                listOf("objeto", "hueso", "pesado"),
                "Cuando sufras una herida grave en Torso adyacente al monstruo, sufre 1 herida (1/ronda).",
            ),
            // Items & Potions (7)
            g(
                "pocion_de_poder",
                "Poción de Poder",
                listOf("objeto", "consumible"),
                "Consume (1/enfrentamiento): gana ficha +1 Fuerza por cada afinidad Verde.",
            ),
            g(
                "pocion_de_firmeza",
                "Poción de Firmeza",
                listOf("objeto", "consumible", "pesado"),
                "Al ignorar impacto con Bloqueo, +1 Fuerza. Al caer derribado, pierdes las fichas.",
            ),
            g(
                "pocion_de_curacion",
                "Poción de Curación",
                listOf("objeto", "consumible", "frágil"),
                "Al final del enfrentamiento, puedes descartar para eliminar 1 lesión permanente sufrida.",
            ),
            g(
                "elixir_de_vida",
                "Elixir de Vida",
                listOf("objeto", "consumible", "apestoso"),
                "En cada enfrentamiento, la primera vez que mueras por una herida grave, ignórala.",
            ),
            g(
                "pocion_de_sabiduria",
                "Poción de Sabiduría",
                listOf("objeto", "consumible", "otro"),
                "Afinidad [2 Azules]: juega el enfrentamiento con la primera carta de LI revelada.",
            ),
            g(
                "cuerno_de_gorm",
                "Cuerno de Gorm",
                listOf("objeto", "instrumento", "piel de gorm"),
                "1/enfrentamiento: no sordos caen derribados y ganan +1 armadura en todas las localizaciones.",
            ),
            g(
                "linterna_de_pulso",
                "Linterna de Pulso",
                listOf("objeto", "linterna", "piel de gorm", "frágil"),
                "1/enfrentamiento: 1d10; con 4+, monstruo derribado y supervivientes ganan ficha -1 Precisión.",
            ),
        )

    val gormeryRecipes: List<GearRecipe> =
        listOf(
            r("mascara_gormiana", "gorm.piel_gigantesca" to 1, "gorm.calavera_de_gorm" to 1),
            r("mangas_gormianas", "gorm.piel_gigantesca" to 1, "bone.monster" to 1),
            r("traje_gormiano", "gorm.piel_gigantesca" to 1, "gorm.rinon_gigante" to 1),
            r("botas_gormianas", "gorm.piel_gigantesca" to 1, "bone.monster" to 1),
            r("traje_de_regeneracion", "gorm.revestimiento_estomacal" to 1, "gorm.grasa_oscilante" to 1),
            r("hoja_de_costilla", "gorm.costilla_carnosa" to 1, "hide.monster" to 1),
            r("escudo_de_nudillos", "gorm.mano_descomunal" to 1, "bone.monster" to 2),
            r("hacha_de_gorm", "gorm.hueso_denso" to 1, "gorm.piel_gigantesca" to 1),
            r("gran_hacha", "gorm.hueso_denso" to 1, "gorm.grasa_oscilante" to 1),
            r(
                "maza_antidisturbios",
                "gorm.lampara_natural" to 1,
                "gorm.rinon_gigante" to 1,
                "gorm.grasa_oscilante" to 1,
                "gorm.hueso_denso" to 1,
            ),
            r("linterna_de_pulso", "gorm.ojo_lechoso" to 1, "gorm.tiroides_activa" to 1),
            r("cuerno_de_gorm", "gorm.corazon_gigante" to 1, "bone.monster" to 3),
            r("armadura_de_pinchos", "gorm.vertebras_gigantes" to 1, "scrap" to 1),
            r("daga_de_diente_acido", "gorm.glandula_acida" to 1, "bone.monster" to 2),
            r("espada_negra", "gorm.gormite" to 1, "gorm.calavera_de_gorm" to 1),
        )
}
