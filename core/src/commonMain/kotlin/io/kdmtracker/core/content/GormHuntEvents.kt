package io.kdmtracker.core.content

import io.kdmtracker.core.domain.HuntEvent
import io.kdmtracker.core.domain.HuntEventKind

/** The 7 Gorm monster hunt event cards. */
object GormHuntEvents {
    private const val MONSTER = "Gorm"

    private fun event(
        name: String,
        text: String,
    ) = HuntEvent(name = name, text = text, kind = HuntEventKind.MONSTER, monster = MONSTER)

    val events: List<HuntEvent> =
        listOf(
            event(
                "Campos de Apareamiento",
                "Los supervivientes pueden escoger investigar las lagunas. Cada superviviente que investigue gana +1 Valor y tira 1d10: 1-3: 1 daño en Piernas. 4-8: 1 daño cerebral. 9+: 1 recurso de Gorm aleatorio. Si no se investiga, tira evento aleatorio.",
            ),
            event(
                "Dolor Desgarrador de Cabeza",
                "Mueve al Gorm 1 espacio hacia los supervivientes. Si entra en su espacio, embosca. Si no, cada superviviente tira 1d10 + trastornos: 1-3: trauma cerebral aleatorio. 4-7: trastorno aleatorio. 8-10: reduce Locura a 0. 11+: gana Epilepsia del Cebo.",
            ),
            event(
                "El Luto del Toro",
                "Elegid Alejarse o Acercarse. Alejarse: cada superviviente sufre 3 daños cerebrales de evento. Acercarse: emboscados; comienza el enfrentamiento inmediatamente y el Gorm gana ficha de +1 Daño.",
            ),
            event(
                "Horizonte de Huesos",
                "Si algún superviviente tiene 5+ de experiencia de caza y 3+ de Valor, podéis seguir adelante sorteando el muro de huesos. En caso contrario, tira evento aleatorio.",
            ),
            event(
                "La Pieza del Deportista",
                "El revelador tira 1d10. 1-3: empieza el enfrentamiento con Ficha de Objetivo Prioritario. 4-7: puedes repetir un resultado de evento de caza aleatorio en esta caza. 8+: al inicio del enfrentamiento, mira la carta superior del mazo IA y déjala arriba o abajo.",
            ),
            event(
                "Palmas con Sarna",
                "Si algún superviviente tiene 3+ de Entendimiento, podéis saltaros un espacio del tablero de caza (si entráis en la casilla del monstruo, emboscáis). En caso contrario, tira evento aleatorio.",
            ),
            event(
                "Tierra Aplastada",
                "Tira 1d10. 1-3 (Retrasados): haz dos tiradas de evento aleatorio antes de avanzar. 4-8 (Despistados): mueve al Gorm 1 espacio más lejos. 9+: recuperas 1 Piedra de Fundador.",
            ),
        )
}
