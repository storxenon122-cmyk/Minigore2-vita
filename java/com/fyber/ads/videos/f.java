package com.fyber.ads.videos;

import com.fyber.Fyber;

final class f implements Runnable {
    final d a;

    f(d dVar) {
        this.a = dVar;
    }

    @Override
    public final void run() {
        d.a(this.a, com.fyber.utils.t.a(Fyber.Settings.UIStringIdentifier.RV_ERROR_DIALOG_MESSAGE_OFFLINE));
    }
}
