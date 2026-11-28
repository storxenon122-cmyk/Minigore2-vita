package com.chartboost.sdk.impl;

import java.io.IOException;

public class av extends RuntimeException {
    public av(String str) {
        super(str);
    }

    public av(IOException iOException) {
        super(iOException);
    }
}
