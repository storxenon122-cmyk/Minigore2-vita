package com.jirbo.adcolony;

import com.jirbo.adcolony.ADCData;
import java.io.Serializable;

class af implements Serializable {
    String a;
    int b;
    int c;
    int d;

    af() {
        this.a = "";
    }

    af(String str) {
        this.a = "";
        this.a = str;
    }

    boolean a(ADCData.g gVar) {
        if (gVar == null) {
            return false;
        }
        this.a = gVar.a("uuid", "error");
        this.b = gVar.g("skipped_plays");
        this.c = gVar.g("play_order_index");
        return true;
    }

    ADCData.g a() {
        ADCData.g gVar = new ADCData.g();
        gVar.b("uuid", this.a);
        gVar.b("skipped_plays", this.b);
        gVar.b("play_order_index", this.c);
        return gVar;
    }
}
