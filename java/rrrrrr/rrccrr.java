package rrrrrr;

import com.immersion.hapticmediasdk.MediaPlaybackSDK;
import com.immersion.hapticmediasdk.utils.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class rrccrr implements Runnable {
    private static final String a = "ValidateURL";
    private URL b;
    public final MediaPlaybackSDK b0427Ч0427ЧЧ0427;

    public rrccrr(MediaPlaybackSDK mediaPlaybackSDK, String str) throws MalformedURLException {
        this.b0427Ч0427ЧЧ0427 = mediaPlaybackSDK;
        this.b = new URL(str);
    }

    private void a(int i) {
        synchronized (this) {
            MediaPlaybackSDK.bъ044A044Aъ044Aъ(this.b0427Ч0427ЧЧ0427, i);
            notifyAll();
        }
    }

    @Override
    public void run() {
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) this.b.openConnection();
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("HEAD");
                a(httpURLConnection.getResponseCode());
            } catch (IOException e) {
                Log.e(a, e.getMessage());
                a(500);
            }
        } catch (Throwable th) {
            a(500);
            throw th;
        }
    }
}
