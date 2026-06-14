package io.odeeo.internal.k2;

import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import com.ironsource.C3411b4;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f72897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.e f72898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final oc.a f72899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.m f72900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public AtomicLong f72901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Job f72902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public AtomicBoolean f72903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Mutex f72904h;

    public static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f72905a = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8193invoke() {
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8193invoke();
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.util.PausableCountdown$2", f = "PausableCountdown.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f72906a;

        @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.util.PausableCountdown$2$1", f = "PausableCountdown.kt", i = {0, 0}, l = {93}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", C3411b4.i.f36651e0}, s = {"L$0", "Z$0"})
        public static final class a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f72908a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Object f72909b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f72910c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public /* synthetic */ boolean f72911d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ q f72912e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(q qVar, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f72912e = qVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                a aVar = new a(this.f72912e, cVar);
                aVar.f72911d = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (jc.c<? super kotlin.m>) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                boolean z10;
                Mutex mutex;
                q qVar;
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f72910c;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z11 = this.f72911d;
                    Mutex mutex2 = this.f72912e.f72904h;
                    q qVar2 = this.f72912e;
                    this.f72908a = mutex2;
                    this.f72909b = qVar2;
                    this.f72911d = z11;
                    this.f72910c = 1;
                    if (mutex2.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    z10 = z11;
                    mutex = mutex2;
                    qVar = qVar2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = this.f72911d;
                    qVar = (q) this.f72909b;
                    mutex = (Mutex) this.f72908a;
                    ResultKt.throwOnFailure(obj);
                }
                try {
                    qVar.launchTickerJob$odeeoSdk_release(z10);
                    kotlin.m mVar = kotlin.m.f77947a;
                    mutex.unlock(null);
                    return kotlin.m.f77947a;
                } catch (Throwable th) {
                    mutex.unlock(null);
                    throw th;
                }
            }

            @Nullable
            public final Object invoke(boolean z10, @Nullable jc.c<? super kotlin.m> cVar) {
                return ((a) create(Boolean.valueOf(z10), cVar)).invokeSuspend(kotlin.m.f77947a);
            }
        }

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return q.this.new b(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f72906a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.e eVarDistinctUntilChanged = FlowKt.distinctUntilChanged(q.this.f72898b);
                a aVar = new a(q.this, null);
                this.f72906a = 1;
                if (FlowKt.collectLatest(eVarDistinctUntilChanged, aVar, this) == coroutine_suspended) {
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

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.util.PausableCountdown$launchTickerJob$1", f = "PausableCountdown.kt", i = {0}, l = {59}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f72913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f72914b;

        public c(jc.c<? super c> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            c cVar2 = q.this.new c(cVar);
            cVar2.f72914b = obj;
            return cVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlinx.coroutines.s sVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f72913a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                sVar = (kotlinx.coroutines.s) this.f72914b;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sVar = (kotlinx.coroutines.s) this.f72914b;
                ResultKt.throwOnFailure(obj);
            }
            while (CoroutineScopeKt.isActive(sVar) && ((Number) q.this.f72900d.getValue()).longValue() > 0) {
                q qVar = q.this;
                this.f72914b = sVar;
                this.f72913a = 1;
                if (qVar.processTick$odeeoSdk_release(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.util.PausableCountdown", f = "PausableCountdown.kt", i = {0, 0, 1, 1}, l = {93, 67}, m = "processTick$odeeoSdk_release", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f72917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f72918c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f72920e;

        public d(jc.c<? super d> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72918c = obj;
            this.f72920e |= Integer.MIN_VALUE;
            return q.this.processTick$odeeoSdk_release(this);
        }
    }

    public q(long j10, long j11, @NotNull kotlinx.coroutines.flow.e isPausedFlow, @NotNull kotlinx.coroutines.s scope, @NotNull oc.a onEnded) {
        Intrinsics.checkNotNullParameter(isPausedFlow, "isPausedFlow");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onEnded, "onEnded");
        this.f72897a = j11;
        this.f72898b = isPausedFlow;
        this.f72899c = onEnded;
        this.f72900d = StateFlowKt.MutableStateFlow(Long.valueOf(j10));
        this.f72901e = new AtomicLong(0L);
        this.f72903g = new AtomicBoolean(false);
        this.f72904h = MutexKt.Mutex$default(false, 1, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new b(null), 3, null);
    }

    public final void cancel() {
        Job job = this.f72902f;
        if (job == null) {
            return;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }

    public final long getRemainingMillis() {
        return ((Number) this.f72900d.getValue()).longValue();
    }

    @VisibleForTesting(otherwise = 2)
    public final void launchTickerJob$odeeoSdk_release(boolean z10) {
        Job job = this.f72902f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (z10 || ((Number) this.f72900d.getValue()).longValue() <= 0 || this.f72903g.get()) {
            return;
        }
        this.f72901e.set(SystemClock.elapsedRealtime());
        this.f72902f = io.odeeo.internal.k2.c.launch(new c(null));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0031, B:28:0x0071, B:29:0x007e, B:31:0x009a, B:33:0x00aa, B:35:0x00b2, B:39:0x00c4, B:38:0x00c1, B:40:0x00c6), top: B:47:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object processTick$odeeoSdk_release(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.k2.q.processTick$odeeoSdk_release(jc.c):java.lang.Object");
    }

    public /* synthetic */ q(long j10, long j11, kotlinx.coroutines.flow.e eVar, kotlinx.coroutines.s sVar, oc.a aVar, int i10, kotlin.jvm.internal.l lVar) {
        this(j10, (i10 & 2) != 0 ? 1000L : j11, eVar, sVar, (i10 & 16) != 0 ? a.f72905a : aVar);
    }
}
