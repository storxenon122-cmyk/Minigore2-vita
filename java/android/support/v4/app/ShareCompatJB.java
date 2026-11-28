package android.support.v4.app;

import android.annotation.TargetApi;
import android.support.annotation.RequiresApi;
import android.text.Html;

@RequiresApi(NotificationCompat.FLAG_AUTO_CANCEL)
@TargetApi(NotificationCompat.FLAG_AUTO_CANCEL)
class ShareCompatJB {
    ShareCompatJB() {
    }

    public static String escapeHtml(CharSequence html) {
        return Html.escapeHtml(html);
    }
}
