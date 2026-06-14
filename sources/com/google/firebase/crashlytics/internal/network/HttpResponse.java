package com.google.firebase.crashlytics.internal.network;

/* JADX INFO: loaded from: classes5.dex */
public class HttpResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29463b;

    public HttpResponse(int i10, String str) {
        this.f29462a = i10;
        this.f29463b = str;
    }

    public String body() {
        return this.f29463b;
    }

    public int code() {
        return this.f29462a;
    }
}
