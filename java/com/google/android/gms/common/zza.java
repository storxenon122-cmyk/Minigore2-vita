package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.internal.zzac;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class zza implements ServiceConnection {
    boolean zzayh = false;
    private final BlockingQueue zzayi = new LinkedBlockingQueue();

    @Override
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.zzayi.add(iBinder);
    }

    @Override
    public void onServiceDisconnected(ComponentName componentName) {
    }

    public IBinder zza(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        zzac.zzdk("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.zzayh) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.zzayh = true;
        IBinder iBinder = (IBinder) this.zzayi.poll(j, timeUnit);
        if (iBinder == null) {
            throw new TimeoutException("Timed out waiting for the service connection");
        }
        return iBinder;
    }

    public IBinder zzuX() throws InterruptedException {
        zzac.zzdk("BlockingServiceConnection.getService() called on main thread");
        if (this.zzayh) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.zzayh = true;
        return (IBinder) this.zzayi.take();
    }
}
