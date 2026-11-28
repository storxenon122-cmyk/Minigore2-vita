package com.jirbo.adcolony;

import com.google.android.gms.ads.reward.RewardItem;

public class AdColonyReward implements RewardItem {
    private final String a;
    private final int b;

    public AdColonyReward(String name, int amount) {
        this.a = name;
        this.b = amount;
    }

    @Override
    public int getAmount() {
        return this.b;
    }

    @Override
    public String getType() {
        return this.a;
    }
}
