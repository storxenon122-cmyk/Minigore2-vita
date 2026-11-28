package com.fyber.ads.videos.a;

import android.content.DialogInterface;

final class f implements DialogInterface.OnClickListener {
    final String a;
    final c b;

    f(c cVar, String str) {
        this.b = cVar;
        this.a = str;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (!c.f(this.b).canGoBack()) {
            if (c.b(this.a)) {
                c.f(this.b).clearHistory();
                c.b(this.b, this.a);
            }
            c.g(this.b);
        } else {
            c.f(this.b).goBack();
        }
        dialogInterface.dismiss();
        c.f(this.b).invalidate();
    }
}
