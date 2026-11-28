package com.fyber.utils;

import android.content.DialogInterface;

final class y implements DialogInterface.OnClickListener {
    final x a;

    y(x xVar) {
        this.a = xVar;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (this.a.a() != null) {
            this.a.a().finish();
        }
    }
}
