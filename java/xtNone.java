// default package

import android.app.NativeActivity;
import android.os.Handler;
import android.util.Log;

public final class xtNone {
    private static final String TAG = "xtNone";
    private static NativeActivity activity;
    private static Handler uiThreadHandler;

    private static void init(NativeActivity nativeActivity) {
        Log.v(TAG, "Init...");
        activity = nativeActivity;
        uiThreadHandler = activity.getWindow().getDecorView().getHandler();
    }

    private static void deinit() {
        Log.v(TAG, "Deinit...");
    }
}
