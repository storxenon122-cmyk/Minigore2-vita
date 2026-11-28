package com.fyber.mediation;

import android.app.Activity;
import com.fyber.Fyber;
import com.fyber.ads.banners.mediation.BannerMediationAdapter;
import com.fyber.ads.interstitials.mediation.InterstitialMediationAdapter;
import com.fyber.ads.videos.mediation.RewardedVideoMediationAdapter;
import com.fyber.cache.CacheManager;
import java.util.Map;
import java.util.Set;

public abstract class MediationAdapter {
    public abstract BannerMediationAdapter getBannerMediationAdapter();

    public abstract InterstitialMediationAdapter getInterstitialMediationAdapter();

    protected abstract Set getListeners();

    public abstract String getName();

    public abstract String getVersion();

    public abstract RewardedVideoMediationAdapter getVideoMediationAdapter();

    public abstract boolean startAdapter(Activity activity, Map map);

    public final boolean a(int i) {
        switch (c.a[i - 1]) {
            case 1:
                return getVideoMediationAdapter() != null;
            case 2:
                return getInterstitialMediationAdapter() != null;
            case 3:
                return getBannerMediationAdapter() != null;
            default:
                return false;
        }
    }

    protected String getUserId() {
        return Fyber.getConfigs().e().b();
    }

    protected boolean isPrecachingDisabled() {
        return CacheManager.a().e();
    }

    public static <T> Object getConfiguration(Map map, String str, Class cls) {
        Object obj;
        if (map == null || map.isEmpty() || (obj = map.get(str)) == null || !obj.getClass().isAssignableFrom(cls)) {
            return null;
        }
        return obj;
    }

    public static <T> Object getConfiguration(Map map, String str, Object obj, Class cls) {
        Object configuration = getConfiguration(map, str, cls);
        return configuration == null ? obj : configuration;
    }

    protected void notifyListeners(Object[] objArr, Class[] clsArr) {
        a(objArr, clsArr);
    }

    protected void notifyListeners(Object... objArr) {
        Class[] clsArr;
        if (objArr != null) {
            Class[] clsArr2 = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                clsArr2[i] = objArr[i].getClass();
            }
            clsArr = clsArr2;
        } else {
            clsArr = new Class[0];
        }
        a(objArr, clsArr);
    }

    private void a(Object[] objArr, Class[] clsArr) {
        Fyber.getConfigs().a(new b(this, Thread.currentThread().getStackTrace()[4].getMethodName(), clsArr, objArr));
    }
}
