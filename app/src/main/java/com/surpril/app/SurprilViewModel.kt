
package com.surpril.app

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel

class SurprilViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val progressStore = ProgressStore(application)

    var progress by mutableStateOf(progressStore.load())
        private set

    var message by mutableStateOf(
        "Каждая история начинается с одного шага."
    )
        private set

    fun dispatch(event: SurprilEvent) {
        val result = SurprilEventProcessor.process(
            event = event,
            current = progress
        )

        progress = SurprilProgress(
            opened = result.opened,
            touches = result.touches
        )

        message = result.message

        progressStore.save(progress)
    }
}
