package com.google.firebase;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.support.v4.content.ContextCompat;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.util.zzt;
import com.google.android.gms.common.util.zzu;
import com.google.android.gms.internal.zzaac;
import com.google.android.gms.internal.zzbth;
import com.google.android.gms.internal.zzbti;
import com.google.android.gms.internal.zzbtj;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class FirebaseApp {
    public static final String DEFAULT_APP_NAME = "[DEFAULT]";
    private final String mName;
    private final FirebaseOptions zzbWF;
    private final AtomicBoolean zzbWG = new AtomicBoolean(false);
    private final AtomicBoolean zzbWH = new AtomicBoolean();
    private final List zzbWI = new CopyOnWriteArrayList();
    private final List zzbWJ = new CopyOnWriteArrayList();
    private final List zzbWK = new CopyOnWriteArrayList();
    private zzbti zzbWL;
    private final Context zzwi;
    private static final List zzbWA = Arrays.asList("com.google.firebase.auth.FirebaseAuth", "com.google.firebase.iid.FirebaseInstanceId");
    private static final List zzbWB = Collections.singletonList("com.google.firebase.crash.FirebaseCrash");
    private static final List zzbWC = Arrays.asList("com.google.android.gms.measurement.AppMeasurement");
    private static final List zzbWD = Arrays.asList(new String[0]);
    private static final Set zzbWE = Collections.emptySet();
    private static final Object zztX = new Object();
    static final Map zzbhH = new ArrayMap();

    final class 1 implements zzaac.zza {
        1() {
        }

        @Override
        public void zzat(boolean z) {
            FirebaseApp.zzat(z);
        }
    }

    public interface zza {
        void zzb(@NonNull zzbtj zzbtjVar);
    }

    public interface zzb {
        void zzat(boolean z);
    }

    @TargetApi(24)
    private static class zzc extends BroadcastReceiver {
        private static AtomicReference zzbWM = new AtomicReference();
        private final Context zzwi;

        public zzc(Context context) {
            this.zzwi = context;
        }

        private static void zzcm(Context context) {
            if (zzbWM.get() == null) {
                zzc zzcVar = new zzc(context);
                if (zzbWM.compareAndSet(null, zzcVar)) {
                    context.registerReceiver(zzcVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        static void zzcn(Context context) {
            zzcm(context);
        }

        @Override
        public void onReceive(Context context, Intent intent) {
            synchronized (FirebaseApp.zzRC()) {
                Iterator it = FirebaseApp.zzbhH.values().iterator();
                while (it.hasNext()) {
                    FirebaseApp.zza((FirebaseApp) it.next());
                }
            }
            unregister();
        }

        public void unregister() {
            this.zzwi.unregisterReceiver(this);
        }
    }

    protected FirebaseApp(Context context, String str, FirebaseOptions firebaseOptions) {
        this.zzwi = (Context) zzac.zzw(context);
        this.mName = zzac.zzdr(str);
        this.zzbWF = (FirebaseOptions) zzac.zzw(firebaseOptions);
    }

    public static List getApps(Context context) {
        ArrayList arrayList;
        zzbth zzbthVarZzcw = zzbth.zzcw(context);
        synchronized (zztX) {
            arrayList = new ArrayList(zzbhH.values());
            Set<String> setZzabZ = zzbth.zzabY().zzabZ();
            setZzabZ.removeAll(zzbhH.keySet());
            for (String str : setZzabZ) {
                zzbthVarZzcw.zzjC(str);
                arrayList.add(initializeApp(context, null, str));
            }
        }
        return arrayList;
    }

    @Nullable
    public static FirebaseApp getInstance() {
        FirebaseApp firebaseApp;
        synchronized (zztX) {
            firebaseApp = (FirebaseApp) zzbhH.get(DEFAULT_APP_NAME);
            if (firebaseApp == null) {
                String strValueOf = String.valueOf(zzu.zzzr());
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 116).append("Default FirebaseApp is not initialized in this process ").append(strValueOf).append(". Make sure to call FirebaseApp.initializeApp(Context) first.").toString());
            }
        }
        return firebaseApp;
    }

    public static FirebaseApp getInstance(@NonNull String str) {
        FirebaseApp firebaseApp;
        String strConcat;
        synchronized (zztX) {
            firebaseApp = (FirebaseApp) zzbhH.get(zzis(str));
            if (firebaseApp == null) {
                List listZzUX = zzUX();
                if (listZzUX.isEmpty()) {
                    strConcat = "";
                } else {
                    String strValueOf = String.valueOf(TextUtils.join(", ", listZzUX));
                    strConcat = strValueOf.length() != 0 ? "Available app names: ".concat(strValueOf) : new String("Available app names: ");
                }
                throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, strConcat));
            }
        }
        return firebaseApp;
    }

    @Nullable
    public static FirebaseApp initializeApp(Context context) {
        FirebaseApp firebaseAppInitializeApp;
        synchronized (zztX) {
            if (zzbhH.containsKey(DEFAULT_APP_NAME)) {
                firebaseAppInitializeApp = getInstance();
            } else {
                FirebaseOptions firebaseOptionsFromResource = FirebaseOptions.fromResource(context);
                firebaseAppInitializeApp = firebaseOptionsFromResource == null ? null : initializeApp(context, firebaseOptionsFromResource);
            }
        }
        return firebaseAppInitializeApp;
    }

    public static FirebaseApp initializeApp(Context context, FirebaseOptions firebaseOptions) {
        return initializeApp(context, firebaseOptions, DEFAULT_APP_NAME);
    }

    public static FirebaseApp initializeApp(Context context, FirebaseOptions firebaseOptions, String str) {
        FirebaseApp firebaseApp;
        zzbth zzbthVarZzcw = zzbth.zzcw(context);
        zzcl(context);
        String strZzis = zzis(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (zztX) {
            zzac.zza(!zzbhH.containsKey(strZzis), new StringBuilder(String.valueOf(strZzis).length() + 33).append("FirebaseApp name ").append(strZzis).append(" already exists!").toString());
            zzac.zzb(context, "Application context cannot be null.");
            firebaseApp = new FirebaseApp(context, strZzis, firebaseOptions);
            zzbhH.put(strZzis, firebaseApp);
        }
        zzbthVarZzcw.zzg(firebaseApp);
        firebaseApp.zza(FirebaseApp.class, firebaseApp, zzbWA);
        if (firebaseApp.zzUV()) {
            firebaseApp.zza(FirebaseApp.class, firebaseApp, zzbWB);
            firebaseApp.zza(Context.class, firebaseApp.getApplicationContext(), zzbWC);
        }
        return firebaseApp;
    }

    static Object zzRC() {
        return zztX;
    }

    private void zzUU() {
        zzac.zza(!this.zzbWH.get(), "FirebaseApp was deleted");
    }

    private static List zzUX() {
        com.google.android.gms.common.util.zza zzaVar = new com.google.android.gms.common.util.zza();
        synchronized (zztX) {
            Iterator it = zzbhH.values().iterator();
            while (it.hasNext()) {
                zzaVar.add(((FirebaseApp) it.next()).getName());
            }
            zzbth zzbthVarZzabY = zzbth.zzabY();
            if (zzbthVarZzabY != null) {
                zzaVar.addAll(zzbthVarZzabY.zzabZ());
            }
        }
        ArrayList arrayList = new ArrayList(zzaVar);
        Collections.sort(arrayList);
        return arrayList;
    }

    private void zzUY() {
        zza(FirebaseApp.class, this, zzbWA);
        if (zzUV()) {
            zza(FirebaseApp.class, this, zzbWB);
            zza(Context.class, this.zzwi, zzbWC);
        }
    }

    static void zza(FirebaseApp firebaseApp) {
        firebaseApp.zzUY();
    }

    private <T> void zza(Class cls, Object obj, Iterable iterable) {
        boolean zIsDeviceProtectedStorage = ContextCompat.isDeviceProtectedStorage(this.zzwi);
        if (zIsDeviceProtectedStorage) {
            zzc.zzcn(this.zzwi);
        }
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (zIsDeviceProtectedStorage) {
                try {
                    if (zzbWD.contains(str)) {
                    }
                } catch (ClassNotFoundException e) {
                    if (zzbWE.contains(str)) {
                        throw new IllegalStateException(String.valueOf(str).concat(" is missing, but is required. Check if it has been removed by Proguard."));
                    }
                    Log.d("FirebaseApp", String.valueOf(str).concat(" is not linked. Skipping initialization."));
                } catch (IllegalAccessException e2) {
                    String strValueOf = String.valueOf(str);
                    Log.wtf("FirebaseApp", strValueOf.length() != 0 ? "Failed to initialize ".concat(strValueOf) : new String("Failed to initialize "), e2);
                } catch (NoSuchMethodException e3) {
                    throw new IllegalStateException(String.valueOf(str).concat("#getInstance has been removed by Proguard. Add keep rule to prevent it."));
                } catch (InvocationTargetException e4) {
                    Log.wtf("FirebaseApp", "Firebase API initialization failure.", e4);
                }
            }
            Method method = Class.forName(str).getMethod("getInstance", cls);
            int modifiers = method.getModifiers();
            if (Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers)) {
                method.invoke(null, obj);
            }
        }
    }

    private void zzaW(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.zzbWJ.iterator();
        while (it.hasNext()) {
            ((zzb) it.next()).zzat(z);
        }
    }

    public static void zzat(boolean z) {
        synchronized (zztX) {
            for (FirebaseApp firebaseApp : new ArrayList(zzbhH.values())) {
                if (firebaseApp.zzbWG.get()) {
                    firebaseApp.zzaW(z);
                }
            }
        }
    }

    @TargetApi(14)
    private static void zzcl(Context context) {
        zzt.zzzg();
        if (context.getApplicationContext() instanceof Application) {
            zzaac.zza((Application) context.getApplicationContext());
            zzaac.zzvB().zza(new 1());
        }
    }

    private static String zzis(@NonNull String str) {
        return str.trim();
    }

    public boolean equals(Object obj) {
        if (obj instanceof FirebaseApp) {
            return this.mName.equals(((FirebaseApp) obj).getName());
        }
        return false;
    }

    @NonNull
    public Context getApplicationContext() {
        zzUU();
        return this.zzwi;
    }

    @NonNull
    public String getName() {
        zzUU();
        return this.mName;
    }

    @NonNull
    public FirebaseOptions getOptions() {
        zzUU();
        return this.zzbWF;
    }

    public Task getToken(boolean z) {
        zzUU();
        return this.zzbWL == null ? Tasks.forException(new FirebaseApiNotAvailableException("firebase-auth is not linked, please fall back to unauthenticated mode.")) : this.zzbWL.zzaX(z);
    }

    public int hashCode() {
        return this.mName.hashCode();
    }

    public void setAutomaticResourceManagementEnabled(boolean z) {
        zzUU();
        if (this.zzbWG.compareAndSet(!z, z)) {
            boolean zZzvC = zzaac.zzvB().zzvC();
            if (z && zZzvC) {
                zzaW(true);
            } else {
                if (z || !zZzvC) {
                    return;
                }
                zzaW(false);
            }
        }
    }

    public String toString() {
        return zzaa.zzv(this).zzg("name", this.mName).zzg("options", this.zzbWF).toString();
    }

    public boolean zzUV() {
        return DEFAULT_APP_NAME.equals(getName());
    }

    public String zzUW() {
        String strValueOf = String.valueOf(com.google.android.gms.common.util.zzc.zzs(getName().getBytes()));
        String strValueOf2 = String.valueOf(com.google.android.gms.common.util.zzc.zzs(getOptions().getApplicationId().getBytes()));
        return new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(strValueOf2).length()).append(strValueOf).append("+").append(strValueOf2).toString();
    }

    public void zza(@NonNull zzbti zzbtiVar) {
        this.zzbWL = (zzbti) zzac.zzw(zzbtiVar);
    }

    @UiThread
    public void zza(@NonNull zzbtj zzbtjVar) {
        Log.d("FirebaseApp", "Notifying auth state listeners.");
        Iterator it = this.zzbWI.iterator();
        int i = 0;
        while (it.hasNext()) {
            ((zza) it.next()).zzb(zzbtjVar);
            i++;
        }
        Log.d("FirebaseApp", String.format("Notified %d auth state listeners.", Integer.valueOf(i)));
    }

    public void zza(@NonNull zza zzaVar) {
        zzUU();
        zzac.zzw(zzaVar);
        this.zzbWI.add(zzaVar);
    }

    public void zza(zzb zzbVar) {
        zzUU();
        if (this.zzbWG.get() && zzaac.zzvB().zzvC()) {
            zzbVar.zzat(true);
        }
        this.zzbWJ.add(zzbVar);
    }
}
