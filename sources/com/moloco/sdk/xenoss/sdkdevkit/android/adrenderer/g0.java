package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import androidx.compose.ui.graphics.Color;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f49659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f49661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f49662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f49663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f49664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final oc.p f49665h;

    public g0() {
        this(false, null, 0, 0, 0, false, false, null, 255, null);
    }

    public final boolean a() {
        return this.f49664g;
    }

    public final boolean b() {
        return this.f49663f;
    }

    public final int c() {
        return this.f49661d;
    }

    public final int d() {
        return this.f49662e;
    }

    @Nullable
    public final Boolean e() {
        return this.f49659b;
    }

    public final int f() {
        return this.f49660c;
    }

    public final boolean g() {
        return this.f49658a;
    }

    @NotNull
    public final oc.p h() {
        return this.f49665h;
    }

    public g0(boolean z10, @Nullable Boolean bool, int i10, int i11, int i12, boolean z11, boolean z12, @NotNull oc.p VastRenderer) {
        Intrinsics.checkNotNullParameter(VastRenderer, "VastRenderer");
        this.f49658a = z10;
        this.f49659b = bool;
        this.f49660c = i10;
        this.f49661d = i11;
        this.f49662e = i12;
        this.f49663f = z11;
        this.f49664g = z12;
        this.f49665h = VastRenderer;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ g0(boolean z10, Boolean bool, int i10, int i11, int i12, boolean z11, boolean z12, oc.p pVar, int i13, kotlin.jvm.internal.l lVar) {
        oc.p pVarA;
        boolean z13 = (i13 & 1) != 0 ? true : z10;
        Boolean bool2 = (i13 & 2) != 0 ? null : bool;
        int i14 = (i13 & 4) != 0 ? 5 : i10;
        int i15 = (i13 & 8) != 0 ? 5 : i11;
        int i16 = (i13 & 16) == 0 ? i12 : 5;
        boolean z14 = (i13 & 32) != 0 ? false : z11;
        boolean z15 = (i13 & 64) == 0 ? z12 : false;
        if ((i13 & 128) != 0) {
            pVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n.a((1023 & 1) != 0 ? Color.Companion.m1857getBlack0d7_KjU() : 0L, (1023 & 2) != 0 ? n.h.f52103a : null, (1023 & 4) != 0 ? n.i.f52104a : null, (1023 & 8) != 0 ? n.j.f52105a : null, (1023 & 16) != 0 ? n.k.f52106a : null, (1023 & 32) != 0 ? null : null, (1023 & 64) != 0 ? n.l.f52107a : null, (1023 & 128) != 0 ? n.m.f52108a : null, (1023 & 256) != 0 ? n.C0713n.f52109a : null, (1023 & 512) != 0 ? a.h.f49611a.j() : null);
        } else {
            pVarA = pVar;
        }
        this(z13, bool2, i14, i15, i16, z14, z15, pVarA);
    }
}
