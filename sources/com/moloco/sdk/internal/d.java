package com.moloco.sdk.internal;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import com.moloco.sdk.R$drawable;
import com.moloco.sdk.internal.ortb.model.A;
import com.moloco.sdk.internal.ortb.model.C3834a;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.f f47971a = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.r
        @Override // oc.a
        public final Object invoke() {
            return d.c();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f47972b = Color.Companion.m1868getWhite0d7_KjU();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f47973c = u.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f47974d;

    public static final class a implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.z f47975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.i f47976b;

        public a(com.moloco.sdk.internal.ortb.model.z zVar, com.moloco.sdk.internal.ortb.model.i iVar) {
            this.f47975a = zVar;
            this.f47976b = iVar;
        }

        @Composable
        public final oc.b a(Composer composer, int i10) {
            composer.startReplaceableGroup(-1299178940);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1299178940, i10, -1, "com.moloco.sdk.internal.determineSkipCloseBehaviorFromDec.<anonymous> (AggregatedOptions.kt:182)");
            }
            float fM4065constructorimpl = Dp.m4065constructorimpl(this.f47975a.d());
            long jM4087DpSizeYgX7TsA = DpKt.m4087DpSizeYgX7TsA(fM4065constructorimpl, fM4065constructorimpl);
            Alignment alignmentA = d.a(this.f47975a.j(), this.f47975a.n());
            PaddingValues paddingValuesM451PaddingValues0680j_4 = PaddingKt.m451PaddingValues0680j_4(Dp.m4065constructorimpl(this.f47975a.l()));
            long jH = this.f47975a.h();
            long sp = TextUnitKt.getSp(this.f47975a.d());
            TextUnitKt.m4259checkArithmeticR2X_6o(sp);
            long jPack = TextUnitKt.pack(TextUnit.m4244getRawTypeimpl(sp), TextUnit.m4246getValueimpl(sp) / 2);
            long jM4168timesGh9hcWk = DpSize.m4168timesGh9hcWk(jM4087DpSizeYgX7TsA, 0.4f);
            Color colorB = this.f47975a.b();
            oc.b bVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.g.a(alignmentA, paddingValuesM451PaddingValues0680j_4, jH, jM4087DpSizeYgX7TsA, jPack, d.b(jM4168timesGh9hcWk, colorB != null ? colorB.m1841unboximpl() : d.f47972b, composer, 0), null, this.f47976b, composer, 0, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return bVarA;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    public static final class b implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f47977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.z f47978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.i f47979c;

        public b(boolean z10, com.moloco.sdk.internal.ortb.model.z zVar, com.moloco.sdk.internal.ortb.model.i iVar) {
            this.f47977a = z10;
            this.f47978b = zVar;
            this.f47979c = iVar;
        }

        @Composable
        public final oc.b a(Composer composer, int i10) {
            oc.b bVarA;
            composer.startReplaceableGroup(2061132145);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2061132145, i10, -1, "com.moloco.sdk.internal.toCloseButton.<anonymous> (AggregatedOptions.kt:200)");
            }
            if (this.f47977a) {
                bVarA = null;
            } else {
                float fM4065constructorimpl = Dp.m4065constructorimpl(this.f47978b.d());
                long jM4087DpSizeYgX7TsA = DpKt.m4087DpSizeYgX7TsA(fM4065constructorimpl, fM4065constructorimpl);
                Alignment alignmentA = d.a(this.f47978b.j(), this.f47978b.n());
                PaddingValues paddingValuesM451PaddingValues0680j_4 = PaddingKt.m451PaddingValues0680j_4(Dp.m4065constructorimpl(this.f47978b.l()));
                long jH = this.f47978b.h();
                long sp = TextUnitKt.getSp(this.f47978b.d());
                TextUnitKt.m4259checkArithmeticR2X_6o(sp);
                long jPack = TextUnitKt.pack(TextUnit.m4244getRawTypeimpl(sp), TextUnit.m4246getValueimpl(sp) / 2);
                Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.f47620f, composer, 0);
                long jM4168timesGh9hcWk = DpSize.m4168timesGh9hcWk(jM4087DpSizeYgX7TsA, 0.45f);
                Color colorB = this.f47978b.b();
                bVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q.a(alignmentA, paddingValuesM451PaddingValues0680j_4, jH, jM4087DpSizeYgX7TsA, jPack, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q.a(painterPainterResource, jM4168timesGh9hcWk, null, colorB != null ? colorB.m1841unboximpl() : d.f47972b, composer, 0, 4), null, this.f47979c, composer, 0, 64);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return bVarA;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    public static final class c implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.v f47980a;

        public c(com.moloco.sdk.internal.ortb.model.v vVar) {
            this.f47980a = vVar;
        }

        @Composable
        public final oc.u a(Composer composer, int i10) {
            long jM4087DpSizeYgX7TsA;
            composer.startReplaceableGroup(1012987991);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1012987991, i10, -1, "com.moloco.sdk.internal.toVastOptions.<anonymous> (AggregatedOptions.kt:77)");
            }
            if (this.f47980a.k().d() != null) {
                float fM4065constructorimpl = Dp.m4065constructorimpl(r1.m8271unboximpl());
                jM4087DpSizeYgX7TsA = DpKt.m4087DpSizeYgX7TsA(fM4065constructorimpl, fM4065constructorimpl);
            } else {
                jM4087DpSizeYgX7TsA = d.f47974d;
            }
            Alignment alignmentA = d.a(this.f47980a.k().h(), this.f47980a.k().n());
            PaddingValues paddingValuesM451PaddingValues0680j_4 = PaddingKt.m451PaddingValues0680j_4(Dp.m4065constructorimpl(this.f47980a.k().l()));
            long jM4168timesGh9hcWk = DpSize.m4168timesGh9hcWk(jM4087DpSizeYgX7TsA, 0.6f);
            long jF = this.f47980a.k().f();
            Color colorB = this.f47980a.k().b();
            oc.u uVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n.a(jM4087DpSizeYgX7TsA, jM4168timesGh9hcWk, null, colorB != null ? colorB.m1841unboximpl() : d.f47972b, alignmentA, paddingValuesM451PaddingValues0680j_4, jF, PainterResources_androidKt.painterResource(R$drawable.f47626l, composer, 0), PainterResources_androidKt.painterResource(R$drawable.f47627m, composer, 0), null, composer, 0, 516);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return uVarA;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$d, reason: collision with other inner class name */
    public static final class C0591d implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.v f47981a;

        public C0591d(com.moloco.sdk.internal.ortb.model.v vVar) {
            this.f47981a = vVar;
        }

        @Composable
        public final oc.b a(Composer composer, int i10) {
            oc.b bVarA;
            composer.startReplaceableGroup(-168563086);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-168563086, i10, -1, "com.moloco.sdk.internal.toVastOptions.<anonymous> (AggregatedOptions.kt:92)");
            }
            com.moloco.sdk.internal.ortb.model.z zVarO = this.f47981a.o();
            if (zVarO == null) {
                bVarA = null;
            } else {
                com.moloco.sdk.internal.ortb.model.v vVar = this.f47981a;
                float fM4065constructorimpl = Dp.m4065constructorimpl(zVarO.d());
                long jM4087DpSizeYgX7TsA = DpKt.m4087DpSizeYgX7TsA(fM4065constructorimpl, fM4065constructorimpl);
                Alignment alignmentA = d.a(zVarO.j(), zVarO.n());
                PaddingValues paddingValuesM451PaddingValues0680j_4 = PaddingKt.m451PaddingValues0680j_4(Dp.m4065constructorimpl(zVarO.l()));
                long jH = zVarO.h();
                long sp = TextUnitKt.getSp(zVarO.d());
                TextUnitKt.m4259checkArithmeticR2X_6o(sp);
                long jPack = TextUnitKt.pack(TextUnit.m4244getRawTypeimpl(sp), TextUnit.m4246getValueimpl(sp) / 2);
                long jM4168timesGh9hcWk = DpSize.m4168timesGh9hcWk(jM4087DpSizeYgX7TsA, 0.4f);
                Color colorB = zVarO.b();
                bVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.g.a(alignmentA, paddingValuesM451PaddingValues0680j_4, jH, jM4087DpSizeYgX7TsA, jPack, d.b(jM4168timesGh9hcWk, colorB != null ? colorB.m1841unboximpl() : d.f47972b, composer, 0), null, vVar.e(), composer, 0, 64);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return bVarA;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    public static final class e implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f47982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.v f47983b;

        public e(boolean z10, com.moloco.sdk.internal.ortb.model.v vVar) {
            this.f47982a = z10;
            this.f47983b = vVar;
        }

        @Composable
        public final oc.u a(Composer composer, int i10) {
            oc.u uVarA;
            com.moloco.sdk.internal.ortb.model.g gVarG;
            composer.startReplaceableGroup(616016756);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(616016756, i10, -1, "com.moloco.sdk.internal.toVastOptions.<anonymous> (AggregatedOptions.kt:110)");
            }
            if (this.f47982a || (gVarG = this.f47983b.g()) == null) {
                uVarA = null;
            } else {
                Alignment alignmentA = d.a(gVarG.f(), gVarG.n());
                PaddingValues paddingValuesM451PaddingValues0680j_4 = PaddingKt.m451PaddingValues0680j_4(Dp.m4065constructorimpl(gVarG.j()));
                String strL = gVarG.l();
                long jD = gVarG.d();
                Color colorB = gVarG.b();
                uVarA = u.a(alignmentA, paddingValuesM451PaddingValues0680j_4, strL, jD, colorB != null ? colorB.m1841unboximpl() : u.a(), gVarG.h(), composer, 0, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return uVarA;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    public static final class f implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f47984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.v f47985b;

        public f(boolean z10, com.moloco.sdk.internal.ortb.model.v vVar) {
            this.f47984a = z10;
            this.f47985b = vVar;
        }

        @Composable
        public final oc.s a(Composer composer, int i10) {
            com.moloco.sdk.internal.ortb.model.w wVarM;
            composer.startReplaceableGroup(962638324);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(962638324, i10, -1, "com.moloco.sdk.internal.toVastOptions.<anonymous> (AggregatedOptions.kt:128)");
            }
            oc.s sVarA = (this.f47984a || (wVarM = this.f47985b.m()) == null) ? null : com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n.a(d.a(wVarM.d(), wVarM.h()), PaddingKt.m451PaddingValues0680j_4(Dp.m4065constructorimpl(wVarM.f())), wVarM.b(), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return sVarA;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    public static final class g implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.v f47986a;

        public g(com.moloco.sdk.internal.ortb.model.v vVar) {
            this.f47986a = vVar;
        }

        @Composable
        public final oc.t a(Composer composer, int i10) {
            composer.startReplaceableGroup(524680050);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(524680050, i10, -1, "com.moloco.sdk.internal.toVastOptions.<anonymous> (AggregatedOptions.kt:142)");
            }
            A aQ = this.f47986a.q();
            composer.startReplaceableGroup(-1135751215);
            oc.t tVarA = aQ == null ? null : com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h.a(d.a(aQ.b(), aQ.f()), PaddingKt.m451PaddingValues0680j_4(Dp.m4065constructorimpl(aQ.d())), composer, 0, 0);
            composer.endReplaceableGroup();
            if (tVarA == null) {
                tVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h.a(null, null, composer, 0, 3);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return tVarA;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    static {
        float f10 = 30;
        f47974d = DpKt.m4087DpSizeYgX7TsA(Dp.m4065constructorimpl(f10), Dp.m4065constructorimpl(f10));
    }

    @NotNull
    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t b(@NotNull com.moloco.sdk.internal.ortb.model.v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "<this>");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVarA = a(vVar, false);
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t(b(vVar, false), qVarA, qVarA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final com.moloco.sdk.internal.ortb.model.v c() {
        long j10 = f47973c;
        int iM8266constructorimpl = UInt.m8266constructorimpl(30);
        com.moloco.sdk.internal.ortb.model.r rVar = com.moloco.sdk.internal.ortb.model.r.f48350e;
        com.moloco.sdk.internal.ortb.model.B b10 = com.moloco.sdk.internal.ortb.model.B.f48223b;
        kotlin.jvm.internal.l lVar = null;
        Color color = null;
        com.moloco.sdk.internal.ortb.model.z zVar = new com.moloco.sdk.internal.ortb.model.z(5, 10, iM8266constructorimpl, rVar, b10, j10, color, 64, lVar);
        com.moloco.sdk.internal.ortb.model.w wVar = new com.moloco.sdk.internal.ortb.model.w(0, com.moloco.sdk.internal.ortb.model.r.f48349c, com.moloco.sdk.internal.ortb.model.B.f48225e, j10, null);
        int i10 = 10;
        UInt uInt = null;
        Object[] objArr = 0 == true ? 1 : 0;
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        com.moloco.sdk.internal.ortb.model.g gVar = null;
        boolean z12 = true;
        com.moloco.sdk.internal.ortb.model.j jVar = null;
        Object[] objArr2 = 0 == true ? 1 : 0;
        return new com.moloco.sdk.internal.ortb.model.v(zVar, zVar, wVar, new com.moloco.sdk.internal.ortb.model.u((boolean) objArr, i10, com.moloco.sdk.internal.ortb.model.r.f48348b, b10, j10, uInt, color, 96, lVar), gVar, z12, new C3834a(z10, z11, str, 6, (kotlin.jvm.internal.l) null), (A) (0 == true ? 1 : 0), jVar, (com.moloco.sdk.internal.ortb.model.i) objArr2, RendererCapabilities.MODE_SUPPORT_MASK, (kotlin.jvm.internal.l) null);
    }

    public static final com.moloco.sdk.internal.ortb.model.v f() {
        return (com.moloco.sdk.internal.ortb.model.v) f47971a.getValue();
    }

    @NotNull
    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t a(@NotNull com.moloco.sdk.internal.ortb.model.v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "<this>");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVarA = a(vVar, true);
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t(b(vVar, true), qVarA, qVarA);
    }

    @NotNull
    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t b() {
        return b(f());
    }

    @NotNull
    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t a() {
        return a(f());
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g0 b(com.moloco.sdk.internal.ortb.model.v vVar, boolean z10) {
        com.moloco.sdk.internal.ortb.model.p pVarC;
        UInt uIntA;
        boolean zJ = vVar.k().j();
        Boolean bool = vVar.o() == null ? null : Boolean.TRUE;
        com.moloco.sdk.internal.ortb.model.z zVarO = vVar.o();
        int iF = zVarO != null ? zVarO.f() : 0;
        C3834a c3834aA = vVar.a();
        boolean z11 = c3834aA != null && c3834aA.a() && vVar.a().e();
        C3834a c3834aA2 = vVar.a();
        boolean z12 = c3834aA2 != null && c3834aA2.a();
        int iF2 = vVar.c().f();
        com.moloco.sdk.internal.ortb.model.j jVarI = vVar.i();
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g0(zJ, bool, iF, iF2, (jVarI == null || (pVarC = jVarI.c()) == null || (uIntA = pVarC.a()) == null) ? 0 : uIntA.m8271unboximpl(), z11, z12, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n.a((1023 & 1) != 0 ? Color.Companion.m1857getBlack0d7_KjU() : 0L, (1023 & 2) != 0 ? n.h.f52103a : new c(vVar), (1023 & 4) != 0 ? n.i.f52104a : a(vVar.c(), z10, vVar.e()), (1023 & 8) != 0 ? n.j.f52105a : new C0591d(vVar), (1023 & 16) != 0 ? n.k.f52106a : new e(z10, vVar), (1023 & 32) != 0 ? null : p.a(vVar.s()), (1023 & 64) != 0 ? n.l.f52107a : new f(z10, vVar), (1023 & 128) != 0 ? n.m.f52108a : new g(vVar), (1023 & 256) != 0 ? n.C0713n.f52109a : null, (1023 & 512) != 0 ? a.h.f49611a.j() : null));
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q a(com.moloco.sdk.internal.ortb.model.v vVar, boolean z10) {
        com.moloco.sdk.internal.ortb.model.p pVarC;
        UInt uIntA;
        int iF = vVar.c().f();
        oc.w wVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b.a(0L, a(z10, vVar.c(), vVar.i(), vVar.e()), 1, null);
        com.moloco.sdk.internal.ortb.model.j jVarI = vVar.i();
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q(iF, wVarA, (jVarI == null || (pVarC = jVarI.c()) == null || (uIntA = pVarC.a()) == null) ? 0 : uIntA.m8271unboximpl(), a(vVar.c(), z10, null, 2, null));
    }

    @NotNull
    public static final oc.p a(boolean z10, @NotNull com.moloco.sdk.internal.ortb.model.z close, @Nullable com.moloco.sdk.internal.ortb.model.j jVar, @Nullable com.moloco.sdk.internal.ortb.model.i iVar) {
        Intrinsics.checkNotNullParameter(close, "close");
        if (jVar == null) {
            return a(close, z10, iVar);
        }
        return new a(close, iVar);
    }

    public static final oc.p a(com.moloco.sdk.internal.ortb.model.z zVar, boolean z10, com.moloco.sdk.internal.ortb.model.i iVar) {
        return new b(z10, zVar, iVar);
    }

    public static /* synthetic */ oc.p a(com.moloco.sdk.internal.ortb.model.z zVar, boolean z10, com.moloco.sdk.internal.ortb.model.i iVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = null;
        }
        return a(zVar, z10, iVar);
    }

    @NotNull
    public static final Alignment a(@NotNull com.moloco.sdk.internal.ortb.model.r horizontalAlignment, @NotNull com.moloco.sdk.internal.ortb.model.B verticalAlignment) {
        Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        com.moloco.sdk.internal.ortb.model.B b10 = com.moloco.sdk.internal.ortb.model.B.f48223b;
        if (verticalAlignment == b10 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48348b || horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48351f)) {
            return Alignment.Companion.getTopStart();
        }
        if (verticalAlignment == b10 && horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48349c) {
            return Alignment.Companion.getTopCenter();
        }
        if (verticalAlignment == b10 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48350e || horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48352g)) {
            return Alignment.Companion.getTopEnd();
        }
        com.moloco.sdk.internal.ortb.model.B b11 = com.moloco.sdk.internal.ortb.model.B.f48224c;
        if (verticalAlignment == b11 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48348b || horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48351f)) {
            return Alignment.Companion.getCenterStart();
        }
        if (verticalAlignment == b11 && horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48349c) {
            return Alignment.Companion.getCenter();
        }
        if (verticalAlignment == b11 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48350e || horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48352g)) {
            return Alignment.Companion.getCenterEnd();
        }
        com.moloco.sdk.internal.ortb.model.B b12 = com.moloco.sdk.internal.ortb.model.B.f48225e;
        return (verticalAlignment == b12 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48348b || horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48351f)) ? Alignment.Companion.getBottomStart() : (verticalAlignment == b12 && horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48349c) ? Alignment.Companion.getBottomCenter() : (verticalAlignment == b12 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48350e || horizontalAlignment == com.moloco.sdk.internal.ortb.model.r.f48352g)) ? Alignment.Companion.getBottomEnd() : Alignment.Companion.getTopStart();
    }

    @Composable
    public static final o0 b(long j10, long j11, Composer composer, int i10) {
        composer.startReplaceableGroup(-868162195);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-868162195, i10, -1, "com.moloco.sdk.internal.defaultMolocoSkipAfterCountdownButtonPart (AggregatedOptions.kt:159)");
        }
        o0 o0VarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.g.a(PainterResources_androidKt.painterResource(R$drawable.f47621g, composer, 0), j10, null, j11, composer, ((i10 << 3) & 112) | ((i10 << 6) & 7168), 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return o0VarA;
    }
}
