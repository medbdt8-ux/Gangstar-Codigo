package com.fyber.inneractive.sdk.flow.storepromo.model;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f15887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15889c;

    public a(String str, b bVar) {
        this.f15888b = str;
        this.f15887a = bVar;
        this.f15889c = -1;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f15889c - ((a) obj).f15889c;
    }

    public a(String str, b bVar, int i10) {
        this.f15888b = str;
        this.f15887a = bVar;
        this.f15889c = i10;
    }
}
