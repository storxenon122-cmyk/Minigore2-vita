package com.google.android.gms.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

public class zzaup extends zzauh {
    private boolean zzafh;
    private final AlarmManager zzafi;
    private final zzatk zzbwa;

    class 1 extends zzatk {
        1(zzaue zzaueVar) {
            super(zzaueVar);
        }

        @Override
        public void run() {
            zzaup.zza(zzaup.this);
        }
    }

    protected zzaup(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzafi = (AlarmManager) getContext().getSystemService("alarm");
        this.zzbwa = new 1(zzaueVar);
    }

    private void zzNh() {
        Intent intent = new Intent();
        Context context = getContext();
        zzKn().zzLg();
        Intent className = intent.setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        getContext().sendBroadcast(className);
    }

    static void zza(zzaup zzaupVar) {
        zzaupVar.zzNh();
    }

    private PendingIntent zzpE() {
        Intent intent = new Intent();
        Context context = getContext();
        zzKn().zzLg();
        Intent className = intent.setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        return PendingIntent.getBroadcast(getContext(), 0, className, 0);
    }

    public void cancel() {
        zzob();
        this.zzafh = false;
        this.zzafi.cancel(zzpE());
        this.zzbwa.cancel();
    }

    @Override
    public Context getContext() {
        return super.getContext();
    }

    @Override
    public void zzJV() {
        super.zzJV();
    }

    @Override
    public void zzJW() {
        super.zzJW();
    }

    @Override
    public void zzJX() {
        super.zzJX();
    }

    @Override
    public zzatb zzJY() {
        return super.zzJY();
    }

    @Override
    public zzatf zzJZ() {
        return super.zzJZ();
    }

    @Override
    public zzauj zzKa() {
        return super.zzKa();
    }

    @Override
    public zzatu zzKb() {
        return super.zzKb();
    }

    @Override
    public zzatl zzKc() {
        return super.zzKc();
    }

    @Override
    public zzaul zzKd() {
        return super.zzKd();
    }

    @Override
    public zzauk zzKe() {
        return super.zzKe();
    }

    @Override
    public zzatv zzKf() {
        return super.zzKf();
    }

    @Override
    public zzatj zzKg() {
        return super.zzKg();
    }

    @Override
    public zzaut zzKh() {
        return super.zzKh();
    }

    @Override
    public zzauc zzKi() {
        return super.zzKi();
    }

    @Override
    public zzaun zzKj() {
        return super.zzKj();
    }

    @Override
    public zzaud zzKk() {
        return super.zzKk();
    }

    @Override
    public zzatx zzKl() {
        return super.zzKl();
    }

    @Override
    public zzaua zzKm() {
        return super.zzKm();
    }

    @Override
    public zzati zzKn() {
        return super.zzKn();
    }

    @Override
    public void zzmR() {
        super.zzmR();
    }

    @Override
    protected void zzmS() {
        this.zzafi.cancel(zzpE());
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }

    public void zzy(long j) {
        zzob();
        zzKn().zzLg();
        if (!zzaub.zzi(getContext(), false)) {
            zzKl().zzMd().log("Receiver not registered/enabled");
        }
        zzKn().zzLg();
        if (!zzaum.zzj(getContext(), false)) {
            zzKl().zzMd().log("Service not registered/enabled");
        }
        cancel();
        long jElapsedRealtime = zznR().elapsedRealtime() + j;
        this.zzafh = true;
        if (j < zzKn().zzLx() && !this.zzbwa.zzcy()) {
            this.zzbwa.zzy(j);
        }
        this.zzafi.setInexactRepeating(2, jElapsedRealtime, Math.max(zzKn().zzLy(), j), zzpE());
    }
}
