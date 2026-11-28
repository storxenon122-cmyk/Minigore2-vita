package com.google.android.gms.internal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.util.ArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public final class zzabu extends Fragment implements zzabf {
    private static WeakHashMap zzaCS = new WeakHashMap();
    private Bundle zzaCU;
    private Map zzaCT = new ArrayMap();
    private int zzJO = 0;

    class 1 implements Runnable {
        final String zzP;
        final zzabe zzaCV;

        1(zzabe zzabeVar, String str) {
            this.zzaCV = zzabeVar;
            this.zzP = str;
        }

        @Override
        public void run() {
            if (zzabu.zza(zzabu.this) >= 1) {
                this.zzaCV.onCreate(zzabu.zzb(zzabu.this) != null ? zzabu.zzb(zzabu.this).getBundle(this.zzP) : null);
            }
            if (zzabu.zza(zzabu.this) >= 2) {
                this.zzaCV.onStart();
            }
            if (zzabu.zza(zzabu.this) >= 3) {
                this.zzaCV.onStop();
            }
            if (zzabu.zza(zzabu.this) >= 4) {
                this.zzaCV.onDestroy();
            }
        }
    }

    static int zza(zzabu zzabuVar) {
        return zzabuVar.zzJO;
    }

    public static zzabu zza(FragmentActivity fragmentActivity) {
        zzabu zzabuVar;
        WeakReference weakReference = (WeakReference) zzaCS.get(fragmentActivity);
        if (weakReference == null || (zzabuVar = (zzabu) weakReference.get()) == null) {
            try {
                zzabuVar = (zzabu) fragmentActivity.getSupportFragmentManager().findFragmentByTag("SupportLifecycleFragmentImpl");
                if (zzabuVar == null || zzabuVar.isRemoving()) {
                    zzabuVar = new zzabu();
                    fragmentActivity.getSupportFragmentManager().beginTransaction().add(zzabuVar, "SupportLifecycleFragmentImpl").commitAllowingStateLoss();
                }
                zzaCS.put(fragmentActivity, new WeakReference(zzabuVar));
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
            }
        }
        return zzabuVar;
    }

    static Bundle zzb(zzabu zzabuVar) {
        return zzabuVar.zzaCU;
    }

    private void zzb(String str, @NonNull zzabe zzabeVar) {
        if (this.zzJO > 0) {
            new Handler(Looper.getMainLooper()).post(new 1(zzabeVar, str));
        }
    }

    @Override
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.zzaCT.values().iterator();
        while (it.hasNext()) {
            ((zzabe) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = this.zzaCT.values().iterator();
        while (it.hasNext()) {
            ((zzabe) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zzJO = 1;
        this.zzaCU = bundle;
        for (Map.Entry entry : this.zzaCT.entrySet()) {
            ((zzabe) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        this.zzJO = 4;
        Iterator it = this.zzaCT.values().iterator();
        while (it.hasNext()) {
            ((zzabe) it.next()).onDestroy();
        }
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.zzaCT.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((zzabe) entry.getValue()).onSaveInstanceState(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        this.zzJO = 2;
        Iterator it = this.zzaCT.values().iterator();
        while (it.hasNext()) {
            ((zzabe) it.next()).onStart();
        }
    }

    @Override
    public void onStop() {
        super.onStop();
        this.zzJO = 3;
        Iterator it = this.zzaCT.values().iterator();
        while (it.hasNext()) {
            ((zzabe) it.next()).onStop();
        }
    }

    @Override
    public <T extends zzabe> zzabe zza(String str, Class cls) {
        return (zzabe) cls.cast(this.zzaCT.get(str));
    }

    @Override
    public void zza(String str, @NonNull zzabe zzabeVar) {
        if (this.zzaCT.containsKey(str)) {
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(str).length() + 59).append("LifecycleCallback with tag ").append(str).append(" already added to this fragment.").toString());
        }
        this.zzaCT.put(str, zzabeVar);
        zzb(str, zzabeVar);
    }

    @Override
    public FragmentActivity zzwV() {
        return getActivity();
    }
}
