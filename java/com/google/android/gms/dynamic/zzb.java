package com.google.android.gms.dynamic;

import android.annotation.SuppressLint;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.dynamic.zzc;

@SuppressLint({"NewApi"})
public final class zzb extends zzc.zza {
    private Fragment zzaRK;

    private zzb(Fragment fragment) {
        this.zzaRK = fragment;
    }

    public static zzb zza(Fragment fragment) {
        if (fragment != null) {
            return new zzb(fragment);
        }
        return null;
    }

    @Override
    public Bundle getArguments() {
        return this.zzaRK.getArguments();
    }

    @Override
    public int getId() {
        return this.zzaRK.getId();
    }

    @Override
    public boolean getRetainInstance() {
        return this.zzaRK.getRetainInstance();
    }

    @Override
    public String getTag() {
        return this.zzaRK.getTag();
    }

    @Override
    public int getTargetRequestCode() {
        return this.zzaRK.getTargetRequestCode();
    }

    @Override
    public boolean getUserVisibleHint() {
        return this.zzaRK.getUserVisibleHint();
    }

    @Override
    public IObjectWrapper getView() {
        return zzd.zzA(this.zzaRK.getView());
    }

    @Override
    public boolean isAdded() {
        return this.zzaRK.isAdded();
    }

    @Override
    public boolean isDetached() {
        return this.zzaRK.isDetached();
    }

    @Override
    public boolean isHidden() {
        return this.zzaRK.isHidden();
    }

    @Override
    public boolean isInLayout() {
        return this.zzaRK.isInLayout();
    }

    @Override
    public boolean isRemoving() {
        return this.zzaRK.isRemoving();
    }

    @Override
    public boolean isResumed() {
        return this.zzaRK.isResumed();
    }

    @Override
    public boolean isVisible() {
        return this.zzaRK.isVisible();
    }

    @Override
    public void setHasOptionsMenu(boolean z) {
        this.zzaRK.setHasOptionsMenu(z);
    }

    @Override
    public void setMenuVisibility(boolean z) {
        this.zzaRK.setMenuVisibility(z);
    }

    @Override
    public void setRetainInstance(boolean z) {
        this.zzaRK.setRetainInstance(z);
    }

    @Override
    public void setUserVisibleHint(boolean z) {
        this.zzaRK.setUserVisibleHint(z);
    }

    @Override
    public void startActivity(Intent intent) {
        this.zzaRK.startActivity(intent);
    }

    @Override
    public void startActivityForResult(Intent intent, int i) {
        this.zzaRK.startActivityForResult(intent, i);
    }

    @Override
    public IObjectWrapper zzBO() {
        return zzd.zzA(this.zzaRK.getActivity());
    }

    @Override
    public zzc zzBP() {
        return zza(this.zzaRK.getParentFragment());
    }

    @Override
    public IObjectWrapper zzBQ() {
        return zzd.zzA(this.zzaRK.getResources());
    }

    @Override
    public zzc zzBR() {
        return zza(this.zzaRK.getTargetFragment());
    }

    @Override
    public void zzD(IObjectWrapper iObjectWrapper) {
        this.zzaRK.registerForContextMenu((View) zzd.zzF(iObjectWrapper));
    }

    @Override
    public void zzE(IObjectWrapper iObjectWrapper) {
        this.zzaRK.unregisterForContextMenu((View) zzd.zzF(iObjectWrapper));
    }
}
