package com.tapjoy.internal;

import android.app.Dialog;
import android.content.Context;

public final class e extends Dialog {
    private boolean a;

    public e(Context context) {
        super(context, 16973835);
        this.a = false;
        requestWindowFeature(1);
        getWindow().setBackgroundDrawableResource(17170445);
    }

    @Override
    public final void show() {
        this.a = false;
        super.show();
    }

    @Override
    public final void cancel() {
        this.a = true;
        super.cancel();
    }
}
