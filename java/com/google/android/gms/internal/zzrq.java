package com.google.android.gms.internal;

import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class zzrq extends com.google.android.gms.analytics.zzf<zzrq> {
    private ProductAction zzabO;
    private final List zzabR = new ArrayList();
    private final List zzabQ = new ArrayList();
    private final Map zzabP = new HashMap();

    public String toString() {
        HashMap map = new HashMap();
        if (!this.zzabR.isEmpty()) {
            map.put("products", this.zzabR);
        }
        if (!this.zzabQ.isEmpty()) {
            map.put("promotions", this.zzabQ);
        }
        if (!this.zzabP.isEmpty()) {
            map.put("impressions", this.zzabP);
        }
        map.put("productAction", this.zzabO);
        return zzj(map);
    }

    public void zza(Product product, String str) {
        if (product == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        if (!this.zzabP.containsKey(str)) {
            this.zzabP.put(str, new ArrayList());
        }
        ((List) this.zzabP.get(str)).add(product);
    }

    @Override
    public void zzb(zzrq zzrqVar) {
        zzrqVar.zzabR.addAll(this.zzabR);
        zzrqVar.zzabQ.addAll(this.zzabQ);
        for (Map.Entry entry : this.zzabP.entrySet()) {
            String str = (String) entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                zzrqVar.zza((Product) it.next(), str);
            }
        }
        if (this.zzabO != null) {
            zzrqVar.zzabO = this.zzabO;
        }
    }

    public ProductAction zznp() {
        return this.zzabO;
    }

    public List zznq() {
        return Collections.unmodifiableList(this.zzabR);
    }

    public Map zznr() {
        return this.zzabP;
    }

    public List zzns() {
        return Collections.unmodifiableList(this.zzabQ);
    }
}
