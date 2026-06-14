package io.odeeo.internal.t1;

import android.view.View;
import io.odeeo.internal.t1.h;
import io.odeeo.sdk.OdeeoSDK;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface e {

    public interface b {
        void onViewable(@NotNull io.odeeo.internal.p1.b bVar);
    }

    void pause();

    void resume();

    void start();

    void stop();

    public static final class a implements e {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @NotNull
        public static final C1015a f75252m = new C1015a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final View f75253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final b f75254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final s f75255c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.p1.b f75256d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final h f75257e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f75258f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f75259g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.t1.a f75260h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NotNull
        public final AtomicReference<Job> f75261i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final AtomicBoolean f75262j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NotNull
        public final AtomicLong f75263k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NotNull
        public final Object f75264l;

        /* JADX INFO: renamed from: io.odeeo.internal.t1.e$a$a, reason: collision with other inner class name */
        public static final class C1015a {
            public C1015a() {
            }

            public /* synthetic */ C1015a(l lVar) {
                this();
            }
        }

        @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.viewability.ViewabilityTracker$Base$start$1$newJob$1", f = "ViewabilityTracker.kt", i = {0, 0, 0}, l = {60}, m = "invokeSuspend", n = {"$this$launch", "visibleFor", "lastCheckTime"}, s = {"L$0", "J$0", "J$1"})
        public static final class b extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public long f75265a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public long f75266b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f75267c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public /* synthetic */ Object f75268d;

            public b(jc.c<? super b> cVar) {
                super(2, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                b bVar = a.this.new b(cVar);
                bVar.f75268d = obj;
                return bVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004c -> B:14:0x004f). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                    int r1 = r11.f75267c
                    r2 = 1
                    if (r1 == 0) goto L1f
                    if (r1 != r2) goto L17
                    long r3 = r11.f75266b
                    long r5 = r11.f75265a
                    java.lang.Object r1 = r11.f75268d
                    kotlinx.coroutines.s r1 = (kotlinx.coroutines.s) r1
                    kotlin.ResultKt.throwOnFailure(r12)
                    goto L4f
                L17:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L1f:
                    kotlin.ResultKt.throwOnFailure(r12)
                    java.lang.Object r12 = r11.f75268d
                    kotlinx.coroutines.s r12 = (kotlinx.coroutines.s) r12
                    io.odeeo.internal.t1.e$a r1 = io.odeeo.internal.t1.e.a.this
                    java.util.concurrent.atomic.AtomicLong r1 = io.odeeo.internal.t1.e.a.access$getAccumulatedVisibleTime$p(r1)
                    long r3 = r1.get()
                    long r5 = android.os.SystemClock.elapsedRealtime()
                    r1 = r12
                    r9 = r3
                    r3 = r5
                    r5 = r9
                L38:
                    boolean r12 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
                    if (r12 == 0) goto L9d
                    r11.f75268d = r1
                    r11.f75265a = r5
                    r11.f75266b = r3
                    r11.f75267c = r2
                    r7 = 1000(0x3e8, double:4.94E-321)
                    java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r7, r11)
                    if (r12 != r0) goto L4f
                    return r0
                L4f:
                    io.odeeo.internal.t1.e$a r12 = io.odeeo.internal.t1.e.a.this
                    java.util.concurrent.atomic.AtomicBoolean r12 = io.odeeo.internal.t1.e.a.access$isPaused$p(r12)
                    boolean r12 = r12.get()
                    if (r12 == 0) goto L60
                    long r3 = android.os.SystemClock.elapsedRealtime()
                    goto L38
                L60:
                    long r7 = android.os.SystemClock.elapsedRealtime()
                    long r3 = r7 - r3
                    io.odeeo.internal.t1.e$a r12 = io.odeeo.internal.t1.e.a.this
                    boolean r12 = io.odeeo.internal.t1.e.a.access$isViewable(r12)
                    if (r12 == 0) goto L70
                    long r5 = r5 + r3
                    goto L73
                L70:
                    r3 = 0
                    r5 = r3
                L73:
                    io.odeeo.internal.t1.e$a r12 = io.odeeo.internal.t1.e.a.this
                    java.util.concurrent.atomic.AtomicLong r12 = io.odeeo.internal.t1.e.a.access$getAccumulatedVisibleTime$p(r12)
                    r12.set(r5)
                    io.odeeo.internal.t1.e$a r12 = io.odeeo.internal.t1.e.a.this
                    long r3 = io.odeeo.internal.t1.e.a.access$getRequiredMillis$p(r12)
                    int r12 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                    if (r12 < 0) goto L9b
                    io.odeeo.internal.t1.e$a r12 = io.odeeo.internal.t1.e.a.this
                    io.odeeo.internal.t1.e$b r12 = io.odeeo.internal.t1.e.a.access$getListener$p(r12)
                    io.odeeo.internal.t1.e$a r0 = io.odeeo.internal.t1.e.a.this
                    io.odeeo.internal.p1.b r0 = io.odeeo.internal.t1.e.a.access$getTrackingData$p(r0)
                    r12.onViewable(r0)
                    io.odeeo.internal.t1.e$a r12 = io.odeeo.internal.t1.e.a.this
                    r12.stop()
                    goto L9d
                L9b:
                    r3 = r7
                    goto L38
                L9d:
                    kotlin.m r12 = kotlin.m.f77947a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.t1.e.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // oc.p
            @Nullable
            public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
                return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
            }
        }

        public a(@NotNull View view, @NotNull b listener, @NotNull s coroutineScope, @NotNull io.odeeo.internal.p1.b trackingData, @NotNull h visibilityCalculator, float f10, long j10, @NotNull io.odeeo.internal.t1.a obstructionDetector) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            Intrinsics.checkNotNullParameter(trackingData, "trackingData");
            Intrinsics.checkNotNullParameter(visibilityCalculator, "visibilityCalculator");
            Intrinsics.checkNotNullParameter(obstructionDetector, "obstructionDetector");
            this.f75253a = view;
            this.f75254b = listener;
            this.f75255c = coroutineScope;
            this.f75256d = trackingData;
            this.f75257e = visibilityCalculator;
            this.f75258f = f10;
            this.f75259g = j10;
            this.f75260h = obstructionDetector;
            this.f75261i = new AtomicReference<>(null);
            this.f75262j = new AtomicBoolean(false);
            this.f75263k = new AtomicLong(0L);
            this.f75264l = new Object();
        }

        public final boolean a() {
            return this.f75257e.visibleRatio(this.f75253a) >= this.f75258f && !this.f75260h.isObstructed(this.f75253a);
        }

        @Override // io.odeeo.internal.t1.e
        public void pause() {
            this.f75262j.set(true);
        }

        @Override // io.odeeo.internal.t1.e
        public void resume() {
            this.f75262j.set(false);
        }

        @Override // io.odeeo.internal.t1.e
        public void start() {
            synchronized (this.f75264l) {
                if (this.f75261i.get() != null) {
                    return;
                }
                this.f75261i.set(BuildersKt__Builders_commonKt.launch$default(this.f75255c, OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new b(null), 2, null));
                m mVar = m.f77947a;
            }
        }

        @Override // io.odeeo.internal.t1.e
        public void stop() {
            synchronized (this.f75264l) {
                Job job = this.f75261i.get();
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.f75261i.set(null);
                this.f75262j.set(false);
                this.f75263k.set(0L);
                m mVar = m.f77947a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ a(View view, b bVar, s sVar, io.odeeo.internal.p1.b bVar2, h hVar, float f10, long j10, io.odeeo.internal.t1.a aVar, int i10, l lVar) {
            io.odeeo.internal.t1.a cVar;
            h aVar2 = (i10 & 16) != 0 ? new h.a() : hVar;
            float f11 = (i10 & 32) != 0 ? 0.5f : f10;
            long j11 = (i10 & 64) != 0 ? 1000L : j10;
            if ((i10 & 128) != 0) {
                cVar = new c(1 - f11, null, 2, 0 == true ? 1 : 0);
            } else {
                cVar = aVar;
            }
            this(view, bVar, sVar, bVar2, aVar2, f11, j11, cVar);
        }
    }
}
