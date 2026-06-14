package com.ironsource;

/* JADX INFO: loaded from: classes7.dex */
public class O0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35486e = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f35487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f35488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f35489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f35490d;

    public enum a {
        MANUAL,
        MANUAL_WITH_AUTOMATIC_RELOAD,
        AUTOMATIC_LOAD_AFTER_CLOSE,
        AUTOMATIC_LOAD_WHILE_SHOW
    }

    public O0(a aVar, long j10, long j11, long j12) {
        this.f35487a = aVar;
        this.f35488b = j10;
        this.f35489c = j11;
        this.f35490d = j12;
    }

    public a a() {
        return this.f35487a;
    }

    public long b() {
        return this.f35490d;
    }

    public long c() {
        return this.f35489c;
    }

    public long d() {
        return this.f35488b;
    }

    public boolean e() {
        a aVar = this.f35487a;
        return aVar == a.AUTOMATIC_LOAD_AFTER_CLOSE || aVar == a.AUTOMATIC_LOAD_WHILE_SHOW;
    }

    public boolean f() {
        a aVar = this.f35487a;
        return aVar == a.MANUAL || aVar == a.MANUAL_WITH_AUTOMATIC_RELOAD;
    }
}
