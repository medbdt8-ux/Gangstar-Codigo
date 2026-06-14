package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.media3.exoplayer.RendererCapabilities;
import com.ironsource.W2;
import com.moloco.sdk.R$id;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f52544a = Dp.m4065constructorimpl(12);

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$b, reason: collision with other inner class name */
    public static final class C0727b implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0727b f52552a = new C0727b();

        @Composable
        public final oc.b a(Composer composer, int i10) {
            composer.startReplaceableGroup(-1994751775);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1994751775, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.defaultAdWebViewRenderer.<anonymous> (AdWebViewRenderer.kt:141)");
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

    public static final class c implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.flow.m f52553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ WebView f52554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f52555c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ oc.l f52556e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ oc.a f52557f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f52558g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ oc.p f52559h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ h0 f52560i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ Dp f52561j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ boolean f52562k;

        public static final class a implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ kotlinx.coroutines.flow.m f52563a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WebView f52564b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f52565c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ oc.l f52566e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ oc.a f52567f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ long f52568g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ oc.p f52569h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final /* synthetic */ h0 f52570i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final /* synthetic */ Dp f52571j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ boolean f52572k;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$c$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.AdWebViewRendererKt$defaultAdWebViewRenderer$2$1$1$1$1$1", f = "AdWebViewRenderer.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0728a extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f52573a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ MutableState<Boolean> f52574b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ kotlinx.coroutines.flow.m f52575c;

                /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$c$a$a$a, reason: collision with other inner class name */
                public static final class C0729a implements kotlinx.coroutines.flow.f {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ kotlinx.coroutines.flow.m f52576a;

                    public C0729a(kotlinx.coroutines.flow.m mVar) {
                        this.f52576a = mVar;
                    }

                    public final Object a(boolean z10, jc.c<? super kotlin.m> cVar) {
                        this.f52576a.setValue(Boxing.boxBoolean(z10));
                        return kotlin.m.f77947a;
                    }

                    @Override // kotlinx.coroutines.flow.f
                    public /* bridge */ /* synthetic */ Object emit(Object obj, jc.c cVar) {
                        return a(((Boolean) obj).booleanValue(), cVar);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0728a(MutableState<Boolean> mutableState, kotlinx.coroutines.flow.m mVar, jc.c<? super C0728a> cVar) {
                    super(2, cVar);
                    this.f52574b = mutableState;
                    this.f52575c = mVar;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
                    return ((C0728a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    return new C0728a(this.f52574b, this.f52575c, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    int i10 = this.f52573a;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        final MutableState<Boolean> mutableState = this.f52574b;
                        kotlinx.coroutines.flow.e eVarSnapshotFlow = SnapshotStateKt.snapshotFlow(new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.q
                            @Override // oc.a
                            public final Object invoke() {
                                return Boolean.valueOf(b.c.a.C0728a.a(mutableState));
                            }
                        });
                        C0729a c0729a = new C0729a(this.f52575c);
                        this.f52573a = 1;
                        if (eVarSnapshotFlow.collect(c0729a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return kotlin.m.f77947a;
                }

                public static final boolean a(MutableState mutableState) {
                    return ((Boolean) mutableState.getValue()).booleanValue();
                }
            }

            public a(kotlinx.coroutines.flow.m mVar, WebView webView, int i10, oc.l lVar, oc.a aVar, long j10, oc.p pVar, h0 h0Var, Dp dp, boolean z10) {
                this.f52563a = mVar;
                this.f52564b = webView;
                this.f52565c = i10;
                this.f52566e = lVar;
                this.f52567f = aVar;
                this.f52568g = j10;
                this.f52569h = pVar;
                this.f52570i = h0Var;
                this.f52571j = dp;
                this.f52572k = z10;
            }

            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @Composable
            public final void a(Composer composer, int i10) {
                if ((i10 & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-126697744, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.defaultAdWebViewRenderer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdWebViewRenderer.kt:148)");
                }
                composer.startReplaceableGroup(1335678415);
                kotlinx.coroutines.flow.m mVar = this.f52563a;
                Object objRememberedValue = composer.rememberedValue();
                Composer.Companion companion = Composer.Companion;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(mVar.getValue(), null, 2, null);
                    composer.updateRememberedValue(objRememberedValue);
                }
                MutableState mutableState = (MutableState) objRememberedValue;
                composer.endReplaceableGroup();
                kotlin.m mVar2 = kotlin.m.f77947a;
                composer.startReplaceableGroup(1335682252);
                boolean zChanged = composer.changed(mutableState) | composer.changed(this.f52563a);
                kotlinx.coroutines.flow.m mVar3 = this.f52563a;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new C0728a(mutableState, mVar3, null);
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceableGroup();
                EffectsKt.LaunchedEffect(mVar2, (oc.p) objRememberedValue2, composer, 6);
                b.a(this.f52564b, this.f52565c, mutableState, this.f52566e, this.f52567f, null, this.f52568g, (oc.b) this.f52569h.invoke(composer, 0), this.f52570i, this.f52571j.m4079unboximpl(), this.f52572k, composer, RendererCapabilities.MODE_SUPPORT_MASK, 0, 32);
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

        public c(kotlinx.coroutines.flow.m mVar, WebView webView, int i10, oc.l lVar, oc.a aVar, long j10, oc.p pVar, h0 h0Var, Dp dp, boolean z10) {
            this.f52553a = mVar;
            this.f52554b = webView;
            this.f52555c = i10;
            this.f52556e = lVar;
            this.f52557f = aVar;
            this.f52558g = j10;
            this.f52559h = pVar;
            this.f52560i = h0Var;
            this.f52561j = dp;
            this.f52562k = z10;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(Composer composer, int i10) {
            if ((i10 & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1932677773, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.defaultAdWebViewRenderer.<anonymous>.<anonymous>.<anonymous> (AdWebViewRenderer.kt:147)");
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.c.a(false, ComposableLambdaKt.composableLambda(composer, -126697744, true, new a(this.f52553a, this.f52554b, this.f52555c, this.f52556e, this.f52557f, this.f52558g, this.f52559h, this.f52560i, this.f52561j, this.f52562k)), composer, 48, 1);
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

    public static final kotlin.m a(WebView webView, int i10, MutableState mutableState, oc.l lVar, oc.a aVar, Modifier modifier, long j10, oc.b bVar, h0 h0Var, float f10, boolean z10, int i11, int i12, int i13, Composer composer, int i14) {
        a(webView, i10, mutableState, lVar, aVar, modifier, j10, bVar, h0Var, f10, z10, composer, i11 | 1, i12, i13);
        return kotlin.m.f77947a;
    }

    public static final void c(kotlinx.coroutines.flow.m mVar, oc.a aVar) {
        if (((Boolean) mVar.getValue()).booleanValue()) {
            aVar.invoke();
        }
    }

    public static final kotlin.m d(kotlinx.coroutines.flow.m mVar, oc.a aVar) {
        c(mVar, aVar);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m e(kotlinx.coroutines.flow.m mVar, oc.a aVar) {
        c(mVar, aVar);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m a(Activity activity, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i iVar, WebView webView, int i10, oc.l lVar, oc.a aVar, oc.w wVar, h0 h0Var, oc.b bVar, oc.b bVar2, int i11, Composer composer, int i12) {
        a(activity, iVar, webView, i10, lVar, aVar, wVar, h0Var, bVar, bVar2, composer, i11 | 1);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m b(kotlinx.coroutines.flow.m mVar, oc.a aVar) {
        a(mVar, aVar);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m a(Activity activity, WebView webView, int i10, oc.l lVar, oc.a aVar, oc.w wVar, h0 h0Var, int i11, Composer composer, int i12) {
        a(activity, webView, i10, lVar, aVar, wVar, h0Var, composer, i11 | 1);
        return kotlin.m.f77947a;
    }

    public static final float a() {
        return f52544a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0109  */
    @androidx.compose.runtime.Composable
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final android.webkit.WebView r34, final int r35, final androidx.compose.runtime.MutableState<java.lang.Boolean> r36, final oc.l r37, final oc.a r38, androidx.compose.ui.Modifier r39, long r40, oc.b r42, final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 r43, final float r44, final boolean r45, androidx.compose.runtime.Composer r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instruction units count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b.a(android.webkit.WebView, int, androidx.compose.runtime.MutableState, oc.l, oc.a, androidx.compose.ui.Modifier, long, oc.b, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0, float, boolean, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final class a implements oc.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ oc.w f52545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ WebView f52546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f52547c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.flow.m f52548e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ oc.l f52549f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ oc.a f52550g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ h0 f52551h;

        public a(oc.w wVar, WebView webView, int i10, kotlinx.coroutines.flow.m mVar, oc.l lVar, oc.a aVar, h0 h0Var) {
            this.f52545a = wVar;
            this.f52546b = webView;
            this.f52547c = i10;
            this.f52548e = mVar;
            this.f52549f = lVar;
            this.f52550g = aVar;
            this.f52551h = h0Var;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(i.a aVar, Composer composer, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= composer.changed(aVar) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1684775380, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.MraidAdContainerScreen.<anonymous>.<anonymous> (AdWebViewRenderer.kt:218)");
            }
            if (aVar instanceof i.a.C0702a) {
                composer.startReplaceableGroup(1825931895);
                composer.endReplaceableGroup();
            } else if (aVar instanceof i.a.c) {
                composer.startReplaceableGroup(1825994391);
                composer.endReplaceableGroup();
            } else if (aVar instanceof i.a.b) {
                composer.startReplaceableGroup(-1880756851);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f.a(((i.a.b) aVar).d(), null, null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), composer, W2.b.f35939f, 0);
                composer.endReplaceableGroup();
            } else if (aVar instanceof i.a.d) {
                composer.startReplaceableGroup(-1880747644);
                composer.startReplaceableGroup(-1880746209);
                boolean zChanged = composer.changed(this.f52545a) | composer.changed(this.f52546b) | composer.changed(this.f52547c) | composer.changed(this.f52548e) | composer.changed(this.f52549f) | composer.changed(this.f52550g) | composer.changed(this.f52551h);
                final oc.w wVar = this.f52545a;
                final WebView webView = this.f52546b;
                final int i11 = this.f52547c;
                final kotlinx.coroutines.flow.m mVar = this.f52548e;
                final oc.l lVar = this.f52549f;
                final h0 h0Var = this.f52551h;
                final oc.a aVar2 = this.f52550g;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.o
                        @Override // oc.l
                        public final Object invoke(Object obj) {
                            return b.a.a(wVar, webView, i11, mVar, lVar, h0Var, aVar2, (Context) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceableGroup();
                AndroidView_androidKt.AndroidView((oc.l) objRememberedValue, null, null, composer, 0, 6);
                composer.endReplaceableGroup();
            } else {
                if (aVar != null) {
                    composer.startReplaceableGroup(-1880762669);
                    composer.endReplaceableGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceableGroup(1826950307);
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

        public static final View a(oc.w wVar, WebView webView, int i10, final kotlinx.coroutines.flow.m mVar, oc.l lVar, h0 h0Var, final oc.a aVar, Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return (View) wVar.invoke(it, webView, Integer.valueOf(i10), mVar, lVar, new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.p
                @Override // oc.a
                public final Object invoke() {
                    return b.a.a(mVar, aVar);
                }
            }, h0Var, Dp.m4063boximpl(b.a()), Boolean.TRUE);
        }

        public static final kotlin.m a(kotlinx.coroutines.flow.m mVar, oc.a aVar) {
            b.a(mVar, aVar);
            return kotlin.m.f77947a;
        }
    }

    public static final kotlin.m a(MutableState mutableState) {
        mutableState.setValue(Boolean.TRUE);
        return kotlin.m.f77947a;
    }

    public static /* synthetic */ oc.w a(long j10, oc.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = Color.Companion.m1857getBlack0d7_KjU();
        }
        if ((i10 & 2) != 0) {
            pVar = C0727b.f52552a;
        }
        return a(j10, pVar);
    }

    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable:[androidx.compose.ui.UiComposable]]]")
    @NotNull
    public static final oc.w a(final long j10, @NotNull final oc.p adCloseCountdownButton) {
        Intrinsics.checkNotNullParameter(adCloseCountdownButton, "adCloseCountdownButton");
        return new oc.w() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.l
            @Override // oc.w
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
                return b.a(j10, adCloseCountdownButton, (Context) obj, (WebView) obj2, ((Integer) obj3).intValue(), (kotlinx.coroutines.flow.m) obj4, (oc.l) obj5, (oc.a) obj6, (h0) obj7, (Dp) obj8, ((Boolean) obj9).booleanValue());
            }
        };
    }

    public static final ComposeView a(long j10, oc.p pVar, Context context, WebView webView, int i10, kotlinx.coroutines.flow.m canClose, oc.l onButtonRendered, oc.a onClose, h0 h0Var, Dp dp, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(canClose, "canClose");
        Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setId(R$id.f47628a);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1932677773, true, new c(canClose, webView, i10, onButtonRendered, onClose, j10, pVar, h0Var, dp, z10)));
        return composeView;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[_][_]]")
    public static final void a(@NotNull final Activity activity, @NotNull final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i adViewModel, @NotNull final WebView webView, final int i10, @NotNull final oc.l onButtonRendered, @NotNull final oc.a onClose, @NotNull final oc.w adWebViewRenderer, @Nullable final h0 h0Var, @Nullable final oc.b bVar, @Nullable final oc.b bVar2, @Nullable Composer composer, final int i11) {
        int i12;
        Composer composer2;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(adViewModel, "adViewModel");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(adWebViewRenderer, "adWebViewRenderer");
        Composer composerStartRestartGroup = composer.startRestartGroup(-476084514);
        if ((i11 & 6) == 0) {
            i12 = (composerStartRestartGroup.changed(activity) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= composerStartRestartGroup.changed(adViewModel) ? 32 : 16;
        }
        if ((i11 & RendererCapabilities.MODE_SUPPORT_MASK) == 0) {
            i12 |= composerStartRestartGroup.changed(webView) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= composerStartRestartGroup.changed(i10) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= composerStartRestartGroup.changed(onButtonRendered) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= composerStartRestartGroup.changed(onClose) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            i12 |= composerStartRestartGroup.changed(adWebViewRenderer) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i12 |= composerStartRestartGroup.changed(h0Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i12 |= composerStartRestartGroup.changed(bVar) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i12 |= composerStartRestartGroup.changed(bVar2) ? 536870912 : 268435456;
        }
        int i13 = i12;
        if ((306783379 & i13) == 306783378 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-476084514, i13, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.MraidAdContainerScreen (AdWebViewRenderer.kt:200)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), Color.Companion.m1857getBlack0d7_KjU(), null, 2, null), "MraidAdContainerScreen");
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            oc.a constructor = companion.getConstructor();
            oc.q qVarMaterializerOf = LayoutKt.materializerOf(modifierTestTag);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerStartRestartGroup.disableReusing();
            Composer composerM1380constructorimpl = Updater.m1380constructorimpl(composerStartRestartGroup);
            Updater.m1387setimpl(composerM1380constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1387setimpl(composerM1380constructorimpl, density, companion.getSetDensity());
            Updater.m1387setimpl(composerM1380constructorimpl, layoutDirection, companion.getSetLayoutDirection());
            Updater.m1387setimpl(composerM1380constructorimpl, viewConfiguration, companion.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            qVarMaterializerOf.invoke(SkippableUpdater.m1369boximpl(SkippableUpdater.m1370constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(-2137368960);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(1204536538);
            boolean zChanged = composerStartRestartGroup.changed(i10);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = StateFlowKt.MutableStateFlow(Boolean.valueOf(i10 == 0));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final kotlinx.coroutines.flow.m mVar = (kotlinx.coroutines.flow.m) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            State stateCollectAsState = SnapshotStateKt.collectAsState(adViewModel.k(), null, composerStartRestartGroup, 0, 1);
            CrossfadeKt.Crossfade(a((State<? extends i.a>) stateCollectAsState), null, null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1684775380, true, new a(adWebViewRenderer, webView, i10, mVar, onButtonRendered, onClose, h0Var)), composerStartRestartGroup, 3072, 6);
            composer2 = composerStartRestartGroup;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e.a(boxScopeInstance, adViewModel, a((State<? extends i.a>) stateCollectAsState), bVar2, bVar, composer2, (i13 & 112) | 6 | ((i13 >> 18) & 7168) | ((i13 >> 12) & 57344));
            composer2.startReplaceableGroup(1204592495);
            boolean zChanged2 = composer2.changed(mVar) | composer2.changed(onClose);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.g
                    @Override // oc.a
                    public final Object invoke() {
                        return b.b(mVar, onClose);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            composer2.endReplaceableGroup();
            BackHandlerKt.BackHandler(false, (oc.a) objRememberedValue2, composer2, 0, 1);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.s.a(activity, composer2, i13 & 14);
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new oc.p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.h
                @Override // oc.p
                public final Object invoke(Object obj, Object obj2) {
                    return b.a(activity, adViewModel, webView, i10, onButtonRendered, onClose, adWebViewRenderer, h0Var, bVar, bVar2, i11, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void a(kotlinx.coroutines.flow.m mVar, oc.a aVar) {
        if (((Boolean) mVar.getValue()).booleanValue()) {
            aVar.invoke();
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void a(@NotNull final Activity activity, @NotNull final WebView webView, final int i10, @NotNull final oc.l onButtonRendered, @NotNull final oc.a onClose, @NotNull final oc.w adWebViewRenderer, @Nullable final h0 h0Var, @Nullable Composer composer, final int i11) {
        int i12;
        int i13;
        Composer composer2;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(adWebViewRenderer, "adWebViewRenderer");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1336318846);
        if ((i11 & 6) == 0) {
            i12 = (composerStartRestartGroup.changed(activity) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= composerStartRestartGroup.changed(webView) ? 32 : 16;
        }
        if ((i11 & RendererCapabilities.MODE_SUPPORT_MASK) == 0) {
            i12 |= composerStartRestartGroup.changed(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= composerStartRestartGroup.changed(onButtonRendered) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= composerStartRestartGroup.changed(onClose) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= composerStartRestartGroup.changed(adWebViewRenderer) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            i12 |= composerStartRestartGroup.changed(h0Var) ? 1048576 : 524288;
        }
        int i14 = i12;
        if ((599187 & i14) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1336318846, i14, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.StaticAdWebViewScreen (AdWebViewRenderer.kt:270)");
            }
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), Color.Companion.m1857getBlack0d7_KjU(), null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            oc.a constructor = companion.getConstructor();
            oc.q qVarMaterializerOf = LayoutKt.materializerOf(modifierM202backgroundbw27NRU$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerStartRestartGroup.disableReusing();
            Composer composerM1380constructorimpl = Updater.m1380constructorimpl(composerStartRestartGroup);
            Updater.m1387setimpl(composerM1380constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1387setimpl(composerM1380constructorimpl, density, companion.getSetDensity());
            Updater.m1387setimpl(composerM1380constructorimpl, layoutDirection, companion.getSetLayoutDirection());
            Updater.m1387setimpl(composerM1380constructorimpl, viewConfiguration, companion.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            qVarMaterializerOf.invoke(SkippableUpdater.m1369boximpl(SkippableUpdater.m1370constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(-2137368960);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(1609892771);
            boolean zChanged = composerStartRestartGroup.changed(i10);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = StateFlowKt.MutableStateFlow(Boolean.valueOf(i10 == 0));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final kotlinx.coroutines.flow.m mVar = (kotlinx.coroutines.flow.m) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1609900314);
            boolean zChanged2 = composerStartRestartGroup.changed(adWebViewRenderer) | composerStartRestartGroup.changed(webView) | composerStartRestartGroup.changed(i10) | composerStartRestartGroup.changed(mVar) | composerStartRestartGroup.changed(onButtonRendered) | composerStartRestartGroup.changed(onClose) | composerStartRestartGroup.changed(h0Var);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                i13 = i14;
                composer2 = composerStartRestartGroup;
                oc.l lVar = new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.i
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return b.a(adWebViewRenderer, webView, i10, mVar, onButtonRendered, h0Var, onClose, (Context) obj);
                    }
                };
                composer2.updateRememberedValue(lVar);
                objRememberedValue2 = lVar;
            } else {
                i13 = i14;
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceableGroup();
            AndroidView_androidKt.AndroidView((oc.l) objRememberedValue2, null, null, composer2, 0, 6);
            composer2.startReplaceableGroup(1609912856);
            boolean zChanged3 = composer2.changed(mVar) | composer2.changed(onClose);
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                objRememberedValue3 = new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.j
                    @Override // oc.a
                    public final Object invoke() {
                        return b.e(mVar, onClose);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue3);
            }
            composer2.endReplaceableGroup();
            BackHandlerKt.BackHandler(false, (oc.a) objRememberedValue3, composer2, 0, 1);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.s.a(activity, composer2, i13 & 14);
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new oc.p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.k
                @Override // oc.p
                public final Object invoke(Object obj, Object obj2) {
                    return b.a(activity, webView, i10, onButtonRendered, onClose, adWebViewRenderer, h0Var, i11, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final View a(oc.w wVar, WebView webView, int i10, final kotlinx.coroutines.flow.m mVar, oc.l lVar, h0 h0Var, final oc.a aVar, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (View) wVar.invoke(it, webView, Integer.valueOf(i10), mVar, lVar, new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.f
            @Override // oc.a
            public final Object invoke() {
                return b.d(mVar, aVar);
            }
        }, h0Var, Dp.m4063boximpl(f52544a), Boolean.FALSE);
    }

    public static final i.a a(State<? extends i.a> state) {
        return state.getValue();
    }
}
