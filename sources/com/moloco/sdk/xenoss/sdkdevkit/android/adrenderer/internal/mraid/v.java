package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.webkit.WebViewClientCompat;
import com.gameloft.adsmanager.JavaUtils;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3848e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"SetJavaScriptEnabled", "ViewConstructor"})
public final class v extends h0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f50384f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f50385g = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f50386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f50387c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f50388e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidWebView$loadHtml$2", f = "MraidWebView.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f50390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ v f50391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f50392d;

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidWebView$loadHtml$2$1", f = "MraidWebView.kt", i = {}, l = {JavaUtils.Constants.TABLET_HEIGHT_DP}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f50393a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f50394b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ v f50395c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ String f50396d;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.v$b$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidWebView$loadHtml$2$1$1", f = "MraidWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0650a extends SuspendLambda implements oc.q {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f50397a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ boolean f50398b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public /* synthetic */ Object f50399c;

                public C0650a(jc.c<? super C0650a> cVar) {
                    super(3, cVar);
                }

                public final Object a(boolean z10, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d dVar, jc.c<? super Pair<Boolean, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d>> cVar) {
                    C0650a c0650a = new C0650a(cVar);
                    c0650a.f50398b = z10;
                    c0650a.f50399c = dVar;
                    return c0650a.invokeSuspend(kotlin.m.f77947a);
                }

                @Override // oc.q
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return a(((Boolean) obj).booleanValue(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) obj2, (jc.c) obj3);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f50397a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    boolean z10 = this.f50398b;
                    return TuplesKt.to(Boxing.boxBoolean(z10), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) this.f50399c);
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.v$b$a$b, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidWebView$loadHtml$2$1$2", f = "MraidWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0651b extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f50400a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ Object f50401b;

                public C0651b(jc.c<? super C0651b> cVar) {
                    super(2, cVar);
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Pair<Boolean, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d> pair, jc.c<? super Boolean> cVar) {
                    return ((C0651b) create(pair, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    C0651b c0651b = new C0651b(cVar);
                    c0651b.f50401b = obj;
                    return c0651b;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f50400a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.f50401b;
                    return Boxing.boxBoolean(((Boolean) pair.component1()).booleanValue() || ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) pair.component2()) != null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z10, v vVar, String str, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f50394b = z10;
                this.f50395c = vVar;
                this.f50396d = str;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super l0> cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new a(this.f50394b, this.f50395c, this.f50396d, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f50393a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        if (this.f50394b) {
                            Context context = this.f50395c.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            C3848e.a(this.f50395c, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.x(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.r(context), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.t(), null, 4, null).a(this.f50396d));
                        } else {
                            C3848e.a(this.f50395c, this.f50396d);
                        }
                        kotlinx.coroutines.flow.e eVarFlowCombine = FlowKt.flowCombine(this.f50395c.f50386b.b(), this.f50395c.f50386b.a(), new C0650a(null));
                        C0651b c0651b = new C0651b(null);
                        this.f50393a = 1;
                        obj = FlowKt.first(eVarFlowCombine, c0651b, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e10) {
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidWebView", e10.toString(), null, false, 12, null);
                        return new l0.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.f49979c);
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Pair pair = (Pair) obj;
                boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d dVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) pair.component2();
                return dVar != null ? new l0.a(dVar) : zBooleanValue ? new l0.b(new c(null, 1, null)) : new l0.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.f49980e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z10, v vVar, String str, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f50390b = z10;
            this.f50391c = vVar;
            this.f50392d = str;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super l0> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new b(this.f50390b, this.f50391c, this.f50392d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50389a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext main = com.moloco.sdk.internal.scheduling.b.a().getMain();
                a aVar = new a(this.f50390b, this.f50391c, this.f50392d, null);
                this.f50389a = 1;
                obj = BuildersKt.withContext(main, aVar, this);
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
    public v(@NotNull Context context, @NotNull c0 mraidJsCommandUrlSource) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mraidJsCommandUrlSource, "mraidJsCommandUrlSource");
        WebView.setWebContentsDebuggingEnabled(false);
        setScrollBarStyle(0);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setScrollContainer(false);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setMediaPlaybackRequiresUserGesture(true);
        setVisibility(8);
        w wVar = new w(context, mraidJsCommandUrlSource);
        setWebViewClient(wVar);
        this.f50386b = wVar;
        this.f50387c = wVar.b();
        this.f50388e = wVar.a();
    }

    @NotNull
    public final kotlinx.coroutines.flow.u c() {
        return this.f50387c;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h0, android.webkit.WebView
    public void destroy() {
        super.destroy();
        setWebViewClient(new WebViewClientCompat());
    }

    @NotNull
    public final kotlinx.coroutines.flow.u getUnrecoverableError() {
        return this.f50388e;
    }

    @Nullable
    public final Object a(@NotNull String str, boolean z10, @NotNull jc.c<? super l0> cVar) {
        return CoroutineScopeKt.coroutineScope(new b(z10, this, str, null), cVar);
    }
}
