package com.google.android.gms.internal;

import android.os.Handler;
import android.os.RemoteException;
import com.google.android.gms.internal.zzeo;
import com.google.android.gms.internal.zzep;
import com.google.android.gms.internal.zzev;
import com.google.android.gms.internal.zzgp;
import com.google.android.gms.internal.zzle;
import com.google.android.gms.internal.zznw;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@zzme
class zzix {
    private final List zzth = new LinkedList();

    class 1 extends zzep.zza {

        class 1 implements zza {
            1(1 r1) {
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zztk != null) {
                    zziyVar.zztk.onAdClosed();
                }
            }
        }

        class 2 implements zza {
            final int zzIO;

            2(1 r1, int i) {
                this.zzIO = i;
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zztk != null) {
                    zziyVar.zztk.onAdFailedToLoad(this.zzIO);
                }
            }
        }

        class 3 implements zza {
            3(1 r1) {
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zztk != null) {
                    zziyVar.zztk.onAdLeftApplication();
                }
            }
        }

        class 4 implements zza {
            4(1 r1) {
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zztk != null) {
                    zziyVar.zztk.onAdLoaded();
                }
            }
        }

        class 5 implements zza {
            5(1 r1) {
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zztk != null) {
                    zziyVar.zztk.onAdOpened();
                }
            }
        }

        1() {
        }

        @Override
        public void onAdClosed() throws RemoteException {
            zzix.zza(zzix.this).add(new 1(this));
        }

        @Override
        public void onAdFailedToLoad(int i) throws RemoteException {
            zzix.zza(zzix.this).add(new 2(this, i));
            zzpk.v("Pooled interstitial failed to load.");
        }

        @Override
        public void onAdLeftApplication() throws RemoteException {
            zzix.zza(zzix.this).add(new 3(this));
        }

        @Override
        public void onAdLoaded() throws RemoteException {
            zzix.zza(zzix.this).add(new 4(this));
            zzpk.v("Pooled interstitial loaded.");
        }

        @Override
        public void onAdOpened() throws RemoteException {
            zzix.zza(zzix.this).add(new 5(this));
        }
    }

    class 2 extends zzev.zza {

        class 1 implements zza {
            final String val$name;
            final String zzIP;

            1(2 r1, String str, String str2) {
                this.val$name = str;
                this.zzIP = str2;
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zzIV != null) {
                    zziyVar.zzIV.onAppEvent(this.val$name, this.zzIP);
                }
            }
        }

        2() {
        }

        @Override
        public void onAppEvent(String str, String str2) throws RemoteException {
            zzix.zza(zzix.this).add(new 1(this, str, str2));
        }
    }

    class 3 extends zzle.zza {

        class 1 implements zza {
            final zzld zzIQ;

            1(3 r1, zzld zzldVar) {
                this.zzIQ = zzldVar;
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zzIW != null) {
                    zziyVar.zzIW.zza(this.zzIQ);
                }
            }
        }

        3() {
        }

        @Override
        public void zza(zzld zzldVar) throws RemoteException {
            zzix.zza(zzix.this).add(new 1(this, zzldVar));
        }
    }

    class 4 extends zzgp.zza {

        class 1 implements zza {
            final zzgo zzIR;

            1(4 r1, zzgo zzgoVar) {
                this.zzIR = zzgoVar;
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zzIX != null) {
                    zziyVar.zzIX.zza(this.zzIR);
                }
            }
        }

        4() {
        }

        @Override
        public void zza(zzgo zzgoVar) throws RemoteException {
            zzix.zza(zzix.this).add(new 1(this, zzgoVar));
        }
    }

    class 5 extends zzeo.zza {

        class 1 implements zza {
            1(5 r1) {
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zzIY != null) {
                    zziyVar.zzIY.onAdClicked();
                }
            }
        }

        5() {
        }

        @Override
        public void onAdClicked() throws RemoteException {
            zzix.zza(zzix.this).add(new 1(this));
        }
    }

    class 6 extends zznw.zza {

        class 1 implements zza {
            1(6 r1) {
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zzIZ != null) {
                    zziyVar.zzIZ.onRewardedVideoAdLoaded();
                }
            }
        }

        class 2 implements zza {
            2(6 r1) {
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zzIZ != null) {
                    zziyVar.zzIZ.onRewardedVideoAdOpened();
                }
            }
        }

        class 3 implements zza {
            3(6 r1) {
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zzIZ != null) {
                    zziyVar.zzIZ.onRewardedVideoStarted();
                }
            }
        }

        class 4 implements zza {
            4(6 r1) {
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zzIZ != null) {
                    zziyVar.zzIZ.onRewardedVideoAdClosed();
                }
            }
        }

        class 5 implements zza {
            final zznt zzIS;

            5(6 r1, zznt zzntVar) {
                this.zzIS = zzntVar;
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zzIZ != null) {
                    zziyVar.zzIZ.zza(this.zzIS);
                }
            }
        }

        class 6 implements zza {
            6(6 r1) {
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zzIZ != null) {
                    zziyVar.zzIZ.onRewardedVideoAdLeftApplication();
                }
            }
        }

        class 7 implements zza {
            final int zzIO;

            7(6 r1, int i) {
                this.zzIO = i;
            }

            @Override
            public void zzb(zziy zziyVar) throws RemoteException {
                if (zziyVar.zzIZ != null) {
                    zziyVar.zzIZ.onRewardedVideoAdFailedToLoad(this.zzIO);
                }
            }
        }

        6() {
        }

        @Override
        public void onRewardedVideoAdClosed() throws RemoteException {
            zzix.zza(zzix.this).add(new 4(this));
        }

        @Override
        public void onRewardedVideoAdFailedToLoad(int i) throws RemoteException {
            zzix.zza(zzix.this).add(new 7(this, i));
        }

        @Override
        public void onRewardedVideoAdLeftApplication() throws RemoteException {
            zzix.zza(zzix.this).add(new 6(this));
        }

        @Override
        public void onRewardedVideoAdLoaded() throws RemoteException {
            zzix.zza(zzix.this).add(new 1(this));
        }

        @Override
        public void onRewardedVideoAdOpened() throws RemoteException {
            zzix.zza(zzix.this).add(new 2(this));
        }

        @Override
        public void onRewardedVideoStarted() throws RemoteException {
            zzix.zza(zzix.this).add(new 3(this));
        }

        @Override
        public void zza(zznt zzntVar) throws RemoteException {
            zzix.zza(zzix.this).add(new 5(this, zzntVar));
        }
    }

    class 7 implements Runnable {
        final zza zzIT;
        final zziy zzIU;

        7(zzix zzixVar, zza zzaVar, zziy zziyVar) {
            this.zzIT = zzaVar;
            this.zzIU = zziyVar;
        }

        @Override
        public void run() {
            try {
                this.zzIT.zzb(this.zzIU);
            } catch (RemoteException e) {
                zzpk.zzc("Could not propagate interstitial ad event.", e);
            }
        }
    }

    interface zza {
        void zzb(zziy zziyVar) throws RemoteException;
    }

    zzix() {
    }

    static List zza(zzix zzixVar) {
        return zzixVar.zzth;
    }

    void zza(zziy zziyVar) {
        Handler handler = zzpo.zzXC;
        Iterator it = this.zzth.iterator();
        while (it.hasNext()) {
            handler.post(new 7(this, (zza) it.next(), zziyVar));
        }
        this.zzth.clear();
    }

    void zzc(com.google.android.gms.ads.internal.zzm zzmVar) {
        zzmVar.zza(new 1());
        zzmVar.zza(new 2());
        zzmVar.zza(new 3());
        zzmVar.zza(new 4());
        zzmVar.zza(new 5());
        zzmVar.zza(new 6());
    }
}
