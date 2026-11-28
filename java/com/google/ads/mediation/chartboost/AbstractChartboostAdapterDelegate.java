package com.google.ads.mediation.chartboost;

import com.chartboost.sdk.ChartboostDelegate;

public abstract class AbstractChartboostAdapterDelegate extends ChartboostDelegate {
    public abstract ChartboostParams getChartboostParams();
}
