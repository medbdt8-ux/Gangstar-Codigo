package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.scheduling.b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3848e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.n;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"SetJavaScriptEnabled", "ViewConstructor"})
public final class a extends h0 implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f50448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.s f50449c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0 f50450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f50451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f50452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f50453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f50454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f50455j;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a$a, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticWebView$loadHtml$2", f = "StaticWebView.kt", i = {}, l = {Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0654a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50456a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f50458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f50459d;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a$a$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticWebView$loadHtml$2$isLoadOperationTimedOut$1", f = "StaticWebView.kt", i = {}, l = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0655a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f50460a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a f50461b;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a$a$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticWebView$loadHtml$2$isLoadOperationTimedOut$1$1", f = "StaticWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0656a extends SuspendLambda implements oc.q {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f50462a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ boolean f50463b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public /* synthetic */ Object f50464c;

                public C0656a(jc.c<? super C0656a> cVar) {
                    super(3, cVar);
                }

                public final Object a(boolean z10, g gVar, jc.c<? super Pair<Boolean, ? extends g>> cVar) {
                    C0656a c0656a = new C0656a(cVar);
                    c0656a.f50463b = z10;
                    c0656a.f50464c = gVar;
                    return c0656a.invokeSuspend(m.f77947a);
                }

                @Override // oc.q
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return a(((Boolean) obj).booleanValue(), (g) obj2, (jc.c) obj3);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f50462a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    boolean z10 = this.f50463b;
                    return TuplesKt.to(Boxing.boxBoolean(z10), (g) this.f50464c);
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a$a$a$b */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticWebView$loadHtml$2$isLoadOperationTimedOut$1$2", f = "StaticWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class b extends SuspendLambda implements p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f50465a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ Object f50466b;

                public b(jc.c<? super b> cVar) {
                    super(2, cVar);
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Pair<Boolean, ? extends g> pair, jc.c<? super Boolean> cVar) {
                    return ((b) create(pair, cVar)).invokeSuspend(m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<m> create(Object obj, jc.c<?> cVar) {
                    b bVar = new b(cVar);
                    bVar.f50466b = obj;
                    return bVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f50465a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.f50466b;
                    return Boxing.boxBoolean(((Boolean) pair.component1()).booleanValue() || ((g) pair.component2()) != null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0655a(a aVar, jc.c<? super C0655a> cVar) {
                super(2, cVar);
                this.f50461b = aVar;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super Pair<Boolean, ? extends g>> cVar) {
                return ((C0655a) create(sVar, cVar)).invokeSuspend(m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<m> create(Object obj, jc.c<?> cVar) {
                return new C0655a(this.f50461b, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f50460a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    e eVarFlowCombine = FlowKt.flowCombine(this.f50461b.f50452g.m(), this.f50461b.f50452g.l(), new C0656a(null));
                    b bVar = new b(null);
                    this.f50460a = 1;
                    obj = FlowKt.first(eVarFlowCombine, bVar, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0654a(String str, long j10, jc.c<? super C0654a> cVar) {
            super(2, cVar);
            this.f50458c = str;
            this.f50459d = j10;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super l0> cVar) {
            return ((C0654a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return a.this.new C0654a(this.f50458c, this.f50459d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50456a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    a aVar = a.this;
                    C3848e.a(aVar, aVar.getHtmlCssFixer().a(this.f50458c));
                    long j10 = this.f50459d;
                    C0655a c0655a = new C0655a(a.this, null);
                    this.f50456a = 1;
                    obj = TimeoutKt.m8814withTimeoutOrNullKLykuaI(j10, c0655a, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e10) {
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "StaticWebView", "loadHtml", e10, false, 8, null);
                    return new l0.a(g.f50002b);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj == null) {
                a.this.f50452g.c();
            }
            boolean zBooleanValue = ((Boolean) a.this.f50452g.m().getValue()).booleanValue();
            g gVar = (g) a.this.f50452g.l().getValue();
            return gVar != null ? new l0.a(gVar) : zBooleanValue ? new l0.b(m.f77947a) : new l0.a(g.f50001a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ a(Context context, s sVar, com.moloco.sdk.internal.services.s sVar2, i0 i0Var, boolean z10, c cVar, int i10, l lVar) {
        s sVarCoroutineScope = (i10 & 2) != 0 ? CoroutineScopeKt.CoroutineScope(b.a().getMain()) : sVar;
        this(context, sVarCoroutineScope, sVar2, i0Var, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? new c(sVarCoroutineScope, sVar2, i0Var) : cVar);
    }

    @NotNull
    public final u c() {
        return this.f50455j;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h0, android.webkit.WebView
    public void destroy() {
        super.destroy();
        CoroutineScopeKt.cancel$default(this.f50448b, null, 1, null);
    }

    @NotNull
    public final q getClickthroughEvent() {
        return this.f50454i;
    }

    @NotNull
    public final u getUnrecoverableError() {
        return this.f50453h;
    }

    @Override // android.webkit.WebView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f50451f) {
            return false;
        }
        if (event.getAction() == 0) {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            this.f50452g.a(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a(n.first(iArr), n.last(iArr), getHeight(), getWidth(), (int) (event.getX() + n.first(iArr)), (int) (event.getY() + n.last(iArr))));
        }
        return super.onTouchEvent(event);
    }

    @Nullable
    public final Object a(@NotNull String str, long j10, @NotNull jc.c<? super l0> cVar) {
        return BuildersKt.withContext(b.a().getMain(), new C0654a(str, j10, null), cVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.f50452g.a(button);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, @NotNull s scope, @NotNull com.moloco.sdk.internal.services.s clickthroughService, @NotNull i0 buttonTracker, boolean z10, @NotNull c webViewClientImpl) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(clickthroughService, "clickthroughService");
        Intrinsics.checkNotNullParameter(buttonTracker, "buttonTracker");
        Intrinsics.checkNotNullParameter(webViewClientImpl, "webViewClientImpl");
        this.f50448b = scope;
        this.f50449c = clickthroughService;
        this.f50450e = buttonTracker;
        this.f50451f = z10;
        this.f50452g = webViewClientImpl;
        setWebViewClient(webViewClientImpl);
        setScrollBarStyle(0);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        setBackgroundColor(0);
        setVisibility(8);
        this.f50453h = webViewClientImpl.l();
        this.f50454i = webViewClientImpl.f();
        this.f50455j = webViewClientImpl.o();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c.EnumC0735a buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.f50452g.a(buttonType);
    }
}
