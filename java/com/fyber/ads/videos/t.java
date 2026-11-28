package com.fyber.ads.videos;

import android.content.DialogInterface;

final class t implements DialogInterface.OnClickListener {
    final q a;

    t(q qVar) {
        this.a = qVar;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        d.c(this.a.a, "CLOSE_ABORTED");
        d.a(this.a.a, false);
    }
}
