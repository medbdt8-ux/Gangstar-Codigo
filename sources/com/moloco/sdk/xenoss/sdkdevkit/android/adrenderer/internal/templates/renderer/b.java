package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.common_adapter_internal.AdapterAccess;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.h;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"SetJavaScriptEnabled", "ViewConstructor"})
public final class b extends WebView {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f50569j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f50570k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f50571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f50572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MetricsRecorder f50573c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c f50574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f50575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f50576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f50577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f50578i;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$b, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2", f = "TemplateWebView.kt", i = {0, 0}, l = {145}, m = "invokeSuspend", n = {"timerEvent", "webViewVersion"}, s = {"L$0", "L$1"})
    public static final class C0663b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f50579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f50580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f50581c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f50583e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ long f50584f;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$b$a */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1", f = "TemplateWebView.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f50585a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f50586b;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$b$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1$1", f = "TemplateWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0664a extends SuspendLambda implements q {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f50587a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ boolean f50588b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public /* synthetic */ Object f50589c;

                public C0664a(jc.c<? super C0664a> cVar) {
                    super(3, cVar);
                }

                public final Object a(boolean z10, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l lVar, jc.c<? super Pair<Boolean, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l>> cVar) {
                    C0664a c0664a = new C0664a(cVar);
                    c0664a.f50588b = z10;
                    c0664a.f50589c = lVar;
                    return c0664a.invokeSuspend(kotlin.m.f77947a);
                }

                @Override // oc.q
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return a(((Boolean) obj).booleanValue(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l) obj2, (jc.c) obj3);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f50587a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    boolean z10 = this.f50588b;
                    return TuplesKt.to(Boxing.boxBoolean(z10), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l) this.f50589c);
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$b$a$b, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1$2", f = "TemplateWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0665b extends SuspendLambda implements p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f50590a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ Object f50591b;

