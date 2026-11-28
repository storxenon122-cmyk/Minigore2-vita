package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.zze;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.zzd;
import com.google.android.gms.dynamite.zza;
import com.google.android.gms.dynamite.zzb;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

public final class DynamiteModule {
    private static Boolean zzaRO;
    private static com.google.android.gms.dynamite.zza zzaRP;
    private static com.google.android.gms.dynamite.zzb zzaRQ;
    private static String zzaRS;
    private final Context zzaRZ;
    private static final HashMap zzaRR = new HashMap();
    private static final zzb.zza zzaRT = new 1();
    public static final zzb zzaRU = new 2();
    public static final zzb zzaRV = new 3();
    public static final zzb zzaRW = new 4();
    public static final zzb zzaRX = new 5();
    public static final zzb zzaRY = new 6();

    final class 1 implements zzb.zza {
        1() {
        }

        @Override
        public int zzH(Context context, String str) {
            return DynamiteModule.zzH(context, str);
        }

        @Override
        public int zzb(Context context, String str, boolean z) throws zza {
            return DynamiteModule.zzb(context, str, z);
        }
    }

    final class 2 implements zzb {
        2() {
        }

        @Override
        public zzb.zzb zza(Context context, String str, zzb.zza zzaVar) throws zza {
            zzb.zzb zzbVar = new zzb.zzb();
            zzbVar.zzaSc = zzaVar.zzb(context, str, true);
            if (zzbVar.zzaSc != 0) {
                zzbVar.zzaSd = 1;
            } else {
                zzbVar.zzaSb = zzaVar.zzH(context, str);
                if (zzbVar.zzaSb != 0) {
                    zzbVar.zzaSd = -1;
                }
            }
            return zzbVar;
        }
    }

    final class 3 implements zzb {
        3() {
        }

        @Override
        public zzb.zzb zza(Context context, String str, zzb.zza zzaVar) throws zza {
            zzb.zzb zzbVar = new zzb.zzb();
            zzbVar.zzaSb = zzaVar.zzH(context, str);
            if (zzbVar.zzaSb != 0) {
                zzbVar.zzaSd = -1;
            } else {
                zzbVar.zzaSc = zzaVar.zzb(context, str, true);
                if (zzbVar.zzaSc != 0) {
                    zzbVar.zzaSd = 1;
                }
            }
            return zzbVar;
        }
    }

    final class 4 implements zzb {
        4() {
        }

        @Override
        public zzb.zzb zza(Context context, String str, zzb.zza zzaVar) throws zza {
            zzb.zzb zzbVar = new zzb.zzb();
            zzbVar.zzaSb = zzaVar.zzH(context, str);
            zzbVar.zzaSc = zzaVar.zzb(context, str, true);
            if (zzbVar.zzaSb == 0 && zzbVar.zzaSc == 0) {
                zzbVar.zzaSd = 0;
            } else if (zzbVar.zzaSb >= zzbVar.zzaSc) {
                zzbVar.zzaSd = -1;
            } else {
                zzbVar.zzaSd = 1;
            }
            return zzbVar;
        }
    }

    final class 5 implements zzb {
        5() {
        }

        @Override
        public zzb.zzb zza(Context context, String str, zzb.zza zzaVar) throws zza {
            zzb.zzb zzbVar = new zzb.zzb();
            zzbVar.zzaSb = zzaVar.zzH(context, str);
            zzbVar.zzaSc = zzaVar.zzb(context, str, true);
            if (zzbVar.zzaSb == 0 && zzbVar.zzaSc == 0) {
                zzbVar.zzaSd = 0;
            } else if (zzbVar.zzaSc >= zzbVar.zzaSb) {
                zzbVar.zzaSd = 1;
            } else {
                zzbVar.zzaSd = -1;
            }
            return zzbVar;
        }
    }

    final class 6 implements zzb {
        6() {
        }

        @Override
        public zzb.zzb zza(Context context, String str, zzb.zza zzaVar) throws zza {
            zzb.zzb zzbVar = new zzb.zzb();
            zzbVar.zzaSb = zzaVar.zzH(context, str);
            if (zzbVar.zzaSb != 0) {
                zzbVar.zzaSc = zzaVar.zzb(context, str, false);
            } else {
                zzbVar.zzaSc = zzaVar.zzb(context, str, true);
            }
            if (zzbVar.zzaSb == 0 && zzbVar.zzaSc == 0) {
                zzbVar.zzaSd = 0;
            } else if (zzbVar.zzaSc >= zzbVar.zzaSb) {
                zzbVar.zzaSd = 1;
            } else {
                zzbVar.zzaSd = -1;
            }
            return zzbVar;
        }
    }

