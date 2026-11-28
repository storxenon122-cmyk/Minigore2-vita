package com.chartboost.sdk.impl;

import com.chartboost.sdk.impl.ac;
import java.io.File;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;

public class at implements af {
    private final as a;
    private final PriorityBlockingQueue b = new PriorityBlockingQueue();
    private final Set c = new HashSet();
    private final int d;

    public at(as asVar, int i) {
        this.a = asVar;
        this.d = i;
        a();
    }

    @Override
    public void a() {
        if (this.c.isEmpty()) {
            for (int i = 0; i < this.d; i++) {
                ar arVarA = this.a.a(this, this.b);
                this.c.add(arVarA);
                arVarA.start();
            }
        }
    }

    @Override
    public <T> void a(ac acVar) {
        this.b.add(acVar);
    }

    @Override
    public void a(String str, ag agVar, ab abVar) {
        a(new ap(str, agVar, abVar));
    }

    class 1 extends ac<String> {
        1(ac.a aVar, String str, ab abVar, File file) {
            super(aVar, str, abVar, file);
        }

        @Override
        public ae a(ah ahVar) {
            return ae.b();
        }

        @Override
        public void a(String str) {
        }
    }

    @Override
    public void a(String str) {
        a(new 1(ac.a.POST, str, null, null));
    }
}
