package com.iab.omid.library.jungroup.adsession;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f33308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f33309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33310c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f33311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f33312e;

    public c(f fVar, i iVar, j jVar, j jVar2) {
        this.f33311d = fVar;
        this.f33312e = iVar;
        this.f33308a = jVar;
        this.f33309b = jVar2;
    }

    public static c a(f fVar, i iVar, j jVar, j jVar2) {
        if (jVar == j.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        if (fVar == f.DEFINED_BY_JAVASCRIPT && jVar == j.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (iVar == i.DEFINED_BY_JAVASCRIPT && jVar == j.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        return new c(fVar, iVar, jVar, jVar2);
    }
}
