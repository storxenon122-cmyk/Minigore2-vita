package com.google.android.gms.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.MainThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.internal.zzaaz;

public abstract class zzaae extends zzabe implements DialogInterface.OnCancelListener {
    protected boolean mStarted;
    private ConnectionResult zzaAa;
    private int zzaAb;
    private final Handler zzaAc;
    protected boolean zzazZ;
    protected final GoogleApiAvailability zzazn;

    private class zza implements Runnable {

        class 1 extends zzaaz.zza {
            final Dialog zzaAe;

            1(Dialog dialog) {
                this.zzaAe = dialog;
            }

            @Override
            public void zzvE() {
                zzaae.this.zzvD();
                if (this.zzaAe.isShowing()) {
                    this.zzaAe.dismiss();
                }
            }
        }

        private zza() {
        }

        zza(zzaae zzaaeVar, 1 r2) {
            this();
        }

        @Override
        @MainThread
        public void run() {
            if (zzaae.this.mStarted) {
                if (zzaae.zza(zzaae.this).hasResolution()) {
                    zzaae.this.zzaCR.startActivityForResult(GoogleApiActivity.zzb(zzaae.this.getActivity(), zzaae.zza(zzaae.this).getResolution(), zzaae.zzb(zzaae.this), false), 1);
                    return;
                }
                if (zzaae.this.zzazn.isUserResolvableError(zzaae.zza(zzaae.this).getErrorCode())) {
                    zzaae.this.zzazn.zza(zzaae.this.getActivity(), zzaae.this.zzaCR, zzaae.zza(zzaae.this).getErrorCode(), 2, zzaae.this);
                } else if (zzaae.zza(zzaae.this).getErrorCode() != 18) {
                    zzaae.this.zza(zzaae.zza(zzaae.this), zzaae.zzb(zzaae.this));
                } else {
                    zzaae.this.zzazn.zza(zzaae.this.getActivity().getApplicationContext(), new 1(zzaae.this.zzazn.zza(zzaae.this.getActivity(), zzaae.this)));
                }
            }
        }
    }

    protected zzaae(zzabf zzabfVar) {
        this(zzabfVar, GoogleApiAvailability.getInstance());
    }

    zzaae(zzabf zzabfVar, GoogleApiAvailability googleApiAvailability) {
        super(zzabfVar);
        this.zzaAb = -1;
        this.zzaAc = new Handler(Looper.getMainLooper());
        this.zzazn = googleApiAvailability;
    }

    static ConnectionResult zza(zzaae zzaaeVar) {
        return zzaaeVar.zzaAa;
    }

    static int zzb(zzaae zzaaeVar) {
        return zzaaeVar.zzaAb;
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        switch (i) {
            case 1:
                if (i2 != -1) {
                    if (i2 == 0) {
                        this.zzaAa = new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null);
                    }
                    z = false;
                }
                if (!z) {
                    zza(this.zzaAa, this.zzaAb);
                } else {
                    zzvD();
                }
                break;
            case 2:
                int iIsGooglePlayServicesAvailable = this.zzazn.isGooglePlayServicesAvailable(getActivity());
                z = iIsGooglePlayServicesAvailable == 0;
                if (this.zzaAa.getErrorCode() == 18 && iIsGooglePlayServicesAvailable == 18) {
                }
                if (!z) {
                    zza(this.zzaAa, this.zzaAb);
                } else {
                    zzvD();
                }
                break;
            default:
                z = false;
                if (!z) {
                    zza(this.zzaAa, this.zzaAb);
                } else {
                    zzvD();
                }
                break;
        }
    }

    @Override
    public void onCancel(DialogInterface dialogInterface) {
        zza(new ConnectionResult(13, null), this.zzaAb);
        zzvD();
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.zzazZ = bundle.getBoolean("resolving_error", false);
            if (this.zzazZ) {
                this.zzaAb = bundle.getInt("failed_client_id", -1);
                this.zzaAa = new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"));
            }
        }
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("resolving_error", this.zzazZ);
        if (this.zzazZ) {
            bundle.putInt("failed_client_id", this.zzaAb);
            bundle.putInt("failed_status", this.zzaAa.getErrorCode());
            bundle.putParcelable("failed_resolution", this.zzaAa.getResolution());
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        this.mStarted = true;
    }

    @Override
    public void onStop() {
        super.onStop();
        this.mStarted = false;
    }

    protected abstract void zza(ConnectionResult connectionResult, int i);

    public void zzb(ConnectionResult connectionResult, int i) {
        if (this.zzazZ) {
            return;
        }
        this.zzazZ = true;
        this.zzaAb = i;
        this.zzaAa = connectionResult;
        this.zzaAc.post(new zza(this, null));
    }

    protected void zzvD() {
        this.zzaAb = -1;
        this.zzazZ = false;
        this.zzaAa = null;
        zzvx();
    }

    protected abstract void zzvx();
}
