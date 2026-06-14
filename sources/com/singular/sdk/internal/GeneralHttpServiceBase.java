package com.singular.sdk.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class GeneralHttpServiceBase {
    private String baseUrl;

    public interface CompletionHandler {
        void onFailure(String str);

        void onSuccess(String str, int i10);
    }

    private GeneralHttpServiceBase() {
    }

    protected String getBaseUrl() {
        return this.baseUrl;
    }

    public abstract void sendRequest(String str, Map<String, String> map, Map<String, String> map2, CompletionHandler completionHandler);

    public GeneralHttpServiceBase(String str) {
        this.baseUrl = str;
    }
}
