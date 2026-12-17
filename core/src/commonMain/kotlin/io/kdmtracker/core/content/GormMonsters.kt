package io.kdmtracker.core.content

import io.kdmtracker.core.domain.MonsterCard
import io.kdmtracker.core.domain.MonsterCardKind

/** Gorm monster cards: basic action, AI (B/A/L/S), and 20 hit locations. */
object GormMonsters {
    private const val MONSTER = "Gorm"

    private fun ai(
        rank: String,
        name: String,
        text: String,
    ) = MonsterCard(name = name, text = text, kind = MonsterCardKind.AI, monster = MONSTER, rank = rank)

    private fun hl(
        name: String,
        text: String,
    ) = MonsterCard(name = name, text = text, kind = MonsterCardKind.HIT_LOCATION, monster = MONSTER)

    val cards: List<MonsterCard> =
        listOf(
            MonsterCard(
                name = "Acción Básica",
                text =
                    "Selección de Objetivo: 1. Amenaza más cercana, encarado, al alcance. " +
                        "2. Superviviente más cercano, en línea de visión. 3. Sin objetivo: Iluminar. " +
                        "Mover & Atacar Objetivo: Vel 2 | Prec 2+ | Daño 1.",
                kind = MonsterCardKind.BASIC_ACTION,
                monster = MONSTER,
            ),
            // Basic AI (B)
            ai(
                "B",
                "Choque Corporal",
                "1. Superviviente aleatorio, a alcance. 2. Sin objetivo: Iluminar. Vel 1 | Prec 2+ | Daño 1 | Tras Dañar: Golpetazo y Retroceso 7.",
            ),
            ai(
                "B",
                "Mamporro",
                "1. Amenaza más cercana, en campo de visión, a alcance. 2. Superviviente aleatorio, a alcance. 3. Sin objetivo: Iluminar. Vel 2 | Prec 2+ | Daño 1.",
            ),
            ai(
                "B",
                "Arañar",
                "1. Amenaza más cercana, encarado, a alcance. 2. Amenaza más cercana, en campo de visión. 3. Sin objetivo: Iluminar. Vel 1 | Prec 2+ | Daño 1 | Antes de Dañar: Reduce los puntos de armadura de todas las localizaciones atacadas a 0.",
            ),
            ai(
                "B",
                "Hipo",
                "1. Superviviente más lejano, a alcance. 2. Sin objetivo: Iluminar. Tira 1d10 por cada superviviente adyacente; con 4+, cae Derribado. Ejecuta Arcadas. Coloca esta carta en la parte superior del mazo IA.",
            ),
            ai(
                "B",
                "Luz Estroboscópica",
                "Gira al Gorm para encarar al mayor número de supervivientes; elige como objetivo a todos los encarados. Intimidar: 1d10 por objetivo; con 3+, ★ daño cerebral y Derribado. Gira al lado opuesto del tablero.",
            ),
            ai(
                "B",
                "Postura de Meada",
                "Ánimo. Al entrar en juego, roba una carta de IA. Quien acabe su acto en el Punto Ciego reduce armadura de Piernas a 0 o sufre ★ daño ahí. Si es vencido con esta carta en juego, gana Amoníaco.",
            ),
            ai(
                "B",
                "Mordisco Agravado",
                "1. Amenaza más cercana, encarado, a alcance. 2. Amenaza más cercana, en campo de visión. 3. Sin objetivo: Iluminar. Vel 2 | Prec 2+ | Daño 1 | Tras Dañar: Sangrado 1.",
            ),
            ai(
                "B",
                "Paso Atronador",
                "Ánimo. Al entrar en juego, roba una carta de IA. Quien acabe su acto en la Zona de Pisoteo sufre Retroceso 5 y cae Derribado. Al herir al monstruo, descarta esta carta.",
            ),
            ai(
                "B",
                "Manotazos de Fauces",
                "1. Amenaza aleatoria, a alcance. 2. Superviviente aleatorio, a alcance. 3. Sin objetivo: Iluminar. Vel 2 | Prec 2+ | Daño 1. Ataca a cada adyacente. Tras Dañar: Retroceso 5. Mandíbula Paralizada: delante +3 Locura.",
            ),
            ai(
                "B",
                "Culazo / Retroceso",
                "1. Amenaza más cercana, encarado, a alcance. 2. Amenaza más cercana, en campo de visión. 3. Sin objetivo: Iluminar. Vel 1 | Prec 2+ | Daño 2 | Gira para dejar objetivo en Punto Ciego. Tras Dañar: Retroceso 5 y encara al objetivo.",
            ),
            // Advanced AI (A)
            ai(
                "A",
                "Sacudida de Cabeza",
                "1. Superviviente derribado aleatorio, a alcance. 2. Superviviente aleatorio, a alcance. 3. Sin objetivo: Iluminar. Vel 2 | Prec 2+ | Daño 2 | Tras Dañar: Golpetazo y aléjate de la amenaza más cercana. Mandíbula Paralizada: delante +3 Locura.",
            ),
            ai(
                "A",
                "Rugido Infrasónico",
                "1. Todas las amenazas. 2. Sin objetivo: Iluminar. Intimidar: 1d10 por objetivo; con 3+, ★ daño cerebral y ★ daño en Cabeza. Movimiento completo hacia la amenaza más lejana.",
            ),
            ai(
                "A",
                "Aplanar",
                "1. Superviviente aleatorio, en punto ciego. 2. Superviviente más cercano, en campo de visión, a alcance. 3. Sin objetivo: Iluminar. Vel 5 | Prec 2+ | Daño 2 | Tras Dañar: Golpetazo, Retroceso 5 y el Gorm cae Derribado.",
            ),
            ai(
                "A",
                "Cabezazo",
                "1. Amenaza aleatoria, en campo de visión, a alcance. 2. Sin objetivo: Iluminar. Vel 1 | Prec 2+ | Daño 1 | Tras Dañar: Ejecuta Arcadas.",
            ),
            ai(
                "A",
                "Comer y Correr",
                "1. Amenaza aleatoria, encarada, a alcance. 2. Amenaza más cercana, en campo de visión. 3. Sin objetivo: Iluminar. Vel 2 | Prec 2+ | Daño 2 | Tras Dañar: si daña más de una vez, movimiento completo recto y Agarre.",
            ),
            ai(
                "A",
                "Encabritarse",
                "Duración. Bocabajo: adyacentes Derribados y fin de turno. En juego: +5 Resistencia. Bocarriba: adyacentes sufren lesión grave aleatoria y trastorno Megalofobia.",
            ),
            ai(
                "A",
                "Desboque",
                "1. Amenaza más cercana, encarada, a alcance. 2. Sin objetivo: Iluminar. Vel 2 | Prec 2+ | Daño 2 | Tras Dañar: Golpetazo. Flujo final: mueve hacia amenaza más cercana, devuelve arriba del mazo IA y ejecuta Acción Básica.",
            ),
            ai(
                "A",
                "Carga",
                "1. Amenaza más cercana, encarado, a alcance. 2. Superviviente aleatorio, en campo de visión. 3. Sin objetivo: Iluminar. Vel 4 | Prec 2+ | Daño 2 | Tras Dañar: Golpetazo y Retroceso 5. Cojo: el Gorm cae Derribado.",
            ),
            // Legendary AI (L)
            ai(
                "L",
                "Mordisco Ancestral",
                "1. Amenaza más cercana, encarado, al alcance. 2. Amenaza más cercana, en campo de visión. 3. Sin objetivo: Iluminar. Vel 3 | Prec 2+ | Daño 7 | Tras Dañar: Golpetazo y Sangrado 3. Alerta Letal: si muere, activa Horror Fundido.",
            ),
            ai(
                "L",
                "Luz Ancestral",
                "Gira al Gorm encarado al máximo número de supervivientes; todos son objetivos. Intimidar: 1d10 por objetivo; con 3+, trauma cerebral aleatorio y Crisis de Ausencia. Gira al lado opuesto.",
            ),
            ai(
                "L",
                "Indigestión Ancestral",
                "Ánimo. Quienes reciban daño por Arcadas ganan 1 sangrado y pierden 1 Supervivencia. Si es vencido con esta carta en juego, +2 recursos de Gorm.",
            ),
            // Special Traits (S)
            ai(
                "S",
                "Guarida del Gorm",
                "Rasgo Nivel 2. Los supervivientes no pueden Forzar a menos que gasten 1 adicional de Supervivencia.",
            ),
            ai(
                "S",
                "Celo",
                "Rasgo Nivel 2. Supervivientes con 3 o menos PE de Caza ganan -2 Precisión y +2 Fuerza. Al final de cada turno del monstruo, ejecuta Arcadas.",
            ),
            ai(
                "S",
                "Tierra de los Gorm",
                "Rasgo Nivel 3. Los supervivientes no pueden Esprintar a menos que gasten 1 adicional de Supervivencia.",
            ),
            ai(
                "S",
                "Colmillos Antiguos",
                "Rasgo Nivel 3. Reemplaza Acción Básica y se ejecuta al inicio de cada turno del monstruo. Vel 3 | Prec 2+ | Daño 4 | Tras Dañar: Golpetazo, Retroceso 10 y Sangrado 1.",
            ),
            // Hit Locations (20)
            hl(
                "Paroxismo del Señuelo",
                "¡TRAMPA! Baraja el mazo de LI. Mueve al Gorm hacia el atacante; si acaba adyacente, ★ daño en Cabeza. Encara al máximo de supervivientes: Derribados y ★ daño cerebral.",
            ),
            hl(
                "Cebo Luminiscente",
                "Golpe Mortal: Elige un superviviente: gana Lámpara Natural, lesión grave Ceguera y +1 Velocidad permanente.",
            ),
            hl(
                "Recto Descomunal",
                "Reacción (Herida): Ejecuta Arcadas. Crítico: Supervivientes en la Zona de Vómito curan todos los niveles de heridas en una localización a su elección.",
            ),
            hl(
                "Rabadilla Descomunal",
                "Reacción (Herida): Ejecuta Arcadas. Crítico: Gana 1 recurso de Gorm aleatorio.",
            ),
            hl(
                "Mandíbula Descomunal",
                "Reacción (Fallo): Ejecuta Acción Básica contra el atacante. Crítico: 1d10; con 5+, el atacante gana +1 Valor y +1 Supervivencia.",
            ),
            hl(
                "Espalda Descomunal",
                "Reacción (Fallo): Gira al lado opuesto y avanza su Movimiento en línea recta. Crítico: Gana Grasa Oscilante; puede archivarla para ganar +1 Valor y +3 Locura.",
            ),
            hl(
                "Testículos Descomunales",
                "Si atacas desde el Flanco, +2 Fuerza para herir. Crítico: El atacante gana Caza Descomunal y el Gorm gana ficha de +1 Daño.",
            ),
            hl("Descomunal Cara Hinchada", "Crítico: Gana un recurso aleatorio de Gorm."),
            hl(
                "Bocio Descomunal",
                "Reacción (Fallo): Ejecuta Arcadas. Crítico: Todos los supervivientes en la Zona de Vómito ganan +3 Locura.",
            ),
            hl(
                "Descomunal Ojo Abultado",
                "Reacción (Fallo): Gira al lado opuesto y avanza su Movimiento en línea recta. Crítico: El monstruo gana ficha de -1 Precisión.",
            ),
            hl(
                "Mano Descomunal",
                "Reacción (Fallo): Ejecuta Acción Básica contra el atacante. Crítico: El monstruo gana ficha de -1 Movimiento.",
            ),
            hl(
                "Descomunal Dentadura Abarrotada de Colmillos",
                "Si atacas desde el Flanco, +2 Fuerza para herir. Crítico: El atacante gana 1 recurso aleatorio de Gorm y +1 Valor.",
            ),
            hl(
                "Cola Descomunal",
                "Si atacas desde el Flanco, +2 Fuerza para herir. Crítico: Gira al lado opuesto, avanza su Movimiento en línea recta y el monstruo es Derribado.",
            ),
            hl(
                "Hueso Esponjoso de la Pierna",
                "Si atacas desde el Flanco, +2 Fuerza para herir. Crítico: Lesión Persistente — Lisiado.",
            ),
            hl(
                "Cráneo Descomunal",
                "Reacción (Herida): Gira al lado opuesto y avanza su Movimiento en línea recta. Crítico: Gana Tiroides Activa.",
            ),
            hl("Distensión Abdominal Descomunal", "Reacción (Fallo): Ejecuta Arcadas. Crítico: Gana 1 Riñón Gigante."),
            hl(
                "Fauces Descomunales",
                "Reacción (Herida): Ejecuta Arcadas. Crítico: Lesión Persistente — Mandíbula Paralizada.",
            ),
            hl(
                "Descomunal y Deforme Pie Trasero",
                "Reacción (Herida): Ejecuta Arcadas. Crítico: Lesión Persistente — Cojo (al inicio del turno monstruo 1d10; 9+ cae Derribado).",
            ),
            hl(
                "Espina Dorsal Descomunal",
                "Superdenso: arma frágil se destruye al final del ataque. Crítico: El Gorm cae Derribado.",
            ),
            hl(
                "Descomunal Codo Arrugado",
                "Reacción (Fallo): Ejecuta Acción Básica contra el atacante. Crítico: El atacante gana +1 Supervivencia.",
            ),
        )
}
