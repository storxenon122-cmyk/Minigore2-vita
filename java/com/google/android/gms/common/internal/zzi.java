package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.util.Log;
import com.google.android.gms.internal.zzabf;

public abstract class zzi implements DialogInterface.OnClickListener {

    final class 1 extends zzi {
        final Activity val$activity;
        final Intent val$intent;
        final int val$requestCode;

        1(Intent intent, Activity activity, int i) {
            this.val$intent = intent;
            this.val$activity = activity;
            this.val$requestCode = i;
        }

        @Override
        public void zzxT() {
            if (this.val$intent != null) {
                this.val$activity.startActivityForResult(this.val$intent, this.val$requestCode);
            }
        }
    }

    final class 2 extends zzi {
        final Fragment val$fragment;
        final Intent val$intent;
        final int val$requestCode;

        2(Intent intent, Fragment fragment, int i) {
            this.val$intent = intent;
            this.val$fragment = fragment;
            this.val$requestCode = i;
        }

        @Override
        public void zzxT() {
            if (this.val$intent != null) {
                this.val$fragment.startActivityForResult(this.val$intent, this.val$requestCode);
            }
        }
    }

    final class 3 extends zzi {
        final Intent val$intent;
        final int val$requestCode;
        final zzabf zzaFF;

        3(Intent intent, zzabf zzabfVar, int i) {
            this.val$intent = intent;
            this.zzaFF = zzabfVar;
            this.val$requestCode = i;
        }

        @Override
        public void zzxT() {
            if (this.val$intent != null) {
                this.zzaFF.startActivityForResult(this.val$intent, this.val$requestCode);
            }
        }
    }

    public static zzi zza(Activity activity, Intent intent, int i) {
        return new 1(intent, activity, i);
    }

    public static zzi zza(@NonNull Fragment fragment, Intent intent, int i) {
        return new 2(intent, fragment, i);
    }

    public static zzi zza(@NonNull zzabf zzabfVar, Intent intent, int i) {
        return new 3(intent, zzabfVar, i);
    }

    @Override
    public void onClick(DialogInterface dialogInterface, int i) {
        try {
            zzxT();
        } catch (ActivityNotFoundException e) {
            Log.e("DialogRedirect", "Failed to start resolution intent", e);
        } finally {
            dialogInterface.dismiss();
        }
    }

    protected abstract void zzxT();
}
