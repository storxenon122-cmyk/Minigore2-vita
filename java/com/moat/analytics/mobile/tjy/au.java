package com.moat.analytics.mobile.tjy;

import android.util.Log;
import java.util.Iterator;

class au implements ax {
    final as a;

    au(as asVar) {
        this.a = asVar;
    }

    @Override
    public void a(ar arVar) {
        if (as.d() != arVar) {
            synchronized (as.e()) {
                if (arVar == ar.ON && as.f()) {
                    Log.d("MoatOnOff", "Moat enabled - Version 1.7.10");
                }
                as.a(arVar);
                Iterator it = as.e().iterator();
                while (it.hasNext()) {
                    aq aqVar = (aq) it.next();
                    if (arVar == ar.ON) {
                        aqVar.a();
                    } else {
                        aqVar.b();
                    }
                    it.remove();
                }
            }
        }
        as.a(this.a);
    }
}
