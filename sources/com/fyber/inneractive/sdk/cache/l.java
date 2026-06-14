package com.fyber.inneractive.sdk.cache;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15162b;

    public l(String str) {
        this.f15161a = str;
        this.f15162b = String.format("template_%d.html", Integer.valueOf(str.hashCode()));
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final Object a(String str) {
        return str;
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final String b() {
        return this.f15162b;
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final String c() {
        return this.f15162b;
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final boolean d() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final String a() {
        return this.f15161a;
    }
}
