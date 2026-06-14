package com.mbridge.msdk.click.entity;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f40361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f40362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f40363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f40364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f40366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f40367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f40368h;

    public String a() {
        return "statusCode=" + this.f40366f + ", location=" + this.f40361a + ", contentType=" + this.f40362b + ", contentLength=" + this.f40365e + ", contentEncoding=" + this.f40363c + ", referer=" + this.f40364d;
    }

    @NonNull
    public String toString() {
        return "ClickResponseHeader{location='" + this.f40361a + "', contentType='" + this.f40362b + "', contentEncoding='" + this.f40363c + "', referer='" + this.f40364d + "', contentLength=" + this.f40365e + ", statusCode=" + this.f40366f + ", url='" + this.f40367g + "', exception='" + this.f40368h + "'}";
    }
}
