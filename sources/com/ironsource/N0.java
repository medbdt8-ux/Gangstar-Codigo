package com.ironsource;

/* JADX INFO: loaded from: classes7.dex */
public class N0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35358e = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f35359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f35360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f35361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f35362d;

    public enum a {
        MANUAL,
        MANUAL_WITH_AUTOMATIC_RELOAD,
        MANUAL_WITH_LOAD_ON_SHOW,
        AUTOMATIC_LOAD_AFTER_CLOSE,
        AUTOMATIC_LOAD_WHILE_SHOW
    }

    public N0(a aVar, long j10, long j11, long j12) {
        this.f35359a = aVar;
        this.f35360b = j10;
        this.f35361c = j11;
        this.f35362d = j12;
    }

    public a a() {
        return this.f35359a;
    }

    public long b() {
        return this.f35362d;
    }

    public long c() {
        return this.f35361c;
    }

    public long d() {
        return this.f35360b;
    }

    public boolean e() {
        a aVar = this.f35359a;
        return aVar == a.AUTOMATIC_LOAD_AFTER_CLOSE || aVar == a.AUTOMATIC_LOAD_WHILE_SHOW;
    }

    public boolean f() {
        a aVar = this.f35359a;
        return aVar == a.MANUAL || aVar == a.MANUAL_WITH_AUTOMATIC_RELOAD || aVar == a.MANUAL_WITH_LOAD_ON_SHOW;
    }
}
