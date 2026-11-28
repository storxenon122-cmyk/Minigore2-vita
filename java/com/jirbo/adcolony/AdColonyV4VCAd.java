package com.jirbo.adcolony;

import android.graphics.Bitmap;

public final class AdColonyV4VCAd extends AdColonyAd {
    boolean D = false;
    boolean E = false;
    boolean F;

    public AdColonyV4VCAd() {
        a.D = false;
        a.e();
        this.k = "v4vc";
        this.F = false;
        this.l = "fullscreen";
        this.m = aa.b();
    }

    public AdColonyV4VCAd(String zone_id) {
        a.e();
        this.h = zone_id;
        this.k = "v4vc";
        this.F = false;
        this.l = "fullscreen";
        this.m = aa.b();
    }

    public AdColonyV4VCAd withListener(AdColonyAdListener listener) {
        this.z = listener;
        return this;
    }

    public AdColonyV4VCAd withConfirmationDialog(boolean setting) {
        this.D = setting;
        return this;
    }

    public AdColonyV4VCAd withResultsDialog(boolean setting) {
        this.E = setting;
        a.D = this.E;
        return this;
    }

    public AdColonyV4VCAd withConfirmationDialog() {
        return withConfirmationDialog(true);
    }

    public AdColonyV4VCAd withResultsDialog() {
        return withResultsDialog(true);
    }

    @Override
    boolean b() {
        return true;
    }

    @Override
    boolean a(boolean z) {
        return false;
    }

    @Override
    public boolean isReady() {
        if (this.h == null) {
            this.h = a.l.f();
            if (this.h == null) {
                return false;
            }
        }
        return a.l.f(this.h);
    }

    public String getRewardName() {
        return !c() ? "" : this.i.n.d;
    }

    public int getRewardAmount() {
        if (c()) {
            return this.i.n.c;
        }
        return 0;
    }

    public int getViewsPerReward() {
        if (c()) {
            return this.i.n.f;
        }
        return 0;
    }

    public int getRemainingViewsUntilReward() {
        if (c()) {
            return this.i.n.f - this.i.s;
        }
        return 0;
    }

    public void show() {
        if (this.F) {
            l.d.b((Object) "Show attempt on out of date ad object. Please instantiate a new ad object for each ad attempt.");
            return;
        }
        a.as = 0;
        if (!isReady()) {
            this.g = a.as;
            new 1(a.l);
            this.f = 2;
            if (this.z != null) {
                this.z.onAdColonyAdAttemptFinished(this);
            }
            this.z = null;
            this.F = true;
            return;
        }
        this.g = a.as;
        if (a.F) {
            new 2(a.l);
            a.F = false;
            c();
            a.Y = this;
            a.l.a(this);
            if (!this.D) {
                this.F = true;
                c(true);
            } else {
                a("Confirmation");
            }
        }
    }

    class 1 extends j {
        1(d dVar) {
            super(dVar);
        }

        @Override
        void a() {
            if (AdColonyV4VCAd.this.h != null) {
                this.q.d.a(AdColonyV4VCAd.this.h, AdColonyV4VCAd.this);
            }
        }
    }

    class 2 extends j {
        2(d dVar) {
            super(dVar);
        }

        @Override
        void a() {
            this.q.d.a(AdColonyV4VCAd.this.h, AdColonyV4VCAd.this);
        }
    }

    void c(boolean z) {
        if (z) {
            if (a.l.b(this)) {
                a.o = false;
                if (this.z != null) {
                    this.z.onAdColonyAdStarted(this);
                }
                this.f = 4;
            } else {
                this.f = 3;
            }
        } else {
            this.f = 1;
        }
        if (this.f != 4) {
            a.F = true;
            if (this.z != null) {
                this.z.onAdColonyAdAttemptFinished(this);
            }
            this.z = null;
        }
    }

    @Override
    void a() {
        if (this.f == 4 && this.E) {
            a("Result");
        }
        if (this.z != null && !this.w) {
            this.z.onAdColonyAdAttemptFinished(this);
            this.z = null;
        }
        if ((!a.D && !AdColonyBrowser.B) || this.x) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= a.at.size()) {
                    break;
                }
                ((Bitmap) a.at.get(i2)).recycle();
                i = i2 + 1;
            }
            a.at.clear();
        }
        a.Z = null;
        this.w = true;
        if (!this.E || this.x) {
            a.F = true;
        }
        System.gc();
    }

    void a(String str) {
        String str2 = ("" + getRewardAmount()) + " " + getRewardName();
        if (!str.equals("Confirmation")) {
            a.X = new ac(str2, this);
        } else {
            a.X = new ab(str2, this);
        }
    }
}
