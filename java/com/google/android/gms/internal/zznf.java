package com.google.android.gms.internal;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public final class zznf {
    private String zzGr;
    private final zzmk zzLo;
    private List zzQx;
    private String zzTR;
    private String zzTS;
    private List zzTT;
    private String zzTU;
    private String zzTV;
    private String zzTW;
    private List zzTX;
    private zzoo zzUj;
    private List zzUk;
    private List zzUl;
    private zzmp zzUn;
    private String zzUp;
    private List zzUq;
    private boolean zzUr;
    private String zzUs;
    private zzor zzUt;
    private boolean zzUu;
    private long zzTY = -1;
    private boolean zzTZ = false;
    private final long zzUa = -1;
    private long zzUb = -1;
    private int mOrientation = -1;
    private boolean zzUc = false;
    private boolean zzUd = false;
    private boolean zzUe = false;
    private boolean zzUf = true;
    private boolean zzUg = true;
    private String zzUh = "";
    private boolean zzUi = false;
    private boolean zzLa = false;
    private boolean zzUm = false;
    private boolean zzUo = false;

    public zznf(zzmk zzmkVar, String str) {
        this.zzTS = str;
        this.zzLo = zzmkVar;
    }

    private void zzA(Map map) {
        List list = (List) map.get("X-Afma-Use-HTTPS");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzUe = Boolean.valueOf((String) list.get(0)).booleanValue();
    }

    private void zzB(Map map) {
        List list = (List) map.get("X-Afma-Content-Url-Opted-Out");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzUf = Boolean.valueOf((String) list.get(0)).booleanValue();
    }

    private void zzC(Map map) {
        List list = (List) map.get("X-Afma-Content-Vertical-Opted-Out");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzUg = Boolean.valueOf((String) list.get(0)).booleanValue();
    }

    private void zzD(Map map) {
        List list = (List) map.get("X-Afma-Gws-Query-Id");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzUh = (String) list.get(0);
    }

    private void zzE(Map map) {
        String strZzc = zzc(map, "X-Afma-Fluid");
        if (strZzc == null || !strZzc.equals("height")) {
            return;
        }
        this.zzUi = true;
    }

    private void zzF(Map map) {
        this.zzLa = "native_express".equals(zzc(map, "X-Afma-Ad-Format"));
    }

    private void zzG(Map map) {
        this.zzUj = zzoo.zzaR(zzc(map, "X-Afma-Rewards"));
    }

    private void zzH(Map map) {
        if (this.zzUk != null) {
            return;
        }
        this.zzUk = zze(map, "X-Afma-Reward-Video-Start-Urls");
    }

    private void zzI(Map map) {
        if (this.zzUl != null) {
            return;
        }
        this.zzUl = zze(map, "X-Afma-Reward-Video-Complete-Urls");
    }

    private void zzJ(Map map) {
        this.zzUm |= zzf(map, "X-Afma-Use-Displayed-Impression");
    }

    private void zzK(Map map) {
        this.zzUo |= zzf(map, "X-Afma-Auto-Collect-Location");
    }

    private void zzL(Map map) {
        List listZze = zze(map, "X-Afma-Remote-Ping-Urls");
        if (listZze != null) {
            this.zzUq = listZze;
        }
    }

    private void zzM(Map map) {
        String strZzc = zzc(map, "X-Afma-Auto-Protection-Configuration");
        if (strZzc != null && !TextUtils.isEmpty(strZzc)) {
            try {
                this.zzUn = zzmp.zzf(new JSONObject(strZzc));
                return;
            } catch (JSONException e) {
                zzpk.zzc("Error parsing configuration JSON", e);
                this.zzUn = new zzmp();
                return;
            }
        }
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204").buildUpon();
        builderBuildUpon.appendQueryParameter("id", "gmob-apps-blocked-navigation");
        if (!TextUtils.isEmpty(this.zzTV)) {
            builderBuildUpon.appendQueryParameter("debugDialog", this.zzTV);
        }
        boolean zBooleanValue = ((Boolean) zzgd.zzBp.get()).booleanValue();
        String strValueOf = String.valueOf(builderBuildUpon.toString());
        String strValueOf2 = String.valueOf("navigationURL");
        this.zzUn = new zzmp(zBooleanValue, Arrays.asList(new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length()).append(strValueOf).append("&").append(strValueOf2).append("={NAVIGATION_URL}").toString()));
    }

    private void zzN(Map map) {
        this.zzUp = zzc(map, "Set-Cookie");
    }

    private void zzO(Map map) {
        String strZzc = zzc(map, "X-Afma-Safe-Browsing");
        if (TextUtils.isEmpty(strZzc)) {
            return;
        }
        try {
            this.zzUt = zzor.zzh(new JSONObject(strZzc));
        } catch (JSONException e) {
            zzpk.zzc("Error parsing safe browsing header", e);
        }
    }

    private void zzP(Map map) {
        String strZzc = zzc(map, "X-Afma-Pool");
        if (TextUtils.isEmpty(strZzc)) {
            return;
        }
        try {
            this.zzUu = new JSONObject(strZzc).getBoolean("never_pool");
        } catch (JSONException e) {
            zzpk.zzc("Error parsing interstitial pool header", e);
        }
    }

    static String zzc(Map map, String str) {
        List list = (List) map.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    static long zzd(Map map, String str) {
        List list = (List) map.get(str);
        if (list != null && !list.isEmpty()) {
            String str2 = (String) list.get(0);
            try {
                return (long) (Float.parseFloat(str2) * 1000.0f);
            } catch (NumberFormatException e) {
                zzpk.zzbh(new StringBuilder(String.valueOf(str).length() + 36 + String.valueOf(str2).length()).append("Could not parse float from ").append(str).append(" header: ").append(str2).toString());
            }
        }
        return -1L;
    }

    static List zze(Map map, String str) {
        String str2;
        List list = (List) map.get(str);
        if (list == null || list.isEmpty() || (str2 = (String) list.get(0)) == null) {
            return null;
        }
        return Arrays.asList(str2.trim().split("\\s+"));
    }

    private boolean zzf(Map map, String str) {
        List list = (List) map.get(str);
        return (list == null || list.isEmpty() || !Boolean.valueOf((String) list.get(0)).booleanValue()) ? false : true;
    }

    private void zzl(Map map) {
        this.zzTR = zzc(map, "X-Afma-Ad-Size");
    }

    private void zzm(Map map) {
        this.zzUs = zzc(map, "X-Afma-Ad-Slot-Size");
    }

    private void zzn(Map map) {
        List listZze = zze(map, "X-Afma-Click-Tracking-Urls");
        if (listZze != null) {
            this.zzTT = listZze;
        }
    }

    private void zzo(Map map) {
        this.zzTU = zzc(map, "X-Afma-Debug-Signals");
    }

    private void zzp(Map map) {
        List list = (List) map.get("X-Afma-Debug-Dialog");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzTV = (String) list.get(0);
    }

    private void zzq(Map map) {
        List listZze = zze(map, "X-Afma-Tracking-Urls");
        if (listZze != null) {
            this.zzTX = listZze;
        }
    }

    private void zzr(Map map) {
        long jZzd = zzd(map, "X-Afma-Interstitial-Timeout");
        if (jZzd != -1) {
            this.zzTY = jZzd;
        }
    }

    private void zzs(Map map) {
        this.zzTW = zzc(map, "X-Afma-ActiveView");
    }

    private void zzt(Map map) {
        this.zzUd = "native".equals(zzc(map, "X-Afma-Ad-Format"));
    }

    private void zzu(Map map) {
        this.zzUc |= zzf(map, "X-Afma-Custom-Rendering-Allowed");
    }

    private void zzv(Map map) {
        this.zzTZ |= zzf(map, "X-Afma-Mediation");
    }

    private void zzw(Map map) {
        this.zzUr |= zzf(map, "X-Afma-Render-In-Browser");
    }

    private void zzx(Map map) {
        List listZze = zze(map, "X-Afma-Manual-Tracking-Urls");
        if (listZze != null) {
            this.zzQx = listZze;
        }
    }

    private void zzy(Map map) {
        long jZzd = zzd(map, "X-Afma-Refresh-Rate");
        if (jZzd != -1) {
            this.zzUb = jZzd;
        }
    }

    private void zzz(Map map) {
        List list = (List) map.get("X-Afma-Orientation");
        if (list == null || list.isEmpty()) {
            return;
        }
        String str = (String) list.get(0);
        if ("portrait".equalsIgnoreCase(str)) {
            this.mOrientation = com.google.android.gms.ads.internal.zzw.zzcO().zzkR();
        } else if ("landscape".equalsIgnoreCase(str)) {
            this.mOrientation = com.google.android.gms.ads.internal.zzw.zzcO().zzkQ();
        }
    }

    public void zzb(String str, Map map, String str2) {
        this.zzGr = str2;
        zzk(map);
    }

    public zzmn zzj(long j) {
        return new zzmn(this.zzLo, this.zzTS, this.zzGr, this.zzTT, this.zzTX, this.zzTY, this.zzTZ, -1L, this.zzQx, this.zzUb, this.mOrientation, this.zzTR, j, this.zzTV, this.zzTW, this.zzUc, this.zzUd, this.zzUe, this.zzUf, false, this.zzUh, this.zzUi, this.zzLa, this.zzUj, this.zzUk, this.zzUl, this.zzUm, this.zzUn, this.zzUo, this.zzUp, this.zzUq, this.zzUr, this.zzUs, this.zzUt, this.zzTU, this.zzUg, this.zzUu);
    }

    public void zzk(Map map) {
        zzl(map);
        zzm(map);
        zzn(map);
        zzo(map);
        zzp(map);
        zzq(map);
        zzr(map);
        zzv(map);
        zzx(map);
        zzy(map);
        zzz(map);
        zzs(map);
        zzA(map);
        zzu(map);
        zzt(map);
        zzB(map);
        zzC(map);
        zzD(map);
        zzE(map);
        zzF(map);
        zzG(map);
        zzH(map);
        zzI(map);
        zzJ(map);
        zzK(map);
        zzN(map);
        zzM(map);
        zzL(map);
        zzO(map);
        zzw(map);
        zzP(map);
    }
}
