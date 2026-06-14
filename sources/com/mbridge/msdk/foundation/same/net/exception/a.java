package com.mbridge.msdk.foundation.same.net.exception;

/* JADX INFO: loaded from: classes7.dex */
public class a extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f42554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.mbridge.msdk.foundation.same.net.toolbox.a f42555c;

    public a(int i10, com.mbridge.msdk.foundation.same.net.toolbox.a aVar) {
        this.f42553a = i10;
        this.f42555c = aVar;
    }

    public a(int i10, com.mbridge.msdk.foundation.same.net.toolbox.a aVar, String str) {
        this.f42553a = i10;
        this.f42555c = aVar;
        this.f42554b = str;
    }
}
