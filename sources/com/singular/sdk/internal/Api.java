package com.singular.sdk.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public interface Api {

    public interface OnApiCallback {
        boolean handle(SingularInstance singularInstance, int i10, String str);
    }

    OnApiCallback getOnApiCallback();

    String getPath();

    long getTimestamp();

    String getType();

    boolean makeRequest(SingularInstance singularInstance) throws IOException;

    String toJsonAsString();
}
