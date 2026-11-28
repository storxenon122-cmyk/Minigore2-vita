package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.internal.zztc;
import com.google.android.gms.internal.zztm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class HitBuilders {

    @Deprecated
    public static class AppViewBuilder extends HitBuilder<AppViewBuilder> {
        public AppViewBuilder() {
            set("&t", "screenview");
        }

        @Override
        public Map build() {
            return super.build();
        }
    }

    public static class EventBuilder extends HitBuilder<EventBuilder> {
        public EventBuilder() {
            set("&t", "event");
        }

        public EventBuilder(String str, String str2) {
            this();
            setCategory(str);
            setAction(str2);
        }

        @Override
        public Map build() {
            return super.build();
        }

        public EventBuilder setAction(String str) {
            set("&ea", str);
            return this;
        }

        public EventBuilder setCategory(String str) {
            set("&ec", str);
            return this;
        }

        public EventBuilder setLabel(String str) {
            set("&el", str);
            return this;
        }

        public EventBuilder setValue(long j) {
            set("&ev", Long.toString(j));
            return this;
        }
    }

    public static class ExceptionBuilder extends HitBuilder<ExceptionBuilder> {
        public ExceptionBuilder() {
            set("&t", "exception");
        }

        @Override
        public Map build() {
            return super.build();
        }

        public ExceptionBuilder setDescription(String str) {
            set("&exd", str);
            return this;
        }

        public ExceptionBuilder setFatal(boolean z) {
            set("&exf", zztm.zzX(z));
            return this;
        }
    }

    protected static class HitBuilder<T extends HitBuilder> {
        ProductAction zzabO;
        private Map zzabN = new HashMap();
        Map zzabP = new HashMap();
        List zzabQ = new ArrayList();
        List zzabR = new ArrayList();

        protected HitBuilder() {
        }

        private HitBuilder zzo(String str, String str2) {
            if (str == null) {
                zztc.zzbh("HitBuilder.setIfNonNull() called with a null paramName.");
            } else if (str2 != null) {
                this.zzabN.put(str, str2);
            }
            return this;
        }

        public HitBuilder addImpression(Product product, String str) {
            if (product == null) {
                zztc.zzbh("product should be non-null");
            } else {
                if (str == null) {
                    str = "";
                }
                if (!this.zzabP.containsKey(str)) {
                    this.zzabP.put(str, new ArrayList());
                }
                ((List) this.zzabP.get(str)).add(product);
            }
            return this;
        }

        public HitBuilder addProduct(Product product) {
            if (product == null) {
                zztc.zzbh("product should be non-null");
            } else {
                this.zzabR.add(product);
            }
            return this;
        }

        public HitBuilder addPromotion(Promotion promotion) {
            if (promotion == null) {
                zztc.zzbh("promotion should be non-null");
            } else {
                this.zzabQ.add(promotion);
            }
            return this;
        }

        public Map build() {
            HashMap map = new HashMap(this.zzabN);
            if (this.zzabO != null) {
                map.putAll(this.zzabO.build());
            }
            Iterator it = this.zzabQ.iterator();
            int i = 1;
            while (it.hasNext()) {
                map.putAll(((Promotion) it.next()).zzbM(zzc.zzat(i)));
                i++;
            }
            Iterator it2 = this.zzabR.iterator();
            int i2 = 1;
            while (it2.hasNext()) {
                map.putAll(((Product) it2.next()).zzbM(zzc.zzar(i2)));
                i2++;
            }
            int i3 = 1;
            for (Map.Entry entry : this.zzabP.entrySet()) {
                List<Product> list = (List) entry.getValue();
                String strZzaw = zzc.zzaw(i3);
                int i4 = 1;
                for (Product product : list) {
                    String strValueOf = String.valueOf(strZzaw);
                    String strValueOf2 = String.valueOf(zzc.zzav(i4));
                    map.putAll(product.zzbM(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf)));
                    i4++;
                }
                if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                    String strValueOf3 = String.valueOf(strZzaw);
                    String strValueOf4 = String.valueOf("nm");
                    map.put(strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3), (String) entry.getKey());
                }
                i3++;
            }
            return map;
        }

        protected String get(String str) {
            return (String) this.zzabN.get(str);
        }

        public final HitBuilder set(String str, String str2) {
            if (str != null) {
                this.zzabN.put(str, str2);
            } else {
                zztc.zzbh("HitBuilder.set() called with a null paramName.");
            }
            return this;
        }

        public final HitBuilder setAll(Map map) {
            if (map != null) {
                this.zzabN.putAll(new HashMap(map));
            }
            return this;
        }

        public HitBuilder setCampaignParamsFromUrl(String str) {
            String strZzcg = zztm.zzcg(str);
            if (!TextUtils.isEmpty(strZzcg)) {
                Map mapZzce = zztm.zzce(strZzcg);
                zzo("&cc", (String) mapZzce.get("utm_content"));
                zzo("&cm", (String) mapZzce.get("utm_medium"));
                zzo("&cn", (String) mapZzce.get("utm_campaign"));
                zzo("&cs", (String) mapZzce.get("utm_source"));
                zzo("&ck", (String) mapZzce.get("utm_term"));
                zzo("&ci", (String) mapZzce.get("utm_id"));
                zzo("&anid", (String) mapZzce.get("anid"));
                zzo("&gclid", (String) mapZzce.get("gclid"));
                zzo("&dclid", (String) mapZzce.get("dclid"));
                zzo("&aclid", (String) mapZzce.get("aclid"));
                zzo("&gmob_t", (String) mapZzce.get("gmob_t"));
            }
            return this;
        }

        public HitBuilder setCustomDimension(int i, String str) {
            set(zzc.zzan(i), str);
            return this;
        }

        public HitBuilder setCustomMetric(int i, float f) {
            set(zzc.zzap(i), Float.toString(f));
            return this;
        }

        protected HitBuilder setHitType(String str) {
            set("&t", str);
            return this;
        }

        public HitBuilder setNewSession() {
            set("&sc", "start");
            return this;
        }

        public HitBuilder setNonInteraction(boolean z) {
            set("&ni", zztm.zzX(z));
            return this;
        }

        public HitBuilder setProductAction(ProductAction productAction) {
            this.zzabO = productAction;
            return this;
        }

        public HitBuilder setPromotionAction(String str) {
            this.zzabN.put("&promoa", str);
            return this;
        }
    }

    @Deprecated
    public static class ItemBuilder extends HitBuilder<ItemBuilder> {
        public ItemBuilder() {
            set("&t", "item");
        }

        @Override
        public Map build() {
            return super.build();
        }

        public ItemBuilder setCategory(String str) {
            set("&iv", str);
            return this;
        }

        public ItemBuilder setCurrencyCode(String str) {
            set("&cu", str);
            return this;
        }

        public ItemBuilder setName(String str) {
            set("&in", str);
            return this;
        }

        public ItemBuilder setPrice(double d) {
            set("&ip", Double.toString(d));
            return this;
        }

        public ItemBuilder setQuantity(long j) {
            set("&iq", Long.toString(j));
            return this;
        }

        public ItemBuilder setSku(String str) {
            set("&ic", str);
            return this;
        }

        public ItemBuilder setTransactionId(String str) {
            set("&ti", str);
            return this;
        }
    }

    public static class ScreenViewBuilder extends HitBuilder<ScreenViewBuilder> {
        public ScreenViewBuilder() {
            set("&t", "screenview");
        }

        @Override
        public Map build() {
            return super.build();
        }
    }

    public static class SocialBuilder extends HitBuilder<SocialBuilder> {
        public SocialBuilder() {
            set("&t", "social");
        }

        @Override
        public Map build() {
            return super.build();
        }

        public SocialBuilder setAction(String str) {
            set("&sa", str);
            return this;
        }

        public SocialBuilder setNetwork(String str) {
            set("&sn", str);
            return this;
        }

        public SocialBuilder setTarget(String str) {
            set("&st", str);
            return this;
        }
    }

    public static class TimingBuilder extends HitBuilder<TimingBuilder> {
        public TimingBuilder() {
            set("&t", "timing");
        }

        public TimingBuilder(String str, String str2, long j) {
            this();
            setVariable(str2);
            setValue(j);
            setCategory(str);
        }

        @Override
        public Map build() {
            return super.build();
        }

        public TimingBuilder setCategory(String str) {
            set("&utc", str);
            return this;
        }

        public TimingBuilder setLabel(String str) {
            set("&utl", str);
            return this;
        }

        public TimingBuilder setValue(long j) {
            set("&utt", Long.toString(j));
            return this;
        }

        public TimingBuilder setVariable(String str) {
            set("&utv", str);
            return this;
        }
    }

    @Deprecated
    public static class TransactionBuilder extends HitBuilder<TransactionBuilder> {
        public TransactionBuilder() {
            set("&t", "transaction");
        }

        @Override
        public Map build() {
            return super.build();
        }

        public TransactionBuilder setAffiliation(String str) {
            set("&ta", str);
            return this;
        }

        public TransactionBuilder setCurrencyCode(String str) {
            set("&cu", str);
            return this;
        }

        public TransactionBuilder setRevenue(double d) {
            set("&tr", Double.toString(d));
            return this;
        }

        public TransactionBuilder setShipping(double d) {
            set("&ts", Double.toString(d));
            return this;
        }

        public TransactionBuilder setTax(double d) {
            set("&tt", Double.toString(d));
            return this;
        }

        public TransactionBuilder setTransactionId(String str) {
            set("&ti", str);
            return this;
        }
    }
}
