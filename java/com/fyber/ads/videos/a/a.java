package com.fyber.ads.videos.a;

public enum a {
    PlayingEvent("playing"),
    TimeUpdateEvent("timeupdate"),
    EndedEvent("ended"),
    ClickThroughEvent("clickThrough"),
    CancelEvent("cancel");

    private final String f;

    a(String str) {
        this.f = str;
    }

    @Override
    public final String toString() {
        return this.f;
    }
}
