package com.fyber.ads.a;

public enum a {
    ValidationRequest("request"),
    ValidationFill("fill"),
    ValidationNoFill("no_fill"),
    ValidationError("error"),
    ValidationTimeout("timeout"),
    ShowImpression("impression"),
    ShowRotation("rotation"),
    ShowClick("click"),
    ShowClose("close"),
    ShowError("error"),
    NotIntegrated("no_sdk");

    private final String l;

    a(String str) {
        this.l = str;
    }

    @Override
    public final String toString() {
        return this.l;
    }
}
