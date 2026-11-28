package com.fyber.ads.videos;

public interface u {

    public enum a {
        STARTED,
        CLOSE_FINISHED,
        CLOSE_ABORTED,
        PENDING_CLOSE,
        ERROR
    }

    void didChangeStatus(a aVar);

    void didReceiveOffers(boolean z);
}
