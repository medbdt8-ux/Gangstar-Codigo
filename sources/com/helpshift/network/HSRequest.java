package com.helpshift.network;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class HSRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f31016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f31018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f31019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f31020e;

    enum Method {
        POST,
        GET,
        PUT
    }

    public HSRequest(Method method, String str, Map<String, String> map, String str2, int i10) {
        this.f31016a = method;
        this.f31017b = str;
        this.f31018c = map;
        this.f31019d = str2;
        this.f31020e = i10;
    }

    public String getBody() {
        return this.f31019d;
    }

    public Map<String, String> getHeaders() {
        return this.f31018c;
    }

    public Method getMethod() {
        return this.f31016a;
    }

    public int getTimeout() {
        return this.f31020e;
    }

    public String getUrl() {
        return this.f31017b;
    }
}
