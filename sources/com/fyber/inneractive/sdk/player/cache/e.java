package com.fyber.inneractive.sdk.player.cache;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f16376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f16378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f16379e;

    public e(g gVar, String str) {
        this.f16379e = gVar;
        this.f16375a = str;
        this.f16376b = new long[gVar.f16388g];
    }

    public final File a(int i10) {
        return new File(this.f16379e.f16382a, this.f16375a + "." + i10);
    }

    public final File b(int i10) {
        return new File(this.f16379e.f16382a, this.f16375a + "." + i10 + ".tmp");
    }
}
