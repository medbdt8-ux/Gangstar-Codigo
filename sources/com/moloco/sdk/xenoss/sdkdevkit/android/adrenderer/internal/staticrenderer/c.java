package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.webkit.WebViewClientCompat;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class c extends WebViewClientCompat implements h0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f50467n = new a(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f50468o = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f50469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.s f50470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f50471c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f50472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f50473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f50474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f50475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f50476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f50477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l f50478k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q f50479l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a f50480m;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.WebViewClientImpl$shouldOverrideUrlLoading$1$1$1", f = "WebViewClientImpl.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50481a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f50483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a f50484d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a aVar, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f50483c = str;
            this.f50484d = aVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return c.this.new b(this.f50483c, this.f50484d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50481a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.internal.services.s sVar = c.this.f50470b;
                String str = this.f50483c;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a aVar = this.f50484d;
                i0 i0VarE = c.this.e();
                l lVar = c.this.f50478k;
                this.f50481a = 1;
                if (sVar.a(str, aVar, i0VarE, lVar, this) == coroutine_suspended) {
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
    }

    public /* synthetic */ c(s sVar, com.moloco.sdk.internal.services.s sVar2, i0 i0Var, int i10, kotlin.jvm.internal.l lVar) {
        this(sVar, sVar2, (i10 & 4) != 0 ? j.a() : i0Var);
    }

    @VisibleForTesting
    public static /* synthetic */ void j() {
    }

    public final void c() {
        this.f50472e.setValue(Boolean.TRUE);
    }

    @NotNull
    public final i0 e() {
        return this.f50471c;
    }

    @NotNull
    public final q f() {
        return this.f50479l;
    }

    @Nullable
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a i() {
        return this.f50480m;
    }

    @NotNull
    public final u l() {
        return this.f50477j;
    }

    @NotNull
    public final u m() {
        return this.f50473f;
    }

    @NotNull
    public final u o() {
        return this.f50475h;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
        super.onPageFinished(webView, str);
        m mVar = this.f50472e;
        Boolean bool = Boolean.TRUE;
        mVar.setValue(bool);
        this.f50474g.setValue(bool);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@Nullable WebView webView, int i10, @Nullable String str, @Nullable String str2) {
        super.onReceivedError(webView, i10, str, str2);
        this.f50476i.setValue(g.f50003c);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "WebViewClientImpl", "onReceivedError " + str, null, false, 12, null);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(@Nullable WebView webView, @Nullable RenderProcessGoneDetail renderProcessGoneDetail) {
        this.f50476i.setValue(g.f50004e);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "WebViewClientImpl", "onRenderProcessGone", null, false, 12, null);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a aVar;
        if (str == null || (aVar = this.f50480m) == null) {
            return true;
        }
        BuildersKt__Builders_commonKt.launch$default(this.f50469a, null, null, new b(str, aVar, null), 3, null);
        return true;
    }

    public final void a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a adTouch) {
        Intrinsics.checkNotNullParameter(adTouch, "adTouch");
        this.f50480m = adTouch;
    }

    public c(@NotNull s scope, @NotNull com.moloco.sdk.internal.services.s clickthroughService, @NotNull i0 buttonTracker) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(clickthroughService, "clickthroughService");
        Intrinsics.checkNotNullParameter(buttonTracker, "buttonTracker");
        this.f50469a = scope;
        this.f50470b = clickthroughService;
        this.f50471c = buttonTracker;
        Boolean bool = Boolean.FALSE;
        m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this.f50472e = mVarMutableStateFlow;
        this.f50473f = mVarMutableStateFlow;
        m mVarMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this.f50474g = mVarMutableStateFlow2;
        this.f50475h = FlowKt.asStateFlow(mVarMutableStateFlow2);
        m mVarMutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.f50476i = mVarMutableStateFlow3;
        this.f50477j = FlowKt.asStateFlow(mVarMutableStateFlow3);
        l lVarMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.f50478k = lVarMutableSharedFlow$default;
        this.f50479l = lVarMutableSharedFlow$default;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.f50471c.a(button);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c.EnumC0735a buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.f50471c.a(buttonType);
    }
}
