package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class MraidActivity extends ComponentActivity {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f50224u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f50225v = 8;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final kotlinx.coroutines.flow.l f50226w = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final kotlinx.coroutines.s f50227p = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final kotlin.f f50228q = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.a
        @Override // oc.a
        public final Object invoke() {
            return MraidActivity.b();
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a f50229r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public z f50230s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f50231t;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }

        public final boolean b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar) {
            return bVar instanceof b.f;
        }

        public static final kotlin.m a() {
            return kotlin.m.f77947a;
        }

        public final boolean a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.c adData, @NotNull z controller, @NotNull Context context, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q options, @Nullable h0 h0Var, @Nullable oc.a aVar, @Nullable oc.a aVar2, @NotNull oc.a onClick) {
            Intrinsics.checkNotNullParameter(adData, "adData");
            Intrinsics.checkNotNullParameter(controller, "controller");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            if (!a(controller)) {
                return false;
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b bVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b.f50241a;
            bVar.a(adData);
            bVar.a(h0Var);
            bVar.a(options.a());
            bVar.a(options.c());
            bVar.a(aVar);
            bVar.a(controller);
            bVar.c(aVar2);
            bVar.b(onClick);
            Intent intent = new Intent(context, (Class<?>) MraidActivity.class);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.a(intent, options.b());
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.b(intent, options.d());
            intent.setFlags(268435456);
            context.startActivity(intent);
            return true;
        }

        public final boolean a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar) {
            return Intrinsics.areEqual(bVar, b.e.f51790a);
        }

        public final boolean a(z zVar) {
            WebView webViewC;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b bVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b.f50241a;
            z zVarI = bVar.i();
            if (zVarI != null && !Intrinsics.areEqual(zVarI, zVar)) {
                return false;
            }
            bVar.a((z) null);
            ViewParent parent = (zVarI == null || (webViewC = zVarI.c()) == null) ? null : webViewC.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(zVarI.c());
            }
            bVar.a((oc.w) null);
            bVar.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.c) null);
            bVar.a((h0) null);
            Activity activityH = bVar.h();
            if (activityH != null) {
                activityH.finish();
            }
            bVar.a((Activity) null);
            return true;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50232a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.f50349b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.f50350c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.f50351e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f50232a = iArr;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity$onCreate$1", f = "MraidActivity.kt", i = {0}, l = {116}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
    public static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50234b;

        public c(jc.c<? super c> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar, jc.c<? super kotlin.m> cVar) {
            return ((c) create(bVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            c cVar2 = MraidActivity.this.new c(cVar);
            cVar2.f50234b = obj;
            return cVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50233a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b) this.f50234b;
                kotlinx.coroutines.flow.l lVar = MraidActivity.f50226w;
                this.f50234b = bVar2;
                this.f50233a = 1;
                if (lVar.emit(bVar2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = bVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b) this.f50234b;
                ResultKt.throwOnFailure(obj);
            }
            if (bVar instanceof b.a) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b.f50241a.e().invoke();
            } else {
                a aVar = MraidActivity.f50224u;
                if (aVar.b(bVar)) {
                    MraidActivity.this.finish();
                } else if (aVar.a(bVar)) {
                    MraidActivity.this.f50231t = true;
                    MraidActivity.this.finish();
                }
            }
            return kotlin.m.f77947a;
        }
    }

    public /* synthetic */ class e extends AdaptedFunctionReference implements oc.p {
        public e(Object obj) {
            super(2, obj, MraidActivity.class, "setOrientation", "setOrientation(Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/mraid/MraidJsCommand$SetOrientationProperties;)V", 4);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b0.f fVar, jc.c<? super kotlin.m> cVar) {
            return MraidActivity.b((MraidActivity) this.receiver, fVar, cVar);
        }
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a b() {
        return a.k.f49627a.b();
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a c() {
        return (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a) this.f50228q.getValue();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVarA;
        super.onCreate(bundle);
        com.moloco.sdk.internal.android_context.b.a(getApplicationContext());
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b bVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b.f50241a;
        bVar.a(this);
        oc.p pVarB = bVar.b();
        oc.w wVarC = bVar.c();
        if (wVarC == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidActivity", "can't display ad: MraidRenderer is missing", null, false, 12, null);
            finish();
            return;
        }
        z zVarI = bVar.i();
        if (zVarI == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidActivity", "can't display ad: mraid controller is missing", null, false, 12, null);
            finish();
            return;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.c cVarA = bVar.a();
        if (cVarA != null) {
            l0 l0VarF = a.h.f49611a.f();
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            aVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.g.a(cVarA, l0VarF, this, zVarI, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.d(intent), c());
        } else {
            aVarA = null;
        }
        if (aVarA == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidActivity", "can't display ad: mraid ad data is missing", null, false, 12, null);
            finish();
            return;
        }
        a(zVarI.e());
        FlowKt.launchIn(FlowKt.onEach(aVarA.a(), new c(null)), this.f50227p);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1048815572, true, new d(aVarA, zVarI, wVarC, pVarB)), 1, null);
        aVarA.d();
        this.f50229r = aVarA;
        this.f50230s = zVarI;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        oc.a aVarF;
        super.onDestroy();
        if (!this.f50231t && (aVarF = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b.f50241a.f()) != null) {
            aVarF.invoke();
        }
        oc.a aVarD = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b.f50241a.d();
        if (aVarD != null) {
            aVarD.invoke();
        }
        f50224u.a(this.f50230s);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar = this.f50229r;
        if (aVar != null) {
            aVar.destroy();
        }
        this.f50229r = null;
        CoroutineScopeKt.cancel$default(this.f50227p, null, 1, null);
    }

    public static final /* synthetic */ Object b(MraidActivity mraidActivity, b0.f fVar, jc.c cVar) {
        mraidActivity.a(fVar);
        return kotlin.m.f77947a;
    }

    public final void a(kotlinx.coroutines.flow.u uVar) {
        a((b0.f) uVar.getValue());
        FlowKt.launchIn(FlowKt.onEach(uVar, new e(this)), this.f50227p);
    }

    public final void a(b0.f fVar) {
        p pVarC;
        Integer numA;
        if (fVar == null || (pVarC = fVar.c()) == null || (numA = a(pVarC)) == null) {
            return;
        }
        setRequestedOrientation(numA.intValue());
    }

    public final Integer a(p pVar) {
        int i10 = b.f50232a[pVar.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 0;
        }
        if (i10 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final class d implements oc.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a f50237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ z f50238c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ oc.w f50239e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ oc.p f50240f;

        public /* synthetic */ class a extends FunctionReferenceImpl implements oc.a {
            public a(Object obj) {
                super(0, obj, z.class, "onSkipOrClose", "onSkipOrClose()V", 0);
            }

            public final void a() {
                ((z) this.receiver).B();
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return kotlin.m.f77947a;
            }
        }

        public d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar, z zVar, oc.w wVar, oc.p pVar) {
            this.f50237b = aVar;
            this.f50238c = zVar;
            this.f50239e = wVar;
            this.f50240f = pVar;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(Composer composer, int i10) {
            if ((i10 & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1048815572, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity.onCreate.<anonymous> (MraidActivity.kt:129)");
            }
            MraidActivity mraidActivity = MraidActivity.this;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar = this.f50237b;
            WebView webViewC = this.f50238c.c();
            Intent intent = MraidActivity.this.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            int iC = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.c(intent);
            composer.startReplaceableGroup(-674121804);
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.i
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return MraidActivity.d.a((a.AbstractC0733a.c) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            oc.l lVar = (oc.l) objRememberedValue;
            composer.endReplaceableGroup();
            z zVar = this.f50238c;
            composer.startReplaceableGroup(-674119755);
            boolean zChanged = composer.changed(zVar);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new a(zVar);
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceableGroup();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b.a(mraidActivity, aVar, webViewC, iC, lVar, (oc.a) ((KFunction) objRememberedValue2), this.f50239e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b.f50241a.g(), (oc.b) this.f50240f.invoke(composer, 0), com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.g.a(null, null, 0L, 0L, 0L, null, null, null, composer, 0, 255), composer, 24576);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return kotlin.m.f77947a;
        }

        public static final kotlin.m a(a.AbstractC0733a.c it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return kotlin.m.f77947a;
        }
    }
}
