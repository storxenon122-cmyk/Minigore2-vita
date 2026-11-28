package com.fyber.utils;

import android.content.Intent;
import com.fyber.ads.AdFormat;
import com.fyber.requesters.RequestCallback;
import com.fyber.requesters.RequestError;
import com.fyber.requesters.Requester;

public abstract class AdRequesterCallback implements RequestCallback {
    protected Requester a;

    public AdRequesterCallback(Requester requester) {
        this.a = requester;
    }

    @Override
    public void onAdAvailable(Intent intent) {
    }

    @Override
    public void onAdNotAvailable(AdFormat adFormat) {
    }

    @Override
    public void onRequestError(RequestError requestError) {
    }
}
