package com.google.android.gms.analytics;

import android.content.Context;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.internal.zztc;
import java.lang.Thread;
import java.util.ArrayList;

public class ExceptionReporter implements Thread.UncaughtExceptionHandler {
    private final Context mContext;
    private final Thread.UncaughtExceptionHandler zzabC;
    private final Tracker zzabD;
    private ExceptionParser zzabE;
    private GoogleAnalytics zzabF;

    public ExceptionReporter(Tracker tracker, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Context context) {
        if (tracker == null) {
            throw new NullPointerException("tracker cannot be null");
        }
        if (context == null) {
            throw new NullPointerException("context cannot be null");
        }
        this.zzabC = uncaughtExceptionHandler;
        this.zzabD = tracker;
        this.zzabE = new StandardExceptionParser(context, new ArrayList());
        this.mContext = context.getApplicationContext();
        String strValueOf = String.valueOf(uncaughtExceptionHandler == null ? "null" : uncaughtExceptionHandler.getClass().getName());
        zztc.v(strValueOf.length() != 0 ? "ExceptionReporter created, original handler is ".concat(strValueOf) : new String("ExceptionReporter created, original handler is "));
    }

    public ExceptionParser getExceptionParser() {
        return this.zzabE;
    }

    public void setExceptionParser(ExceptionParser exceptionParser) {
        this.zzabE = exceptionParser;
    }

    @Override
    public void uncaughtException(Thread thread, Throwable th) {
        String description = "UncaughtException";
        if (this.zzabE != null) {
            description = this.zzabE.getDescription(thread != null ? thread.getName() : null, th);
        }
        String strValueOf = String.valueOf(description);
        zztc.v(strValueOf.length() != 0 ? "Reporting uncaught exception: ".concat(strValueOf) : new String("Reporting uncaught exception: "));
        this.zzabD.send(new HitBuilders.ExceptionBuilder().setDescription(description).setFatal(true).build());
        GoogleAnalytics googleAnalyticsZzmu = zzmu();
        googleAnalyticsZzmu.dispatchLocalHits();
        googleAnalyticsZzmu.zzmz();
        if (this.zzabC != null) {
            zztc.v("Passing exception to the original handler");
            this.zzabC.uncaughtException(thread, th);
        }
    }

    GoogleAnalytics zzmu() {
        if (this.zzabF == null) {
            this.zzabF = GoogleAnalytics.getInstance(this.mContext);
        }
        return this.zzabF;
    }

    Thread.UncaughtExceptionHandler zzmv() {
        return this.zzabC;
    }
}
