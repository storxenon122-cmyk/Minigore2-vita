package com.moat.analytics.mobile.tjy;

public class ReactiveVideoTrackerPlugin implements ac {
    private final String a;

    public ReactiveVideoTrackerPlugin(String str) {
        this.a = str;
    }

    static String a(ReactiveVideoTrackerPlugin reactiveVideoTrackerPlugin) {
        return reactiveVideoTrackerPlugin.a;
    }

    @Override
    public ReactiveVideoTracker a() {
        return new bg();
    }

    @Override
    public ReactiveVideoTracker a(a aVar, ap apVar) {
        return (ReactiveVideoTracker) ay.a(apVar, new bf(this, aVar, apVar), new be());
    }
}
