package com.immersion.hapticmediasdk;

import android.content.Context;
import com.immersion.content.EndpointWarp;
import com.immersion.hapticmediasdk.utils.Log;

public class HapticContentSDKFactory {
    private static final String a = "HapticContentSDKFactory";

    public static HapticContentSDK GetNewSDKInstance(int i, Context context) {
        if (!EndpointWarp.loadSharedLibrary()) {
            return null;
        }
        if (context == null) {
            Log.e(a, "Failed to create a Haptic Content SDK instance. invalid context: null");
            return null;
        }
        switch (i) {
            case 0:
                MediaPlaybackSDK mediaPlaybackSDK = new MediaPlaybackSDK(context);
                int i2 = mediaPlaybackSDK.bц04460446ц04460446();
                if (i2 != 0) {
                    Log.e(a, "Failed to create Haptic Content SDK instance. error=" + i2);
                    return null;
                }
                Log.i(a, "Haptic Content SDK instance was created successfully");
                return mediaPlaybackSDK;
            default:
                Log.e(a, "Failed to create a Haptic Content SDK instance. Invalid mode");
                return null;
        }
    }
}
