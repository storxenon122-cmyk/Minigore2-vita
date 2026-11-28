package com.google.ads.mediation.chartboost;

import com.chartboost.sdk.Chartboost;

public class ChartboostParams {
    private String appId;
    private String appSignature;
    private Chartboost.CBFramework cbFramework;
    private String cbFrameworkVersion;
    private String cbLocation = "Default";

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getAppSignature() {
        return this.appSignature;
    }

    public void setAppSignature(String appSignature) {
        this.appSignature = appSignature;
    }

    public String getLocation() {
        return this.cbLocation;
    }

    public void setLocation(String location) {
        this.cbLocation = location;
    }

    public Chartboost.CBFramework getFramework() {
        return this.cbFramework;
    }

    public void setFramework(Chartboost.CBFramework framework) {
        this.cbFramework = framework;
    }

    public String getFrameworkVersion() {
        return this.cbFrameworkVersion;
    }

    public void setFrameworkVersion(String version) {
        this.cbFrameworkVersion = version;
    }
}
