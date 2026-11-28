package rrrrrr;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.immersion.hapticmediasdk.HapticContentSDK;
import com.immersion.hapticmediasdk.controllers.MediaController;

public class crrrrr extends Handler {
    public final MediaController bС04210421С0421С;

    public crrrrr(MediaController mediaController, Looper looper) {
        super(looper);
        this.bС04210421С0421С = mediaController;
    }

    @Override
    public void handleMessage(Message message) {
        switch (message.what) {
            case 6:
                if (MediaController.bц04460446044604460446(this.bС04210421С0421С).get() == message.arg1 && MediaController.b044Aъъъъъ(this.bС04210421С0421С).get() == message.arg2) {
                    if (MediaController.bъ044Aъъъъ(this.bС04210421С0421С).getSDKStatus() != HapticContentSDK.SDKStatus.PAUSED_DUE_TO_BUFFERING) {
                        MediaController.b044A044Aъъъъ(this.bС04210421С0421С, MediaController.bц04460446044604460446(this.bС04210421С0421С).get(), SystemClock.uptimeMillis());
                        this.bС04210421С0421С.playbackStarted();
                    } else {
                        MediaController.bъ044Aъъъъ(this.bС04210421С0421С).transitToState(HapticContentSDK.SDKStatus.PLAYING);
                    }
                    break;
                }
                break;
            case 7:
                MediaController.bъъ044Aъъъ(this.bС04210421С0421С, message.arg1);
                break;
            case 8:
                MediaController.b044Aъ044Aъъъ(this.bС04210421С0421С, message);
                break;
        }
    }
}