                public C0665b(jc.c<? super C0665b> cVar) {
                    super(2, cVar);
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Pair<Boolean, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l> pair, jc.c<? super Boolean> cVar) {
                    return ((C0665b) create(pair, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    C0665b c0665b = new C0665b(cVar);
                    c0665b.f50591b = obj;
                    return c0665b;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f50590a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.f50591b;
                    return Boxing.boxBoolean(((Boolean) pair.component1()).booleanValue() || ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l) pair.component2()) != null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f50586b = bVar;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super Pair<Boolean, ? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l>> cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new a(this.f50586b, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f50585a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.e eVarFlowCombine = FlowKt.flowCombine(this.f50586b.f50574e.b(), this.f50586b.f50574e.a(), new C0664a(null));
                    C0665b c0665b = new C0665b(null);
                    this.f50585a = 1;
                    obj = FlowKt.first(eVarFlowCombine, c0665b, this);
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
        public C0663b(String str, long j10, jc.c<? super C0663b> cVar) {
            super(2, cVar);
            this.f50583e = str;
            this.f50584f = j10;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super l0> cVar) {
            return ((C0663b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return b.this.new C0663b(this.f50583e, this.f50584f, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.moloco.sdk.acm.g gVarStartTimerEvent;
            Object objM8814withTimeoutOrNullKLykuaI;
            String str;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50581c;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                gVarStartTimerEvent = b.this.f50573c.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47959s.c());
                String strB = b.this.b();
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebView", "Loading ad in webView, with webview version: " + strB, null, false, 12, null);
                try {
                    b.this.loadDataWithBaseURL(null, this.f50583e, "text/html", "UTF-8", null);
                    long j10 = this.f50584f;
                    a aVar = new a(b.this, null);
                    this.f50579a = gVarStartTimerEvent;
                    this.f50580b = strB;
                    this.f50581c = 1;
                    objM8814withTimeoutOrNullKLykuaI = TimeoutKt.m8814withTimeoutOrNullKLykuaI(j10, aVar, this);
                    if (objM8814withTimeoutOrNullKLykuaI == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = strB;
                } catch (Exception e10) {
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateWebView", "loadHtml failed to load the provided html", e10, false, 8, null);
                    MetricsRecorder metricsRecorder = b.this.f50573c;
                    com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.H.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                    com.moloco.sdk.acm.c cVarWithTag = cVar.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
                    com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
                    metricsRecorder.recordCountEvent(cVarWithTag.withTag(dVar2.c(), "invalid_url").withTag("webview_version", strB));
                    b.this.f50573c.recordTimerEvent(gVarStartTimerEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar2.c(), "invalid_url").withTag("webview_version", strB));
                    return new l0.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l.f50674b);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.f50580b;
                gVarStartTimerEvent = (com.moloco.sdk.acm.g) this.f50579a;
                ResultKt.throwOnFailure(obj);
                objM8814withTimeoutOrNullKLykuaI = obj;
            }
            if (objM8814withTimeoutOrNullKLykuaI == null) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateWebView", "Ad failed to load due to timeout", null, false, 12, null);
                MetricsRecorder metricsRecorder2 = b.this.f50573c;
                com.moloco.sdk.acm.c cVar2 = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.H.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                com.moloco.sdk.acm.c cVarWithTag2 = cVar2.withTag(dVar3.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
                com.moloco.sdk.internal.client_metrics_data.d dVar4 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
                metricsRecorder2.recordCountEvent(cVarWithTag2.withTag(dVar4.c(), "timeout_error").withTag("webview_version", str));
                b.this.f50573c.recordTimerEvent(gVarStartTimerEvent.withTag(dVar3.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar4.c(), "timeout_error").withTag("webview_version", str));
                return new l0.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l.f50678g);
            }
            boolean zBooleanValue = ((Boolean) b.this.f50574e.b().getValue()).booleanValue();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l lVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l) b.this.f50574e.a().getValue();
            if (lVar != null) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateWebView", "Ad failed to load due to unrecoverable error: " + lVar.name(), null, false, 12, null);
                MetricsRecorder metricsRecorder3 = b.this.f50573c;
                com.moloco.sdk.acm.c cVar3 = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.H.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                com.moloco.sdk.acm.c cVarWithTag3 = cVar3.withTag(dVar5.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
                com.moloco.sdk.internal.client_metrics_data.d dVar6 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
                metricsRecorder3.recordCountEvent(cVarWithTag3.withTag(dVar6.c(), lVar.name()).withTag("webview_version", str));
                b.this.f50573c.recordTimerEvent(gVarStartTimerEvent.withTag(dVar5.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar6.c(), lVar.name()).withTag("webview_version", str));
                return new l0.a(lVar);
            }
            if (zBooleanValue) {
                MetricsRecorder metricsRecorder4 = b.this.f50573c;
                com.moloco.sdk.acm.c cVar4 = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.H.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar7 = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                metricsRecorder4.recordCountEvent(cVar4.withTag(dVar7.c(), "success").withTag("webview_version", str));
                b.this.f50573c.recordTimerEvent(gVarStartTimerEvent.withTag(dVar7.c(), "success").withTag("webview_version", str));
                return new l0.b(kotlin.m.f77947a);
            }
            MetricsRecorder metricsRecorder5 = b.this.f50573c;
            com.moloco.sdk.acm.c cVar5 = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.H.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar8 = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
            com.moloco.sdk.acm.c cVarWithTag4 = cVar5.withTag(dVar8.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar9 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
            metricsRecorder5.recordCountEvent(cVarWithTag4.withTag(dVar9.c(), "unknown_error").withTag("webview_version", str));
            b.this.f50573c.recordTimerEvent(gVarStartTimerEvent.withTag(dVar8.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar9.c(), "unknown_error").withTag("webview_version", str));
            return new l0.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l.f50673a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$startCollectingPlaylistItemDisplaying$1", f = "TemplateWebView.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50592a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a f50594c;

        public static final class a implements f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b f50595a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a f50596b;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$c$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$startCollectingPlaylistItemDisplaying$1$1$1", f = "TemplateWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0666a extends SuspendLambda implements p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f50597a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f50598b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ g.a f50599c;

                /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$c$a$a$a, reason: collision with other inner class name */
                public /* synthetic */ class C0667a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public static final /* synthetic */ int[] f50600a;

                    static {
                        int[] iArr = new int[g.a.values().length];
                        try {
                            iArr[g.a.f50725e.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[g.a.f50724c.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        f50600a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0666a(b bVar, g.a aVar, jc.c<? super C0666a> cVar) {
                    super(2, cVar);
                    this.f50598b = bVar;
                    this.f50599c = aVar;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
                    return ((C0666a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    return new C0666a(this.f50598b, this.f50599c, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f50597a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    WebSettings settings = this.f50598b.getSettings();
                    int i10 = C0667a.f50600a[this.f50599c.ordinal()];
                    settings.setMediaPlaybackRequiresUserGesture(i10 != 1 ? i10 != 2 ? this.f50598b.getSettings().getMediaPlaybackRequiresUserGesture() : false : true);
                    return kotlin.m.f77947a;
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$c$a$b, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$startCollectingPlaylistItemDisplaying$1$1", f = "TemplateWebView.kt", i = {0, 0}, l = {85}, m = "emit", n = {"this", "creativeType"}, s = {"L$0", "L$1"})
            public static final class C0668b extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public Object f50601a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public Object f50602b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public /* synthetic */ Object f50603c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public int f50605e;

                public C0668b(jc.c<? super C0668b> cVar) {
                    super(cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f50603c = obj;
                    this.f50605e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(b bVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a aVar) {
                this.f50595a = bVar;
                this.f50596b = aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.f
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g.a r12, jc.c<? super kotlin.m> r13) {
                /*
                    Method dump skipped, instruction units count: 253
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b.c.a.emit(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g$a, jc.c):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a aVar, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f50594c = aVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return b.this.new c(this.f50594c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50592a;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.l lVarC = b.this.f50572b.c();
                    a aVar = new a(b.this, this.f50594c);
                    this.f50592a = 1;
                    if (lVarC.collect(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            } catch (Exception e10) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebView", "Error collecting playlist item displaying events", e10, false, 8, null);
                return kotlin.m.f77947a;
            }
        }
    }

    public /* synthetic */ b(Context context, h hVar, g gVar, MetricsRecorder metricsRecorder, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c cVar, int i10, l lVar) {
        this(context, hVar, gVar, metricsRecorder, (i10 & 16) != 0 ? new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c(hVar, metricsRecorder) : cVar);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        removeAllViews();
        super.destroy();
    }

    @NotNull
    public final u getOrientation$moloco_sdk_release() {
        return this.f50576g;
    }

    @NotNull
    public final u getUnrecoverableError() {
        return this.f50577h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CoroutineScopeKt.cancel$default(this.f50575f, null, 1, null);
    }

    @NotNull
    public final u a() {
        return this.f50578i;
    }

    public final String b() {
        String str;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
                if (currentWebViewPackage != null && (str = currentWebViewPackage.versionName) != null) {
                    return str;
                }
                return "unknown";
            }
            PackageManager packageManager = getContext().getPackageManager();
            for (String str2 : b0.listOf((Object[]) new String[]{"com.google.android.webview", "com.android.webview", "com.android.chrome"})) {
                PackageInfo packageInfo = packageManager.getPackageInfo(str2, 0);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebView", "Pre-O, legacy webview version: " + str2 + " → " + packageInfo.versionName, null, false, 12, null);
                String versionName = packageInfo.versionName;
                Intrinsics.checkNotNullExpressionValue(versionName, "versionName");
                if (versionName.length() > 0) {
                    String versionName2 = packageInfo.versionName;
                    Intrinsics.checkNotNullExpressionValue(versionName2, "versionName");
                    return versionName2;
                }
            }
            return "unknown";
        } catch (Exception e10) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "TemplateWebView", "WebView version retrieval exception", e10, false, 8, null);
            return "unknown";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context, @NotNull h contentLoadedEventHandler, @NotNull g playListItemDisplayingEventHandler, @NotNull MetricsRecorder metricsRecorder, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c webViewClientImpl) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentLoadedEventHandler, "contentLoadedEventHandler");
        Intrinsics.checkNotNullParameter(playListItemDisplayingEventHandler, "playListItemDisplayingEventHandler");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        Intrinsics.checkNotNullParameter(webViewClientImpl, "webViewClientImpl");
        this.f50571a = contentLoadedEventHandler;
        this.f50572b = playListItemDisplayingEventHandler;
        this.f50573c = metricsRecorder;
        this.f50574e = webViewClientImpl;
        this.f50575f = CoroutineScopeKt.CoroutineScope(AdapterAccess.f47860a.DispatcherProvider().getMain());
        this.f50576g = StateFlowKt.MutableStateFlow(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.f50532e, false, 2, null));
        setWebViewClient(webViewClientImpl);
        setScrollBarStyle(0);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        setSaveEnabled(false);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        setBackgroundColor(0);
        this.f50577h = webViewClientImpl.a();
        this.f50578i = webViewClientImpl.c();
    }

    public final void a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a mraidCommunicationHub) {
        Intrinsics.checkNotNullParameter(mraidCommunicationHub, "mraidCommunicationHub");
        BuildersKt__Builders_commonKt.launch$default(this.f50575f, null, null, new c(mraidCommunicationHub, null), 3, null);
    }

    @SuppressLint({"WebViewApiAvailability"})
    @Nullable
    public final Object a(@NotNull String str, long j10, @NotNull jc.c<? super l0> cVar) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C0663b(str, j10, null), cVar);
    }
}
