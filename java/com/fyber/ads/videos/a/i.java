package com.fyber.ads.videos.a;

import android.content.DialogInterface;

final class i implements DialogInterface.OnClickListener {
    final g a;

    i(g gVar) {
        this.a = gVar;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (!c.f(this.a.d).canGoBack()) {
            this.a.d.setVisibility(8);
        }
        dialogInterface.dismiss();
        c.g(this.a.d);
        c.f(this.a.d).goBack();
        c.f(this.a.d).invalidate();
    }
}
