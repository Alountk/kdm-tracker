// Generated from external-assets/09..11_tabla_de_eventos_de_caza_*.md.
package io.kdmtracker.core.content.generated

import io.kdmtracker.core.content.ContentBundle
import io.kdmtracker.core.domain.HuntTableEvent

object Core15HuntTableEvents {
    private fun e(
        number: Int,
        name: String,
        text: String,
    ) = HuntTableEvent(number = number, name = name, text = text)

    val bundle: ContentBundle =
        ContentBundle(
            huntTableEvents =
                listOf(
                    e(
                        1,
                        "Faroles Rotos",
                        "Crujidos bajo los pies. El revelador puede bajar su linterna e investigar o continuar. Si investiga: Gana +1 a valor y tira 1d10. 1 - 5: Corte en el pie. Sufre daño de evento en la pierna igual al nivel del monstruo. 6 - 8: Gana 1 recurso básico Farol Roto. 9+: Cúmulo de linternas extinto. Todos los supervivientes reducen su locura a 0. Tras reponerse, cada superviviente añade 1 recurso básico Farol Roto al almacén. * Si no investiga: Vuelve a tirar en la tabla de caza antes de avanzar.",
                    ),
                    e(
                        2,
                        "Cadáver",
                        "Helada repentina. Todos los supervivientes pierden tanta supervivencia como el nivel del monstruo. Encuentran un cadáver preservado: Con Canibalismo: El revelador gana 1 recurso básico aleatorio. Con Sepulturas: El revelador gana +1 a valor y +1 a entendimiento. * Con Memento Mori: El revelador gana 1 arte de combate aleatoria.",
                    ),
                    e(
                        3,
                        "Palomas Cáncer",
                        "Aves con rostro humano rodean al grupo. Cada superviviente tira 1d10 (equipo ruidoso otorga -2). Con látigo: lo hace restallar y los rezagados añaden +4. El resultado más bajo queda rezagado y tira 1d10: 1 - 3: Queda picoteado y en shock. Discapacidad: Muerto por Dentro (no puede ganar supervivencia jamás). 4 - 6: Un ave se agarra a su espalda. Gasta 1 de supervivencia para quitársela o adquiere la discapacidad Muerto por Dentro. 7 - 8: Escapa ileso. 9+: Derriba a una de las aves. Gana 1 recurso básico aleatorio.",
                    ),
                    e(
                        4,
                        "Hambruna",
                        "Camino árido. Se puede ganar +1 a valor y avanzar, o volver a tirar en la tabla. Si avanzan, el revelador tira 1d10 (+2 por cada recurso consumible portado): 1 - 8: Punzadas de hambre. Todos los supervivientes reciben una ficha temporal de -1 a velocidad. 9 - 14: Evitan el hambre sin efectos. 15+: Suministros reconfortantes. Cada superviviente gana +1 de supervivencia.",
                    ),
                    e(
                        5,
                        "Campos Carnosos",
                        "Forúnculos gigantes con pelo negro. Cada superviviente pierde 1 de supervivencia por calor. El revelador tira 1d10 (con hoz: +4 a la tirada): 1: Infección necrotizante. Lanza 1d10: 1--5: brazo; 6--10: pierna. Sufre la lesión grave miembro arrancado en esa extremidad. 2 - 3: Los supervivientes locos sufren histeria y reciben daño de evento igual al nivel del monstruo en una localización aleatoria. 4 - 7: Cruzan sin novedad. 8 - 9: El revelador recolecta 1 recurso básico Piel. 10+: Cada superviviente recolecta 1 recurso básico Piel*.",
                    ),
                    e(
                        6,
                        "Estatua sin Rostro",
                        "Sostiene un farol brillante. Cada superviviente gana +1 a supervivencia. Con Escultura: Cada superviviente tira 1d10; gana tanta supervivencia como el resultado y +1 a entendimiento. Descanso Prolongado: Pueden curar todas las lesiones y armadura de una localización de impacto, pero la presa se aleja 1 casilla en el tablero de caza. Si curan más de 5 de armadura, ganan 1 trastorno aleatorio. Si todos están locos, no pueden descansar.",
                    ),
                    e(
                        7,
                        "Suelo Hambriento",
                        "Una boca de piedra intenta tragar al revelador. Tira 1d10 (con látigo de un compañero: +4): 1: Cae al abismo. Gasta toda su supervivencia para trepar o es devorado entero y muere instantáneamente. 2 - 5: Pierna atrapada: Sufre 2 daños de evento en las piernas. 6 - 9: Salta a tiempo sin daños. 10+: El suelo regurgita 1 recurso básico Farol Roto.",
                    ),
                    e(
                        8,
                        "Humo de las Lamentaciones",
                        "Gemidos y niebla espesa. Cada superviviente no sordo tira 1d10. Con equipo ruidoso y la innovación Tambores, tocan y anulan la tirada: todos ganan +2 a locura y +2 a supervivencia. De lo contrario, el resultado más bajo es el rezagado y tira 1d10 (con equipo ruidoso: +2): 1 - 3: Rostros espectrales. Gana 1 trastorno aleatorio. 4 - 6: Daño cerebral de evento igual al nivel del monstruo. 7 - 9: Huye a través del humo sin daños. 10+: Se calma llorando en armonía con la niebla: gana +2 a locura.",
                    ),
                    e(
                        9,
                        "Luz Dorada",
                        "El revelador debe investigar (si está ciego camina en dirección contraria, gana +3 a locura y se vuelve a tirar la caza). Gana +1 a valor y tira 1d10: 1 - 3: Mente abrumada. Gana 1 trastorno aleatorio. 4 - 8: Radiación cálida dañina. Sufre daño de evento igual al nivel del monstruo en una localización aleatoria. * 9+: Iluminación inspiradora. Gana +1 a supervivencia.",
                    ),
                    e(
                        10,
                        "Cosechador",
                        "Gusano gigante de rostros humanos. Inevitable. Todos los supervivientes reciben 1 trastorno aleatorio y deben gastar 1 de supervivencia o ser devorados enteros. Todo superviviente con equipo ruidoso es devorado instantáneamente sin salvación posible. * No se obtienen beneficios de principios de muerte (el recuerdo es borrado).",
                    ),
                    e(
                        11,
                        "Heces de Monstruo",
                        "El revelador elige una opción: Investigar: Gana +1 a entendimiento y tira 1d10: 1 - 3: Nauseabundo. Pierde 1 de supervivencia y se vuelve a tirar en la tabla de caza. 4 - 6: Rastro confirmado. Gana +1 de supervivencia. 7+: Rastro exacto. Se saltan la siguiente casilla de caza; si entran en combate, emboscan al monstruo. Consumir: Gana +1 a valor y tira 1d10: 1 - 3: Parásitos nasales. Sufre -1 permanente a evasión. Si tiene el trastorno Quijotesco, gana +10 a locura y el trastorno Inmortal (no puede curarse Quijotesco). 4 - 6: Cambia su nombre por \"Hombre Mierda\" de forma permanente. 7+: Sustancias potenciadoras. Gana fichas temporales de +1 a velocidad y +1 a fuerza hasta el fin del combate.",
                    ),
                    e(
                        12,
                        "Destino Localizado",
                        "Presentimiento colectivo. El revelador gana +1 a valor. Pueden saltar la siguiente casilla de caza. Si inicia el combate, emboscan al monstruo.",
                    ),
                    e(
                        13,
                        "Sobrecarga",
                        "El revelador colapsa. Pierde 1d10 de supervivencia y gana 1 trastorno aleatorio. Con Aceptar la Oscuridad: Tira 1d10: 1 - 5: Gana trastornos hasta tener 3 y pierde toda la supervivencia. 6+: Furia controlada. Gana +1 a entendimiento y el trastorno Adicto a la Furia. Con Esfuerzo Colectivo: Tira 1d10: 1 - 5: Gana +1 a valor y +1d10 a supervivencia. 6+: Si regresa este año, el asentamiento gana +2 esfuerzos adicionales.",
                    ),
                    e(
                        14,
                        "Encuentro Casual",
                        "Niña abandonada. Si ya ocurrió en esta caza o todos están locos, desaparece y se vuelve a tirar. De lo contrario: todos ganan +1 a valor y +1 a entendimiento. * Con Choza: Envejece al instante. Todos los supervivientes curan todas las heridas y armadura perdidas. Un superviviente aleatorio gana una ficha de +1 a precisión.",
                    ),
                    e(
                        15,
                        "Trampa para Hombres",
                        "El revelador activa un cepo. Tira 1d10: 1 - 2: Pie amputado. Sufre lesión grave pierna arrancada. 3 - 6: Pierna destrozada. Destruye toda la armadura de las piernas y sufre 1 daño de evento en las piernas. 7 - 9: Trampa vieja. Sufre 1 daño de evento en las piernas. 10+: Trampa previamente activada con una presa dentro. Gana 1 recurso básico aleatorio.",
                    ),
                    e(
                        16,
                        "Terrores Nocturnos",
                        "Pesadillas. Cada superviviente tira 1d10. Si el resultado supera su locura: Gana +1 a entendimiento. De lo contrario, gana 1 trastorno aleatorio. Si alguno es salvador o tiene el arte Sentido Extra: Gana +4 PE de Caza y 1 recurso básico aleatorio.",
                    ),
                    e(
                        17,
                        "Cara a Cara",
                        "Rostro de piedra tallado. El revelador gana +1 a valor e investiga tirando 1d10: 1 - 5: Idéntica a ti. Gasta 1d5 de supervivencia o reduce tu entendimiento a 0. 6 - 7: Recuerda a un ser querido. Si tu supervivencia es mayor a tu locura, sufre daño cerebral de evento igual al nivel del monstruo. * 8+: Tu rostro envejecido y sabio. Ganas +1 a supervivencia y +1 a entendimiento.",
                    ),
                    e(
                        18,
                        "Hierba de la Muerte",
                        "Planta en cuencas de piedra. El revelador tira 1d10 (con hoz: +4): 1 - 7: Raíces indestructibles. No ocurre nada. 8+: Poder regenerativo. Cada superviviente elimina 1 lesión grave permanente de su hoja.",
                    ),
                    e(
                        19,
                        "Exhalación de Oscuridad",
                        "Niebla pegajosa. Si un superviviente tiene Líder, reagrupa a todos. De lo contrario, cada uno tira 1d10 y el menor resultado queda rezagado y tira 1d10: 1 - 2: Cae sobre huesos antiguos. Retira una pieza de equipo a su elección. 3 - 5: Ataque en la sombra. Sufre 1 daño cerebral de evento y 1 daño de evento en localización aleatoria. 6 - 8: Choca contra una nariz de piedra. Sufre 1 daño de evento en la cabeza. 9+: Sale de la niebla con 1 recurso básico aleatorio.",
                    ),
                    e(
                        20,
                        "Tierras Secas",
                        "Calor abrasador. Cada superviviente pierde 1 de supervivencia (con equipo pesado o de pelaje: pierde 1d5). Con Pico: Extraen del suelo 1 recurso extraño Hierro*.",
                    ),
                    e(
                        21,
                        "Dibujos",
                        "Murales rupestres. Supervivientes con entendimiento \\ge 3 tiran 1d10 (con Pictografía todos tiran con +4): 1 - 3: Hemorragia nasal. Daño cerebral de evento igual al nivel del monstruo. 4 - 7: Significado incomprensible. Gana +1 a locura. * 8+: Nuevas tácticas. Gana +2 a supervivencia y 1 arte de combate aleatoria.",
                    ),
                    e(
                        22,
                        "Lluvia Ácida",
                        "Tormenta corrosiva. Cada superviviente sufre daño de evento igual al nivel del monstruo en todas sus localizaciones corporales. Con Escultura: Comprenden la erosión; cada uno gana supervivencia igual al nivel del monstruo. Tira 1d10: Con 6+, programa el evento de asentamiento Tormenta Ácida para el próximo año.",
                    ),
                    e(
                        23,
                        "Agua Limpia",
                        "Fuente con cabeza de león. Todos consumen agua: +1 a supervivencia y +1 a valor. Cualquier superviviente puede sumergir la cabeza y tirar 1d10: 1 - 2: Cabello blanco permanente y 1 trastorno aleatorio. 3 - 5: Pelo mojado sin efecto. 6 - 8: Vigorizante. Gana +1 a entendimiento o cura 1 trastorno. 9+: Choque gélido. Reduce la locura a 0 y elimina todos los trastornos.",
                    ),
                    e(
                        24,
                        "Comida de la Boca de Otros",
                        "Cara pétrea con algo en su interior. El revelador gana +1 a valor y tira 1d10: 1 - 2: Mordisco de piedra. Sufre daño cerebral y daño en el brazo igual al nivel del monstruo. 3 - 5: Espejismo vacío. 6 - 8: Fragmento afilado. Gana el equipo inicial Piedra de Fundador. 9+: Masa masticada. Gana 1 recurso básico aleatorio y +2 a locura.",
                    ),
                    e(
                        25,
                        "Titanes en la Oscuridad",
                        "Bestia descomunal cruza rugiendo. Supervivientes no sordos sufren daño cerebral igual al nivel del monstruo. Cada superviviente tira 1d10 (equipo ruidoso: -2). El menor queda rezagado y tira 1d10: 1: Devorado entero y muere. Con Supervivencia del más Apto, se zafa sufriendo brazo roto y pierna rota pero vive. 2 - 4: Masticado. Sufre 1 daño de evento en d5 localizaciones aleatorias. 5 - 6: Sufre daño de evento igual al nivel del monstruo en localización aleatoria. 7 - 9: Evita el peligro ileso. * 10+: Experiencia electrizante. Gana +1 permanente a movimiento.",
                    ),
                    e(
                        26,
                        "Pozo",
                        "El suelo cede bajo el revelador. Tira 1d10 (un látigo evita la tirada; con Voltereta se aúpa y gana ficha de +1 a velocidad): 1: Aplastamiento. Sufre la lesión grave pierna rota dos veces. 2 - 3: Sufre la lesión grave pierna rota. 4 - 6: Impacto duro. Sufre 2 daños de evento en localización aleatoria y retira todo equipo frágil. 7 - 9: Impacto leve. Sufre 1 daño de evento en localización aleatoria. * 10+: Se sujeta al borde ileso.",
                    ),
                    e(
                        27,
                        "Ladrones de Hombres",
                        "Insecto sigiloso ataca durante el descanso a un superviviente varón al azar. Tira 1d10 (con Luchador Inconsciente lo aplasta mientras duerme y gana 1 recurso de alimaña aleatorio): 1 - 5: Despierta mutilado. Sufre la lesión grave Genitales Destrozados. 6+: Despierta a tiempo y aplasta al bicho sufriendo 1 daño de evento en la cintura.",
                    ),
                    e(
                        28,
                        "Pájaro Duende",
                        "Ave grotesca con rostro arrugado. Pueden alimentarla retirando un equipo consumible (los supervivientes locos están obligados a hacerlo). Si no lo alimentan: Los sigue incordiando. El revelador tira 1d10 (con trastorno Coprolalia: +3): 1 - 5: Alerta al monstruo. Todos ganan +1 a entendimiento. El monstruo embosca a los supervivientes en el combate. * 6+: Distrae al monstruo. Todos ganan +1 a locura. Los supervivientes emboscan al monstruo en el combate.",
                    ),
                    e(
                        29,
                        "Herrero Oscuro [Pág. 94]",
                        "Hombre alto con túnica y capucha. Cada superviviente con Valor \\ge 3 puede entregarle una pieza de su cuadrícula de equipo y tirar 1d10 (con el trastorno Honorable: +3 a la tirada): 1 - 2: Rechaza el equipo. Sufres 1d10 de daño cerebral de evento. 3 - 6: Se come el equipo entregado. A cambio, ganas el equipo raro Escudo de Acero. 7+: Se come el equipo entregado. A cambio, ganas el equipo raro Espada de Acero*.",
                    ),
                    e(
                        30,
                        "Rostros Podridos [Pág. 94]",
                        "Suelo inestable. Cada superviviente tira 1d10: 1: Hundimiento en la carroña. Si tenías armadura en las piernas: gasta 3 de supervivencia o retira la carta de equipo. 2 - 5: Atrapado. Tira de nuevo en esta tabla o gasta 1 de supervivencia para liberarte. 6 - 9: Escapas sin incidentes. 10+: Encuentras algo entre los restos: ganas 1 recurso básico aleatorio.",
                    ),
                    e(
                        31,
                        "Camino Extraño [Págs. 94 - 95]",
                        "Sendero delimitado por pequeños faroles. El revelador decide si seguirlo (si está loco, está obligado). Si no lo siguen: Tirar de nuevo en la tabla de caza antes de avanzar. Si lo siguen: El revelador gana +1 a entendimiento y tira 1d10 sumando su atributo de Entendimiento: 1: Dedo colosal aplasta a un superviviente al azar: sufre 2 daños de evento en cada localización anatómica. 2 - 4: Un superviviente aleatorio deambula por un ramal llorando: pierde 1d10 de supervivencia. 5 - 7: Camino vertiginoso. Todos sufren 1 daño cerebral de evento y el revelador vuelve a tirar en esta tabla con +2. 8 - 9: Rostro gigante con faroles por ojos: cada superviviente gana 1 recurso básico. 10+: El sendero conduce directo a la presa: los supervivientes emboscan al monstruo. Si algún superviviente tiene el trastorno Honorable*, puede quitárselo; si rehúsa quitárselo, alerta al monstruo y el monstruo embosca a los supervivientes.",
                    ),
                    e(
                        32,
                        "Demencia Repentina [Pág. 95]",
                        "Cacofonía mental. El revelador tira 1d10: Si el resultado es \\le su locura actual: Pierde el control. Todos los demás supervivientes sufren 1 daño de evento en una localización aleatoria. Si el revelador tiene el arte de combate Demente: Gana +10 a locura y +2 a entendimiento.",
                    ),
                    e(
                        33,
                        "Susurran Tu Nombre [Pág. 95]",
                        "Rostros de piedra que mueven los labios. Si el superviviente no tiene nombre, no ocurre nada. Si tiene nombre, susurran seductoramente: Si está loco: Besa el suelo. Los demás sufren 1 daño cerebral de evento antes de apartarlo. Si no está loco: Gana +1 a entendimiento. Con discapacidad Hambre de Tuétano: La cara le revela su propósito. Gana +1 a fuerza y añade el evento de asentamiento Asesinato* a la línea de tiempo en el próximo año linterna.",
                    ),
                    e(
                        34,
                        "Miseria Devastadora [Pág. 95]",
                        "Cada superviviente tira 1d10. El menor resultado queda rezagado (si alguno tiene el trastorno Ansiedad, es el rezagado automático sin tirar): Cae por una pendiente de piedra: sufre la lesión grave Pierna Rota y gana +1 a entendimiento. Si tiene el trastorno Comedor Compulsivo: Devora una alimaña cercana para consolarse. Roba 1 recurso aleatorio de alimaña y consúmelo de inmediato.",
                    ),
                    e(
                        35,
                        "Horno Linterna Destruido [Pág. 95]",
                        "Ruinas de un asentamiento extinto. El revelador tira 1d10 sumando su Entendimiento: Con resultado \\ge 5: El asentamiento gana la innovación Horno Linterna (si ya la tienen, el revelador gana 1 recurso básico Farol Roto). Con innovación Canto de los Valientes: Pueden enviar a un superviviente con Valor \\ge 1 a explorar el cúmulo central. Gana +1 a valor y tira 1d10: 1 - 5: Pánico abrumador: gana el trastorno Apatía. 6+: Consigue 2 recursos de alimaña a su elección.",
                    ),
                    e(
                        36,
                        "Tras el Rastro [Pág. 95]",
                        "Los supervivientes saltan el siguiente espacio de caza. Si este movimiento inicia el combate, emboscan al monstruo (si algún superviviente porta equipo ruidoso, se anula la emboscada e inicia de forma normal).",
                    ),
                    e(
                        37,
                        "Perdidos [Pág. 95]",
                        "Mueve a los supervivientes 2 espacios hacia atrás en el tablero de caza.",
                    ),
                    e(
                        38,
                        "Gregálope [Págs. 95 - 96]",
                        "Antílope monstruoso anciano. El revelador tira 1d10 sumando su atributo de Movimiento: Con arte de combate Estratega: Puede arrinconarlo contra una Cara Gigante de Piedra. Finaliza la caza e inicia combate contra un Antílope Bramador de Nivel 2 con la loseta de Cara Gigante de Piedra adyacente y la carta de rasgo del Carnicero Berserker. Al vencer: recompensas normales +3 recursos de Antílope Bramador adicionales. 1 - 6: Se aleja veloz: mueve a los supervivientes 1 espacio hacia atrás en el tablero de caza. 7 - 14: Demasiado rápido; huye sin consecuencias. 15 - 16: Descubren un sendero oculto: se puede repetir la siguiente tirada en la tabla de caza. * 17+: Conexión primal: el revelador gana +1 permanente a movimiento.",
                    ),
                    e(
                        39,
                        "Densa Niebla [Pág. 96]",
                        "El revelador tira 1d10: Resultado par: Avanzan en la dirección correcta. Resultado impar: Desorientados, caminan hacia atrás. Tirar de nuevo en la tabla de caza antes de mover la ficha. * Si el combate inicia en la siguiente casilla, el monstruo embosca a los supervivientes.",
                    ),
                    e(
                        40,
                        "Sueño [Pág. 96]",
                        "Premonición de derrota. Si el revelador tiene Valor \\ge 3 o hay un Salvador en el grupo: gana ficha de +1 a evasión. De lo contrario: sufre 1 daño cerebral de evento. Si algún superviviente porta la Espada del Crepúsculo: Añade el evento de asentamiento Asesinato* a la línea de tiempo dentro de 1d5 años.",
                    ),
                    e(
                        41,
                        "Pesadilla [Pág. 96]",
                        "Pesadilla de exterminio del refugio. El revelador gana +1d10 a locura y ficha de -1 a evasión. Si el asentamiento tiene un Salvador: El revelador gana +1d5 a supervivencia. Si no hay ninguna Espada del Crepúsculo en la campaña: El revelador se despierta con una al lado. Gana el equipo raro maldito Espada del Crepúsculo y puede seleccionarla como su tipo de destreza con armas con +1 nivel inicial.",
                    ),
                    e(
                        42,
                        "Cirujano [Pág. 96]",
                        "Carruaje orgánico ambulante. Un superviviente con Valor \\ge 3 puede entrar: elimina 1 discapacidad o lesión grave permanente y gana 1 trastorno aleatorio.",
                    ),
                    e(
                        43,
                        "Asesinato Reciente [Pág. 96]",
                        "Cadáver de monstruo con carroñeros. Cada superviviente tira 2d10 sumando su PE de Caza. El resultado mayor gana la carroña: recibe 1 recurso básico aleatorio y 1 recurso de alimaña al azar.",
                    ),
                    e(
                        44,
                        "Oportunistas [Pág. 96]",
                        "Rastro dividido de dos monstruos. El revelador elige: Rastro mayor: Continúa la caza de forma normal. Rastro menor: Inicia el enfrentamiento de inmediato. El monstruo comienza con 5 heridas en su pila. En el Resultado, los supervivientes solo ganan la mitad de los recursos básicos y de monstruo (redondeando hacia arriba).",
                    ),
                    e(
                        45,
                        "Valle Escarpado [Pág. 96]",
                        "Agujas de piedra cortantes. Todos sufren 1 daño de evento en el torso. Sin vendas en el grupo: todos ganan +2 fichas de sangrado. Si alguien lleva un Pico, puede investigar tirando 1d10: 1: El valle es una boca viviente: todos gastan 1 de supervivencia para esprintar fuera o son devorados y mueren (sin beneficios de Canibalismo). 2 - 5: Piedra durísima: gana 1 alimaña Cucaracha Silbante. La excavación cuesta tiempo: tirar de nuevo en la tabla de caza antes de avanzar. 6+: Grieta con botín: ganan 1 recurso extraño Hierro y 1 alimaña Cucaracha Silbante. Tirar de nuevo en la tabla de caza antes de avanzar.",
                    ),
                    e(
                        46,
                        "Río [Págs. 96 - 97]",
                        "Río de sangre. Supervivientes no locos sufren 1 daño cerebral de evento. Cada superviviente tira 1d10 para rastrear: 1 - 2: Cae al río. Parásito interno: sufre la lesión grave en el torso Costilla Rota. 3 - 5: Aguas fecales: 1 daño de evento en localización aleatoria. 6 - 8: Pesca restos de monstruos: gana 1 recurso básico aleatorio. Con equipo pesado: cae dentro y reduce su supervivencia a 1. 9+: Encuentra el rastro de la presa. * Si nadie saca 9+, volver a tirar en la tabla de caza antes de avanzar.",
                    ),
                    e(
                        47,
                        "Árboles del Banquete [Pág. 97]",
                        "Frutos carnosos adictivos. Cada uno gasta 1 de supervivencia para resistir la tentación (supervivientes locos o con Comedor Compulsivo deben consumir obligatoriamente). Con Hoz: Corta el tronco, la savia sangra y los frutos se pudren de golpe; finaliza el evento. Al consumir, tirar 1d10: 1 - 5: Fruta lacerante. Pierde 1 de supervivencia y repite tirada en esta tabla. Si no tiene supervivencia, sufre 2 daños de evento en localización aleatoria. 6+: Satisfecho sin daños.",
                    ),
                    e(
                        48,
                        "Apuesta Mortal [Pág. 97]",
                        "Encuentro con El Tahúr. Estado de sueño lúcido: solo el revelador puede hablar en la mesa. Si otro jugador habla, su superviviente muere congelado. Cada superviviente tira 1d10: 1: El Tahúr le arrebata el dado y el aire de los pulmones: Muerte instantánea. 2 - 9: Tablas. Puede retirarse o volver a tirar en esta tabla. * 10+: Victoria sobre el Tahúr: gana +1 permanente a suerte.",
                    ),
                    e(
                        49,
                        "Campos Purulentos [Pág. 97]",
                        "Montículos de pus inflamados. Elegir método de cruce: Con cuidado: Lento pero seguro. Se cruza sin daño, pero se tira de nuevo en la tabla de caza antes de avanzar. Rápidamente: Cada superviviente tira 1d10 sumando su Evasión. Con resultado \\le 7: Detona un forúnculo, sufre 2 daños de evento en localización aleatoria y adquiere el estado Apestoso durante todo este año linterna.",
                    ),
                    e(
                        50,
                        "Colgado [Pág. 97]",
                        "Jaula de hierro suspendida con un prisionero suplicante. Si lo ignoran, todos sufren 1 daño cerebral de evento. Si deciden liberarlo, el revelador tira 1d10: 1: La jaula solo contenía un esqueleto: todos sufren 2 de daño cerebral de evento. 2 - 7: El prisionero les acompaña al campamento y durante el descanso roba 1 recurso aleatorio a cada superviviente. * 8+: Agradecido, se traslada al asentamiento tras el combate: +1 a la población.",
                    ),
                    e(
                        51,
                        "Refugiados [Pág. 97]",
                        "Grupo errante. Con innovaciones Simposio y Lenguaje, pueden comunicarse y donar 1 recurso o equipo: Revelan secretos del monstruo: al inicio del combate, mira las primeras 5 cartas del mazo de IA y colócalas en el orden deseado. Si algún superviviente tiene el arte de combate Líder: Atrae a un refugiado; el asentamiento gana +1 a población.",
                    ),
                    e(
                        52,
                        "Moscas Rabiosas [Pág. 97]",
                        "Enjambre invasivo. Cada superviviente tira 1d10: 1 - 2: Se sumerge en fango: gana una ficha de -1 a evasión. 3 - 7: Se alejan de golpe: +1 a locura. 8+: Eclosión estomacal: sufre el trauma cerebral Frenesí. Si posee el trastorno Adicto a la Furia o el arte Berserker, sufre el trauma cerebral Frenesí* por segunda vez consecutiva.",
                    ),
                    e(
                        53,
                        "Vendedor de Máscaras [Págs. 97 - 98]",
                        "Comerciante nómada. Roba una carta de máscara al azar de la localización Artesano de Máscaras. El revelador tira 1d10 para fijar el precio: 1 - 3: Pierde toda su supervivencia y retira 1 equipo de su cuadrícula. Gana la máscara. 4 - 7: Retira 1 equipo a su elección de su cuadrícula. Gana la máscara. * 8+: El vendedor borra su nombre: el superviviente debe renombrarse (nombre distinto) y gana +1 de supervivencia. Recibe la máscara gratis.",
                    ),
                    e(
                        54,
                        "Tormenta de Huesos [Pág. 98]",
                        "Vientos con metralla ósea. Elegir opción: Desafiarla: Todos ganan +1 a valor, sufren 1 daño de evento en 3 localizaciones aleatorias y retiran todo equipo con la propiedad Frágil. Esperar: Tirar dos veces en la tabla de caza antes de avanzar.",
                    ),
                    e(
                        55,
                        "Alud de Barro [Pág. 98]",
                        "Corrimiento de tierra. Cada superviviente tira 1d10 (con látigo, se asegura a un hueso gigante y evita la tirada): 1 - 2: Hundimiento: sufre 2 daños de evento en localización aleatoria, retira todo equipo Frágil y Soluble, y repite la tirada en esta tabla. 3 - 7: Golpes severos: sufre 2 daños de evento en el torso y retira equipo Frágil y Soluble. 8 - 9: Llega a zona elevada ileso. 10+: Experiencia mística de supervivencia: gana +1 a locura.",
                    ),
                    e(
                        56,
                        "Monstruo Muerto [Pág. 98]",
                        "Cadáver pútrido. Con Entendimiento \\ge 3: Se cubren con los fluidos hediondos; emboscan al monstruo al iniciar el combate (supervivientes con el trastorno Aprensivo rehúsan y anulan la emboscada). Sin Entendimiento \\ge 3: Hambrientos, consumen la carne podrida. Cada superviviente pierde 1 de supervivencia e incapacidad de consumir nada durante el resto del año linterna.",
                    ),
                    e(
                        57,
                        "La Risa del Gorm [Pág. 98]",
                        "Sonidos enloquecedores. Coloca 1 ficha en cada espacio restante del tablero de caza. Cada vez que los supervivientes entren en un espacio con ficha, se retira y todos los no sordos sufren 1 daño cerebral de evento.",
                    ),
                    e(
                        58,
                        "Olores en el Viento [Pág. 98]",
                        "Corrientes de aire. El revelador tira 1d10: 1 - 5: El monstruo detecta el olor: se mueve 1 espacio hacia los cazadores. Si entra en su casilla, el monstruo embosca. 6+: Los cazadores huelen a la bestia: pueden saltarse el próximo espacio. Si alcanzan al monstruo, los supervivientes emboscan.",
                    ),
                    e(
                        59,
                        "Señales de Batalla [Pág. 98]",
                        "Zona de carnicería. El revelador puede investigar con +1 a valor tirando 1d10 (si rehúsa, tirar de nuevo en la tabla de caza): 1 - 2: Ataque sorpresa: el combate inicia de inmediato y el monstruo embosca (el revelador se coloca adyacente y encarado al monstruo). 3 - 7: Restos humanos: todos sufren 1 daño cerebral de evento. Con Sepulturas, ganan +1 a supervivencia. Con Canibalismo, ganan 1 recurso básico aleatorio. * 8+: Cadáver de otra bestia: ganan 1 recurso básico aleatorio.",
                    ),
                    e(
                        60,
                        "Fuego Incontrolado [Pág. 98]",
                        "Muro ígneo. Retira todas las cartas de evento de caza de los dos espacios siguientes y sustitúyelas por cartas de evento básico.",
                    ),
                    e(
                        61,
                        "Relámpago Helado [Pág. 98]",
                        "Espinas cristalizadas cayendo del cielo. Cada uno tira 1d10. El menor resultado sufre 1d5 daños de evento en 2 localizaciones aleatorias y retira todo equipo Frágil.",
                    ),
                    e(
                        62,
                        "Espacio entre las Rocas [Págs. 98 - 99]",
                        "Grieta profunda. Con Pico: Extraen 1 recurso extraño Hierro. Sin Pico: Todos tiran 1d10. El menor resultado queda hipnotizado mirando la sima y gana 1 trastorno aleatorio. Si todos empatan en el valor más bajo, todos caen dentro y mueren.",
                    ),
                    e(
                        63,
                        "Pies [Pág. 99]",
                        "Suelo de pies de piedra. Si hay supervivientes locos: El pánico les hace creer que están en el borde inferior del mundo. Se tira una vez en la tabla de caza por cada loco antes de avanzar. Si todos están locos: Caen al vacío y mueren. Excepción: Si tienen Supervivencia del más Apto, muerden los pies de piedra; su locura se reduce a 0, no se tiran eventos extra, pero todos sufren la lesión grave en la cabeza Mandíbula Destrozada.",
                    ),
                    e(
                        64,
                        "Fuente de Piedra [Pág. 99]",
                        "Manos con agua cristalina. Cualquier superviviente puede consumir (+1 a valor) y tirar 1d10 (si nadie bebe, volver a tirar en la tabla de caza): 1 - 4: El agua transmuta a sangre al tocar la boca: sufre daño cerebral de evento igual al nivel del monstruo. Con el trastorno Hemofobia, sufre además daño de evento en el torso por vómito violento. 5 - 8: Agua normal refrescante. * 9+: Pureza absoluta: gana +1 de supervivencia.",
                    ),
                    e(
                        65,
                        "Estatua [Pág. 99]",
                        "Hombre pétreo entronizado. Si algún superviviente tiene Entendimiento \\ge 5, pueden ignorarla y pasar. De lo contrario, cada uno tira 1d10. El menor resultado toca la estatua y queda petrificado en el trono (muerto sin cadáver, no aplica Canibalismo). El hombre del trono cobra vida y se une a la partida: es un nuevo superviviente con el equipo del petrificado, 2 trastornos aleatorios, 2 PE de Caza, 3 rangos de especialización en un arma al azar, +1d10 de supervivencia y +1d10 de locura. Si el asentamiento tiene Memento Mori: La estatua se asemeja a un difunto del refugio. Sustituye la hoja por la del superviviente muerto, cura todas sus lesiones graves, fíjale los PE de Caza en 2, concédele +1d10 a supervivencia, +1d10 a locura y 3 rangos de especialización de arma.",
                    ),
                    e(
                        66,
                        "Palabra Prohibida [Pág. 99]",
                        "Voz retumbante desconocida. Todos los supervivientes no sordos ganan +1 a entendimiento y sufren 1 daño cerebral de evento. Si además están locos, reciben 1 trastorno aleatorio.",
                    ),
                    e(
                        67,
                        "Estanques de Saliva [Pág. 99]",
                        "Charcos gástricos burbujeantes. Con Hoz: Se fabrican mascarillas vegetales: todos ganan +1 a entendimiento. Sin Hoz: Cada superviviente tira 1d10. Si el resultado es \\ge su supervivencia actual, vomita en el ácido: sufre 1 daño de evento en el torso y gana +1 a entendimiento al ver disolverse la bilis. * Con Entendimiento \\ge 3: Pueden sumergir piezas de equipo para descomponerlas. Retira el equipo y recupera los recursos exactos empleados en su creación.",
                    ),
                    e(
                        68,
                        "Un Rostro Familiar [Pág. 99]",
                        "Si aún no ha muerto ningún superviviente en la campaña, ignorar y volver a tirar en la tabla. Cada superviviente tira 1d10. El menor resultado reconoce la cara de un compañero caído esculpida en el suelo: reduce su locura a 0 y gana +1 a entendimiento.",
                    ),
                    e(
                        69,
                        "Lapso de Tiempo [Págs. 99 - 100]",
                        "Distorsión temporal. Si ya se han enfrentado al Fénix en la campaña, todos ganan +1 a entendimiento. El revelador tira 1d10 (con el objeto Anillo del Tiempo, el jugador elige el resultado exacto): 1 - 3: Envejecimiento corporal rápido: todos los supervivientes con < 10 PE de Caza reciben +3 PE de Caza directos (sin activar el evento de historia Envejecer). 4 - 9: Reescritura psíquica: reciben recuerdos ajenos. Cada superviviente debe ser renombrado (+1 a supervivencia), recibe +1 PE de Caza y 1 trastorno aleatorio. Si tienen Supervivencia del más Apto, se reinicia su repetición de tirada de una vez en la vida si ya la habían gastado. * 10+: Encuentro inmediato: el combate inicia en este instante.",
                    ),
                    e(
                        70,
                        "La Tumba de la Excelencia [Pág. 100]",
                        "Mausoleo heroico con frescos de victorias. El revelador investiga tirando 1d10: 1: Desesperanza comparativa: todos pierden 1 de supervivencia. 2 - 5: Admiración pasiva sin efectos. 6 - 9: Inspiración marcial: cada superviviente gana +1 a valor. 10+: Revelación táctica: cada uno gana +1 a entendimiento. Si tienen Pictografía, al comenzar el combate pueden colocar la carta de Trampa del monstruo en el fondo del mazo de localizaciones de impacto.",
                    ),
                    e(
                        71,
                        "Reliquia Encontrada [Pág. 100]",
                        "El revelador investiga tirando 1d10 (con innovación Archivos: +6 a la tirada): 1 - 2: Piedra púrpura pesada: gana el trastorno Reservado y una ficha de -1 a movimiento. 3 - 4: Chatarra sin valor. 5 - 9: Corazón de piedra palpitante: gana +1 a locura. 10+: Máscara parlante: llévala al asentamiento; en la próxima fase de asentamiento roba 3 cartas del mazo de innovaciones y añade 1 gratis. Excepción: Si un cazador lleva la Última Linterna, la máscara se desintegra y todos sufren 1 daño cerebral de evento.",
                    ),
                    e(
                        72,
                        "Algo para Pasar el Rato [Pág. 100]",
                        "Juegos de palabras. Requiere innovación Simposio (si no se tiene, volver a tirar en la tabla). El revelador tira 1d10 (con Canto de los Valientes: +4): 1 - 2: Ruidos delatan la posición: el monstruo embosca. 3 - 7: Apatía colectiva: el revelador pierde 1 de valor. 8 - 9: Moral alta: todos ganan +1 de valor. 10+: Júbilo comunitario: cada superviviente tira 1d10. Con 6+, elige entre ganar +1 de supervivencia o curarse 1 trastorno.",
                    ),
                    e(
                        73,
                        "Ascuas Doradas [Págs. 100 - 101]",
                        "Humo dorado espeso (con la Última Linterna, se cruza sin daño). Los supervivientes pueden rodearlo (volver a tirar en la tabla) o desafiarlo (+1 a valor y el revelador tira 1d10): 1 - 5: Asfixia: cada superviviente sufre 1 daño de evento en cabeza y torso, y gana 1 trastorno aleatorio. 6+: Cráter con un asentamiento calcinado rodeado de cráneos humeantes. Todos sufren 1d10 de daño cerebral de evento y reciben 1 trastorno aleatorio. Se elige a un superviviente para investigar tirando 1d10: 1: Come un ascua incandescente de forma compulsiva. Con mandíbula destrozada: tira el ascua sufriendo la lesión grave Brazo Arrancado. Si tiene mandíbula sana y Supervivencia del más Apto: se abre la boca a la fuerza sufriendo la lesión grave Mandíbula Destrozada. En cualquier otro caso: Muerte horrible calcinado (el cadáver ardiendo se coloca en el círculo de cráneos). 2 - 4: Recupera 1 recurso básico Farol Roto. 5 - 8: Lección de precaución: si regresan este año, el asentamiento gana +2 esfuerzos. 9+: Espada intacta: si el asentamiento no tiene ninguna y nadie en el grupo tiene el trastorno Honorable, un superviviente gana la Espada del Crepúsculo. Añade el evento de historia Caballero Encapuchado a la línea de tiempo 2 años en el futuro.",
                    ),
                    e(
                        74,
                        "Cortes de Cornamenta [Pág. 101]",
                        "Suelo mellado por astas. Cada superviviente tira 1d10: 1 - 2: Caída sobre piedra afilada: sufre la lesión grave en las piernas Desgarro Muscular. 3 - 8: Paso cuidadoso sin novedad. 9+: Hallazgo de roca tallada: gana el equipo inicial Piedra de Fundador*.",
                    ),
                    e(
                        75,
                        "¡Ups! [Pág. 101]",
                        "Tropiezo torpe. El farol del revelador aplasta una de sus pertenencias: retira 1 equipo a su elección de su cuadrícula.",
                    ),
                    e(
                        76,
                        "Soñando con el Camino [Pág. 101]",
                        "Visión simultánea. Cada superviviente tira 1d10 (si hay un Salvador, este elige el resultado numérico para todos). Si dos o más supervivientes obtienen el mismo número: coincidencia psíquica, ganan +1 a locura. Si el resultado duplicado es un 10: el revelador puede repetir cualquier tirada de dado en esta fase de caza.",
                    ),
                    e(
                        77,
                        "Sumidero [Pág. 101]",
                        "Pozo de icor negro. Cada superviviente tira 1d10. El menor resultado es el rezagado y tira 1d10 (un compañero con látigo le suma +4): 1: Engullido y expulsado desnudo: retira todo el equipo de su cuadrícula. 2 - 4: Succión violenta: retira 1 pieza de equipo a elección de su cuadrícula. 5 - 9: Rescatado a tiempo ileso. 10+: Rescate con sorpresa: ¡un humano desconocido viene agarrado a sus pies! El asentamiento gana +1 a población; todos sufren 1 daño cerebral de evento.",
                    ),
                    e(
                        78,
                        "Cazador del Gran Juego Muerto [Pág. 101]",
                        "Cadáver colorido con algo en el pecho. El revelador puede investigar con +1 a valor y tirar 1d10 (con látigo: golpea a distancia y suma +4): 1: Detonación accidental: sufre la lesión grave Brazo Arrancado. 2 - 4: Explosión parcial: gana una ficha de -1 a precisión. 5 - 9: Manos vacías. Con Canibalismo: 1 recurso básico aleatorio. Con Sepulturas: +1 a entendimiento. 10+: Botella intacta: gana el equipo raro Bebida del Frenesí.",
                    ),
                    e(
                        79,
                        "Pequeño Minero Moribundo [Págs. 101 - 102]",
                        "Si ya tienen la Llave del Rastrillo, volver a tirar en la tabla. Minero herido por flechas entrega un objeto: Anota la Llave del Rastrillo en las notas de la hoja de asentamiento. Con Sepulturas: el revelador construye un túmulo con narices de piedra y gana +1 a entendimiento.",
                    ),
                    e(
                        80,
                        "Roca del Mal de Amores [Pág. 102]",
                        "Cada superviviente tira 1d10. El menor resultado queda obsesionado con una roca pesada: debe mantener permanentemente 1 espacio libre en su cuadrícula para portarla. Si se destruye o retira, recupera el espacio.",
                    ),
                    e(
                        81,
                        "Campo de Brazos [Pág. 102]",
                        "Monstruo titánico durmiente con brazos por pelaje. Pasan en silencio. Con Hoz: Rasura piel de un brazo con cuidado y obtiene 1 recurso básico Piel*.",
                    ),
                    e(
                        82,
                        "Hierba Consumidora [Pág. 102]",
                        "Hojas afiladas como navajas. Cada uno tira 1d10. El menor tropieza hacia la hierba y tira 1d10 (con látigo: un aliado le suma +4): 1: Parásito vegetal: la hierba se enraíza en su carne. Durante el combate deja de ser una amenaza en todo momento; al terminar el enfrentamiento, florece y muere. 2 - 9: Interpone equipo para protegerse: retira 1 equipo de su cuadrícula o trátalo como resultado de 1. * 10+: Frena la caída a tiempo.",
                    ),
                    e(
                        83,
                        "El Monolito de Carne [Pág. 102]",
                        "Estructura de carne y extremidades. El revelador gana +1 a valor e investiga tirando 1d10: 1: Extremidades prensiles lo absorben y despedazan: Muerte instantánea. Los demás sufren 3 de daño cerebral de evento y el trastorno Estrés Postraumático. Excepción: Con Supervivencia del más Apto, se defiende a mordiscos; sufre la lesión grave Brazo Arrancado, gana +1 permanente a fuerza, y los demás reciben +3 a locura y +1 a valor. 2 - 4: Tentáculos lo retienen: gasta 1 de supervivencia para escapar o trátalo como resultado de 1. 5 - 9: Horrorrepulsivo: todos sufren daño cerebral igual al nivel del monstruo. 10+: Pila de cadáveres descompuestos. Con Sepulturas: rescatan a 3 supervivientes moribundos (+3 a población; no pueden salir de caza durante 2 años linterna). Sin Sepulturas: recolectan 2 recursos básicos Órgano.",
                    ),
                    e(
                        84,
                        "El Libro del Escriba [Pág. 102]",
                        "Tomo antiguo. Con Pictografía, cualquier superviviente con Valor \\ge 3 puede firmar (los locos con Valor \\ge 3 están obligados). Tira 1d10 sumando su Entendimiento: 1 - 4: Borrado de la historia: Muerte instantánea. Retira todo su equipo. 5 - 8: Sin efecto. 9 - 10: Restauración: cura todas las heridas y armaduras perdidas; gana +2 a supervivencia. 11 - 14: Elige dos: +2 a valor, +2 a entendimiento o +2 a supervivencia. * 15+: Huella imborrable: gana +1 a supervivencia, +1 a entendimiento, +1 a valor, +1 permanente a velocidad y +1 permanente a fuerza.",
                    ),
                    e(
                        85,
                        "Prueba de Valentía [Págs. 102 - 103]",
                        "Rostro con lava en los ojos que sostiene una espada. Un superviviente con Valor \\ge 6 puede desafiar la lava y ganar el equipo raro Espada Aventurera. Si ya la tienen y poseen Narración: todos ganan +1 a supervivencia (si además tienen Saga*: +1 a valor adicional).",
                    ),
                    e(
                        86,
                        "Túneles Pútridos [Pág. 103]",
                        "Cada superviviente tira 1d10. Con 9+, contraen lepra en las cavernas: reduce todo el daño recibido en 1 (mínimo 1), pero sufre -2 en todas las tiradas de la tabla de lesiones graves (anotar discapacidad Lepra).",
                    ),
                    e(
                        87,
                        "Rostros Llorando [Pág. 103]",
                        "Laguna de lágrimas. Se puede consumir y tirar 1d10 (con Entendimiento \\ge 3: +2 a la tirada). Si hay supervivientes locos, se derrumban a llorar; tirar de nuevo en la tabla de caza antes de avanzar. 1 - 3: Agua ácida: sufre 1 daño cerebral de evento. 4 - 6: Refrescante sin efectos. 7 - 8: Cura hasta 2 niveles de lesión corporal. 9+: Vigorizante: gana una ficha de +1 a velocidad.",
                    ),
                    e(
                        88,
                        "La Espada y la Estatua [Pág. 103]",
                        "Estatua de seis brazos forjando en un yunque. Por orden de turno, pueden intentar arrebatar la hoja (+1 a valor, tira 1d10 sumando su PE de Caza): 1 - 2: Empalado en el yunque: Muerte instantánea. 3 - 8: Demasiado lento: sufre la lesión grave Brazo Arrancado. 9 - 13: Se retira a tiempo ileso. 14+: Reflejos sobrehumanos: gana el equipo raro Muramasa; finaliza el evento.",
                    ),
                    e(
                        89,
                        "Pájaros Limpiadores [Pág. 103]",
                        "Aves con picos de aguja. Cada uno tira 1d10. El menor resultado es atacado: un ave entra por su gaznate; sufre dolores viscerales permanentes, ganando +1 permanente a suerte y -1 permanente a velocidad. * Con Látigo: Abate a un pájaro y gana 1 recurso básico aleatorio.",
                    ),
                    e(
                        90,
                        "Luz en el Horizonte [Pág. 103]",
                        "Explosión cromática. Si al menos uno está cuerdo: Siguen la luz y pueden repetir la siguiente tirada en la tabla de caza. Si todos están locos: Huyen hacia atrás 2 casillas en el tablero de caza. En ambos casos, añade el evento de asentamiento Luces en el Cielo* a la línea de tiempo en el próximo año.",
                    ),
                    e(
                        91,
                        "El Principio [Pág. 103]",
                        "Lugar de la primera cacería. Todos ganan +1 a supervivencia. Con Saga: +1 a valor. Con Narración: +1 a entendimiento.",
                    ),
                    e(
                        92,
                        "Comienzo Fallido [Pág. 103]",
                        "Cadáveres de los primeros fundadores devorados. Todos sufren 1 daño cerebral de evento y reciben 1 equipo inicial Piedra de Fundador. Quienes tengan Entendimiento \\ge 3 ganan +1d10 a locura.",
                    ),
                    e(
                        93,
                        "Superviviente Perdido [Pág. 103]",
                        "Cadáver con un diario. Requiere innovación Pictografía. El revelador tira 1d10: 1 - 3: Abandona el asentamiento para siempre tras el combate en busca de respuestas. 4 - 6: Gana +1 permanente a velocidad y los trastornos Ansiedad y Traumatizado. 7+: Gana +1 a valor y las artes de combate Duro y Último Hombre en Pie*.",
                    ),
                    e(
                        94,
                        "Desorden Nauseabundo [Pág. 104]",
                        "Deyecciones gigantescas (supervivientes con el trastorno Aprensivo rehúsan acercarse). Los locos comen inmundicia y reciben una ficha de -1 a fuerza. Los cuerdos investigan (+1 a valor, tiran 1d10 sumando su Entendimiento): 1 - 2: Vómitos severos: ficha de -1 a fuerza. 3 - 8: Gana 1 recurso básico aleatorio y sufre 1 daño de evento en localización aleatoria. * 9+: Gana 1 recurso básico aleatorio ileso.",
                    ),
                    e(
                        95,
                        "Siniestro y Congelado [Pág. 104]",
                        "Frío absoluto. Quien no tenga armadura equipada en todas sus localizaciones corporales pierde tanta supervivencia como el nivel del monstruo.",
                    ),
                    e(
                        96,
                        "Extraño Encapuchado [Pág. 104]",
                        "Figura levitante de piel escamosa. El revelador se aproxima y tira 1d10: 1 - 2: Descarga estática: sufre la lesión grave Rotura de Bazo; los supervivientes no sordos sufren 2 de daño cerebral de evento. 3 - 4: Se desvanece: gana +1 ficha de sangrado y olvida 1 arte de combate a su elección. 5 - 6: Visión espectral: sufre 3 de daño cerebral de evento. 7 - 8: Caricia viscosa: gana +1 a supervivencia y +1 a entendimiento. * 9+: Duelo de fuerza: todos tiran 1d10; el mayor gana la habilidad permanente Voluntad de Hierro (inmune a ser derribado; reduce cualquier retroceso a retroceso 1). Todos los supervivientes pierden 4 de supervivencia por el cansancio.",
                    ),
                    e(
                        97,
                        "Piedra Viviente [Pág. 104]",
                        "El suelo es el lomo de una bestia colosal que despierta. Eligen a un escalador que tira 1d10: 1: Sacudida sísmica: todos sufren 1d5 daños de evento en localización aleatoria y retiran todo equipo Frágil. 2 - 7: Vista panorámica: reduce su locura a 0; el coloso los deposita junto a la presa e inicia el combate de inmediato. 8+: Ser escultor en la cumbre: cada uno gana 1 Piedra de Fundador*. Descienden y emboscan al monstruo.",
                    ),
                    e(
                        98,
                        "Ojos Sangrientos [Pág. 104]",
                        "Rastro de sangre caliente. El revelador puede investigar tirando 1d10: 1 - 3: Hallan a un compañero desangrándose: un superviviente aleatorio gana +3 fichas de sangrado; todos sufren 3 de daño cerebral de evento. 4 - 6: Encuentran una caja con un superviviente pelirrojo dentro: +1 a población; todos sufren 3 de daño cerebral por las inscripciones traumáticas de la caja. * 7+: Sorprenden a la presa malherida: el combate inicia de inmediato con 1 herida previa en la pila de heridas del monstruo.",
                    ),
                    e(
                        99,
                        "El Rastrillo [Págs. 104 - 105]",
                        "Reja colosal de hierro en mitad de la nada. Si el asentamiento gasta la Llave del Rastrillo (borrarla de la hoja): todos ganan +1 a valor y el revelador tira 1d10: 1: La reja se cierra y la luz se extingue: Todos los supervivientes mueren. 2+: Encuentran un molde ancestral: ganan el recurso extraño Crisol Perfecto (permite forjar el Asesino Perfecto* en la Herrería).",
                    ),
                    e(
                        100,
                        "El Final [Pág. 105]",
                        "Ecos de un yunque titánico. Todos sufren 2 de daño cerebral de evento. Pueden retirarse (2 casillas atrás) o avanzar (+1 a valor): Si nadie tiene Entendimiento \\ge 3, saquean bestias muertas (3 recursos básicos al azar) y termina el evento. Con Entendimiento \\ge 3, llegan ante el caballero ciclópeo de armadura de carbón. El revelador tira 1d10: 1: Mirada aniquiladora: todo superviviente con Valor < 3 muere instantáneamente. Los demás huyen despavoridos. 2 - 8: Ráfaga acústica sónica: un superviviente al azar pierde una oreja (+1 ficha de sangrado). El caballero se esfuma dejando los equipos raros Espada de Acero y Escudo de Acero. 9+: El caballero forja y entrega el arma definitiva al superviviente con mayor Valor: gana el equipo raro Mazo del Trueno*, quedando ligado a él de forma permanente.",
                    ),
                ),
        )
}
