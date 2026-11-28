package com.fyber.ads.videos;

import android.content.DialogInterface;
import com.fyber.ads.videos.u;

final class k implements DialogInterface.OnClickListener {
    final d a;

    k(d dVar) {
        this.a = dVar;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        d.a(this.a, u.a.ERROR);
        d.n(this.a);
        d.a(this.a, false);
    }
}
