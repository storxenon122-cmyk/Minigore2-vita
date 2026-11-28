package com.fyber;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.util.Log;
import android.webkit.CookieSyncManager;
import com.fyber.a.a;
import com.fyber.annotations.SDKFeatures;
import com.fyber.cache.CacheManager;
import com.fyber.exceptions.IdException;
import com.fyber.mediation.annotations.MediationAPI;
import com.fyber.mediation.d;
import com.fyber.reporters.a.b;
import com.fyber.requesters.RequestError;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.StringUtils;
import com.fyber.utils.c;
import com.fyber.utils.g;
import com.fyber.utils.i;
import com.fyber.utils.k;
import com.fyber.utils.o;
import com.fyber.utils.w;
import java.lang.ref.WeakReference;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

@SDKFeatures({"banners"})
@MediationAPI(5)
public class Fyber {
    public static final String RELEASE_VERSION_STRING = String.format(Locale.ENGLISH, "%s", "8.4.2");
    private static Fyber a;
    private final Context b;
    private final WeakReference c;
    private a d;
    private boolean e = false;

    private Fyber(String str, Activity activity) {
        this.d = new a(str, activity.getApplicationContext(), (byte) 0);
        this.b = activity.getApplicationContext();
        this.c = new WeakReference(activity);
    }

    public static Fyber with(@NonNull String str, @NonNull Activity activity) throws IllegalArgumentException {
        if (a != null) {
            if (!a.e) {
                a.a(a.d).a(str);
            }
        } else {
            if (activity == null) {
                throw new IllegalArgumentException("Activity cannot be null.");
            }
            if (StringUtils.nullOrEmpty(str)) {
                throw new IllegalArgumentException("App id cannot be null nor empty.");
            }
            if (!com.fyber.a.a.b(str)) {
                synchronized (Fyber.class) {
                    if (a == null) {
                        a = new Fyber(str, activity);
                    }
                }
            } else {
                throw new IllegalArgumentException("Advertisers cannot start the sdk");
            }
        }
        return a;
    }

    public Fyber withUserId(String str) {
        if (!this.e && StringUtils.notNullNorEmpty(str)) {
            a.a(this.d).b(str);
        }
        return this;
    }

    public Fyber withManualPrecaching() {
        if (!this.e) {
            CacheManager.pauseDownloads(this.b);
        }
        return this;
    }

    public Fyber withSecurityToken(String str) {
        if (!this.e) {
            a.a(this.d).c(str);
        }
        return this;
    }

    public Fyber withParameters(Map map) {
        if (!this.e) {
            a.b(this.d).addParameters(map);
        }
        return this;
    }

    public Settings start() {
        if (!this.e) {
            com.fyber.a.a aVarA = a.a(this.d).a();
            this.e = true;
            a.a(this.d, aVarA);
            try {
                b.a(aVarA.a()).report(this.b);
            } catch (IdException e) {
            }
            if (i.e()) {
                Activity activity = (Activity) this.c.get();
                if (activity != null) {
                    d.a.a(activity);
                } else {
                    FyberLogger.d("Fyber", "There was an issue starting the adapters - the activity might have been closed.");
                }
                CacheManager.a().a(this.b);
            }
        }
        return a.b(this.d);
    }

    public static class Settings {
        public static Settings a = new Settings();
        private Map b;
        private boolean c;
        private boolean d;
        private boolean e;
        private EnumMap f;

        public enum UIStringIdentifier {
            ERROR_DIALOG_TITLE,
            DISMISS_ERROR_DIALOG,
            GENERIC_ERROR,
            ERROR_LOADING_OFFERWALL,
            ERROR_LOADING_OFFERWALL_NO_INTERNET_CONNECTION,
            LOADING_INTERSTITIAL,
            LOADING_OFFERWALL,
            ERROR_PLAY_STORE_UNAVAILABLE,
            RV_REWARD_NOTIFICATION,
            VCS_COINS_NOTIFICATION,
            VCS_DEFAULT_CURRENCY,
            RV_ERROR_DIALOG_TITLE,
            RV_ERROR_DIALOG_MESSAGE_DEFAULT,
            RV_ERROR_DIALOG_MESSAGE_OFFLINE,
            RV_ERROR_DIALOG_BUTTON_TITLE_DISMISS,
            RV_FORFEIT_DIALOG_TITLE,
            RV_CLICKTHROUGH_HINT,
            RV_ALERT_DIALOG_EXIT_VIDEO_TEXT,
            RV_ALERT_DIALOG_CLOSE_VIDEO_TEXT,
            RV_ALERT_DIALOG_RESUME_VIDEO_TEXT,
            RV_ALERT_DIALOG_TITLE,
            RV_ALERT_DIALOG_MESSAGE,
            RV_LOADING_MESSAGE,
            RV_REDIRECT_DIALOG_TITLE,
            RV_REDIRECT_DIALOG_MESSAGE_MARKET,
            RV_REDIRECT_DIALOG_MESSAGE_DEFAULT,
            RV_REDIRECT_ERROR
        }

