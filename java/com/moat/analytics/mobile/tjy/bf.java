package com.moat.analytics.mobile.tjy;

class bf implements ba {
    final a a;
    final ap b;
    final ReactiveVideoTrackerPlugin c;

    bf(ReactiveVideoTrackerPlugin reactiveVideoTrackerPlugin, a aVar, ap apVar) {
        this.c = reactiveVideoTrackerPlugin;
        this.a = aVar;
        this.b = apVar;
    }

    @Override
    public com.moat.analytics.mobile.tjy.base.functional.a a() {
        return com.moat.analytics.mobile.tjy.base.functional.a.a(new bd(ReactiveVideoTrackerPlugin.a(this.c), this.a, this.b));
    }
}
