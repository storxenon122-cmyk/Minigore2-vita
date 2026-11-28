package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.internal.zzak;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class zzdm extends zzdj {
    private static final String ID = com.google.android.gms.internal.zzah.UNIVERSAL_ANALYTICS.toString();
    private static final String zzbIL = com.google.android.gms.internal.zzai.ACCOUNT.toString();
    private static final String zzbIM = com.google.android.gms.internal.zzai.ANALYTICS_PASS_THROUGH.toString();
    private static final String zzbIN = com.google.android.gms.internal.zzai.ENABLE_ECOMMERCE.toString();
    private static final String zzbIO = com.google.android.gms.internal.zzai.ECOMMERCE_USE_DATA_LAYER.toString();
    private static final String zzbIP = com.google.android.gms.internal.zzai.ECOMMERCE_MACRO_DATA.toString();
    private static final String zzbIQ = com.google.android.gms.internal.zzai.ANALYTICS_FIELDS.toString();
    private static final String zzbIR = com.google.android.gms.internal.zzai.TRACK_TRANSACTION.toString();
    private static final String zzbIS = com.google.android.gms.internal.zzai.TRANSACTION_DATALAYER_MAP.toString();
    private static final String zzbIT = com.google.android.gms.internal.zzai.TRANSACTION_ITEM_DATALAYER_MAP.toString();
    private static final List zzbIU = Arrays.asList("detail", "checkout", "checkout_option", "click", "add", "remove", "purchase", "refund");
    private static final Pattern zzbIV = Pattern.compile("dimension(\\d+)");
    private static final Pattern zzbIW = Pattern.compile("metric(\\d+)");
    private static Map zzbIX;
    private static Map zzbIY;
    private final DataLayer zzbEV;
    private final Set zzbIZ;
    private final zzdi zzbJa;

    public zzdm(Context context, DataLayer dataLayer) {
        this(context, dataLayer, new zzdi(context));
    }

    zzdm(Context context, DataLayer dataLayer, zzdi zzdiVar) {
        super(ID, new String[0]);
        this.zzbEV = dataLayer;
        this.zzbJa = zzdiVar;
        this.zzbIZ = new HashSet();
        this.zzbIZ.add("");
        this.zzbIZ.add("0");
        this.zzbIZ.add("false");
    }

    private Double zzV(Object obj) {
        if (obj instanceof String) {
            try {
                return Double.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String strValueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(strValueOf.length() != 0 ? "Cannot convert the object to Double: ".concat(strValueOf) : new String("Cannot convert the object to Double: "));
            }
        }
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        String strValueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(strValueOf2.length() != 0 ? "Cannot convert the object to Double: ".concat(strValueOf2) : new String("Cannot convert the object to Double: "));
    }

    private Integer zzW(Object obj) {
        if (obj instanceof String) {
            try {
                return Integer.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String strValueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(strValueOf.length() != 0 ? "Cannot convert the object to Integer: ".concat(strValueOf) : new String("Cannot convert the object to Integer: "));
            }
        }
        if (obj instanceof Double) {
            return Integer.valueOf(((Double) obj).intValue());
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        String strValueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(strValueOf2.length() != 0 ? "Cannot convert the object to Integer: ".concat(strValueOf2) : new String("Cannot convert the object to Integer: "));
    }

    private void zza(Tracker tracker, Map map) {
        String strZzhB = zzhB("transactionId");
        if (strZzhB == null) {
            zzbo.e("Cannot find transactionId in data layer.");
            return;
        }
        LinkedList linkedList = new LinkedList();
        try {
            Map mapZzk = zzk((zzak.zza) map.get(zzbIQ));
            mapZzk.put("&t", "transaction");
            for (Map.Entry entry : zzal(map).entrySet()) {
                zze(mapZzk, (String) entry.getValue(), zzhB((String) entry.getKey()));
            }
            linkedList.add(mapZzk);
            List<Map> listZzhC = zzhC("transactionProducts");
            if (listZzhC != null) {
                for (Map map2 : listZzhC) {
                    if (map2.get("name") == null) {
                        zzbo.e("Unable to send transaction item hit due to missing 'name' field.");
                        return;
                    }
                    Map mapZzk2 = zzk((zzak.zza) map.get(zzbIQ));
                    mapZzk2.put("&t", "item");
                    mapZzk2.put("&ti", strZzhB);
                    for (Map.Entry entry2 : zzam(map).entrySet()) {
                        zze(mapZzk2, (String) entry2.getValue(), (String) map2.get(entry2.getKey()));
                    }
                    linkedList.add(mapZzk2);
                }
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                tracker.send((Map) it.next());
            }
        } catch (IllegalArgumentException e) {
            zzbo.zzb("Unable to send transaction", e);
        }
    }

    private Promotion zzaj(Map map) {
        Promotion promotion = new Promotion();
        String str = (String) map.get("id");
        if (str != null) {
            promotion.setId(String.valueOf(str));
        }
        String str2 = (String) map.get("name");
        if (str2 != null) {
            promotion.setName(String.valueOf(str2));
        }
        String str3 = (String) map.get("creative");
        if (str3 != null) {
            promotion.setCreative(String.valueOf(str3));
        }
        String str4 = (String) map.get("position");
        if (str4 != null) {
            promotion.setPosition(String.valueOf(str4));
        }
        return promotion;
    }

    private Product zzak(Map map) {
        Product product = new Product();
        Object obj = map.get("id");
        if (obj != null) {
            product.setId(String.valueOf(obj));
        }
        Object obj2 = map.get("name");
        if (obj2 != null) {
            product.setName(String.valueOf(obj2));
        }
        Object obj3 = map.get("brand");
        if (obj3 != null) {
            product.setBrand(String.valueOf(obj3));
        }
        Object obj4 = map.get("category");
        if (obj4 != null) {
            product.setCategory(String.valueOf(obj4));
        }
        Object obj5 = map.get("variant");
        if (obj5 != null) {
            product.setVariant(String.valueOf(obj5));
        }
        Object obj6 = map.get("coupon");
        if (obj6 != null) {
            product.setCouponCode(String.valueOf(obj6));
        }
        Object obj7 = map.get("position");
        if (obj7 != null) {
            product.setPosition(zzW(obj7).intValue());
        }
        Object obj8 = map.get("price");
        if (obj8 != null) {
            product.setPrice(zzV(obj8).doubleValue());
        }
        Object obj9 = map.get("quantity");
        if (obj9 != null) {
            product.setQuantity(zzW(obj9).intValue());
        }
        for (String str : map.keySet()) {
            Matcher matcher = zzbIV.matcher(str);
            if (matcher.matches()) {
                try {
                    product.setCustomDimension(Integer.parseInt(matcher.group(1)), String.valueOf(map.get(str)));
                } catch (NumberFormatException e) {
                    String strValueOf = String.valueOf(str);
                    zzbo.zzbh(strValueOf.length() != 0 ? "illegal number in custom dimension value: ".concat(strValueOf) : new String("illegal number in custom dimension value: "));
                }
            } else {
                Matcher matcher2 = zzbIW.matcher(str);
                if (matcher2.matches()) {
                    try {
                        product.setCustomMetric(Integer.parseInt(matcher2.group(1)), zzW(map.get(str)).intValue());
                    } catch (NumberFormatException e2) {
                        String strValueOf2 = String.valueOf(str);
                        zzbo.zzbh(strValueOf2.length() != 0 ? "illegal number in custom metric value: ".concat(strValueOf2) : new String("illegal number in custom metric value: "));
                    }
                }
            }
        }
        return product;
    }

    private Map zzal(Map map) {
        zzak.zza zzaVar = (zzak.zza) map.get(zzbIS);
        if (zzaVar != null) {
            return zzc(zzaVar);
        }
        if (zzbIX == null) {
            HashMap map2 = new HashMap();
            map2.put("transactionId", "&ti");
            map2.put("transactionAffiliation", "&ta");
            map2.put("transactionTax", "&tt");
            map2.put("transactionShipping", "&ts");
            map2.put("transactionTotal", "&tr");
            map2.put("transactionCurrency", "&cu");
            zzbIX = map2;
        }
        return zzbIX;
    }

    private Map zzam(Map map) {
        zzak.zza zzaVar = (zzak.zza) map.get(zzbIT);
        if (zzaVar != null) {
            return zzc(zzaVar);
        }
        if (zzbIY == null) {
            HashMap map2 = new HashMap();
            map2.put("name", "&in");
            map2.put("sku", "&ic");
            map2.put("category", "&iv");
            map2.put("price", "&ip");
            map2.put("quantity", "&iq");
            map2.put("currency", "&cu");
            zzbIY = map2;
        }
        return zzbIY;
    }

    private void zzb(Tracker tracker, Map map) {
        Map map2;
        boolean z;
        HitBuilders.ScreenViewBuilder screenViewBuilder = new HitBuilders.ScreenViewBuilder();
        Map mapZzk = zzk((zzak.zza) map.get(zzbIQ));
        screenViewBuilder.setAll(mapZzk);
        if (zzi(map, zzbIO)) {
            Object obj = this.zzbEV.get("ecommerce");
            map2 = obj instanceof Map ? (Map) obj : null;
        } else {
            Object objZzj = zzdl.zzj((zzak.zza) map.get(zzbIP));
            map2 = objZzj instanceof Map ? (Map) objZzj : null;
        }
        if (map2 != null) {
            String str = (String) mapZzk.get("&cu");
            if (str == null) {
                str = (String) map2.get("currencyCode");
            }
            if (str != null) {
                screenViewBuilder.set("&cu", str);
            }
            Object obj2 = map2.get("impressions");
            if (obj2 instanceof List) {
                for (Map map3 : (List) obj2) {
                    try {
                        screenViewBuilder.addImpression(zzak(map3), (String) map3.get("list"));
                    } catch (RuntimeException e) {
                        String strValueOf = String.valueOf(e.getMessage());
                        zzbo.e(strValueOf.length() != 0 ? "Failed to extract a product from DataLayer. ".concat(strValueOf) : new String("Failed to extract a product from DataLayer. "));
                    }
                }
            }
            List list = map2.containsKey("promoClick") ? (List) ((Map) map2.get("promoClick")).get("promotions") : map2.containsKey("promoView") ? (List) ((Map) map2.get("promoView")).get("promotions") : null;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        screenViewBuilder.addPromotion(zzaj((Map) it.next()));
                    } catch (RuntimeException e2) {
                        String strValueOf2 = String.valueOf(e2.getMessage());
                        zzbo.e(strValueOf2.length() != 0 ? "Failed to extract a promotion from DataLayer. ".concat(strValueOf2) : new String("Failed to extract a promotion from DataLayer. "));
                    }
                }
                if (map2.containsKey("promoClick")) {
                    screenViewBuilder.set("&promoa", "click");
                    z = false;
                } else {
                    screenViewBuilder.set("&promoa", "view");
                    z = true;
                }
            } else {
                z = true;
            }
            if (z) {
                for (String str2 : zzbIU) {
                    if (map2.containsKey(str2)) {
                        Map map4 = (Map) map2.get(str2);
                        List list2 = (List) map4.get("products");
                        if (list2 != null) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                try {
                                    screenViewBuilder.addProduct(zzak((Map) it2.next()));
                                } catch (RuntimeException e3) {
                                    String strValueOf3 = String.valueOf(e3.getMessage());
                                    zzbo.e(strValueOf3.length() != 0 ? "Failed to extract a product from DataLayer. ".concat(strValueOf3) : new String("Failed to extract a product from DataLayer. "));
                                }
                            }
                        }
                        try {
                            screenViewBuilder.setProductAction(map4.containsKey("actionField") ? zzh(str2, (Map) map4.get("actionField")) : new ProductAction(str2));
                            break;
                        } catch (RuntimeException e4) {
                            String strValueOf4 = String.valueOf(e4.getMessage());
                            zzbo.e(strValueOf4.length() != 0 ? "Failed to extract a product action from DataLayer. ".concat(strValueOf4) : new String("Failed to extract a product action from DataLayer. "));
                            break;
                        }
                    }
                }
            }
        }
        tracker.send(screenViewBuilder.build());
    }

    private Map zzc(zzak.zza zzaVar) {
        Object objZzj = zzdl.zzj(zzaVar);
        if (!(objZzj instanceof Map)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) objZzj).entrySet()) {
            linkedHashMap.put(entry.getKey().toString(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    private void zze(Map map, String str, String str2) {
        if (str2 != null) {
            map.put(str, str2);
        }
    }

    private ProductAction zzh(String str, Map map) {
        ProductAction productAction = new ProductAction(str);
        Object obj = map.get("id");
        if (obj != null) {
            productAction.setTransactionId(String.valueOf(obj));
        }
        Object obj2 = map.get("affiliation");
        if (obj2 != null) {
            productAction.setTransactionAffiliation(String.valueOf(obj2));
        }
        Object obj3 = map.get("coupon");
        if (obj3 != null) {
            productAction.setTransactionCouponCode(String.valueOf(obj3));
        }
        Object obj4 = map.get("list");
        if (obj4 != null) {
            productAction.setProductActionList(String.valueOf(obj4));
        }
        Object obj5 = map.get("option");
        if (obj5 != null) {
            productAction.setCheckoutOptions(String.valueOf(obj5));
        }
        Object obj6 = map.get("revenue");
        if (obj6 != null) {
            productAction.setTransactionRevenue(zzV(obj6).doubleValue());
        }
        Object obj7 = map.get("tax");
        if (obj7 != null) {
            productAction.setTransactionTax(zzV(obj7).doubleValue());
        }
        Object obj8 = map.get("shipping");
        if (obj8 != null) {
            productAction.setTransactionShipping(zzV(obj8).doubleValue());
        }
        Object obj9 = map.get("step");
        if (obj9 != null) {
            productAction.setCheckoutStep(zzW(obj9).intValue());
        }
        return productAction;
    }

    private String zzhB(String str) {
        Object obj = this.zzbEV.get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    private List zzhC(String str) {
        Object obj = this.zzbEV.get(str);
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof List)) {
            throw new IllegalArgumentException("transactionProducts should be of type List.");
        }
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof Map)) {
                throw new IllegalArgumentException("Each element of transactionProducts should be of type Map.");
            }
        }
        return (List) obj;
    }

    private boolean zzi(Map map, String str) {
        zzak.zza zzaVar = (zzak.zza) map.get(str);
        if (zzaVar == null) {
            return false;
        }
        return zzdl.zzi(zzaVar).booleanValue();
    }

    private Map zzk(zzak.zza zzaVar) {
        Map mapZzc;
        if (zzaVar != null && (mapZzc = zzc(zzaVar)) != null) {
            String str = (String) mapZzc.get("&aip");
            if (str != null && this.zzbIZ.contains(str.toLowerCase())) {
                mapZzc.remove("&aip");
            }
            return mapZzc;
        }
        return new HashMap();
    }

    @Override
    public String zzQL() {
        return super.zzQL();
    }

    @Override
    public Set zzQM() {
        return super.zzQM();
    }

    @Override
    public boolean zzQb() {
        return super.zzQb();
    }

    @Override
    public zzak.zza zzZ(Map map) {
        return super.zzZ(map);
    }

    @Override
    public void zzab(Map map) {
        Tracker trackerZzht = this.zzbJa.zzht("_GTM_DEFAULT_TRACKER_");
        trackerZzht.enableAdvertisingIdCollection(zzi(map, "collect_adid"));
        if (zzi(map, zzbIN)) {
            zzb(trackerZzht, map);
            return;
        }
        if (zzi(map, zzbIM)) {
            trackerZzht.send(zzk((zzak.zza) map.get(zzbIQ)));
        } else if (zzi(map, zzbIR)) {
            zza(trackerZzht, map);
        } else {
            zzbo.zzbh("Ignoring unknown tag.");
        }
    }
}