        Settings(byte b) {
            this();
        }

        static Map a(Settings settings) {
            return settings.b;
        }

        static boolean b(Settings settings) {
            return settings.e;
        }

        static boolean c(Settings settings) {
            return settings.d;
        }

        static boolean d(Settings settings) {
            return settings.c;
        }

        private Settings() {
            this.c = true;
            this.d = true;
            this.e = false;
            this.f = new EnumMap(UIStringIdentifier.class);
            this.f.put(UIStringIdentifier.ERROR_DIALOG_TITLE, "Error");
            this.f.put(UIStringIdentifier.DISMISS_ERROR_DIALOG, "Dismiss");
            this.f.put(UIStringIdentifier.GENERIC_ERROR, "An error happened when performing this operation");
            this.f.put(UIStringIdentifier.ERROR_LOADING_OFFERWALL, "An error happened when loading the offer wall");
            this.f.put(UIStringIdentifier.ERROR_LOADING_OFFERWALL_NO_INTERNET_CONNECTION, "An error happened when loading the offer wall (no internet connection)");
            this.f.put(UIStringIdentifier.LOADING_INTERSTITIAL, "Loading...");
            this.f.put(UIStringIdentifier.LOADING_OFFERWALL, "Loading...");
            this.f.put(UIStringIdentifier.ERROR_PLAY_STORE_UNAVAILABLE, "You don't have the Google Play Store application on your device to complete App Install offers.");
            this.f.put(UIStringIdentifier.RV_REWARD_NOTIFICATION, "Thanks! Your reward will be paid out shortly");
            this.f.put(UIStringIdentifier.VCS_COINS_NOTIFICATION, "Congratulations! You've earned %.0f %s!");
            this.f.put(UIStringIdentifier.VCS_DEFAULT_CURRENCY, "coins");
            this.f.put(UIStringIdentifier.RV_ERROR_DIALOG_TITLE, "Error");
            this.f.put(UIStringIdentifier.RV_ERROR_DIALOG_MESSAGE_DEFAULT, "We're sorry, something went wrong. Please try again.");
            this.f.put(UIStringIdentifier.RV_ERROR_DIALOG_MESSAGE_OFFLINE, "Your Internet connection has been lost. Please try again later.");
            this.f.put(UIStringIdentifier.RV_ERROR_DIALOG_BUTTON_TITLE_DISMISS, "Dismiss");
            this.f.put(UIStringIdentifier.RV_FORFEIT_DIALOG_TITLE, "");
            this.f.put(UIStringIdentifier.RV_CLICKTHROUGH_HINT, "Tap anywhere to discover more about this ad");
            this.f.put(UIStringIdentifier.RV_ALERT_DIALOG_EXIT_VIDEO_TEXT, "Exit Video");
            this.f.put(UIStringIdentifier.RV_ALERT_DIALOG_CLOSE_VIDEO_TEXT, "Close Video");
            this.f.put(UIStringIdentifier.RV_ALERT_DIALOG_RESUME_VIDEO_TEXT, "Resume Video");
            this.f.put(UIStringIdentifier.RV_ALERT_DIALOG_TITLE, "Error");
            this.f.put(UIStringIdentifier.RV_ALERT_DIALOG_MESSAGE, "An error has occurred while trying to load the video");
            this.f.put(UIStringIdentifier.RV_LOADING_MESSAGE, "Loading...");
            this.f.put(UIStringIdentifier.RV_REDIRECT_DIALOG_TITLE, "Warning");
            this.f.put(UIStringIdentifier.RV_REDIRECT_DIALOG_MESSAGE_MARKET, "You will now be redirected to the play store, do you wish to forfeit your reward?");
            this.f.put(UIStringIdentifier.RV_REDIRECT_DIALOG_MESSAGE_DEFAULT, "Do you wish to forfeit your reward?");
            this.f.put(UIStringIdentifier.RV_REDIRECT_ERROR, "Sorry, we cannot redirect you to the desired application");
        }

        public String getUserId() {
            return Fyber.getConfigs().e().b();
        }

        public void updateUserId(String str) throws IllegalStateException, IllegalArgumentException {
            Fyber.getConfigs().e().a(str);
        }

