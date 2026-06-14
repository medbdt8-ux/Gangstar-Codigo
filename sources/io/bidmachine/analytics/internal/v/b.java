package io.bidmachine.analytics.internal.v;

import com.explorestack.protobuf.Struct;
import io.bidmachine.analytics.MonitorConfig;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f56296g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0819b f56297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.analytics.internal.D.a f56298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f56299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f56300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Job f56301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f56302f = new AtomicBoolean(false);

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.v.b$b, reason: collision with other inner class name */
    public static final class C0819b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MonitorConfig f56303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f56304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Struct f56305c;

        public C0819b(MonitorConfig monitorConfig, String str, Struct struct) {
            this.f56303a = monitorConfig;
            this.f56304b = str;
            this.f56305c = struct;
        }

        public final Struct a() {
            return this.f56305c;
        }

        public final MonitorConfig b() {
            return this.f56303a;
        }

        public final String c() {
            return this.f56304b;
        }
    }

    static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56306a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f56308c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List list, jc.c cVar) {
            super(2, cVar);
            this.f56308c = list;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return b.this.new c(this.f56308c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f56306a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = b.this;
                List list = this.f56308c;
                this.f56306a = 1;
                if (bVar.a(list, this) == coroutine_suspended) {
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

    static final class d extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56309a;

        d(jc.c cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return b.this.new d(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f56309a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long interval = b.this.f56297a.b().getInterval();
                this.f56309a = 1;
                if (DelayKt.delay(interval, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).m8239unboximpl();
                    return m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
            }
            b bVar = b.this;
            this.f56309a = 2;
            if (bVar.a(0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return m.f77947a;
        }
    }

    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f56312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f56313c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f56315e;

        e(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f56313c = obj;
            this.f56315e |= Integer.MIN_VALUE;
            return b.this.a((List) null, this);
        }
    }

    static final class f extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56316a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f56318c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(List list, jc.c cVar) {
            super(2, cVar);
            this.f56318c = list;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((f) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return b.this.new f(this.f56318c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f56316a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.bidmachine.analytics.internal.x.a aVar = new io.bidmachine.analytics.internal.x.a(b.this.f56297a.b().getUrl(), b.this.f56297a.b().getName(), b.this.f56297a.a(), this.f56318c, null, 16, null);
                this.f56316a = 1;
                objA = aVar.a(this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = ((Result) obj).m8239unboximpl();
            }
            b bVar = b.this;
            List list = this.f56318c;
            if (Result.m8237isSuccessimpl(objA)) {
                bVar.f56298b.b(list);
            }
            b bVar2 = b.this;
            List list2 = this.f56318c;
            if (Result.m8234exceptionOrNullimpl(objA) != null) {
                bVar2.f56298b.c(list2);
            }
            return Result.m8230boximpl(objA);
        }
    }

    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f56320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f56321c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f56323e;

        g(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f56321c = obj;
            this.f56323e |= Integer.MIN_VALUE;
            Object objA = b.this.a(0, this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    static final class h extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56324a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.analytics.internal.g.b f56326c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(io.bidmachine.analytics.internal.g.b bVar, jc.c cVar) {
            super(2, cVar);
            this.f56326c = bVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((h) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return b.this.new h(this.f56326c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f56324a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (Result.m8237isSuccessimpl(b.this.a(this.f56326c))) {
                    b bVar = b.this;
                    int batchSize = bVar.f56297a.b().getBatchSize();
                    this.f56324a = 1;
                    if (bVar.a(batchSize, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    b bVar2 = b.this;
                    List listListOf = b0.listOf(this.f56326c);
                    this.f56324a = 2;
                    if (bVar2.a(listListOf, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i10 == 1) {
                ResultKt.throwOnFailure(obj);
                ((Result) obj).m8239unboximpl();
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }
    }

    public b(io.bidmachine.analytics.internal.a.d dVar, C0819b c0819b, io.bidmachine.analytics.internal.D.a aVar) {
        this.f56297a = c0819b;
        this.f56298b = aVar;
        this.f56299c = c0819b.b().getName();
        this.f56300d = CoroutineScopeKt.CoroutineScope(new CoroutineName("AnalyticsMonitor: " + c0819b.b().getName()).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(dVar.c()));
    }

    public final String b() {
        return this.f56299c;
    }

    public final void b(io.bidmachine.analytics.internal.g.b bVar) {
        if (this.f56302f.get()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.f56300d, null, null, new h(bVar, null), 3, null);
    }

    public final void a() {
        if (this.f56302f.compareAndSet(false, true)) {
            Object objA = this.f56298b.a(this.f56297a.b().getName(), this.f56297a.c());
            if (Result.m8237isSuccessimpl(objA)) {
                BuildersKt__Builders_commonKt.launch$default(this.f56300d, null, null, new c((List) objA, null), 3, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(io.bidmachine.analytics.internal.g.b bVar) {
        try {
            Result.a aVar = Result.f77513a;
            return this.f56298b.a(bVar);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(int r9, jc.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.bidmachine.analytics.internal.v.b.g
            if (r0 == 0) goto L13
            r0 = r10
            io.bidmachine.analytics.internal.v.b$g r0 = (io.bidmachine.analytics.internal.v.b.g) r0
            int r1 = r0.f56323e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56323e = r1
            goto L18
        L13:
            io.bidmachine.analytics.internal.v.b$g r0 = new io.bidmachine.analytics.internal.v.b$g
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f56321c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56323e
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 != r5) goto L33
            java.lang.Object r9 = r0.f56320b
            java.lang.Object r0 = r0.f56319a
            io.bidmachine.analytics.internal.v.b r0 = (io.bidmachine.analytics.internal.v.b) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L31
            goto L87
        L31:
            r9 = move-exception
            goto L99
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$a r10 = kotlin.Result.f77513a     // Catch: java.lang.Throwable -> L31
            io.bidmachine.analytics.internal.D.a r10 = r8.f56298b     // Catch: java.lang.Throwable -> L31
            io.bidmachine.analytics.internal.v.b$b r2 = r8.f56297a     // Catch: java.lang.Throwable -> L31
            io.bidmachine.analytics.MonitorConfig r2 = r2.b()     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L31
            io.bidmachine.analytics.internal.v.b$b r6 = r8.f56297a     // Catch: java.lang.Throwable -> L31
            java.lang.String r6 = r6.c()     // Catch: java.lang.Throwable -> L31
            io.bidmachine.analytics.internal.v.b$b r7 = r8.f56297a     // Catch: java.lang.Throwable -> L31
            io.bidmachine.analytics.MonitorConfig r7 = r7.b()     // Catch: java.lang.Throwable -> L31
            int r7 = r7.getBatchSize()     // Catch: java.lang.Throwable -> L31
            java.lang.Object r10 = r10.a(r2, r6, r7)     // Catch: java.lang.Throwable -> L31
            boolean r2 = kotlin.Result.m8237isSuccessimpl(r10)     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L85
            r2 = r10
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L31
            boolean r6 = r2.isEmpty()     // Catch: java.lang.Throwable -> L31
            if (r6 != 0) goto L82
            int r6 = r2.size()     // Catch: java.lang.Throwable -> L31
            if (r6 < r9) goto L82
            r0.f56319a = r8     // Catch: java.lang.Throwable -> L31
            r0.f56320b = r10     // Catch: java.lang.Throwable -> L31
            r0.f56323e = r5     // Catch: java.lang.Throwable -> L31
            java.lang.Object r9 = r8.a(r2, r0)     // Catch: java.lang.Throwable -> L31
            if (r9 != r1) goto L85
            return r1
        L82:
            a(r8, r4, r5, r3)     // Catch: java.lang.Throwable -> L31
        L85:
            r0 = r8
            r9 = r10
        L87:
            java.lang.Throwable r10 = kotlin.Result.m8234exceptionOrNullimpl(r9)     // Catch: java.lang.Throwable -> L31
            if (r10 == 0) goto L90
            a(r0, r4, r5, r3)     // Catch: java.lang.Throwable -> L31
        L90:
            kotlin.Result r9 = kotlin.Result.m8230boximpl(r9)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r9 = kotlin.Result.m8231constructorimpl(r9)     // Catch: java.lang.Throwable -> L31
            goto La3
        L99:
            kotlin.Result$a r10 = kotlin.Result.f77513a
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m8231constructorimpl(r9)
        La3:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.v.b.a(int, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.List r12, jc.c r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof io.bidmachine.analytics.internal.v.b.e
            if (r0 == 0) goto L13
            r0 = r13
            io.bidmachine.analytics.internal.v.b$e r0 = (io.bidmachine.analytics.internal.v.b.e) r0
            int r1 = r0.f56315e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56315e = r1
            goto L18
        L13:
            io.bidmachine.analytics.internal.v.b$e r0 = new io.bidmachine.analytics.internal.v.b$e
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f56313c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56315e
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r12 = r0.f56312b
            java.lang.Object r0 = r0.f56311a
            io.bidmachine.analytics.internal.v.b r0 = (io.bidmachine.analytics.internal.v.b) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L94
        L2f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L37:
            kotlin.ResultKt.throwOnFailure(r13)
            io.bidmachine.analytics.internal.D.a r13 = r11.f56298b
            java.lang.Object r13 = r13.a(r12)
            boolean r2 = kotlin.Result.m8237isSuccessimpl(r13)
            if (r2 == 0) goto L99
            r2 = r13
            kotlin.m r2 = (kotlin.m) r2
            io.bidmachine.analytics.internal.v.b$b r2 = r11.f56297a
            io.bidmachine.analytics.MonitorConfig r2 = r2.b()
            int r2 = r2.getBatchSize()
            java.util.List r12 = kotlin.collections.b0.chunked(r12, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.b0.collectionSizeOrDefault(r12, r4)
            r2.<init>(r4)
            java.util.Iterator r12 = r12.iterator()
        L66:
            boolean r4 = r12.hasNext()
            if (r4 == 0) goto L85
            java.lang.Object r4 = r12.next()
            java.util.List r4 = (java.util.List) r4
            kotlinx.coroutines.s r5 = r11.f56300d
            io.bidmachine.analytics.internal.v.b$f r8 = new io.bidmachine.analytics.internal.v.b$f
            r6 = 0
            r8.<init>(r4, r6)
            r9 = 3
            r10 = 0
            r7 = 0
            kotlinx.coroutines.Deferred r4 = kotlinx.coroutines.BuildersKt.async$default(r5, r6, r7, r8, r9, r10)
            r2.add(r4)
            goto L66
        L85:
            r0.f56311a = r11
            r0.f56312b = r13
            r0.f56315e = r3
            java.lang.Object r12 = kotlinx.coroutines.AwaitKt.awaitAll(r2, r0)
            if (r12 != r1) goto L92
            return r1
        L92:
            r0 = r11
            r12 = r13
        L94:
            r0.a(r3)
            r13 = r12
            goto L9a
        L99:
            r0 = r11
        L9a:
            java.lang.Throwable r12 = kotlin.Result.m8234exceptionOrNullimpl(r13)
            if (r12 == 0) goto La3
            r0.a(r3)
        La3:
            kotlin.m r12 = kotlin.m.f77947a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.v.b.a(java.util.List, jc.c):java.lang.Object");
    }

    static /* synthetic */ void a(b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        bVar.a(z10);
    }

    private final void a(boolean z10) {
        Job job;
        if (this.f56302f.get()) {
            return;
        }
        if (z10 || (job = this.f56301e) == null || !job.isActive()) {
            Job job2 = this.f56301e;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.f56301e = BuildersKt__Builders_commonKt.launch$default(this.f56300d, null, null, new d(null), 3, null);
        }
    }
}