    final class 7 implements zzb.zza {
        final int zzaSa;

        7(int i) {
            this.zzaSa = i;
        }

        @Override
        public int zzH(Context context, String str) {
            return this.zzaSa;
        }

        @Override
        public int zzb(Context context, String str, boolean z) {
            return 0;
        }
    }

    final class 8 extends PathClassLoader {
        8(String str, ClassLoader classLoader) {
            super(str, classLoader);
        }

        @Override
        protected Class loadClass(String str, boolean z) throws ClassNotFoundException {
            if (!str.startsWith("java.") && !str.startsWith("android.")) {
                try {
                    return findClass(str);
                } catch (ClassNotFoundException e) {
                }
            }
            return super.loadClass(str, z);
        }
    }

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    public static class zza extends Exception {
        private zza(String str) {
            super(str);
        }

        zza(String str, 1 r2) {
            this(str);
        }

        private zza(String str, Throwable th) {
            super(str, th);
        }

        zza(String str, Throwable th, 1 r3) {
            this(str, th);
        }
    }

    public interface zzb {

        public interface zza {
            int zzH(Context context, String str);

            int zzb(Context context, String str, boolean z) throws zza;
        }

        public static class zzb {
            public int zzaSb = 0;
            public int zzaSc = 0;
            public int zzaSd = 0;
        }

        zzb zza(Context context, String str, zza zzaVar) throws zza;
    }

    private DynamiteModule(Context context) {
        this.zzaRZ = (Context) zzac.zzw(context);
    }

    private static ClassLoader zzBT() {
        return new 8(zzaRS, ClassLoader.getSystemClassLoader());
    }

