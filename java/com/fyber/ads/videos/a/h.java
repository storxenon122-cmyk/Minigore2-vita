package com.fyber.ads.videos.a;

import android.content.DialogInterface;

final class h implements DialogInterface.OnClickListener {
    final g a;

    h(g gVar) {
        this.a = gVar;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (c.h(this.a.d) != null) {
            c.b(this.a.d, this.a.b.getItemAtIndex(0).getUrl());
            c.h(this.a.d).a();
        }
    }
}
