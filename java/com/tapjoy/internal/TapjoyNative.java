package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacementListener;

@eu
public class TapjoyNative {
    @eu
    public static Object createPlacement(Context context, String placementName, TJPlacementListener listener) {
        return fb.a().a(context, placementName, listener);
    }
}
