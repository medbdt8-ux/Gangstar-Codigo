package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public interface TJActionRequest {
    void cancelled();

    void completed();

    String getRequestId();

    String getToken();
}