        public Settings notifyUserOnCompletion(boolean z) {
            this.c = z;
            return this;
        }

        public Settings notifyUserOnReward(boolean z) {
            this.d = z;
            return this;
        }

        public Settings closeOfferWallOnRedirect(boolean z) {
            this.e = z;
            return this;
        }

        public Settings addParameters(Map map) {
            if (o.b(map)) {
                if (this.b == null) {
                    this.b = new HashMap();
                }
                this.b.putAll(map);
            }
            return this;
        }

        public Settings addParameter(String str, String str2) {
            if (this.b == null) {
                this.b = new HashMap();
            }
            this.b.put(str, str2);
            return this;
        }

        public Settings clearParameters() {
            if (this.b != null) {
                this.b.clear();
            }
            return this;
        }

        public Settings removeParameter(String str) {
            if (this.b != null) {
                this.b.remove(str);
            }
            return this;
        }

        public String getUIString(UIStringIdentifier uIStringIdentifier) {
            return (String) this.f.get(uIStringIdentifier);
        }

        public Settings setCustomUIString(UIStringIdentifier uIStringIdentifier, String str) {
            this.f.put(uIStringIdentifier, str);
            return this;
        }

        public Settings setCustomUIStrings(EnumMap enumMap) {
            for (Map.Entry entry : enumMap.entrySet()) {
                setCustomUIString((UIStringIdentifier) entry.getKey(), (String) entry.getValue());
            }
            return this;
        }

        public Settings setCustomUIStrings(EnumMap enumMap, Context context) {
            for (Map.Entry entry : enumMap.entrySet()) {
                setCustomUIString((UIStringIdentifier) entry.getKey(), ((Integer) entry.getValue()).intValue(), context);
            }
            return this;
        }

        public Settings setCustomUIString(UIStringIdentifier uIStringIdentifier, int i, Context context) {
            setCustomUIString(uIStringIdentifier, context.getString(i));
            return this;
        }
    }

    public static class a {
        public static a a = new a();
        static final Handler b = new Handler(Looper.getMainLooper(), new com.fyber.a());
        private final Settings c;
        private final i d;
        private final com.fyber.b.i e;
        private com.fyber.a.a f;
        private a.a g;

        a(String str, Context context, byte b2) {
            this(str, context);
        }

        static a.a a(a aVar) {
            return aVar.g;
        }

        static com.fyber.a.a a(a aVar, com.fyber.a.a aVar2) {
            aVar.f = aVar2;
            return aVar2;
        }

        static Settings b(a aVar) {
            return aVar.c;
        }

        private a() {
            this.c = Settings.a;
            this.d = null;
            this.e = null;
            this.f = com.fyber.a.a.a;
        }

        private a(@NonNull String str, @NonNull Context context) {
            if (i.e()) {
                g.a(context);
                this.c = new Settings((byte) 0);
                this.e = new com.fyber.b.i();
                if (Build.VERSION.SDK_INT < 21) {
                    CookieSyncManager.createInstance(context);
                }
                k.a(new com.fyber.utils.cookies.b(context));
            } else {
                if (FyberLogger.isLogging()) {
                    FyberLogger.i("Fyber", RequestError.DEVICE_NOT_SUPPORTED.getDescription());
                } else {
                    Log.i("Fyber", RequestError.DEVICE_NOT_SUPPORTED.getDescription());
                }
                this.c = Settings.a;
                this.e = null;
            }
            this.f = com.fyber.a.a.a;
            this.g = new a.a(str).b(w.a(context));
            this.d = i.a(context);
        }

        public final i a() {
            return this.d;
        }

        public final Settings b() {
            return this.c;
        }

        public final Map c() {
            return Settings.a(this.c);
        }

        public final <T> Future a(Callable callable) {
            return this.e.submit(callable);
        }

        public final void a(Runnable runnable) {
            this.e.execute(runnable);
        }

        public final boolean d() {
            return this.f != com.fyber.a.a.a;
        }

        public final com.fyber.a.a e() {
            return this.f;
        }

        public final Object a(String str) {
            switch (str) {
                case "CLOSE_ON_REDIRECT":
                    return Boolean.valueOf(Settings.b(this.c));
                case "NOTIFY_USER_ON_REWARD":
                    return Boolean.valueOf(Settings.c(this.c));
                case "SHOULD_NOTIFY_ON_USER_ENGAGED":
                    return Boolean.valueOf(Settings.d(this.c));
                default:
                    return null;
            }
        }

        public static void a(c cVar) {
            b.obtainMessage(10, cVar).sendToTarget();
        }
    }

    public static a getConfigs() {
        return a != null ? a.d : a.a;
    }
}
