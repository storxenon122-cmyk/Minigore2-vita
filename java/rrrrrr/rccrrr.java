package rrrrrr;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.immersion.hapticmediasdk.controllers.FileReaderFactory;
import com.immersion.hapticmediasdk.controllers.HapticPlaybackThread;

public class rccrrr extends Handler {
    public final HapticPlaybackThread b0415Е0415Е04150415;

    private rccrrr(HapticPlaybackThread hapticPlaybackThread) {
        this.b0415Е0415Е04150415 = hapticPlaybackThread;
    }

    public rccrrr(HapticPlaybackThread hapticPlaybackThread, rrcrrr rrcrrrVar) {
        this(hapticPlaybackThread);
    }

    @Override
    public void handleMessage(Message message) {
        switch (message.what) {
            case 1:
                HapticPlaybackThread.bц0446ц04460446ц(this.b0415Е0415Е04150415).removeCallbacks(HapticPlaybackThread.b0446цц04460446ц(this.b0415Е0415Е04150415));
                HapticPlaybackThread.b04460446ц04460446ц(this.b0415Е0415Е04150415, message.arg1);
                HapticPlaybackThread.bцц044604460446ц(this.b0415Е0415Е04150415, message.arg2);
                HapticPlaybackThread.b0446ц044604460446ц(this.b0415Е0415Е04150415, 0);
                HapticPlaybackThread.bц0446044604460446ц(this.b0415Е0415Е04150415);
                break;
            case 2:
                Bundle data = message.getData();
                HapticPlaybackThread.b04460446044604460446ц(this.b0415Е0415Е04150415, data.getInt("playback_timecode"), data.getLong("playback_uptime"));
                break;
            case 3:
                if (HapticPlaybackThread.bццццц0446(this.b0415Е0415Е04150415) == null) {
                    HapticPlaybackThread.b0446цццц0446(this.b0415Е0415Е04150415, FileReaderFactory.getHapticFileReaderInstance(HapticPlaybackThread.bц0446ццц0446(this.b0415Е0415Е04150415), HapticPlaybackThread.b04460446ццц0446(this.b0415Е0415Е04150415)));
                }
                if (HapticPlaybackThread.bццццц0446(this.b0415Е0415Е04150415) != null && HapticPlaybackThread.bцц0446цц0446(this.b0415Е0415Е04150415) == 0) {
                    HapticPlaybackThread.b0446ц0446цц0446(this.b0415Е0415Е04150415, HapticPlaybackThread.bццццц0446(this.b0415Е0415Е04150415).getBlockSizeMS());
                }
                if (HapticPlaybackThread.bццццц0446(this.b0415Е0415Е04150415) != null) {
                    HapticPlaybackThread.bццццц0446(this.b0415Е0415Е04150415).setBytesAvailable(message.arg1);
                }
                break;
            case 4:
                HapticPlaybackThread.bц04460446цц0446(this.b0415Е0415Е04150415);
                break;
            case 5:
                HapticPlaybackThread.b044604460446цц0446(this.b0415Е0415Е04150415);
                break;
            case 8:
                HapticPlaybackThread.bццц0446ц0446(this.b0415Е0415Е04150415, message);
                break;
            case 9:
                HapticPlaybackThread.b0446цц0446ц0446(this.b0415Е0415Е04150415);
                break;
        }
    }
}
