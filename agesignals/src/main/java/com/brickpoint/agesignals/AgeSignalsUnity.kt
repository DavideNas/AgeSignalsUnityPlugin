package com.brickpoint.agesignals

import com.unity3d.player.UnityPlayer

object AgeSignalsUnity {

    @JvmStatic
    fun checkAgeSignals(
        callbackObject: String,
        successMethod: String,
        errorMethod: String
    ) {
        val activity = UnityPlayer.currentActivity
        val bridge = AgeSignalsBridge(activity)

        bridge.check(
            onSuccess = {
                status, installId -> UnityPlayer.UnitySendMessage(
                    callbackObject,
                    successMethod,
                    "$status|$installId"
                )
            },
            onError = {
                UnityPlayer.UnitySendMessage(
                    callbackObject,
                    errorMethod,
                    it
                )
            }
        )
    }
}