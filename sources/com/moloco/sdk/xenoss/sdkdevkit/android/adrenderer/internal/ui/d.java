package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d {
    @Composable
    @NotNull
    public static final oc.b a(@NotNull Alignment alignment, @NotNull PaddingValues padding, long j10, long j11, long j12, @NotNull o0 afterCountdownButtonPart, @NotNull a.AbstractC0733a.c.EnumC0735a buttonType, @Nullable oc.a aVar, @Nullable com.moloco.sdk.internal.ortb.model.i iVar, @Nullable Composer composer, int i10) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(afterCountdownButtonPart, "afterCountdownButtonPart");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        composer.startReplaceableGroup(410719381);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(410719381, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.adCountdownButton (AdCountdownButton.kt:53)");
        }
        ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer, -563618292, true, new a(alignment, padding, buttonType, afterCountdownButtonPart, aVar, j10, j11, j12, iVar));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return composableLambda;
    }

    public static final class a implements oc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Alignment f50788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PaddingValues f50789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a.AbstractC0733a.c.EnumC0735a f50790c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ o0 f50791e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ oc.a f50792f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f50793g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ long f50794h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ long f50795i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.i f50796j;

        public a(Alignment alignment, PaddingValues paddingValues, a.AbstractC0733a.c.EnumC0735a enumC0735a, o0 o0Var, oc.a aVar, long j10, long j11, long j12, com.moloco.sdk.internal.ortb.model.i iVar) {
            this.f50788a = alignment;
            this.f50789b = paddingValues;
            this.f50790c = enumC0735a;
            this.f50791e = o0Var;
            this.f50792f = aVar;
            this.f50793g = j10;
            this.f50794h = j11;
            this.f50795i = j12;
            this.f50796j = iVar;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(BoxScope boxScope, boolean z10, boolean z11, oc.a onClick, oc.l onButtonRendered, boolean z12, int i10, int i11, Composer composer, int i12) {
            int i13;
            Intrinsics.checkNotNullParameter(boxScope, "<this>");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
            if ((i12 & 6) == 0) {
                i13 = (composer.changed(boxScope) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= composer.changed(z10) ? 32 : 16;
            }
            if ((i12 & RendererCapabilities.MODE_SUPPORT_MASK) == 0) {
                i13 |= composer.changed(z11) ? 256 : 128;
            }
            if ((i12 & 3072) == 0) {
                i13 |= composer.changed(onClick) ? 2048 : 1024;
            }
            if ((i12 & 24576) == 0) {
                i13 |= composer.changed(onButtonRendered) ? 16384 : 8192;
            }
            if ((i12 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i13 |= composer.changed(z12) ? 131072 : 65536;
            }
            if ((1572864 & i12) == 0) {
                i13 |= composer.changed(i10) ? 1048576 : 524288;
            }
            if ((i12 & 12582912) == 0) {
                i13 |= composer.changed(i11) ? 8388608 : 4194304;
            }
            if ((38347923 & i13) == 38347922 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-563618292, i13, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.adCountdownButton.<anonymous> (AdCountdownButton.kt:55)");
            }
            AnimatedVisibilityKt.AnimatedVisibility(z11, PaddingKt.padding(WindowInsetsPadding_androidKt.displayCutoutPadding(boxScope.align(Modifier.Companion, this.f50788a)), this.f50789b), (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.composableLambda(composer, 411500084, true, new C0677a(this.f50790c, onButtonRendered, z10, this.f50791e, z12, i10, i11, onClick, this.f50792f, this.f50793g, this.f50794h, this.f50795i, this.f50796j)), composer, ((i13 >> 6) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // oc.b
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
            a((BoxScope) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue(), (oc.a) obj4, (oc.l) obj5, ((Boolean) obj6).booleanValue(), ((UInt) obj7).m8271unboximpl(), ((UInt) obj8).m8271unboximpl(), (Composer) obj9, ((Number) obj10).intValue());
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.d$a$a, reason: collision with other inner class name */
        public static final class C0677a implements oc.q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ a.AbstractC0733a.c.EnumC0735a f50797a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ oc.l f50798b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ boolean f50799c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ o0 f50800e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ boolean f50801f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ int f50802g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ int f50803h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final /* synthetic */ oc.a f50804i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final /* synthetic */ oc.a f50805j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ long f50806k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ long f50807l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public final /* synthetic */ long f50808m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public final /* synthetic */ com.moloco.sdk.internal.ortb.model.i f50809n;

            public C0677a(a.AbstractC0733a.c.EnumC0735a enumC0735a, oc.l lVar, boolean z10, o0 o0Var, boolean z11, int i10, int i11, oc.a aVar, oc.a aVar2, long j10, long j11, long j12, com.moloco.sdk.internal.ortb.model.i iVar) {
                this.f50797a = enumC0735a;
                this.f50798b = lVar;
                this.f50799c = z10;
                this.f50800e = o0Var;
                this.f50801f = z11;
                this.f50802g = i10;
                this.f50803h = i11;
                this.f50804i = aVar;
                this.f50805j = aVar2;
                this.f50806k = j10;
                this.f50807l = j11;
                this.f50808m = j12;
                this.f50809n = iVar;
            }

            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @Composable
            public final void a(AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i10) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(411500084, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.adCountdownButton.<anonymous>.<anonymous> (AdCountdownButton.kt:62)");
                }
                w.a(Modifier.Companion, this.f50797a, this.f50798b, ComposableLambdaKt.composableLambda(composer, 1495696596, true, new C0678a(this.f50799c, this.f50800e, this.f50801f, this.f50802g, this.f50803h, this.f50804i, this.f50805j, this.f50806k, this.f50807l, this.f50808m, this.f50809n)), composer, 3078, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.d$a$a$a, reason: collision with other inner class name */
            public static final class C0678a implements oc.q {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f50810a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ o0 f50811b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f50812c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f50813e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f50814f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ oc.a f50815g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ oc.a f50816h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ long f50817i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ long f50818j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ long f50819k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ com.moloco.sdk.internal.ortb.model.i f50820l;

                public C0678a(boolean z10, o0 o0Var, boolean z11, int i10, int i11, oc.a aVar, oc.a aVar2, long j10, long j11, long j12, com.moloco.sdk.internal.ortb.model.i iVar) {
                    this.f50810a = z10;
                    this.f50811b = o0Var;
                    this.f50812c = z11;
                    this.f50813e = i10;
                    this.f50814f = i11;
                    this.f50815g = aVar;
                    this.f50816h = aVar2;
                    this.f50817i = j10;
                    this.f50818j = j11;
                    this.f50819k = j12;
                    this.f50820l = iVar;
                }

                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                @Composable
                public final void a(Modifier modifier, Composer composer, int i10) {
                    int i11;
                    Intrinsics.checkNotNullParameter(modifier, "modifier");
                    if ((i10 & 6) == 0) {
                        i11 = i10 | (composer.changed(modifier) ? 4 : 2);
                    } else {
                        i11 = i10;
                    }
                    if ((i11 & 19) == 18 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1495696596, i11, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.adCountdownButton.<anonymous>.<anonymous>.<anonymous> (AdCountdownButton.kt:67)");
                    }
                    o0 aVar = this.f50810a ? this.f50811b : new o0.a(this.f50812c, this.f50813e, this.f50814f, null);
                    composer.startReplaceableGroup(1166285558);
                    boolean zChanged = composer.changed(this.f50815g) | composer.changed(this.f50816h);
                    final oc.a aVar2 = this.f50815g;
                    final oc.a aVar3 = this.f50816h;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.d0
                            @Override // oc.a
                            public final Object invoke() {
                                return d.a.C0677a.C0678a.a(aVar2, aVar3);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceableGroup();
                    n.a(aVar, modifier, (oc.a) objRememberedValue, this.f50810a, this.f50817i, this.f50818j, this.f50819k, this.f50820l, composer, (i11 << 3) & 112, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                @Override // oc.q
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f77947a;
                }

                public static final kotlin.m a(oc.a aVar, oc.a aVar2) {
                    aVar.invoke();
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                    return kotlin.m.f77947a;
                }
            }
        }
    }
}
