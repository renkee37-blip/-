
package com.surpril.app

enum class SurprilEvent {
    TOUCH,
    OPEN_SECRET,
    CLOSE_SECRET,
    RESET_PROGRESS
}

data class SurprilEventResult(
    val opened: Boolean,
    val touches: Int,
    val message: String
)

object SurprilEventProcessor {

    fun process(
        event: SurprilEvent,
        current: SurprilProgress
    ): SurprilEventResult {

        return when (event) {
            SurprilEvent.TOUCH -> {
                SurprilEventResult(
                    opened = !current.opened,
                    touches = current.touches + 1,
                    message = "Каждое прикосновение меняет историю."
                )
            }

            SurprilEvent.OPEN_SECRET -> {
                SurprilEventResult(
                    opened = true,
                    touches = current.touches + 1,
                    message = "Новая тайна открыта."
                )
            }

            SurprilEvent.CLOSE_SECRET -> {
                SurprilEventResult(
                    opened = false,
                    touches = current.touches + 1,
                    message = "Тайна снова скрыта."
                )
            }

            SurprilEvent.RESET_PROGRESS -> {
                SurprilEventResult(
                    opened = false,
                    touches = 0,
                    message = "История начинается заново."
                )
            }
        }
    }
}
