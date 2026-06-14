package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import com.moloco.sdk.R$drawable;
import com.moloco.sdk.R$id;
import com.moloco.sdk.R$string;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    public static final class a implements oc.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h0 f52044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ oc.u f52045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ oc.s f52046c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ oc.t f52047e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ oc.u f52048f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 f52049g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i f52050h;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0711a extends FunctionReferenceImpl implements oc.a {
            public C0711a(Object obj) {
                super(0, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i.class, "onReplay", "onReplay()V", 0);
            }

            public final void a() {
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i) this.receiver).z();
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return kotlin.m.f77947a;
            }
        }

        public a(h0 h0Var, oc.u uVar, oc.s sVar, oc.t tVar, oc.u uVar2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i iVar) {
            this.f52044a = h0Var;
            this.f52045b = uVar;
            this.f52046c = sVar;
            this.f52047e = tVar;
            this.f52048f = uVar2;
            this.f52049g = d0Var;
            this.f52050h = iVar;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(i.a aVar, Composer composer, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | (composer.changed(aVar) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1837331254, i11, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastRenderer.<anonymous>.<anonymous> (VastRenderer.kt:88)");
            }
            if (aVar instanceof i.a.C0702a) {
                composer.startReplaceableGroup(1864270639);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j jVarD = ((i.a.C0702a) aVar).d();
                h0 h0Var = this.f52044a;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a.a(jVarD, h0Var != null ? h0Var.a() : null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), composer, RendererCapabilities.MODE_SUPPORT_MASK, 0);
                composer.endReplaceableGroup();
            } else if (aVar instanceof i.a.c) {
                composer.startReplaceableGroup(1864278356);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m mVarD = ((i.a.c) aVar).d();
                h0 h0Var2 = this.f52044a;
                oc.a aVarC = h0Var2 != null ? h0Var2.c() : null;
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null);
                oc.u uVar = this.f52045b;
                oc.s sVar = this.f52046c;
                oc.t tVar = this.f52047e;
                oc.u uVar2 = this.f52048f;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var = this.f52049g;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i iVar = this.f52050h;
                composer.startReplaceableGroup(1864289963);
                boolean zChanged = composer.changed(iVar);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new C0711a(iVar);
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceableGroup();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h.a(mVarD, aVarC, modifierFillMaxSize$default, uVar, sVar, tVar, uVar2, d0Var, (oc.a) ((KFunction) objRememberedValue), composer, RendererCapabilities.MODE_SUPPORT_MASK, 0);
                composer.endReplaceableGroup();
            } else if (aVar instanceof i.a.b) {
                composer.startReplaceableGroup(1864292898);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.e eVarD = ((i.a.b) aVar).d();
                h0 h0Var3 = this.f52044a;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f.a(eVarD, h0Var3 != null ? h0Var3.b() : null, this.f52047e, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), composer, 3072, 0);
                composer.endReplaceableGroup();
            } else if (aVar instanceof i.a.d) {
                composer.startReplaceableGroup(1958779838);
                composer.endReplaceableGroup();
            } else {
                if (aVar != null) {
                    composer.startReplaceableGroup(1864269410);
                    composer.endReplaceableGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceableGroup(1958818154);
                composer.endReplaceableGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // oc.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((i.a) obj, (Composer) obj2, ((Number) obj3).intValue());
            return kotlin.m.f77947a;
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements oc.l {
        public b(Object obj) {
            super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i.class, "onButtonRendered", "onButtonRendered(Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService$UserInteraction$Button;)V", 0);
        }

        public final void a(a.AbstractC0733a.c p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i) this.receiver).a(p02);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((a.AbstractC0733a.c) obj);
            return kotlin.m.f77947a;
        }
    }

    public /* synthetic */ class c extends FunctionReferenceImpl implements oc.a {
        public c(Object obj) {
            super(0, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i.class, "onCTA", "onCTA()V", 0);
        }

        public final void a() {
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i) this.receiver).A();
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public /* synthetic */ class d extends FunctionReferenceImpl implements oc.l {
        public d(Object obj) {
            super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i.class, "onButtonRendered", "onButtonRendered(Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService$UserInteraction$Button;)V", 0);
        }

        public final void a(a.AbstractC0733a.c p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i) this.receiver).a(p02);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((a.AbstractC0733a.c) obj);
            return kotlin.m.f77947a;
        }
    }

    public static final class e implements oc.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Alignment f52051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PaddingValues f52052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f52053c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f52054e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ long f52055f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ oc.a f52056g;

        public e(Alignment alignment, PaddingValues paddingValues, String str, String str2, long j10, oc.a aVar) {
            this.f52051a = alignment;
            this.f52052b = paddingValues;
            this.f52053c = str;
            this.f52054e = str2;
            this.f52055f = j10;
            this.f52056g = aVar;
        }

        public static final i.a b(State<? extends i.a> state) {
            return state.getValue();
        }

        @Override // oc.u
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
            a((BoxScope) obj, ((Boolean) obj2).booleanValue(), (kotlinx.coroutines.flow.u) obj3, (oc.l) obj4, (oc.a) obj5, (Composer) obj6, ((Number) obj7).intValue());
            return kotlin.m.f77947a;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(BoxScope boxScope, boolean z10, kotlinx.coroutines.flow.u currentAdPartFlow, oc.l onButtonRendered, oc.a onCTA, Composer composer, int i10) {
            Intrinsics.checkNotNullParameter(boxScope, "<this>");
            Intrinsics.checkNotNullParameter(currentAdPartFlow, "currentAdPartFlow");
            Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
            Intrinsics.checkNotNullParameter(onCTA, "onCTA");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(432764356, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultCTAButton.<anonymous> (VastRenderer.kt:295)");
            }
            AnimatedVisibilityKt.AnimatedVisibility(z10, PaddingKt.padding(WindowInsetsPadding_androidKt.displayCutoutPadding(boxScope.align(Modifier.Companion, this.f52051a)), this.f52052b), (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.composableLambda(composer, 1004334236, true, new a(onButtonRendered, SnapshotStateKt.collectAsState(currentAdPartFlow, null, composer, (i10 >> 6) & 14, 1), this.f52053c, this.f52054e, this.f52055f, onCTA, this.f52056g)), composer, ((i10 >> 3) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        public static final class a implements oc.q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ oc.l f52057a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ State f52058b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f52059c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ String f52060e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ long f52061f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ oc.a f52062g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ oc.a f52063h;

            public a(oc.l lVar, State<? extends i.a> state, String str, String str2, long j10, oc.a aVar, oc.a aVar2) {
                this.f52057a = lVar;
                this.f52058b = state;
                this.f52059c = str;
                this.f52060e = str2;
                this.f52061f = j10;
                this.f52062g = aVar;
                this.f52063h = aVar2;
            }

            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @Composable
            public final void a(AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i10) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1004334236, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultCTAButton.<anonymous>.<anonymous> (VastRenderer.kt:314)");
                }
                i.a aVarB = e.b(this.f52058b);
                if (aVarB instanceof i.a.C0702a) {
                    composer.startReplaceableGroup(1203605395);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.w.a(null, a.AbstractC0733a.c.EnumC0735a.f52721h, this.f52057a, ComposableLambdaKt.composableLambda(composer, -832302220, true, new C0712a(this.f52059c, this.f52060e, this.f52061f, this.f52062g, this.f52063h)), composer, 3120, 1);
                    composer.endReplaceableGroup();
                } else if (aVarB instanceof i.a.c) {
                    composer.startReplaceableGroup(1204196627);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.w.a(null, a.AbstractC0733a.c.EnumC0735a.f52721h, this.f52057a, ComposableLambdaKt.composableLambda(composer, 1517460509, true, new b(this.f52059c, this.f52060e, this.f52061f, this.f52062g, this.f52063h)), composer, 3120, 1);
                    composer.endReplaceableGroup();
                } else if (aVarB instanceof i.a.b) {
                    composer.startReplaceableGroup(1204770127);
                    composer.endReplaceableGroup();
                } else if (aVarB instanceof i.a.d) {
                    composer.startReplaceableGroup(1204855532);
                    composer.endReplaceableGroup();
                } else {
                    if (aVarB != null) {
                        composer.startReplaceableGroup(-1485196057);
                        composer.endReplaceableGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceableGroup(1204890283);
                    composer.endReplaceableGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n$e$a$a, reason: collision with other inner class name */
            public static final class C0712a implements oc.q {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f52064a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f52065b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f52066c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ oc.a f52067e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ oc.a f52068f;

                public C0712a(String str, String str2, long j10, oc.a aVar, oc.a aVar2) {
                    this.f52064a = str;
                    this.f52065b = str2;
                    this.f52066c = j10;
                    this.f52067e = aVar;
                    this.f52068f = aVar2;
                }

                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                @Composable
                public final void a(Modifier it, Composer composer, int i10) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i10 & 6) == 0) {
                        i10 |= composer.changed(it) ? 4 : 2;
                    }
                    if ((i10 & 19) == 18 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-832302220, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultCTAButton.<anonymous>.<anonymous>.<anonymous> (VastRenderer.kt:320)");
                    }
                    String str = this.f52064a;
                    String str2 = this.f52065b;
                    long j10 = this.f52066c;
                    composer.startReplaceableGroup(-1483997351);
                    boolean zChanged = composer.changed(this.f52067e) | composer.changed(this.f52068f);
                    final oc.a aVar = this.f52067e;
                    final oc.a aVar2 = this.f52068f;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.s0
                            @Override // oc.a
                            public final Object invoke() {
                                return n.e.a.C0712a.a(aVar, aVar2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceableGroup();
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k.a(it, str, str2, j10, (oc.a) objRememberedValue, composer, i10 & 14, 0);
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

            public static final class b implements oc.q {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f52069a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f52070b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f52071c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ oc.a f52072e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ oc.a f52073f;

                public b(String str, String str2, long j10, oc.a aVar, oc.a aVar2) {
                    this.f52069a = str;
                    this.f52070b = str2;
                    this.f52071c = j10;
                    this.f52072e = aVar;
                    this.f52073f = aVar2;
                }

                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                @Composable
                public final void a(Modifier it, Composer composer, int i10) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i10 & 6) == 0) {
                        i10 |= composer.changed(it) ? 4 : 2;
                    }
                    if ((i10 & 19) == 18 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1517460509, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultCTAButton.<anonymous>.<anonymous>.<anonymous> (VastRenderer.kt:337)");
                    }
                    String str = this.f52069a;
                    String str2 = this.f52070b;
                    long j10 = this.f52071c;
                    composer.startReplaceableGroup(-1483978279);
                    boolean zChanged = composer.changed(this.f52072e) | composer.changed(this.f52073f);
                    final oc.a aVar = this.f52072e;
                    final oc.a aVar2 = this.f52073f;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.t0
                            @Override // oc.a
                            public final Object invoke() {
                                return n.e.a.b.a(aVar, aVar2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceableGroup();
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k.a(it, str, str2, j10, (oc.a) objRememberedValue, composer, i10 & 14, 0);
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

    public static final class f implements oc.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Alignment f52074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PaddingValues f52075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Painter f52076c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Painter f52077e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ oc.a f52078f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f52079g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ long f52080h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ long f52081i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ Shape f52082j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ long f52083k;

        public f(Alignment alignment, PaddingValues paddingValues, Painter painter, Painter painter2, oc.a aVar, long j10, long j11, long j12, Shape shape, long j13) {
            this.f52074a = alignment;
            this.f52075b = paddingValues;
            this.f52076c = painter;
            this.f52077e = painter2;
            this.f52078f = aVar;
            this.f52079g = j10;
            this.f52080h = j11;
            this.f52081i = j12;
            this.f52082j = shape;
            this.f52083k = j13;
        }

        public static final /* synthetic */ a.AbstractC0733a.c a(MutableState mutableState) {
            return b(mutableState);
        }

        public static final a.AbstractC0733a.c b(MutableState<a.AbstractC0733a.c> mutableState) {
            return mutableState.getValue();
        }

        @Override // oc.u
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
            a((BoxScope) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue(), (oc.p) obj4, (oc.l) obj5, (Composer) obj6, ((Number) obj7).intValue());
            return kotlin.m.f77947a;
        }

        public static final void b(MutableState<a.AbstractC0733a.c> mutableState, a.AbstractC0733a.c cVar) {
            mutableState.setValue(cVar);
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(BoxScope boxScope, boolean z10, boolean z11, oc.p onButtonReplaced, oc.l onMuteChange, Composer composer, int i10) {
            int i11;
            Intrinsics.checkNotNullParameter(boxScope, "<this>");
            Intrinsics.checkNotNullParameter(onButtonReplaced, "onButtonReplaced");
            Intrinsics.checkNotNullParameter(onMuteChange, "onMuteChange");
            if ((i10 & 6) == 0) {
                i11 = (composer.changed(boxScope) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= composer.changed(z10) ? 32 : 16;
            }
            if ((i10 & RendererCapabilities.MODE_SUPPORT_MASK) == 0) {
                i11 |= composer.changed(z11) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                i11 |= composer.changed(onButtonReplaced) ? 2048 : 1024;
            }
            if ((i10 & 24576) == 0) {
                i11 |= composer.changed(onMuteChange) ? 16384 : 8192;
            }
            if ((74899 & i11) == 74898 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-545982054, i11, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultMuteButton.<anonymous> (VastRenderer.kt:231)");
            }
            composer.startReplaceableGroup(-1304253143);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.b.a(a.AbstractC0733a.c.EnumC0735a.f52719f), null, 2, null);
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceableGroup();
            AnimatedVisibilityKt.AnimatedVisibility(z10, PaddingKt.padding(WindowInsetsPadding_androidKt.displayCutoutPadding(boxScope.align(Modifier.Companion, this.f52074a)), this.f52075b), (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.composableLambda(composer, -2071462974, true, new a(z11, this.f52076c, this.f52077e, (MutableState) objRememberedValue, onButtonReplaced, onMuteChange, this.f52078f, z10, this.f52079g, this.f52080h, this.f52081i, this.f52082j, this.f52083k)), composer, ((i11 >> 3) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        public static final class a implements oc.q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f52084a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Painter f52085b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Painter f52086c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ MutableState f52087e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ oc.p f52088f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ oc.l f52089g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ oc.a f52090h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final /* synthetic */ boolean f52091i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final /* synthetic */ long f52092j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ long f52093k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ long f52094l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public final /* synthetic */ Shape f52095m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public final /* synthetic */ long f52096n;

            public a(boolean z10, Painter painter, Painter painter2, MutableState<a.AbstractC0733a.c> mutableState, oc.p pVar, oc.l lVar, oc.a aVar, boolean z11, long j10, long j11, long j12, Shape shape, long j13) {
                this.f52084a = z10;
                this.f52085b = painter;
                this.f52086c = painter2;
                this.f52087e = mutableState;
                this.f52088f = pVar;
                this.f52089g = lVar;
                this.f52090h = aVar;
                this.f52091i = z11;
                this.f52092j = j10;
                this.f52093k = j11;
                this.f52094l = j12;
                this.f52095m = shape;
                this.f52096n = j13;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v10 ??, still in use, count: 1, list:
                  (r2v10 ?? I:java.lang.Object) from 0x00e0: INVOKE (r20v0 ?? I:androidx.compose.runtime.Composer), (r2v10 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:20)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
                */
            @androidx.compose.runtime.ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @androidx.compose.runtime.Composable
            public final void a(
            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v10 ??, still in use, count: 1, list:
                  (r2v10 ?? I:java.lang.Object) from 0x00e0: INVOKE (r20v0 ?? I:androidx.compose.runtime.Composer), (r2v10 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:20)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                */
            /*  JADX ERROR: Method generation error
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                */

            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                return kotlin.m.f77947a;
            }

            public static final kotlin.m a(oc.p pVar, boolean z10, MutableState mutableState, a.AbstractC0733a.c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                f.b(mutableState, it);
                pVar.invoke(f.b(mutableState), z10 ? a.AbstractC0733a.c.EnumC0735a.f52719f : a.AbstractC0733a.c.EnumC0735a.f52720g);
                return kotlin.m.f77947a;
            }

            public static final kotlin.m a(String str, SemanticsPropertyReceiver semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                SemanticsPropertiesKt.setContentDescription(semantics, str);
                SemanticsPropertiesKt.setTestTag(semantics, str);
                return kotlin.m.f77947a;
            }

            public static final kotlin.m a(oc.l lVar, boolean z10, oc.p pVar, oc.a aVar, MutableState mutableState) {
                lVar.invoke(Boolean.valueOf(!z10));
                f.b(mutableState, new a.AbstractC0733a.c(z10 ? a.AbstractC0733a.c.EnumC0735a.f52719f : a.AbstractC0733a.c.EnumC0735a.f52720g, f.b(mutableState).e(), f.b(mutableState).f()));
                pVar.invoke(f.b(mutableState), z10 ? a.AbstractC0733a.c.EnumC0735a.f52720g : a.AbstractC0733a.c.EnumC0735a.f52719f);
                if (aVar != null) {
                    aVar.invoke();
                }
                return kotlin.m.f77947a;
            }
        }
    }

    public static final class g implements oc.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Alignment f52097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PaddingValues f52098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f52099c;

        public static final class a implements oc.q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f52100a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i f52101b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ long f52102c;

            public a(boolean z10, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar, long j10) {
                this.f52100a = z10;
                this.f52101b = iVar;
                this.f52102c = j10;
            }

            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @Composable
            public final void a(AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i10) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1435522410, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultProgressBar.<anonymous>.<anonymous> (VastRenderer.kt:378)");
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.m.a(this.f52100a, this.f52101b, null, this.f52102c, composer, 0, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                return kotlin.m.f77947a;
            }
        }

        public g(Alignment alignment, PaddingValues paddingValues, long j10) {
            this.f52097a = alignment;
            this.f52098b = paddingValues;
            this.f52099c = j10;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(BoxScope boxScope, boolean z10, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i progress, Composer composer, int i10) {
            int i11;
            Intrinsics.checkNotNullParameter(boxScope, "<this>");
            Intrinsics.checkNotNullParameter(progress, "progress");
            if ((i10 & 6) == 0) {
                i11 = (composer.changed(boxScope) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= composer.changed(z10) ? 32 : 16;
            }
            if ((i10 & RendererCapabilities.MODE_SUPPORT_MASK) == 0) {
                i11 |= composer.changed(progress) ? 256 : 128;
            }
            if ((i11 & 1171) == 1170 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1967084142, i11, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultProgressBar.<anonymous> (VastRenderer.kt:370)");
            }
            AnimatedVisibilityKt.AnimatedVisibility(z10 || ((progress instanceof i.c) && ((i.c) progress).c() > 0), PaddingKt.padding(boxScope.align(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), this.f52097a), this.f52098b), (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.composableLambda(composer, -1435522410, true, new a(z10, progress, this.f52099c)), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // oc.s
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((BoxScope) obj, ((Boolean) obj2).booleanValue(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i) obj3, (Composer) obj4, ((Number) obj5).intValue());
            return kotlin.m.f77947a;
        }
    }

    public static final class h implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f52103a = new h();

        @Composable
        public final oc.u a(Composer composer, int i10) {
            composer.startReplaceableGroup(838284708);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(838284708, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultVastRenderer.<anonymous> (VastRenderer.kt:174)");
            }
            oc.u uVarA = n.a(0L, 0L, null, 0L, null, null, 0L, null, null, null, composer, 0, 1023);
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

    public static final class i implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f52104a = new i();

        @Composable
        public final oc.b a(Composer composer, int i10) {
            composer.startReplaceableGroup(-562763068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-562763068, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultVastRenderer.<anonymous> (VastRenderer.kt:175)");
            }
            oc.b bVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q.a(null, null, 0L, 0L, 0L, null, null, null, composer, 0, 255);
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

    public static final class j implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f52105a = new j();

        @Composable
        public final oc.b a(Composer composer, int i10) {
            composer.startReplaceableGroup(-450891997);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-450891997, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultVastRenderer.<anonymous> (VastRenderer.kt:176)");
            }
            oc.b bVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.g.a(null, null, 0L, 0L, 0L, null, null, null, composer, 0, 255);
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

    public static final class k implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f52106a = new k();

        @Composable
        public final oc.u a(Composer composer, int i10) {
            composer.startReplaceableGroup(-832109727);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-832109727, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultVastRenderer.<anonymous> (VastRenderer.kt:177)");
            }
            oc.u uVarA = n.a(null, null, 0L, null, null, null, composer, 0, 63);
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

    public static final class l implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f52107a = new l();

        @Composable
        public final oc.s a(Composer composer, int i10) {
            composer.startReplaceableGroup(976926819);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(976926819, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultVastRenderer.<anonymous> (VastRenderer.kt:179)");
            }
            oc.s sVarA = n.a(null, null, 0L, composer, 0, 7);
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

    public static final class m implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f52108a = new m();

        @Composable
        public final oc.t a(Composer composer, int i10) {
            composer.startReplaceableGroup(658271039);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(658271039, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultVastRenderer.<anonymous> (VastRenderer.kt:180)");
            }
            oc.t tVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h.a(null, null, composer, 0, 3);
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

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n$n, reason: collision with other inner class name */
    public static final class C0713n implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0713n f52109a = new C0713n();

        @Composable
        public final Void a(Composer composer, int i10) {
            composer.startReplaceableGroup(-1106742594);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1106742594, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultVastRenderer.<anonymous> (VastRenderer.kt:181)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return null;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    public static final class o implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i f52110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f52111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ oc.p f52112c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ oc.p f52113e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ oc.p f52114f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ oc.p f52115g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ h0 f52116h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ oc.p f52117i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ oc.p f52118j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ oc.p f52119k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 f52120l;

        public static final class a implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i f52121a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f52122b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ oc.p f52123c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ oc.p f52124e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ oc.p f52125f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ oc.p f52126g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ h0 f52127h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final /* synthetic */ oc.p f52128i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final /* synthetic */ oc.p f52129j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ oc.p f52130k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 f52131l;

            public a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i iVar, long j10, oc.p pVar, oc.p pVar2, oc.p pVar3, oc.p pVar4, h0 h0Var, oc.p pVar5, oc.p pVar6, oc.p pVar7, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var) {
                this.f52121a = iVar;
                this.f52122b = j10;
                this.f52123c = pVar;
                this.f52124e = pVar2;
                this.f52125f = pVar3;
                this.f52126g = pVar4;
                this.f52127h = h0Var;
                this.f52128i = pVar5;
                this.f52129j = pVar6;
                this.f52130k = pVar7;
                this.f52131l = d0Var;
            }

            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @Composable
            public final void a(Composer composer, int i10) {
                if ((i10 & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(831245532, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultVastRenderer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VastRenderer.kt:189)");
                }
                n.a(this.f52121a, null, this.f52122b, (oc.u) this.f52123c.invoke(composer, 0), (oc.b) this.f52124e.invoke(composer, 0), (oc.b) this.f52125f.invoke(composer, 0), (oc.u) this.f52126g.invoke(composer, 0), this.f52127h, (oc.s) this.f52128i.invoke(composer, 0), (oc.t) this.f52129j.invoke(composer, 0), (oc.u) this.f52130k.invoke(composer, 0), this.f52131l, composer, 0, 0, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return kotlin.m.f77947a;
            }
        }

        public o(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i iVar, long j10, oc.p pVar, oc.p pVar2, oc.p pVar3, oc.p pVar4, h0 h0Var, oc.p pVar5, oc.p pVar6, oc.p pVar7, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var) {
            this.f52110a = iVar;
            this.f52111b = j10;
            this.f52112c = pVar;
            this.f52113e = pVar2;
            this.f52114f = pVar3;
            this.f52115g = pVar4;
            this.f52116h = h0Var;
            this.f52117i = pVar5;
            this.f52118j = pVar6;
            this.f52119k = pVar7;
            this.f52120l = d0Var;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(Composer composer, int i10) {
            if ((i10 & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(876197241, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultVastRenderer.<anonymous>.<anonymous>.<anonymous> (VastRenderer.kt:188)");
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.c.a(false, ComposableLambdaKt.composableLambda(composer, 831245532, true, new a(this.f52110a, this.f52111b, this.f52112c, this.f52113e, this.f52114f, this.f52115g, this.f52116h, this.f52117i, this.f52118j, this.f52119k, this.f52120l)), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return kotlin.m.f77947a;
        }
    }

    public static final kotlin.m a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i iVar, Modifier modifier, long j10, oc.u uVar, oc.b bVar, oc.b bVar2, oc.u uVar2, h0 h0Var, oc.s sVar, oc.t tVar, oc.u uVar3, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var, int i10, int i11, int i12, Composer composer, int i13) {
        a(iVar, modifier, j10, uVar, bVar, bVar2, uVar2, h0Var, sVar, tVar, uVar3, d0Var, composer, i10 | 1, i11, i12);
        return kotlin.m.f77947a;
    }

    public static final boolean b(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x053d  */
    @androidx.compose.runtime.Composable
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(@org.jetbrains.annotations.NotNull final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i r40, @org.jetbrains.annotations.Nullable androidx.compose.ui.Modifier r41, long r42, @org.jetbrains.annotations.Nullable oc.u r44, @org.jetbrains.annotations.Nullable oc.b r45, @org.jetbrains.annotations.Nullable oc.b r46, @org.jetbrains.annotations.Nullable oc.u r47, @org.jetbrains.annotations.Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h0 r48, @org.jetbrains.annotations.Nullable oc.s r49, @org.jetbrains.annotations.Nullable oc.t r50, @org.jetbrains.annotations.Nullable oc.u r51, @org.jetbrains.annotations.NotNull final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 r52, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r53, final int r54, final int r55, final int r56) {
        /*
            Method dump skipped, instruction units count: 1396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i, androidx.compose.ui.Modifier, long, oc.u, oc.b, oc.b, oc.u, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h0, oc.s, oc.t, oc.u, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0, androidx.compose.runtime.Composer, int, int, int):void");
    }

    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable:[androidx.compose.ui.UiComposable]][androidx.compose.ui.UiComposable:[_]][androidx.compose.ui.UiComposable:[_]][androidx.compose.ui.UiComposable:[androidx.compose.ui.UiComposable]][androidx.compose.ui.UiComposable:[androidx.compose.ui.UiComposable]][androidx.compose.ui.UiComposable:[androidx.compose.ui.UiComposable]][androidx.compose.ui.UiComposable:[androidx.compose.ui.UiComposable]]]")
    @NotNull
    public static final oc.p a(final long j10, @NotNull final oc.p muteButton, @NotNull final oc.p adCloseCountdownButton, @NotNull final oc.p adSkipCountdownButton, @NotNull final oc.p ctaButton, @Nullable final h0 h0Var, @NotNull final oc.p progressBar, @NotNull final oc.p vastIcon, @NotNull final oc.p playbackControl, @NotNull final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 viewVisibilityTracker) {
        Intrinsics.checkNotNullParameter(muteButton, "muteButton");
        Intrinsics.checkNotNullParameter(adCloseCountdownButton, "adCloseCountdownButton");
        Intrinsics.checkNotNullParameter(adSkipCountdownButton, "adSkipCountdownButton");
        Intrinsics.checkNotNullParameter(ctaButton, "ctaButton");
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        Intrinsics.checkNotNullParameter(vastIcon, "vastIcon");
        Intrinsics.checkNotNullParameter(playbackControl, "playbackControl");
        Intrinsics.checkNotNullParameter(viewVisibilityTracker, "viewVisibilityTracker");
        return new oc.p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.r0
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return n.a(j10, muteButton, adCloseCountdownButton, adSkipCountdownButton, ctaButton, h0Var, progressBar, vastIcon, playbackControl, viewVisibilityTracker, (Context) obj, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i) obj2);
            }
        };
    }

    public static final ComposeView a(long j10, oc.p pVar, oc.p pVar2, oc.p pVar3, oc.p pVar4, h0 h0Var, oc.p pVar5, oc.p pVar6, oc.p pVar7, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i adViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adViewModel, "adViewModel");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setId(R$id.f47628a);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(876197241, true, new o(adViewModel, j10, pVar, pVar2, pVar3, pVar4, h0Var, pVar5, pVar6, pVar7, d0Var)));
        return composeView;
    }

    @Composable
    @NotNull
    public static final oc.u a(long j10, long j11, @Nullable Shape shape, long j12, @Nullable Alignment alignment, @Nullable PaddingValues paddingValues, long j13, @Nullable Painter painter, @Nullable Painter painter2, @Nullable oc.a aVar, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(447650301);
        long jB = (i11 & 1) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.b() : j10;
        long j14 = (i11 & 2) != 0 ? jB : j11;
        Shape shapeF = (i11 & 4) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.f() : shape;
        long jE = (i11 & 8) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.e() : j12;
        Alignment topStart = (i11 & 16) != 0 ? Alignment.Companion.getTopStart() : alignment;
        PaddingValues paddingValuesM451PaddingValues0680j_4 = (i11 & 32) != 0 ? PaddingKt.m451PaddingValues0680j_4(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.a()) : paddingValues;
        long jM1029getPrimary0d7_KjU = (i11 & 64) != 0 ? MaterialTheme.INSTANCE.getColors(composer, MaterialTheme.$stable).m1029getPrimary0d7_KjU() : j13;
        Painter painterPainterResource = (i11 & 128) != 0 ? PainterResources_androidKt.painterResource(R$drawable.f47617c, composer, 0) : painter;
        Painter painterPainterResource2 = (i11 & 256) != 0 ? PainterResources_androidKt.painterResource(R$drawable.f47618d, composer, 0) : painter2;
        oc.a aVar2 = (i11 & 512) != 0 ? null : aVar;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(447650301, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultMuteButton (VastRenderer.kt:226)");
        }
        ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer, -545982054, true, new f(topStart, paddingValuesM451PaddingValues0680j_4, painterPainterResource, painterPainterResource2, aVar2, jM1029getPrimary0d7_KjU, jB, j14, shapeF, jE));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return composableLambda;
    }

    @Composable
    @NotNull
    public static final oc.u a(@Nullable Alignment alignment, @Nullable PaddingValues paddingValues, long j10, @Nullable String str, @Nullable String str2, @Nullable oc.a aVar, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(-926425258);
        Alignment bottomEnd = (i11 & 1) != 0 ? Alignment.Companion.getBottomEnd() : alignment;
        PaddingValues paddingValuesM451PaddingValues0680j_4 = (i11 & 2) != 0 ? PaddingKt.m451PaddingValues0680j_4(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.a()) : paddingValues;
        long jM1029getPrimary0d7_KjU = (i11 & 4) != 0 ? MaterialTheme.INSTANCE.getColors(composer, MaterialTheme.$stable).m1029getPrimary0d7_KjU() : j10;
        String strStringResource = (i11 & 8) != 0 ? StringResources_androidKt.stringResource(R$string.f47629a, composer, 0) : str;
        String str3 = (i11 & 16) != 0 ? null : str2;
        oc.a aVar2 = (i11 & 32) != 0 ? null : aVar;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-926425258, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultCTAButton (VastRenderer.kt:294)");
        }
        ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer, 432764356, true, new e(bottomEnd, paddingValuesM451PaddingValues0680j_4, str3, strStringResource, jM1029getPrimary0d7_KjU, aVar2));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return composableLambda;
    }

    @Composable
    @NotNull
    public static final oc.s a(@Nullable Alignment alignment, @Nullable PaddingValues paddingValues, long j10, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(716005120);
        if ((i11 & 1) != 0) {
            alignment = Alignment.Companion.getBottomCenter();
        }
        if ((i11 & 2) != 0) {
            paddingValues = PaddingKt.m451PaddingValues0680j_4(Dp.m4065constructorimpl(0));
        }
        if ((i11 & 4) != 0) {
            j10 = MaterialTheme.INSTANCE.getColors(composer, MaterialTheme.$stable).m1029getPrimary0d7_KjU();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(716005120, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.defaultProgressBar (VastRenderer.kt:369)");
        }
        ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer, 1967084142, true, new g(alignment, paddingValues, j10));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return composableLambda;
    }

    public static final i.a a(State<? extends i.a> state) {
        return state.getValue();
    }
}
