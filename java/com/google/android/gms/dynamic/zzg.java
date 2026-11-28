package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.View;
import com.google.android.gms.dynamic.zzc;

public final class zzg extends zzc.zza {
    private Fragment zzaRN;

    private zzg(Fragment fragment) {
        this.zzaRN = fragment;
    }

    public static zzg zza(Fragment fragment) {
        if (fragment != null) {
            return new zzg(fragment);
        }
        return null;
    }

    @Override
    public Bundle getArguments() {
        return this.zzaRN.getArguments();
    }

    @Override
    public int getId() {
        return this.zzaRN.getId();
    }

    @Override
    public boolean getRetainInstance() {
        return this.zzaRN.getRetainInstance();
    }

    @Override
    public String getTag() {
        return this.zzaRN.getTag();
    }

    @Override
    public int getTargetRequestCode() {
        return this.zzaRN.getTargetRequestCode();
    }

    @Override
    public boolean getUserVisibleHint() {
        return this.zzaRN.getUserVisibleHint();
    }

    @Override
    public IObjectWrapper getView() {
        return zzd.zzA(this.zzaRN.getView());
    }

    @Override
    public boolean isAdded() {
        return this.zzaRN.isAdded();
    }

    @Override
    public boolean isDetached() {
        return this.zzaRN.isDetached();
    }

    @Override
    public boolean isHidden() {
        return this.zzaRN.isHidden();
    }

    @Override
    public boolean isInLayout() {
        return this.zzaRN.isInLayout();
    }

    @Override
    public boolean isRemoving() {
        return this.zzaRN.isRemoving();
    }

    @Override
    public boolean isResumed() {
        return this.zzaRN.isResumed();
    }

    @Override
    public boolean isVisible() {
        return this.zzaRN.isVisible();
    }

    @Override
    public void setHasOptionsMenu(boolean z) {
        this.zzaRN.setHasOptionsMenu(z);
    }

    @Override
    public void setMenuVisibility(boolean z) {
        this.zzaRN.setMenuVisibility(z);
    }

    @Override
    public void setRetainInstance(boolean z) {
        this.zzaRN.setRetainInstance(z);
    }

    @Override
    public void setUserVisibleHint(boolean z) {
        this.zzaRN.setUserVisibleHint(z);
    }

    @Override
    public void startActivity(Intent intent) {
        this.zzaRN.startActivity(intent);
    }

    @Override
    public void startActivityForResult(Intent intent, int i) {
        this.zzaRN.startActivityForResult(intent, i);
    }

    @Override
    public IObjectWrapper zzBO() {
        return zzd.zzA(this.zzaRN.getActivity());
    }

    @Override
    public zzc zzBP() {
        return zza(this.zzaRN.getParentFragment());
    }

    @Override
    public IObjectWrapper zzBQ() {
        return zzd.zzA(this.zzaRN.getResources());
    }

    @Override
    public zzc zzBR() {
        return zza(this.zzaRN.getTargetFragment());
    }

    @Override
    public void zzD(IObjectWrapper iObjectWrapper) {
        this.zzaRN.registerForContextMenu((View) zzd.zzF(iObjectWrapper));
    }

    @Override
    public void zzE(IObjectWrapper iObjectWrapper) {
        this.zzaRN.unregisterForContextMenu((View) zzd.zzF(iObjectWrapper));
    }
}
