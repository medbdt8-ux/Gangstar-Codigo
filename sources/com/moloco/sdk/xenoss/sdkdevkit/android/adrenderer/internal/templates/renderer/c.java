package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.graphics.Bitmap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.webkit.WebResourceErrorCompat;
import androidx.webkit.WebViewClientCompat;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.g;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.h;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.ktor.http.HttpStatusCode;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class c extends WebViewClientCompat {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f50606s = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f50607t = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f50608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MetricsRecorder f50609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f50610c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f50611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f50612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f50613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f50614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f50615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f50616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f50617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Job f50618l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Job f50619m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final m f50620n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Job f50621o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public g f50622p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f50623q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f50624r;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebViewClientImpl$handleRetry$1", f = "TemplateWebviewClientImpl.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50625a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WebView f50627c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(WebView webView, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f50627c = webView;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return c.this.new b(this.f50627c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50625a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = (((long) c.this.f50617k) * 1000) + 1000;
                this.f50625a = 1;
                if (DelayKt.delay(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) c.this.f50611e.getValue()).booleanValue()) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Skip reload; content already loaded after backoff", null, false, 12, null);
                return kotlin.m.f77947a;
            }
            Job job = c.this.f50621o;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            Job job2 = c.this.f50619m;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.f50627c.reload();
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Reload attempt: " + c.this.f50617k, null, false, 12, null);
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$c, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebViewClientImpl$onPageFinished$1", f = "TemplateWebviewClientImpl.kt", i = {}, l = {Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0669c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50628a;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$c$a */
        public static final class a implements f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c f50630a;

            public a(c cVar) {
                this.f50630a = cVar;
            }

            public final Object a(boolean z10, jc.c<? super kotlin.m> cVar) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Webview page pending error resolution: " + z10, null, false, 12, null);
                if (!z10) {
                    this.f50630a.d();
                }
                return kotlin.m.f77947a;
            }

            @Override // kotlinx.coroutines.flow.f
            public /* bridge */ /* synthetic */ Object emit(Object obj, jc.c cVar) {
                return a(((Boolean) obj).booleanValue(), cVar);
            }
        }

        public C0669c(jc.c<? super C0669c> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((C0669c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return c.this.new C0669c(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50628a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                m mVar = c.this.f50620n;
                a aVar = new a(c.this);
                this.f50628a = 1;
                if (mVar.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebViewClientImpl$pageFinished$3", f = "TemplateWebviewClientImpl.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50631a;

        public static final class a implements f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c f50633a;

            public a(c cVar) {
                this.f50633a = cVar;
            }

            public final Object a(boolean z10, jc.c<? super kotlin.m> cVar) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Content loaded event received, isSuccess: " + z10, null, false, 12, null);
                this.f50633a.f50611e.setValue(Boxing.boxBoolean(z10));
                Job job = this.f50633a.f50621o;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                MetricsRecorder metricsRecorder = this.f50633a.f50609b;
                com.moloco.sdk.acm.c cVar2 = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.Q.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                String strC = dVar.c();
                String str = LoginLogger.EVENT_EXTRAS_FAILURE;
                metricsRecorder.recordCountEvent(cVar2.withTag(strC, z10 ? "success" : LoginLogger.EVENT_EXTRAS_FAILURE));
                g gVar = this.f50633a.f50623q;
                if (gVar != null) {
                    MetricsRecorder metricsRecorder2 = this.f50633a.f50609b;
                    String strC2 = dVar.c();
                    if (z10) {
                        str = "success";
                    }
                    metricsRecorder2.recordTimerEvent(gVar.withTag(strC2, str));
                }
                if (z10) {
                    Job job2 = this.f50633a.f50618l;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                    this.f50633a.f50618l = null;
                    this.f50633a.f50617k = 0;
                }
                return kotlin.m.f77947a;
            }

            @Override // kotlinx.coroutines.flow.f
            public /* bridge */ /* synthetic */ Object emit(Object obj, jc.c cVar) {
                return a(((Boolean) obj).booleanValue(), cVar);
            }
        }

        public d(jc.c<? super d> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return c.this.new d(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50631a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                q qVarC = c.this.f50608a.c();
                a aVar = new a(c.this);
                this.f50631a = 1;
                if (qVarC.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public c(@NotNull h contentLoadedEventHandler, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(contentLoadedEventHandler, "contentLoadedEventHandler");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f50608a = contentLoadedEventHandler;
        this.f50609b = metricsRecorder;
        this.f50610c = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        Boolean bool = Boolean.FALSE;
        m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this.f50611e = mVarMutableStateFlow;
        this.f50612f = mVarMutableStateFlow;
        m mVarMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this.f50613g = mVarMutableStateFlow2;
        this.f50614h = FlowKt.asStateFlow(mVarMutableStateFlow2);
        m mVarMutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.f50615i = mVarMutableStateFlow3;
        this.f50616j = FlowKt.asStateFlow(mVarMutableStateFlow3);
        this.f50620n = StateFlowKt.MutableStateFlow(bool);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
        super.onPageFinished(webView, str);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Webview page finished loading has pending error: " + ((Boolean) this.f50620n.getValue()).booleanValue(), null, false, 12, null);
        this.f50609b.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.P.c()).withTag("pending_error", String.valueOf(((Boolean) this.f50620n.getValue()).booleanValue())));
        if (((Boolean) this.f50620n.getValue()).booleanValue()) {
            this.f50619m = BuildersKt__Builders_commonKt.launch$default(this.f50610c, null, null, new C0669c(null), 3, null);
        } else {
            d();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(@Nullable WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "HTML Page started loading", null, false, 12, null);
        this.f50609b.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.N.c()));
        this.f50622p = this.f50609b.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47962v.c());
        this.f50623q = this.f50609b.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47963w.c());
    }

    @Override // androidx.webkit.WebViewClientCompat
    public void onReceivedError(@NotNull final WebView view, @NotNull WebResourceRequest request, @NotNull final WebResourceErrorCompat error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
        this.f50620n.setValue(Boolean.TRUE);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Received error: " + error.getErrorCode() + ", with description: " + ((Object) error.getDescription()) + " for url: " + request.getUrl() + " ad isLoaded: " + ((Boolean) this.f50612f.getValue()).booleanValue() + ", isPageFinished: " + ((Boolean) this.f50614h.getValue()).booleanValue(), null, false, 12, null);
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ContentChecker.isRequiredContent('");
        sb2.append(string);
        sb2.append("');");
        view.evaluateJavascript(sb2.toString(), new ValueCallback() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.d
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                c.a(this.f50634a, error, view, (String) obj);
            }
        });
        super.onReceivedError(view, request, error);
    }

    @Override // androidx.webkit.WebViewClientCompat, android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onReceivedHttpError(@NotNull final WebView view, @NotNull WebResourceRequest request, @NotNull final WebResourceResponse errorResponse) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        this.f50620n.setValue(Boolean.TRUE);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", '[' + Thread.currentThread().getName() + "] Received HTTP error: " + Integer.valueOf(errorResponse.getStatusCode()) + ", with description: " + errorResponse.getReasonPhrase() + " for url: " + request.getUrl(), null, false, 12, null);
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ContentChecker.isRequiredContent('");
        sb2.append(string);
        sb2.append("');");
        view.evaluateJavascript(sb2.toString(), new ValueCallback() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.e
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                c.a(this.f50637a, errorResponse, view, (String) obj);
            }
        });
        super.onReceivedHttpError(view, request, errorResponse);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(@NotNull WebView view, @Nullable RenderProcessGoneDetail renderProcessGoneDetail) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f50609b.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.I.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47934b.c(), "render_process_gone_error").withTag("is_loaded", String.valueOf(((Boolean) this.f50612f.getValue()).booleanValue())));
        this.f50615i.setValue(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l.f50677f);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "onRenderProcessGone", null, false, 12, null);
        this.f50620n.setValue(Boolean.FALSE);
        return true;
    }

    @NotNull
    public final u b() {
        return this.f50612f;
    }

    @NotNull
    public final u c() {
        return this.f50614h;
    }

    public final void d() {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HTML Page finished loading is success: ");
        sb2.append(this.f50616j.getValue() == null);
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", sb2.toString(), null, false, 12, null);
        this.f50613g.setValue(Boolean.TRUE);
        if (this.f50616j.getValue() == null) {
            MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Waiting for content HTML assets to load or error out", null, false, 12, null);
            MetricsRecorder metricsRecorder = this.f50609b;
            com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.O.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
            metricsRecorder.recordCountEvent(cVar.withTag(dVar.c(), "success"));
            g gVar = this.f50622p;
            if (gVar != null) {
                this.f50609b.recordTimerEvent(gVar.withTag(dVar.c(), "success"));
            }
            this.f50621o = BuildersKt__Builders_commonKt.launch$default(this.f50610c, null, null, new d(null), 3, null);
            return;
        }
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Unrecoverable error occurred, not setting isLoaded to true", null, false, 12, null);
        this.f50611e.setValue(Boolean.FALSE);
        Job job = this.f50621o;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.f50618l;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.f50618l = null;
        MetricsRecorder metricsRecorder2 = this.f50609b;
        com.moloco.sdk.acm.c cVar2 = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.O.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
        com.moloco.sdk.acm.c cVarWithTag = cVar2.withTag(dVar2.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
        com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
        String strC = dVar3.c();
        String str = this.f50624r;
        if (str == null) {
            str = "unknown";
        }
        metricsRecorder2.recordCountEvent(cVarWithTag.withTag(strC, str));
        g gVar2 = this.f50622p;
        if (gVar2 != null) {
            MetricsRecorder metricsRecorder3 = this.f50609b;
            g gVarWithTag = gVar2.withTag(dVar2.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            String strC2 = dVar3.c();
            String str2 = this.f50624r;
            metricsRecorder3.recordTimerEvent(gVarWithTag.withTag(strC2, str2 != null ? str2 : "unknown"));
        }
    }

    public final boolean e() {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("retryCount: ");
        sb2.append(this.f50617k);
        sb2.append(", MAX_RETRY_LIMIT: 5, retryCount < MAX_RETRY_LIMIT: ");
        sb2.append(this.f50617k < 5);
        MolocoLogger.debug$default(molocoLogger, "TemplateWebViewClientImpl", sb2.toString(), false, 4, null);
        return this.f50617k < 5;
    }

    @NotNull
    public final u a() {
        return this.f50616j;
    }

    public static final void a(c cVar, WebResourceErrorCompat webResourceErrorCompat, WebView webView, String str) {
        boolean z10 = Boolean.parseBoolean(str);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", '[' + Thread.currentThread().getName() + "] Content type with webview error is required: " + z10, null, false, 12, null);
        if (z10) {
            if (!((Boolean) cVar.f50612f.getValue()).booleanValue()) {
                if (!com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.h.a(webResourceErrorCompat.getDescription().toString()).e()) {
                    if (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.h.a(webResourceErrorCompat.getDescription().toString()).f() && cVar.e()) {
                        cVar.a(webResourceErrorCompat.getDescription().toString(), webResourceErrorCompat.getErrorCode(), webView);
                    } else {
                        cVar.a(webResourceErrorCompat.getDescription().toString(), webResourceErrorCompat.getErrorCode(), com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l.f50675c);
                    }
                } else {
                    cVar.f50609b.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.K.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag("required", "true").withTag(com.moloco.sdk.internal.client_metrics_data.d.f47934b.c(), String.valueOf(webResourceErrorCompat.getDescription())).withTag("status_code", String.valueOf(webResourceErrorCompat.getErrorCode())).withTag("is_loaded", String.valueOf(((Boolean) cVar.f50612f.getValue()).booleanValue())));
                    MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Ignoring error: " + ((Object) webResourceErrorCompat.getDescription()) + " with code: " + webResourceErrorCompat.getErrorCode() + " since it's marked to be ignored pre load", null, false, 12, null);
                }
            } else {
                MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Webview is already showing and received error: " + ((Object) webResourceErrorCompat.getDescription()), null, false, 12, null);
                if (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.h.a(webResourceErrorCompat.getDescription().toString()).g()) {
                    cVar.a(webResourceErrorCompat.getDescription().toString(), webResourceErrorCompat.getErrorCode(), com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l.f50675c);
                } else {
                    cVar.f50609b.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.K.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag("required", "true").withTag(com.moloco.sdk.internal.client_metrics_data.d.f47934b.c(), String.valueOf(webResourceErrorCompat.getDescription())).withTag("status_code", String.valueOf(webResourceErrorCompat.getErrorCode())).withTag("is_loaded", String.valueOf(((Boolean) cVar.f50612f.getValue()).booleanValue())));
                    MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Webview is already showing but received " + ((Object) webResourceErrorCompat.getDescription()) + ", not setting unrecoverable error", null, false, 12, null);
                }
            }
        } else {
            MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Content is not required, not setting unrecoverable error", null, false, 12, null);
            cVar.f50609b.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.I.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag("required", TJAdUnitConstants.String.FALSE).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47934b.c(), String.valueOf(webResourceErrorCompat.getDescription())).withTag("status_code", String.valueOf(webResourceErrorCompat.getErrorCode())).withTag("is_loaded", String.valueOf(((Boolean) cVar.f50612f.getValue()).booleanValue())));
        }
        cVar.f50620n.setValue(Boolean.FALSE);
    }

    public final void a(String str, int i10, WebView webView) {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Retrying error... Attempt: " + (this.f50617k + 1), null, false, 12, null);
        this.f50617k = this.f50617k + 1;
        this.f50609b.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.J.c()).withTag("required", "true").withTag(com.moloco.sdk.internal.client_metrics_data.d.f47938g.c(), String.valueOf(this.f50617k)).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47934b.c(), String.valueOf(str)).withTag("status_code", String.valueOf(i10)));
        Job job = this.f50618l;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f50618l = BuildersKt__Builders_commonKt.launch$default(this.f50610c, null, null, new b(webView, null), 3, null);
    }

    public final void a(String str, int i10, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l lVar) {
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Setting unrecoverable error with description: " + str + ", code: " + i10 + ", errorType: " + lVar, null, false, 12, null);
        this.f50609b.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.I.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag("required", "true").withTag(com.moloco.sdk.internal.client_metrics_data.d.f47934b.c(), String.valueOf(str)).withTag("status_code", String.valueOf(i10)).withTag("is_loaded", String.valueOf(((Boolean) this.f50612f.getValue()).booleanValue())));
        this.f50624r = str;
        this.f50615i.setValue(lVar);
    }

    public static final void a(c cVar, WebResourceResponse webResourceResponse, WebView webView, String str) {
        boolean z10 = Boolean.parseBoolean(str);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", '[' + Thread.currentThread().getName() + "] Content isRequired with http error: " + z10, null, false, 12, null);
        if (z10) {
            if (((Boolean) cVar.f50612f.getValue()).booleanValue()) {
                cVar.f50609b.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.K.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag("required", "true").withTag(com.moloco.sdk.internal.client_metrics_data.d.f47934b.c(), String.valueOf(webResourceResponse.getStatusCode())).withTag("is_loaded", String.valueOf(((Boolean) cVar.f50612f.getValue()).booleanValue())));
                MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Webview is already showing but received HTTP " + webResourceResponse.getStatusCode() + ", not setting unrecoverable error", null, false, 12, null);
            } else if (cVar.a(webResourceResponse.getStatusCode()) && cVar.e()) {
                cVar.a(String.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getStatusCode(), webView);
            } else {
                cVar.a(String.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getStatusCode(), com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l.f50676e);
                MolocoLogger.warn$default(molocoLogger, "TemplateWebViewClientImpl", "Setting unrecoverable error: " + cVar.f50616j.getValue(), null, false, 12, null);
            }
        } else {
            MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Content is not required, not setting unrecoverable error", null, false, 12, null);
            cVar.f50609b.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.I.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag("required", TJAdUnitConstants.String.FALSE).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47934b.c(), String.valueOf(webResourceResponse.getStatusCode())).withTag("is_loaded", String.valueOf(((Boolean) cVar.f50612f.getValue()).booleanValue())));
        }
        cVar.f50620n.setValue(Boolean.FALSE);
    }

    public final boolean a(int i10) {
        HttpStatusCode.a aVar = HttpStatusCode.f69446c;
        return i10 == aVar.getTooManyRequests().getValue() || i10 == aVar.getRequestTimeout().getValue() || i10 < 400 || i10 >= 500;
    }
}
