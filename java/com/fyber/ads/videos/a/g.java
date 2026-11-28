package com.fyber.ads.videos.a;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebBackForwardList;
import com.fyber.Fyber;
import com.fyber.utils.t;

final class g implements DialogInterface.OnClickListener {
    final String a;
    final WebBackForwardList b;
    final Fyber.Settings.UIStringIdentifier c;
    final c d;

    g(c cVar, String str, WebBackForwardList webBackForwardList, Fyber.Settings.UIStringIdentifier uIStringIdentifier) {
        this.d = cVar;
        this.a = str;
        this.b = webBackForwardList;
        this.c = uIStringIdentifier;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        Uri uri = Uri.parse(this.a);
        if (com.fyber.utils.n.a(this.d.getContext(), "android.intent.action.VIEW", uri)) {
            this.d.getContext().startActivity(new Intent("android.intent.action.VIEW", uri));
        } else {
            c.a(new AlertDialog.Builder(this.d.getContext()).setTitle(t.a(Fyber.Settings.UIStringIdentifier.RV_REDIRECT_DIALOG_TITLE)).setMessage(t.a(Fyber.Settings.UIStringIdentifier.RV_REDIRECT_ERROR)).setPositiveButton("Keep watching", new i(this)).setNegativeButton("Close Video", new h(this)).create(), this.c);
        }
    }
}
