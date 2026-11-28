package com.fyber.mediation;

import android.app.Activity;
import com.fyber.Fyber;
import com.fyber.b.n;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.StringUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.Future;

final class f extends com.fyber.utils.c {
    final Activity a;
    final d b;

    f(d dVar, Activity activity) {
        this.b = dVar;
        this.a = activity;
    }

    @Override
    public final void a() {
        try {
            Class<?> cls = Class.forName("com.fyber.mediation.MediationAdapterStarter");
            if (((Integer) cls.getMethod("getAdaptersCount", new Class[0]).invoke(null, new Object[0])).intValue() > 0) {
                com.fyber.a.a aVarE = Fyber.getConfigs().e();
                d.a(this.b).putAll((Map) cls.getMethod("startAdapters", Activity.class, Future.class).invoke(null, this.a, StringUtils.notNullNorEmpty(aVarE.c()) ? n.a(aVarE, this.a) : null));
            } else {
                FyberLogger.d("MediationCoordinator", "No mediation adapters to start");
            }
        } catch (ClassNotFoundException e) {
            FyberLogger.d("MediationCoordinator", "There was an issue starting mediation for this session");
            FyberLogger.d("MediationCoordinator", "MediationAdapterStarter class was not found. (if you're currently not using mediation, disregard this message)\nIt could mean that there's a proguard entry missing - \"-keep class com.fyber.mediation.MediationAdapterStarter { *;}\"\nOr the annotation processor did not run at compile time.");
        } catch (IllegalAccessException e2) {
            e = e2;
            FyberLogger.d("MediationCoordinator", "There was an issue starting mediation for this session - " + e.getMessage());
            FyberLogger.d("MediationCoordinator", "Make sure you're currently using 'fyber-annotations-compiler' 1.3.+ \nand that you have following proguard entry - \"-keep class com.fyber.mediation.MediationAdapterStarter { *;}\"");
        } catch (NoSuchMethodException e3) {
            e = e3;
            FyberLogger.d("MediationCoordinator", "There was an issue starting mediation for this session - " + e.getMessage());
            FyberLogger.d("MediationCoordinator", "Make sure you're currently using 'fyber-annotations-compiler' 1.3.+ \nand that you have following proguard entry - \"-keep class com.fyber.mediation.MediationAdapterStarter { *;}\"");
        } catch (InvocationTargetException e4) {
            e = e4;
            FyberLogger.d("MediationCoordinator", "There was an issue starting mediation for this session - " + e.getMessage());
            FyberLogger.d("MediationCoordinator", "Make sure you're currently using 'fyber-annotations-compiler' 1.3.+ \nand that you have following proguard entry - \"-keep class com.fyber.mediation.MediationAdapterStarter { *;}\"");
        }
        d.a(this.b).put("Fyber", new com.fyber.mediation.a.a());
    }
}
