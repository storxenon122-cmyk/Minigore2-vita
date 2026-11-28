package com.google.android.gms.internal;

import android.support.annotation.NonNull;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

public class zzaal {
    private final Map zzaBc = Collections.synchronizedMap(new WeakHashMap());
    private final Map zzaBd = Collections.synchronizedMap(new WeakHashMap());

    class 1 implements PendingResult.zza {
        final zzaaf zzaBe;

        1(zzaaf zzaafVar) {
            this.zzaBe = zzaafVar;
        }

        @Override
        public void zzy(Status status) {
            zzaal.zza(zzaal.this).remove(this.zzaBe);
        }
    }

    class 2<TResult> implements OnCompleteListener<TResult> {
        final TaskCompletionSource zzaBg;

        2(TaskCompletionSource taskCompletionSource) {
            this.zzaBg = taskCompletionSource;
        }

        @Override
        public void onComplete(@NonNull Task task) {
            zzaal.zzb(zzaal.this).remove(this.zzaBg);
        }
    }

    static Map zza(zzaal zzaalVar) {
        return zzaalVar.zzaBc;
    }

    private void zza(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.zzaBc) {
            map = new HashMap(this.zzaBc);
        }
        synchronized (this.zzaBd) {
            map2 = new HashMap(this.zzaBd);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((zzaaf) entry.getKey()).zzC(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new com.google.android.gms.common.api.zza(status));
            }
        }
    }

    static Map zzb(zzaal zzaalVar) {
        return zzaalVar.zzaBd;
    }

    void zza(zzaaf zzaafVar, boolean z) {
        this.zzaBc.put(zzaafVar, Boolean.valueOf(z));
        zzaafVar.zza(new 1(zzaafVar));
    }

    <TResult> void zza(TaskCompletionSource taskCompletionSource, boolean z) {
        this.zzaBd.put(taskCompletionSource, Boolean.valueOf(z));
        taskCompletionSource.getTask().addOnCompleteListener(new 2(taskCompletionSource));
    }

    boolean zzvY() {
        return (this.zzaBc.isEmpty() && this.zzaBd.isEmpty()) ? false : true;
    }

    public void zzvZ() {
        zza(false, zzaax.zzaCn);
    }

    public void zzwa() {
        zza(true, zzaby.zzaDu);
    }
}
