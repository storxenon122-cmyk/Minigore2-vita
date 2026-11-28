package com.fyber.b;

import android.support.annotation.NonNull;
import com.fyber.utils.FyberLogger;
import java.io.IOException;

public final class q implements Runnable {
    private com.fyber.utils.u a;
    private com.fyber.reporters.a.d b;

    public q(@NonNull com.fyber.utils.u uVar, com.fyber.reporters.a.d dVar) {
        this.a = uVar;
        this.b = dVar;
    }

    @Override
    public final void run() {
        try {
            String strF = this.a.f();
            FyberLogger.d("ReporterOperation", "event will be sent to " + strF);
            int iB = ((com.fyber.utils.k) com.fyber.utils.k.b(strF).a()).b();
            FyberLogger.d("ReporterOperation", "Server returned status code: " + iB);
            if (iB == 200) {
                this.b.a();
            } else {
                this.b.a(iB);
            }
        } catch (IOException e) {
            FyberLogger.e("ReporterOperation", "An error occurred", e);
        }
    }
}
