package com.google.android.gms.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.v4.util.ArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public final class zzabg extends Fragment implements zzabf {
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
            if (zzabg.zza(zzabg.this) >= 1) {
                this.zzaCV.onCreate(zzabg.zzb(zzabg.this) != null ? zzabg.zzb(zzabg.this).getBundle(this.zzP) : null);
            }
            if (zzabg.zza(zzabg.this) >= 2) {
                this.zzaCV.onStart();
            }
            if (zzabg.zza(zzabg.this) >= 3) {
                this.zzaCV.onStop();
            }
            if (zzabg.zza(zzabg.this) >= 4) {
                this.zzaCV.onDestroy();
            }
        }
    }

    static int zza(zzabg zzabgVar) {
        return zzabgVar.zzJO;
    }

    static Bundle zzb(zzabg zzabgVar) {
        return zzabgVar.zzaCU;
    }

    private void zzb(String str, @NonNull zzabe zzabeVar) {
        if (this.zzJO > 0) {
            new Handler(Looper.getMainLooper()).post(new 1(zzabeVar, str));
        }
    }

    public static zzabg zzt(Activity activity) {
        zzabg zzabgVar;
        WeakReference weakReference = (WeakReference) zzaCS.get(activity);
        if (weakReference == null || (zzabgVar = (zzabg) weakReference.get()) == null) {
            try {
                zzabgVar = (zzabg) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (zzabgVar == null || zzabgVar.isRemoving()) {
                    zzabgVar = new zzabg();
                    activity.getFragmentManager().beginTransaction().add(zzabgVar, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                zzaCS.put(activity, new WeakReference(zzabgVar));
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
            }
        }
        return zzabgVar;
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
    public Activity zzwV() {
        return getActivity();
    }
}
