package com.kpadplayer.general.cache;

/* JADX INFO: loaded from: classes7.dex */
public interface DataRequestResult<T> {
    void onError(String str);

    void onResult(T t10);
}
