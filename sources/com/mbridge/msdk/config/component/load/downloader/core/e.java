package com.mbridge.msdk.config.component.load.downloader.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class e<T> implements p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f40846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.mbridge.msdk.config.component.load.downloader.b<T> f40847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.mbridge.msdk.config.component.load.downloader.c f40848c = com.mbridge.msdk.config.component.load.downloader.c.MEDIUM;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.mbridge.msdk.config.component.load.downloader.h f40849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Map<String, String> f40850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    HashMap<String, List<String>> f40851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f40852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f40853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f40854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f40855j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f40856k;

    public e(com.mbridge.msdk.config.component.load.downloader.b<T> bVar) {
        this.f40847b = bVar;
    }

    public e<T> a(long j10) {
        this.f40846a = j10;
        return this;
    }

    public e<T> b(long j10) {
        this.f40852g = j10;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public d<T> build() {
        return d.a(this);
    }

    public p<T> c(long j10) {
        this.f40856k = j10;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public p<T> withTimeout(long j10) {
        this.f40854i = j10;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e<T> withHttpRetryCounter(int i10) {
        this.f40853h = i10;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public p<T> a(com.mbridge.msdk.config.component.load.downloader.h hVar) {
        this.f40849d = hVar;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public p<T> a(com.mbridge.msdk.config.component.load.downloader.c cVar) {
        this.f40848c = cVar;
        return this;
    }
}
