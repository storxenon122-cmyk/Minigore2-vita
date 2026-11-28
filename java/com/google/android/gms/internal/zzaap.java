package com.google.android.gms.internal;

import android.support.annotation.NonNull;
import android.support.v4.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;

public class zzaap extends GoogleApiClient {
    private final UnsupportedOperationException zzaBj;

    public zzaap(String str) {
        this.zzaBj = new UnsupportedOperationException(str);
    }

    @Override
    public ConnectionResult blockingConnect() {
        throw this.zzaBj;
    }

    @Override
    public ConnectionResult blockingConnect(long j, @NonNull TimeUnit timeUnit) {
        throw this.zzaBj;
    }

    @Override
    public PendingResult clearDefaultAccountAndReconnect() {
        throw this.zzaBj;
    }

    @Override
    public void connect() {
        throw this.zzaBj;
    }

    @Override
    public void disconnect() {
        throw this.zzaBj;
    }

    @Override
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        throw this.zzaBj;
    }

    @Override
    @NonNull
    public ConnectionResult getConnectionResult(@NonNull Api api) {
        throw this.zzaBj;
    }

    @Override
    public boolean hasConnectedApi(@NonNull Api api) {
        throw this.zzaBj;
    }

    @Override
    public boolean isConnected() {
        throw this.zzaBj;
    }

    @Override
    public boolean isConnecting() {
        throw this.zzaBj;
    }

    @Override
    public boolean isConnectionCallbacksRegistered(@NonNull GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        throw this.zzaBj;
    }

    @Override
    public boolean isConnectionFailedListenerRegistered(@NonNull GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        throw this.zzaBj;
    }

    @Override
    public void reconnect() {
        throw this.zzaBj;
    }

    @Override
    public void registerConnectionCallbacks(@NonNull GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        throw this.zzaBj;
    }

    @Override
    public void registerConnectionFailedListener(@NonNull GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        throw this.zzaBj;
    }

    @Override
    public void stopAutoManage(@NonNull FragmentActivity fragmentActivity) {
        throw this.zzaBj;
    }

    @Override
    public void unregisterConnectionCallbacks(@NonNull GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        throw this.zzaBj;
    }

    @Override
    public void unregisterConnectionFailedListener(@NonNull GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        throw this.zzaBj;
    }
}
