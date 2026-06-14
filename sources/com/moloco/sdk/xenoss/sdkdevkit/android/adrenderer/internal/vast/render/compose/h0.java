package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oc.a f52006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oc.a f52007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oc.a f52008c;

    public h0() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final oc.a a() {
        return this.f52007b;
    }

    @Nullable
    public final oc.a b() {
        return this.f52008c;
    }

    @Nullable
    public final oc.a c() {
        return this.f52006a;
    }

    public h0(@Nullable oc.a aVar, @Nullable oc.a aVar2, @Nullable oc.a aVar3) {
        this.f52006a = aVar;
        this.f52007b = aVar2;
        this.f52008c = aVar3;
    }

    public /* synthetic */ h0(oc.a aVar, oc.a aVar2, oc.a aVar3, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : aVar, (i10 & 2) != 0 ? null : aVar2, (i10 & 4) != 0 ? null : aVar3);
    }
}
