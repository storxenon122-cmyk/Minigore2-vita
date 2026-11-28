package com.google.android.gms.dynamic;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.VisibleForTesting;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.zzh;
import com.google.android.gms.dynamic.LifecycleDelegate;
import java.util.Iterator;
import java.util.LinkedList;

public abstract class zza<T extends LifecycleDelegate> {
    private LifecycleDelegate zzaRA;
    private Bundle zzaRB;
    private LinkedList zzaRC;
    private final zze zzaRD = new 1();

    class 1 implements zze<T> {
        1() {
        }

        @Override
        public void zza(LifecycleDelegate lifecycleDelegate) {
            zza.zza(zza.this, lifecycleDelegate);
            Iterator it = zza.zza(zza.this).iterator();
            while (it.hasNext()) {
                ((zza) it.next()).zzb(zza.zzb(zza.this));
            }
            zza.zza(zza.this).clear();
            zza.zza(zza.this, (Bundle) null);
        }
    }

    class 2 implements zza {
        final Activity val$activity;
        final Bundle zzaRF;
        final Bundle zzxo;

        2(Activity activity, Bundle bundle, Bundle bundle2) {
            this.val$activity = activity;
            this.zzaRF = bundle;
            this.zzxo = bundle2;
        }

        @Override
        public int getState() {
            return 0;
        }

        @Override
        public void zzb(LifecycleDelegate lifecycleDelegate) {
            zza.zzb(zza.this).onInflate(this.val$activity, this.zzaRF, this.zzxo);
        }
    }

    class 3 implements zza {
        final Bundle zzxo;

        3(Bundle bundle) {
            this.zzxo = bundle;
        }

        @Override
        public int getState() {
            return 1;
        }

        @Override
        public void zzb(LifecycleDelegate lifecycleDelegate) {
            zza.zzb(zza.this).onCreate(this.zzxo);
        }
    }

    class 4 implements zza {
        final FrameLayout zzaRG;
        final LayoutInflater zzaRH;
        final ViewGroup zzaRI;
        final Bundle zzxo;

        4(FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            this.zzaRG = frameLayout;
            this.zzaRH = layoutInflater;
            this.zzaRI = viewGroup;
            this.zzxo = bundle;
        }

        @Override
        public int getState() {
            return 2;
        }

        @Override
        public void zzb(LifecycleDelegate lifecycleDelegate) {
            this.zzaRG.removeAllViews();
            this.zzaRG.addView(zza.zzb(zza.this).onCreateView(this.zzaRH, this.zzaRI, this.zzxo));
        }
    }

    final class 5 implements View.OnClickListener {
        final Intent zzaRJ;
        final Context zztf;

        5(Context context, Intent intent) {
            this.zztf = context;
            this.zzaRJ = intent;
        }

        @Override
        public void onClick(View view) {
            try {
                this.zztf.startActivity(this.zzaRJ);
            } catch (ActivityNotFoundException e) {
                Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
            }
        }
    }

    class 6 implements zza {
        6() {
        }

        @Override
        public int getState() {
            return 4;
        }

        @Override
        public void zzb(LifecycleDelegate lifecycleDelegate) {
            zza.zzb(zza.this).onStart();
        }
    }

    class 7 implements zza {
        7() {
        }

        @Override
        public int getState() {
            return 5;
        }

        @Override
        public void zzb(LifecycleDelegate lifecycleDelegate) {
            zza.zzb(zza.this).onResume();
        }
    }

    private interface zza {
        int getState();

        void zzb(LifecycleDelegate lifecycleDelegate);
    }

    static Bundle zza(zza zzaVar, Bundle bundle) {
        zzaVar.zzaRB = bundle;
        return bundle;
    }

    static LifecycleDelegate zza(zza zzaVar, LifecycleDelegate lifecycleDelegate) {
        zzaVar.zzaRA = lifecycleDelegate;
        return lifecycleDelegate;
    }

    static LinkedList zza(zza zzaVar) {
        return zzaVar.zzaRC;
    }

    private void zza(Bundle bundle, zza zzaVar) {
        if (this.zzaRA != null) {
            zzaVar.zzb(this.zzaRA);
            return;
        }
        if (this.zzaRC == null) {
            this.zzaRC = new LinkedList();
        }
        this.zzaRC.add(zzaVar);
        if (bundle != null) {
            if (this.zzaRB == null) {
                this.zzaRB = (Bundle) bundle.clone();
            } else {
                this.zzaRB.putAll(bundle);
            }
        }
        zza(this.zzaRD);
    }

    @VisibleForTesting
    static void zza(FrameLayout frameLayout, GoogleApiAvailability googleApiAvailability) {
        Context context = frameLayout.getContext();
        int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(context);
        String strZzi = zzh.zzi(context, iIsGooglePlayServicesAvailable);
        String strZzk = zzh.zzk(context, iIsGooglePlayServicesAvailable);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strZzi);
        linearLayout.addView(textView);
        Intent intentZzb = googleApiAvailability.zzb(context, iIsGooglePlayServicesAvailable, null);
        if (intentZzb != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strZzk);
            linearLayout.addView(button);
            button.setOnClickListener(new 5(context, intentZzb));
        }
    }

    static LifecycleDelegate zzb(zza zzaVar) {
        return zzaVar.zzaRA;
    }

    public static void zzb(FrameLayout frameLayout) {
        zza(frameLayout, GoogleApiAvailability.getInstance());
    }

    private void zzgt(int i) {
        while (!this.zzaRC.isEmpty() && ((zza) this.zzaRC.getLast()).getState() >= i) {
            this.zzaRC.removeLast();
        }
    }

    public void onCreate(Bundle bundle) {
        zza(bundle, new 3(bundle));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        zza(bundle, new 4(frameLayout, layoutInflater, viewGroup, bundle));
        if (this.zzaRA == null) {
            zza(frameLayout);
        }
        return frameLayout;
    }

    public void onDestroy() {
        if (this.zzaRA != null) {
            this.zzaRA.onDestroy();
        } else {
            zzgt(1);
        }
    }

    public void onDestroyView() {
        if (this.zzaRA != null) {
            this.zzaRA.onDestroyView();
        } else {
            zzgt(2);
        }
    }

    public void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
        zza(bundle2, new 2(activity, bundle, bundle2));
    }

    public void onLowMemory() {
        if (this.zzaRA != null) {
            this.zzaRA.onLowMemory();
        }
    }

    public void onPause() {
        if (this.zzaRA != null) {
            this.zzaRA.onPause();
        } else {
            zzgt(5);
        }
    }

    public void onResume() {
        zza((Bundle) null, new 7());
    }

    public void onSaveInstanceState(Bundle bundle) {
        if (this.zzaRA != null) {
            this.zzaRA.onSaveInstanceState(bundle);
        } else if (this.zzaRB != null) {
            bundle.putAll(this.zzaRB);
        }
    }

    public void onStart() {
        zza((Bundle) null, new 6());
    }

    public void onStop() {
        if (this.zzaRA != null) {
            this.zzaRA.onStop();
        } else {
            zzgt(4);
        }
    }

    public LifecycleDelegate zzBN() {
        return this.zzaRA;
    }

    protected void zza(FrameLayout frameLayout) {
        zzb(frameLayout);
    }

    protected abstract void zza(zze zzeVar);
}
