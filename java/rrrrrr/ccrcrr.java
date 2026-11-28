package rrrrrr;

import android.os.SystemClock;
import com.immersion.hapticmediasdk.controllers.HapticPlaybackThread;

public class ccrcrr implements Runnable {
    private final byte[] a;
    private final long b;
    public final HapticPlaybackThread bЧ0427ЧЧЧ0427;
    private final long c;
    private final int d;
    private final long e;

    public ccrcrr(HapticPlaybackThread hapticPlaybackThread, long j, long j2, byte[] bArr, int i, long j3) {
        this.bЧ0427ЧЧЧ0427 = hapticPlaybackThread;
        this.a = bArr;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = j3;
    }

    @Override
    public void run() {
        if (HapticPlaybackThread.b04460446ц0446ц0446(this.bЧ0427ЧЧЧ0427)) {
            synchronized (HapticPlaybackThread.bцц04460446ц0446(this.bЧ0427ЧЧЧ0427)) {
                HapticPlaybackThread.b0446ц04460446ц0446(this.bЧ0427ЧЧЧ0427).remove(this);
            }
            if (this.b >= this.c) {
                if (HapticPlaybackThread.bц044604460446ц0446(this.bЧ0427ЧЧЧ0427).areHapticsEnabled()) {
                    HapticPlaybackThread.b0446044604460446ц0446(this.bЧ0427ЧЧЧ0427).update(this.a, this.a.length, this.e, this.d);
                }
                synchronized (HapticPlaybackThread.bцццц04460446(this.bЧ0427ЧЧЧ0427)) {
                    HapticPlaybackThread.b0446ццц04460446(this.bЧ0427ЧЧЧ0427, HapticPlaybackThread.bцц0446цц0446(this.bЧ0427ЧЧЧ0427));
                    HapticPlaybackThread.bц0446цц04460446(this.bЧ0427ЧЧЧ0427, HapticPlaybackThread.b04460446цц04460446(this.bЧ0427ЧЧЧ0427));
                    HapticPlaybackThread.bцц0446ц04460446(this.bЧ0427ЧЧЧ0427, SystemClock.uptimeMillis());
                }
            }
            HapticPlaybackThread.bц0446ц04460446ц(this.bЧ0427ЧЧЧ0427).post(HapticPlaybackThread.b0446ц0446ц04460446(this.bЧ0427ЧЧЧ0427));
        }
    }
}
