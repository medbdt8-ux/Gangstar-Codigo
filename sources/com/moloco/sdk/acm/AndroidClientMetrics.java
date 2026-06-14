package com.moloco.sdk.acm;

import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.moloco.sdk.acm.db.MetricsDb;
import com.moloco.sdk.acm.eventprocessing.i;
import com.moloco.sdk.acm.eventprocessing.j;
import com.moloco.sdk.acm.services.ApplicationLifecycleObserver;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class AndroidClientMetrics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.moloco.sdk.acm.eventprocessing.g f47665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static com.moloco.sdk.acm.services.c f47666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static com.moloco.sdk.acm.a f47667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static UpdateConfig f47668e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static j f47674k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AndroidClientMetrics f47664a = new AndroidClientMetrics();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Mutex f47669f = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final s f47670g = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicReference f47671h = new AtomicReference(f.f47806c);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final CopyOnWriteArrayList f47672i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final CopyOnWriteArrayList f47673j = new CopyOnWriteArrayList();

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.AndroidClientMetrics$initialize$1", f = "AndroidClientMetrics.kt", i = {0, 1}, l = {258, 124}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f47675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InitConfig f47677c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.acm.b f47678d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InitConfig initConfig, com.moloco.sdk.acm.b bVar, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f47677c = initConfig;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return new a(this.f47677c, null, cVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v10, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v3, types: [kotlinx.coroutines.sync.Mutex] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            ?? r22;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            ?? r23 = this.f47676b;
            try {
                try {
                } catch (Throwable th) {
                    r23.unlock(null);
                    throw th;
                }
            } catch (IllegalStateException e10) {
                com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f47853a, "MetricsDb", "Unable to create metrics db", e10, false, 8, null);
                AndroidClientMetrics.f47671h.set(f.f47806c);
            } catch (Exception e11) {
                com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f47853a, "AndroidClientMetrics", "Initialization error", e11, false, 8, null);
                AndroidClientMetrics.f47671h.set(f.f47806c);
            }
            if (r23 == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.acm.db.d dVarB = MetricsDb.f47706a.b(this.f47677c.getContext()).b();
                com.moloco.sdk.acm.services.g gVar = new com.moloco.sdk.acm.services.g();
                AndroidClientMetrics androidClientMetrics = AndroidClientMetrics.f47664a;
                com.moloco.sdk.acm.eventprocessing.d dVar = new com.moloco.sdk.acm.eventprocessing.d(androidClientMetrics.getOpsConfig$moloco_android_client_metrics_release(), this.f47677c.getContext());
                AndroidClientMetrics.f47674k = new com.moloco.sdk.acm.eventprocessing.m(dVar, androidClientMetrics.getOpsConfig$moloco_android_client_metrics_release(), null, AndroidClientMetrics.f47670g, 4, null);
                AndroidClientMetrics.f47666c = new com.moloco.sdk.acm.services.c(ProcessLifecycleOwner.Companion.get().getLifecycle(), new ApplicationLifecycleObserver(dVar, AndroidClientMetrics.f47670g));
                j jVar = AndroidClientMetrics.f47674k;
                if (jVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("requestScheduler");
                    jVar = null;
                }
                com.moloco.sdk.acm.services.c cVar = AndroidClientMetrics.f47666c;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("applicationLifecycleTracker");
                    cVar = null;
                }
                AndroidClientMetrics.f47665b = new i(dVarB, gVar, jVar, cVar);
                AndroidClientMetrics.f47671h.set(f.f47804a);
                Mutex mutex2 = AndroidClientMetrics.f47669f;
                this.f47675a = mutex2;
                this.f47676b = 1;
                Object objLock = mutex2.lock(null, this);
                mutex = mutex2;
                if (objLock == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (r23 != 1) {
                    if (r23 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Mutex mutex3 = (Mutex) this.f47675a;
                    ResultKt.throwOnFailure(obj);
                    r23 = mutex3;
                    m mVar = m.f77947a;
                    r22 = r23;
                    r22.unlock(null);
                    AndroidClientMetrics.f47664a.a();
                    return m.f77947a;
                }
                Mutex mutex4 = (Mutex) this.f47675a;
                ResultKt.throwOnFailure(obj);
                mutex = mutex4;
            }
            UpdateConfig updateConfig = AndroidClientMetrics.f47668e;
            r22 = mutex;
            if (updateConfig != null) {
                AndroidClientMetrics androidClientMetrics2 = AndroidClientMetrics.f47664a;
                AndroidClientMetrics.f47668e = null;
                com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f47853a, "AndroidClientMetrics", "Updating config with pending config", false, 4, null);
                this.f47675a = mutex;
                this.f47676b = 2;
                r23 = mutex;
                if (androidClientMetrics2.b(updateConfig, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                m mVar2 = m.f77947a;
                r22 = r23;
            }
            r22.unlock(null);
            AndroidClientMetrics.f47664a.a();
            return m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.AndroidClientMetrics$processQueuedEvents$1", f = "AndroidClientMetrics.kt", i = {}, l = {234, 235}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f47679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47680b;

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return new b(cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r7.f47680b
                r2 = 0
                java.lang.String r3 = "eventProcessor"
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L29
                if (r1 == r5) goto L21
                if (r1 != r4) goto L19
                java.lang.Object r1 = r7.f47679a
                java.util.Iterator r1 = (java.util.Iterator) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L60
            L19:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L21:
                java.lang.Object r1 = r7.f47679a
                java.util.Iterator r1 = (java.util.Iterator) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L34
            L29:
                kotlin.ResultKt.throwOnFailure(r8)
                java.util.concurrent.CopyOnWriteArrayList r8 = com.moloco.sdk.acm.AndroidClientMetrics.access$getPreInitTimerList$p()
                java.util.Iterator r1 = r8.iterator()
            L34:
                boolean r8 = r1.hasNext()
                if (r8 == 0) goto L58
                java.lang.Object r8 = r1.next()
                com.moloco.sdk.acm.g r8 = (com.moloco.sdk.acm.g) r8
                com.moloco.sdk.acm.eventprocessing.g r6 = com.moloco.sdk.acm.AndroidClientMetrics.access$getEventProcessor$p()
                if (r6 != 0) goto L4a
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r6 = r2
            L4a:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                r7.f47679a = r1
                r7.f47680b = r5
                java.lang.Object r8 = r6.a(r8, r7)
                if (r8 != r0) goto L34
                return r0
            L58:
                java.util.concurrent.CopyOnWriteArrayList r8 = com.moloco.sdk.acm.AndroidClientMetrics.access$getPreInitCountList$p()
                java.util.Iterator r1 = r8.iterator()
            L60:
                boolean r8 = r1.hasNext()
                if (r8 == 0) goto L84
                java.lang.Object r8 = r1.next()
                com.moloco.sdk.acm.c r8 = (com.moloco.sdk.acm.c) r8
                com.moloco.sdk.acm.eventprocessing.g r5 = com.moloco.sdk.acm.AndroidClientMetrics.access$getEventProcessor$p()
                if (r5 != 0) goto L76
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r5 = r2
            L76:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                r7.f47679a = r1
                r7.f47680b = r4
                java.lang.Object r8 = r5.a(r8, r7)
                if (r8 != r0) goto L60
                return r0
            L84:
                java.util.concurrent.CopyOnWriteArrayList r8 = com.moloco.sdk.acm.AndroidClientMetrics.access$getPreInitTimerList$p()
                r8.clear()
                java.util.concurrent.CopyOnWriteArrayList r8 = com.moloco.sdk.acm.AndroidClientMetrics.access$getPreInitCountList$p()
                r8.clear()
                kotlin.m r8 = kotlin.m.f77947a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.AndroidClientMetrics.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.AndroidClientMetrics$recordCountEvent$1", f = "AndroidClientMetrics.kt", i = {}, l = {FacebookRequestErrorClassification.EC_INVALID_TOKEN}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.acm.c f47682b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.moloco.sdk.acm.c cVar, jc.c<? super c> cVar2) {
            super(2, cVar2);
            this.f47682b = cVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return new c(this.f47682b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f47681a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.acm.eventprocessing.g gVar = AndroidClientMetrics.f47665b;
                if (gVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventProcessor");
                    gVar = null;
                }
                com.moloco.sdk.acm.c cVar = this.f47682b;
                this.f47681a = 1;
                if (gVar.a(cVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.AndroidClientMetrics$recordTimerEvent$1", f = "AndroidClientMetrics.kt", i = {}, l = {Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ g f47684b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(g gVar, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f47684b = gVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return new d(this.f47684b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f47683a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.acm.eventprocessing.g gVar = AndroidClientMetrics.f47665b;
                if (gVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventProcessor");
                    gVar = null;
                }
                g gVar2 = this.f47684b;
                this.f47683a = 1;
                if (gVar.a(gVar2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.AndroidClientMetrics", f = "AndroidClientMetrics.kt", i = {0, 0}, l = {258, 164}, m = "updateConfig", n = {"newConfig", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f47685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f47686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f47687c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f47689e;

        public e(jc.c<? super e> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f47687c = obj;
            this.f47689e |= Integer.MIN_VALUE;
            return AndroidClientMetrics.this.updateConfig(null, this);
        }
    }

    private AndroidClientMetrics() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        BuildersKt__Builders_commonKt.launch$default(f47670g, null, null, new b(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object b(UpdateConfig updateConfig, jc.c cVar) {
        String postAnalyticsUrl = updateConfig.getPostAnalyticsUrl();
        if (postAnalyticsUrl != null) {
            f47664a.getOpsConfig$moloco_android_client_metrics_release().a(postAnalyticsUrl);
        }
        Long requestPeriodSeconds = updateConfig.getRequestPeriodSeconds();
        if (requestPeriodSeconds != null) {
            f47664a.getOpsConfig$moloco_android_client_metrics_release().a(requestPeriodSeconds.longValue());
        }
        j jVar = f47674k;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestScheduler");
            jVar = null;
        }
        Object objA = jVar.a(cVar);
        return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : m.f77947a;
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getOpsConfig$moloco_android_client_metrics_release$annotations() {
    }

    public static /* synthetic */ void initialize$default(AndroidClientMetrics androidClientMetrics, InitConfig initConfig, com.moloco.sdk.acm.b bVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        androidClientMetrics.initialize(initConfig, bVar);
    }

    @NotNull
    public final f getInitializationStatus$moloco_android_client_metrics_release() {
        Object obj = f47671h.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (f) obj;
    }

    @NotNull
    public final com.moloco.sdk.acm.a getOpsConfig$moloco_android_client_metrics_release() {
        com.moloco.sdk.acm.a aVar = f47667d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("opsConfig");
        return null;
    }

    public final void initialize(@NotNull InitConfig config, @Nullable com.moloco.sdk.acm.b bVar) {
        Intrinsics.checkNotNullParameter(config, "config");
        com.moloco.sdk.acm.services.e.b(com.moloco.sdk.acm.services.e.f47853a, "AndroidClientMetrics", "ACM initialize", false, 4, null);
        if (androidx.compose.animation.core.a.a(f47671h, f.f47806c, f.f47805b)) {
            setOpsConfig$moloco_android_client_metrics_release(com.moloco.sdk.acm.e.a(config));
            BuildersKt__Builders_commonKt.launch$default(f47670g, null, null, new a(config, bVar, null), 3, null);
        }
    }

    public final void recordCountEvent$moloco_android_client_metrics_release(@NotNull com.moloco.sdk.acm.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (f47671h.get() == f.f47804a) {
            BuildersKt__Builders_commonKt.launch$default(f47670g, null, null, new c(event, null), 3, null);
        } else {
            f47673j.add(event);
            com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f47853a, "AndroidClientMetrics", "Moloco Client Metrics not initialized", false, 4, null);
        }
    }

    public final void recordTimerEvent$moloco_android_client_metrics_release(@NotNull g event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.stopTimer();
        if (f47671h.get() == f.f47804a) {
            BuildersKt__Builders_commonKt.launch$default(f47670g, null, null, new d(event, null), 3, null);
        } else {
            f47672i.add(event);
            com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f47853a, "AndroidClientMetrics", "Moloco Client Metrics not initialized", false, 4, null);
        }
    }

    public final void setOpsConfig$moloco_android_client_metrics_release(@NotNull com.moloco.sdk.acm.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        f47667d = aVar;
    }

    @NotNull
    public final g startTimerEvent$moloco_android_client_metrics_release(@NotNull String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (f47671h.get() != f.f47804a) {
            com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f47853a, "AndroidClientMetrics", "Moloco Client Metrics not initialized", false, 4, null);
        }
        g gVarCreate = g.Companion.create(eventName);
        gVarCreate.startTimer();
        return gVarCreate;
    }

    @VisibleForTesting
    public final void triggerBackgroundEvent$moloco_android_client_metrics_release() {
        com.moloco.sdk.acm.services.c cVar = f47666c;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateConfig(@org.jetbrains.annotations.NotNull com.moloco.sdk.acm.UpdateConfig r14, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.moloco.sdk.acm.AndroidClientMetrics.e
            if (r0 == 0) goto L13
            r0 = r15
            com.moloco.sdk.acm.AndroidClientMetrics$e r0 = (com.moloco.sdk.acm.AndroidClientMetrics.e) r0
            int r1 = r0.f47689e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47689e = r1
            goto L18
        L13:
            com.moloco.sdk.acm.AndroidClientMetrics$e r0 = new com.moloco.sdk.acm.AndroidClientMetrics$e
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f47687c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f47689e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r15)
            goto L8f
        L2d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L35:
            java.lang.Object r14 = r0.f47686b
            kotlinx.coroutines.sync.Mutex r14 = (kotlinx.coroutines.sync.Mutex) r14
            java.lang.Object r0 = r0.f47685a
            com.moloco.sdk.acm.UpdateConfig r0 = (com.moloco.sdk.acm.UpdateConfig) r0
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = r14
            r14 = r0
            goto L6d
        L43:
            kotlin.ResultKt.throwOnFailure(r15)
            java.util.concurrent.atomic.AtomicReference r15 = com.moloco.sdk.acm.AndroidClientMetrics.f47671h
            java.lang.Object r15 = r15.get()
            com.moloco.sdk.acm.f r2 = com.moloco.sdk.acm.f.f47804a
            if (r15 == r2) goto L7a
            com.moloco.sdk.acm.services.e r6 = com.moloco.sdk.acm.services.e.f47853a
            r11 = 12
            r12 = 0
            java.lang.String r7 = "AndroidClientMetrics"
            java.lang.String r8 = "ACM updateConfig called when the SDK was not initialized. Initialize the SDK first."
            r9 = 0
            r10 = 0
            com.moloco.sdk.acm.services.e.b(r6, r7, r8, r9, r10, r11, r12)
            kotlinx.coroutines.sync.Mutex r15 = com.moloco.sdk.acm.AndroidClientMetrics.f47669f
            r0.f47685a = r14
            r0.f47686b = r15
            r0.f47689e = r4
            java.lang.Object r0 = r15.lock(r5, r0)
            if (r0 != r1) goto L6d
            return r1
        L6d:
            com.moloco.sdk.acm.AndroidClientMetrics.f47668e = r14     // Catch: java.lang.Throwable -> L75
            kotlin.m r14 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L75
            r15.unlock(r5)
            return r14
        L75:
            r14 = move-exception
            r15.unlock(r5)
            throw r14
        L7a:
            com.moloco.sdk.acm.services.e r6 = com.moloco.sdk.acm.services.e.f47853a
            r10 = 4
            r11 = 0
            java.lang.String r7 = "AndroidClientMetrics"
            java.lang.String r8 = "ACM update called. ACM initialized already, proceeding with update"
            r9 = 0
            com.moloco.sdk.acm.services.e.b(r6, r7, r8, r9, r10, r11)
            r0.f47689e = r3
            java.lang.Object r14 = r13.b(r14, r0)
            if (r14 != r1) goto L8f
            return r1
        L8f:
            kotlin.m r14 = kotlin.m.f77947a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.AndroidClientMetrics.updateConfig(com.moloco.sdk.acm.UpdateConfig, jc.c):java.lang.Object");
    }
}
