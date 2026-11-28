package com.fyber.mediation;

public enum FyberBundleExtras {
    APP_ID("appid"),
    TOKEN("securityToken");

    private String mKey;

    FyberBundleExtras(String pKey) {
        this.mKey = pKey;
    }

    String getKey() {
        return this.mKey;
    }
}
