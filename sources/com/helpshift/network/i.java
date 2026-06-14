package com.helpshift.network;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f31055c;

    public i(int i10, String str, Map<String, List<String>> map) {
        this.f31053a = i10;
        this.f31054b = str;
        this.f31055c = map;
    }

    public Map<String, List<String>> getHeaders() {
        return this.f31055c;
    }

    public String getResponseString() {
        return this.f31054b;
    }

    public int getStatus() {
        return this.f31053a;
    }

    public boolean isNetworkCallSuccess() {
        int i10 = this.f31053a;
        return i10 >= 200 && i10 < 300;
    }
}
