package com.google.android.gms.internal;

import java.util.concurrent.TimeUnit;

@zzme
public class zzqk<T> implements zzqm<T> {
    private final Object mValue;
    private final zzqn zzZc = new zzqn();

    public zzqk(Object obj) {
        this.mValue = obj;
        this.zzZc.zzlm();
    }

    @Override
    public boolean cancel(boolean z) {
        return false;
    }

    @Override
    public Object get() {
        return this.mValue;
    }

    @Override
    public Object get(long j, TimeUnit timeUnit) {
        return this.mValue;
    }

    @Override
    public boolean isCancelled() {
        return false;
    }

    @Override
    public boolean isDone() {
        return true;
    }

    @Override
    public void zzc(Runnable runnable) {
        this.zzZc.zzc(runnable);
    }

    @Override
    public void zzd(Runnable runnable) {
        this.zzZc.zzd(runnable);
    }
}
