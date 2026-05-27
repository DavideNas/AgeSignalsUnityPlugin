package com.brickpoint.agesignals

import android.app.Activity
import com.google.android.play.agesignals.AgeSignalsManagerFactory
import com.google.android.play.agesignals.AgeSignalsRequest

class AgeSignalsBridge(private val activity: Activity) {
    fun check(
        onSuccess: (Int, String?) -> Unit,
        onError: (String) -> Unit
    ) {
        val manager = AgeSignalsManagerFactory.create(activity)

        manager.checkAgeSignals(
            AgeSignalsRequest.builder().build()
        )
            .addOnSuccessListener {
                onSuccess(it.userStatus()!!, it.installId())
            }
            .addOnFailureListener { onError(it.message ?: "AgeSignals error") }

    }
}