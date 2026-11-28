package com.google.android.gms.security;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.zze;
import com.google.android.gms.common.zzg;
import java.lang.reflect.Method;

public class ProviderInstaller {
    public static final String PROVIDER_NAME = "GmsCore_OpenSSL";
    private static final zze zzbEc = zze.zzuY();
    private static final Object zztX = new Object();
    private static Method zzbEd = null;

    final class 1 extends AsyncTask<Void, Void, Integer> {
        final ProviderInstallListener zzbEe;
        final Context zztf;

        1(Context context, ProviderInstallListener providerInstallListener) {
            this.zztf = context;
            this.zzbEe = providerInstallListener;
        }

        @Override
        public Integer doInBackground(Void... voidArr) {
            try {
                ProviderInstaller.installIfNeeded(this.zztf);
                return 0;
            } catch (GooglePlayServicesNotAvailableException e) {
                return Integer.valueOf(e.errorCode);
            } catch (GooglePlayServicesRepairableException e2) {
                return Integer.valueOf(e2.getConnectionStatusCode());
            }
        }

        @Override
        public void onPostExecute(Integer num) {
            if (num.intValue() == 0) {
                this.zzbEe.onProviderInstalled();
            } else {
                this.zzbEe.onProviderInstallFailed(num.intValue(), ProviderInstaller.zzPH().zzb(this.zztf, num.intValue(), "pi"));
            }
        }
    }

    public interface ProviderInstallListener {
        void onProviderInstallFailed(int i, Intent intent);

        void onProviderInstalled();
    }

    public static void installIfNeeded(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        zzac.zzb(context, "Context must not be null");
        zzbEc.zzaE(context);
        Context remoteContext = zzg.getRemoteContext(context);
        if (remoteContext == null) {
            Log.e("ProviderInstaller", "Failed to get remote context");
            throw new GooglePlayServicesNotAvailableException(8);
        }
        synchronized (zztX) {
            try {
                if (zzbEd == null) {
                    zzbR(remoteContext);
                }
                zzbEd.invoke(null, remoteContext);
            } catch (Exception e) {
                String strValueOf = String.valueOf(e.getMessage());
                Log.e("ProviderInstaller", strValueOf.length() != 0 ? "Failed to install provider: ".concat(strValueOf) : new String("Failed to install provider: "));
                throw new GooglePlayServicesNotAvailableException(8);
            }
        }
    }

    public static void installIfNeededAsync(Context context, ProviderInstallListener providerInstallListener) {
        zzac.zzb(context, "Context must not be null");
        zzac.zzb(providerInstallListener, "Listener must not be null");
        zzac.zzdj("Must be called on the UI thread");
        new 1(context, providerInstallListener).execute(new Void[0]);
    }

    static zze zzPH() {
        return zzbEc;
    }

    private static void zzbR(Context context) throws NoSuchMethodException, ClassNotFoundException {
        zzbEd = context.getClassLoader().loadClass("com.google.android.gms.common.security.ProviderInstallerImpl").getMethod("insertProvider", Context.class);
    }
}
