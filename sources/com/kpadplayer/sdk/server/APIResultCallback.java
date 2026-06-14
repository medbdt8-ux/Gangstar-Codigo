package com.kpadplayer.sdk.server;

/* JADX INFO: loaded from: classes7.dex */
public interface APIResultCallback<T> {
    void onFailed(int i10);

    void onServerResult(ResultData<?> resultData);
}
