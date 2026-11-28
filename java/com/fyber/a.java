package com.fyber;

import android.os.Handler;
import android.os.Message;
import com.fyber.utils.c;

final class a implements Handler.Callback {
    a() {
    }

    @Override
    public final boolean handleMessage(Message message) {
        switch (message.what) {
            case 10:
                ((c) message.obj).a();
                return true;
            default:
                return false;
        }
    }
}
