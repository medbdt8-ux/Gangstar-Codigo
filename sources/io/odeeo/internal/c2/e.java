package io.odeeo.internal.c2;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import io.odeeo.internal.i2.a;
import io.odeeo.internal.x1.n;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.n2.a<s> f70791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f70792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.y1.a f70793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.i2.a f70794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.i2.c f70795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.i2.e f70796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public io.odeeo.internal.n2.a<n> f70797g;

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.tracking.EventTrackingManager$sendExternalTrackingEvents$1$1", f = "EventTrackingManager.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f70798a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f70800c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f70800c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return e.this.new a(this.f70800c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f70798a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.odeeo.internal.i2.a aVar = e.this.f70794d;
                a.C0976a c0976a = new a.C0976a(this.f70800c);
                this.f70798a = 1;
                obj = aVar.invoke(c0976a, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            io.odeeo.internal.c.c cVar = (io.odeeo.internal.c.c) obj;
            if (cVar instanceof io.odeeo.internal.c.a) {
                io.odeeo.internal.w1.b.f76269a.w((io.odeeo.internal.v1.a) ((io.odeeo.internal.c.a) cVar).getError(), "sendExternalTrackingEvents exception");
            }
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.tracking.EventTrackingManager$sendInternalTrackingEvent$1", f = "EventTrackingManager.kt", i = {0, 1, 1}, l = {48, 57}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "result"}, s = {"L$0", "L$0", "L$1"})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f70801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f70802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f70803c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ io.odeeo.internal.c2.b f70805e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ n f70806f;

        public static final class a extends Lambda implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ e f70807a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ io.odeeo.internal.c2.b f70808b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ n f70809c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(e eVar, io.odeeo.internal.c2.b bVar, n nVar) {
                super(0);
                this.f70807a = eVar;
                this.f70808b = bVar;
                this.f70809c = nVar;
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m8170invoke();
                return m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m8170invoke() {
                this.f70807a.sendInternalTrackingEvent(this.f70808b, this.f70809c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(io.odeeo.internal.c2.b bVar, n nVar, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f70805e = bVar;
            this.f70806f = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            b bVar = e.this.new b(this.f70805e, this.f70806f, cVar);
            bVar.f70803c = obj;
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x008f -> B:26:0x00ae). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00a2 -> B:23:0x00a5). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r8.f70802b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2c
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r8.f70801a
                io.odeeo.internal.c.c r1 = (io.odeeo.internal.c.c) r1
                java.lang.Object r4 = r8.f70803c
                kotlinx.coroutines.s r4 = (kotlinx.coroutines.s) r4
                kotlin.ResultKt.throwOnFailure(r9)
                goto La5
            L1b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L23:
                java.lang.Object r1 = r8.f70803c
                kotlinx.coroutines.s r1 = (kotlinx.coroutines.s) r1
                kotlin.ResultKt.throwOnFailure(r9)
                r4 = r1
                goto L8a
            L2c:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.f70803c
                kotlinx.coroutines.s r9 = (kotlinx.coroutines.s) r9
            L33:
                io.odeeo.internal.k2.r r1 = io.odeeo.internal.k2.r.f72921a
                io.odeeo.internal.c2.e r4 = io.odeeo.internal.c2.e.this
                android.content.Context r4 = io.odeeo.internal.c2.e.access$getContext$p(r4)
                boolean r1 = r1.isNetworkConnected(r4)
                if (r1 != 0) goto L5d
                io.odeeo.internal.w1.b r9 = io.odeeo.internal.w1.b.f76269a
                java.lang.String r0 = "No internet connection. Waiting to retry internal tracking event."
                r9.d(r0)
                io.odeeo.internal.c2.e r9 = io.odeeo.internal.c2.e.this
                io.odeeo.internal.y1.a r9 = io.odeeo.internal.c2.e.access$getAvailabilityCallback$p(r9)
                io.odeeo.internal.c2.e$b$a r0 = new io.odeeo.internal.c2.e$b$a
                io.odeeo.internal.c2.e r1 = io.odeeo.internal.c2.e.this
                io.odeeo.internal.c2.b r2 = r8.f70805e
                io.odeeo.internal.x1.n r3 = r8.f70806f
                r0.<init>(r1, r2, r3)
                r9.registerNetworkCallback(r0)
                goto Lb9
            L5d:
                io.odeeo.internal.c2.e r1 = io.odeeo.internal.c2.e.this
                io.odeeo.internal.i2.c r1 = io.odeeo.internal.c2.e.access$getTrackInternalEventUseCase$p(r1)
                io.odeeo.internal.i2.c$a r4 = new io.odeeo.internal.i2.c$a
                io.odeeo.internal.c2.b r5 = r8.f70805e
                java.lang.String r5 = r5.getUrl()
                io.odeeo.internal.c2.b r6 = r8.f70805e
                io.odeeo.internal.c2.c r6 = r6.getParameters()
                io.odeeo.internal.x1.n r7 = r8.f70806f
                int r7 = r7.getRetryAmount$odeeoSdk_release()
                r4.<init>(r5, r6, r7)
                r8.f70803c = r9
                r5 = 0
                r8.f70801a = r5
                r8.f70802b = r3
                java.lang.Object r1 = r1.invoke(r4, r8)
                if (r1 != r0) goto L88
                return r0
            L88:
                r4 = r9
                r9 = r1
            L8a:
                r1 = r9
                io.odeeo.internal.c.c r1 = (io.odeeo.internal.c.c) r1
                boolean r9 = r1 instanceof io.odeeo.internal.c.a
                if (r9 == 0) goto Lae
                io.odeeo.internal.x1.n r9 = r8.f70806f
                r5 = r1
                io.odeeo.internal.c.a r5 = (io.odeeo.internal.c.a) r5
                r8.f70803c = r4
                r8.f70801a = r1
                r8.f70802b = r2
                java.lang.String r6 = "InternalTrackingEvent"
                java.lang.Object r9 = r9.retryFetch$odeeoSdk_release(r5, r6, r8)
                if (r9 != r0) goto La5
                return r0
            La5:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 != 0) goto Lae
                goto Lb9
            Lae:
                r9 = r4
                boolean r1 = r1 instanceof io.odeeo.internal.c.a
                if (r1 == 0) goto Lb9
                boolean r1 = kotlinx.coroutines.CoroutineScopeKt.isActive(r9)
                if (r1 != 0) goto L33
            Lb9:
                kotlin.m r9 = kotlin.m.f77947a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c2.e.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.tracking.EventTrackingManager$sendSessionEvent$1", f = "EventTrackingManager.kt", i = {0, 1, 1}, l = {95, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "result"}, s = {"L$0", "L$0", "L$1"})
    public static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f70810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f70811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f70812c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f70814e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ h f70815f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ n f70816g;

        public static final class a extends Lambda implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ e f70817a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f70818b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ h f70819c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ n f70820d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(e eVar, String str, h hVar, n nVar) {
                super(0);
                this.f70817a = eVar;
                this.f70818b = str;
                this.f70819c = hVar;
                this.f70820d = nVar;
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m8171invoke();
                return m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m8171invoke() {
                this.f70817a.sendSessionEvent(this.f70818b, this.f70819c, this.f70820d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, h hVar, n nVar, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f70814e = str;
            this.f70815f = hVar;
            this.f70816g = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            c cVar2 = e.this.new c(this.f70814e, this.f70815f, this.f70816g, cVar);
            cVar2.f70812c = obj;
            return cVar2;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00f0 A[PHI: r1 r4
          0x00f0: PHI (r1v9 io.odeeo.internal.c.c) = (r1v2 io.odeeo.internal.c.c), (r1v12 io.odeeo.internal.c.c) binds: [B:19:0x008a, B:31:0x00ed] A[DONT_GENERATE, DONT_INLINE]
          0x00f0: PHI (r4v6 kotlinx.coroutines.s) = (r4v0 kotlinx.coroutines.s), (r4v7 kotlinx.coroutines.s) binds: [B:19:0x008a, B:31:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x008a -> B:33:0x00f0). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e4 -> B:30:0x00e7). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c2.e.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public e(@NotNull io.odeeo.internal.n2.a<s> scopeProvider, @NotNull Context context, @NotNull io.odeeo.internal.y1.a availabilityCallback, @NotNull io.odeeo.internal.i2.a trackExternalEventUseCase, @NotNull io.odeeo.internal.i2.c trackInternalEventUseCase, @NotNull io.odeeo.internal.i2.e trackSessionEventUseCase) {
        Intrinsics.checkNotNullParameter(scopeProvider, "scopeProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(availabilityCallback, "availabilityCallback");
        Intrinsics.checkNotNullParameter(trackExternalEventUseCase, "trackExternalEventUseCase");
        Intrinsics.checkNotNullParameter(trackInternalEventUseCase, "trackInternalEventUseCase");
        Intrinsics.checkNotNullParameter(trackSessionEventUseCase, "trackSessionEventUseCase");
        this.f70791a = scopeProvider;
        this.f70792b = context;
        this.f70793c = availabilityCallback;
        this.f70794d = trackExternalEventUseCase;
        this.f70795e = trackInternalEventUseCase;
        this.f70796f = trackSessionEventUseCase;
    }

    public static /* synthetic */ void sendInternalTrackingEvent$default(e eVar, io.odeeo.internal.c2.b bVar, n nVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            n nVar2 = eVar.getRetryManagerProvider().get();
            Intrinsics.checkNotNullExpressionValue(nVar2, "fun sendInternalTracking…isActive)\n        }\n    }");
            nVar = nVar2;
        }
        eVar.sendInternalTrackingEvent(bVar, nVar);
    }

    public static /* synthetic */ void sendSessionEvent$default(e eVar, String str, h hVar, n nVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            n nVar2 = eVar.getRetryManagerProvider().get();
            Intrinsics.checkNotNullExpressionValue(nVar2, "fun sendSessionEvent(\n  …isActive)\n        }\n    }");
            nVar = nVar2;
        }
        eVar.sendSessionEvent(str, hVar, nVar);
    }

    @NotNull
    public final io.odeeo.internal.n2.a<n> getRetryManagerProvider() {
        io.odeeo.internal.n2.a<n> aVar = this.f70797g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("retryManagerProvider");
        return null;
    }

    public final void sendExternalTrackingEvents(@Nullable List<String> list) {
        if (list == null) {
            return;
        }
        for (String str : list) {
            s sVar = this.f70791a.get();
            Intrinsics.checkNotNullExpressionValue(sVar, "scopeProvider.get()");
            BuildersKt__Builders_commonKt.launch$default(sVar, null, null, new a(str, null), 3, null);
        }
    }

    public final void sendInternalTrackingEvent(@NotNull io.odeeo.internal.c2.b customEventRequest, @NotNull n retryManager) {
        Intrinsics.checkNotNullParameter(customEventRequest, "customEventRequest");
        Intrinsics.checkNotNullParameter(retryManager, "retryManager");
        s sVar = this.f70791a.get();
        Intrinsics.checkNotNullExpressionValue(sVar, "scopeProvider.get()");
        BuildersKt__Builders_commonKt.launch$default(sVar, null, null, new b(customEventRequest, retryManager, null), 3, null);
    }

    public final void sendSessionEvent(@Nullable String str, @NotNull h sessionEvent, @NotNull n retryManager) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        Intrinsics.checkNotNullParameter(retryManager, "retryManager");
        s sVar = this.f70791a.get();
        Intrinsics.checkNotNullExpressionValue(sVar, "scopeProvider.get()");
        BuildersKt__Builders_commonKt.launch$default(sVar, null, null, new c(str, sessionEvent, retryManager, null), 3, null);
    }

    public final void setRetryManagerProvider(@NotNull io.odeeo.internal.n2.a<n> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f70797g = aVar;
    }
}
