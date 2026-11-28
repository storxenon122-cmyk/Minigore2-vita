package com.fyber.mediation;

final class g implements Runnable {
    final d a;

    g(d dVar) {
        this.a = dVar;
    }

    @Override
    public final void run() {
        for (MediationAdapter mediationAdapter : d.a(this.a).values()) {
            if (mediationAdapter.a(a.a)) {
                mediationAdapter.getVideoMediationAdapter().startPrecaching();
            }
        }
    }
}
