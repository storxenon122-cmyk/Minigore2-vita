package com.fyber.ads.videos;

import android.content.DialogInterface;

final class r implements DialogInterface.OnCancelListener {
    final q a;

    r(q qVar) {
        this.a = qVar;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        d.a(this.a.a, false);
    }
}