    public static int zzH(Context context, String str) {
        int i;
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            String strValueOf = String.valueOf("com.google.android.gms.dynamite.descriptors.");
            String strValueOf2 = String.valueOf("ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(str).length() + String.valueOf(strValueOf2).length()).append(strValueOf).append(str).append(".").append(strValueOf2).toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (declaredField.get(null).equals(str)) {
                i = declaredField2.getInt(null);
            } else {
                String strValueOf3 = String.valueOf(declaredField.get(null));
                Log.e("DynamiteModule", new StringBuilder(String.valueOf(strValueOf3).length() + 51 + String.valueOf(str).length()).append("Module descriptor id '").append(strValueOf3).append("' didn't match expected id '").append(str).append("'").toString());
                i = 0;
            }
            return i;
        } catch (ClassNotFoundException e) {
            Log.w("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 45).append("Local module descriptor class for ").append(str).append(" not found.").toString());
            return 0;
        } catch (Exception e2) {
            String strValueOf4 = String.valueOf(e2.getMessage());
            Log.e("DynamiteModule", strValueOf4.length() != 0 ? "Failed to load module descriptor class: ".concat(strValueOf4) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    public static int zzI(Context context, String str) {
        return zzb(context, str, false);
    }

    private static DynamiteModule zzJ(Context context, String str) {
        String strValueOf = String.valueOf(str);
        Log.i("DynamiteModule", strValueOf.length() != 0 ? "Selected local version of ".concat(strValueOf) : new String("Selected local version of "));
        return new DynamiteModule(context.getApplicationContext());
    }

    private static Context zza(Context context, String str, byte[] bArr, com.google.android.gms.dynamite.zzb zzbVar) {
        try {
            return (Context) zzd.zzF(zzbVar.zza(zzd.zzA(context), str, bArr));
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.toString());
            Log.e("DynamiteModule", strValueOf.length() != 0 ? "Failed to load DynamiteLoader: ".concat(strValueOf) : new String("Failed to load DynamiteLoader: "));
            return null;
        }
    }

    public static DynamiteModule zza(Context context, zzb zzbVar, String str) throws zza {
        zzb.zzb zzbVarZza = zzbVar.zza(context, str, zzaRT);
        Log.i("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str).length()).append("Considering local module ").append(str).append(":").append(zzbVarZza.zzaSb).append(" and remote module ").append(str).append(":").append(zzbVarZza.zzaSc).toString());
        if (zzbVarZza.zzaSd == 0 || ((zzbVarZza.zzaSd == -1 && zzbVarZza.zzaSb == 0) || (zzbVarZza.zzaSd == 1 && zzbVarZza.zzaSc == 0))) {
            throw new zza(new StringBuilder(91).append("No acceptable module found. Local version is ").append(zzbVarZza.zzaSb).append(" and remote version is ").append(zzbVarZza.zzaSc).append(".").toString(), (1) null);
        }
        if (zzbVarZza.zzaSd == -1) {
            return zzJ(context, str);
        }
        if (zzbVarZza.zzaSd != 1) {
            throw new zza(new StringBuilder(47).append("VersionPolicy returned invalid code:").append(zzbVarZza.zzaSd).toString(), (1) null);
        }
        try {
            return zza(context, str, zzbVarZza.zzaSc);
        } catch (zza e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to load remote module: ".concat(strValueOf) : new String("Failed to load remote module: "));
            if (zzbVarZza.zzaSb == 0 || zzbVar.zza(context, str, new 7(zzbVarZza.zzaSb)).zzaSd != -1) {
                throw new zza("Remote load failed. No local fallback found.", e, null);
            }
            return zzJ(context, str);
        }
    }

    private static DynamiteModule zza(Context context, String str, int i) throws zza {
        Boolean bool;
        synchronized (DynamiteModule.class) {
            bool = zzaRO;
        }
        if (bool == null) {
            throw new zza("Failed to determine which loading route to use.", (1) null);
        }
        return bool.booleanValue() ? zzc(context, str, i) : zzb(context, str, i);
    }

    private static void zza(ClassLoader classLoader) throws zza {
        try {
            zzaRQ = zzb.zza.zzcf((IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new zza("Failed to instantiate dynamite loader", e, null);
        }
    }

    public static int zzb(Context context, String str, boolean z) {
        Class<?> clsLoadClass;
        Field declaredField;
        synchronized (DynamiteModule.class) {
            try {
                Boolean bool = zzaRO;
                if (bool == null) {
                    try {
                        clsLoadClass = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName());
                        declaredField = clsLoadClass.getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                        String strValueOf = String.valueOf(e);
                        Log.w("DynamiteModule", new StringBuilder(String.valueOf(strValueOf).length() + 30).append("Failed to load module via V2: ").append(strValueOf).toString());
                        bool = Boolean.FALSE;
                    }
                    synchronized (clsLoadClass) {
                        try {
                            ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                            if (classLoader != null) {
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else {
                                    try {
                                        zza(classLoader);
                                    } catch (zza e2) {
                                    }
                                    bool = Boolean.TRUE;
                                }
                            } else if ("com.google.android.gms".equals(context.getApplicationContext().getPackageName())) {
                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                bool = Boolean.FALSE;
                            } else {
                                try {
                                    int iZzd = zzd(context, str, z);
                                    if (zzaRS == null || zzaRS.isEmpty()) {
                                        return iZzd;
                                    }
                                    ClassLoader classLoaderZzBT = zzBT();
                                    zza(classLoaderZzBT);
                                    declaredField.set(null, classLoaderZzBT);
                                    zzaRO = Boolean.TRUE;
                                    return iZzd;
                                } catch (zza e3) {
                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    bool = Boolean.FALSE;
                                }
                            }
                            zzaRO = bool;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (!bool.booleanValue()) {
                    return zzc(context, str, z);
                }
                try {
                    return zzd(context, str, z);
                } catch (zza e4) {
                    String strValueOf2 = String.valueOf(e4.getMessage());
                    Log.w("DynamiteModule", strValueOf2.length() != 0 ? "Failed to retrieve remote module version: ".concat(strValueOf2) : new String("Failed to retrieve remote module version: "));
                    return 0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static DynamiteModule zzb(Context context, String str, int i) throws zza {
        Log.i("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 51).append("Selected remote version of ").append(str).append(", version >= ").append(i).toString());
        com.google.android.gms.dynamite.zza zzaVarZzbm = zzbm(context);
        if (zzaVarZzbm == null) {
            throw new zza("Failed to create IDynamiteLoader.", (1) null);
        }
        try {
            IObjectWrapper iObjectWrapperZza = zzaVarZzbm.zza(zzd.zzA(context), str, i);
            if (zzd.zzF(iObjectWrapperZza) == null) {
                throw new zza("Failed to load remote module.", (1) null);
            }
            return new DynamiteModule((Context) zzd.zzF(iObjectWrapperZza));
        } catch (RemoteException e) {
            throw new zza("Failed to load remote module.", e, null);
        }
    }

    private static com.google.android.gms.dynamite.zza zzbm(Context context) {
        synchronized (DynamiteModule.class) {
            if (zzaRP != null) {
                return zzaRP;
            }
            if (zze.zzuY().isGooglePlayServicesAvailable(context) != 0) {
                return null;
            }
            try {
                com.google.android.gms.dynamite.zza zzaVarZzce = zza.zza.zzce((IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance());
                if (zzaVarZzce != null) {
                    zzaRP = zzaVarZzce;
                    return zzaVarZzce;
                }
            } catch (Exception e) {
                String strValueOf = String.valueOf(e.getMessage());
                Log.e("DynamiteModule", strValueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(strValueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
            }
            return null;
        }
    }

    private static int zzc(Context context, String str, boolean z) {
        com.google.android.gms.dynamite.zza zzaVarZzbm = zzbm(context);
        if (zzaVarZzbm == null) {
            return 0;
        }
        try {
            return zzaVarZzbm.zza(zzd.zzA(context), str, z);
        } catch (RemoteException e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to retrieve remote module version: ".concat(strValueOf) : new String("Failed to retrieve remote module version: "));
            return 0;
        }
    }

    private static DynamiteModule zzc(Context context, String str, int i) throws zza {
        byte[] bArr;
        com.google.android.gms.dynamite.zzb zzbVar;
        Log.i("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 51).append("Selected remote version of ").append(str).append(", version >= ").append(i).toString());
        synchronized (DynamiteModule.class) {
            bArr = (byte[]) zzaRR.get(new StringBuilder(String.valueOf(str).length() + 12).append(str).append(":").append(i).toString());
            zzbVar = zzaRQ;
        }
        if (bArr == null) {
            throw new zza("Module implementation could not be found.", (1) null);
        }
        if (zzbVar == null) {
            throw new zza("DynamiteLoaderV2 was not cached.", (1) null);
        }
        Context contextZza = zza(context.getApplicationContext(), str, bArr, zzbVar);
        if (contextZza == null) {
            throw new zza("Failed to get module context", (1) null);
        }
        return new DynamiteModule(contextZza);
    }

    private static int zzd(Context context, String str, boolean z) throws zza {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorZze = zze(context, str, z);
                if (cursorZze == null || !cursorZze.moveToFirst()) {
                    Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                    throw new zza("Failed to connect to dynamite module ContentResolver.", (1) null);
                }
                int i = cursorZze.getInt(0);
                if (i > 0) {
                    synchronized (DynamiteModule.class) {
                        zzaRR.put(new StringBuilder(String.valueOf(str).length() + 12).append(str).append(":").append(i).toString(), Base64.decode(cursorZze.getString(3), 0));
                        zzaRS = cursorZze.getString(2);
                    }
                }
                if (cursorZze != null) {
                    cursorZze.close();
                }
                return i;
            } catch (Exception e) {
                if (e instanceof zza) {
                    throw e;
                }
                throw new zza("V2 version check failed", e, null);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public static Cursor zze(Context context, String str, boolean z) {
        String str2 = z ? "api_force_staging" : "api";
        String strValueOf = String.valueOf("content://com.google.android.gms.chimera/");
        return context.getContentResolver().query(Uri.parse(new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(str2).length() + String.valueOf(str).length()).append(strValueOf).append(str2).append("/").append(str).toString()), null, null, null, null);
    }

    public Context zzBS() {
        return this.zzaRZ;
    }

    public IBinder zzdT(String str) throws zza {
        try {
            return (IBinder) this.zzaRZ.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            String strValueOf = String.valueOf(str);
            throw new zza(strValueOf.length() != 0 ? "Failed to instantiate module class: ".concat(strValueOf) : new String("Failed to instantiate module class: "), e, null);
        }
    }
}
