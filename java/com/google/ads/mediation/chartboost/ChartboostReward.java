package com.google.ads.mediation.chartboost;

import com.google.android.gms.ads.reward.RewardItem;

public class ChartboostReward implements RewardItem {
    private final int mAmount;

    public ChartboostReward(int amount) {
        this.mAmount = amount;
    }

    @Override
    public String getType() {
        return "";
    }

    @Override
    public int getAmount() {
        return this.mAmount;
    }
}
