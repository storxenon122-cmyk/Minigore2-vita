package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.zzb;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class zzabv<A extends Api.zzb, TResult> {
    protected abstract void zza(Api.zzb zzbVar, TaskCompletionSource taskCompletionSource) throws RemoteException;
}
