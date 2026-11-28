// default package

import android.app.AlertDialog;
import android.app.NativeActivity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.InputDevice;
import android.widget.Toast;

public final class xtSystem {
    private static final String TAG = "xtSystem";
    private static NativeActivity activity;
    private static Handler uiThreadHandler;
    private static DisplayMetrics displayMetrics = null;
    private static String deviceInfo = null;

    static NativeActivity access$000() {
        return activity;
    }

    private static void init(NativeActivity nativeActivity) {
        Log.v(TAG, "Init...");
        activity = nativeActivity;
        uiThreadHandler = activity.getWindow().getDecorView().getHandler();
    }

    private static void deinit() {
    }

    private static String getDeviceInfo() {
        if (deviceInfo == null) {
            deviceInfo = "";
            deviceInfo += "OS_Version:" + System.getProperty("os.version") + "(" + Build.VERSION.INCREMENTAL + ")\n";
            deviceInfo += "OS_API_Level:" + Build.VERSION.SDK_INT + "\n";
            deviceInfo += "Manufacturer:" + Build.MANUFACTURER + "\n";
            deviceInfo += "Device:" + Build.DEVICE + "\n";
            deviceInfo += "Model:" + Build.MODEL + "\n";
            deviceInfo += "Product:" + Build.PRODUCT + "\n";
            deviceInfo += "Hardware:" + Build.HARDWARE + "\n";
            deviceInfo += "CPU_ABI_1:" + Build.CPU_ABI + "\n";
            deviceInfo += "CPU_ABI_2:" + Build.CPU_ABI2 + "\n";
        }
        return deviceInfo;
    }

    private static float getDisplayDensityInfo() {
        if (displayMetrics == null) {
            displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        return displayMetrics.density;
    }

    private static String getInputDeviceNameByDeviceId(int deviceId) {
        InputDevice device = InputDevice.getDevice(deviceId);
        return device != null ? device.getName() : "";
    }

    private static boolean getNetworkAvailability() {
        return ((ConnectivityManager) activity.getSystemService("connectivity")).getActiveNetworkInfo() != null;
    }

    private static void launchBrowser(String uri) {
        Log.w(TAG, "Open web browser: " + uri);
        Intent browserIntent = new Intent("android.intent.action.VIEW", Uri.parse(uri));
        browserIntent.addCategory("android.intent.category.BROWSABLE");
        activity.startActivity(browserIntent);
    }

    static class 1 implements Runnable {
        final String val$msg;

        1(String str) {
            this.val$msg = str;
        }

        @Override
        public void run() {
            Toast.makeText(xtSystem.access$000(), this.val$msg, 0).show();
        }
    }

    private static void displayToast(String msg) {
        uiThreadHandler.post(new 1(msg));
    }

    static class 2 implements Runnable {
        final String val$msg;

        2(String str) {
            this.val$msg = str;
        }

        @Override
        public void run() {
            AlertDialog ad = new AlertDialog.Builder(xtSystem.access$000()).create();
            ad.setCancelable(false);
            ad.setMessage(this.val$msg);
            ad.setButton("OK", new 1());
            ad.show();
        }

        class 1 implements DialogInterface.OnClickListener {
            1() {
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }
    }

    private static void displayDialog(String msg) {
        uiThreadHandler.post(new 2(msg));
    }
}
