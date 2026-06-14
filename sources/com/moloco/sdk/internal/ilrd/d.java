package com.moloco.sdk.internal.ilrd;

import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.l;
import java.text.SimpleDateFormat;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f48108f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f48109g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f48110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f48111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Job f48113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SimpleDateFormat f48114e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdScheduler$schedule$2", f = "IlrdScheduler.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48115a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f48117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ oc.l f48118d;

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdScheduler$schedule$2$1", f = "IlrdScheduler.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48119a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f48120b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ oc.l f48121c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar, oc.l lVar, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f48120b = dVar;
                this.f48121c = lVar;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super m> cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<m> create(Object obj, jc.c<?> cVar) {
                return new a(this.f48120b, this.f48121c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f48119a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdScheduler", "Task " + this.f48120b.f48112c + " invoked", null, false, 12, null);
                    oc.l lVar = this.f48121c;
                    this.f48119a = 1;
                    if (lVar.invoke(this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, oc.l lVar, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f48117c = j10;
            this.f48118d = lVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return d.this.new b(this.f48117c, this.f48118d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48115a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String str = d.this.f48114e.format(Boxing.boxLong(d.this.f48111b.a() + Duration.m8709getInWholeMillisecondsimpl(this.f48117c)));
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdScheduler", "Task " + d.this.f48112c + " scheduled at " + str, null, false, 12, null);
                long j10 = this.f48117c;
                this.f48115a = 1;
                if (DelayKt.m8805delayVtjQ1oo(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BuildersKt__Builders_commonKt.launch$default(d.this.f48110a, null, null, new a(d.this, this.f48118d, null), 3, null);
            return m.f77947a;
        }
    }

    public d(@NotNull s scope, @NotNull l timeProvider, @NotNull String name) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f48110a = scope;
        this.f48111b = timeProvider;
        this.f48112c = name;
        this.f48114e = new SimpleDateFormat("HH:mm:ss");
    }

    public final synchronized void a(long j10, @NotNull oc.l task) {
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            Job job = this.f48113d;
            if (job != null) {
                a(job);
            }
            this.f48113d = BuildersKt__Builders_commonKt.launch$default(this.f48110a, null, null, new b(j10, task, null), 3, null);
        } catch (Throwable th) {
            throw th;
        }
    }

    @VisibleForTesting
    public final void a(@NotNull Job job) {
        Intrinsics.checkNotNullParameter(job, "job");
        if (job.isActive()) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdScheduler", "Task " + this.f48112c + " cancelled", null, false, 12, null);
        }
    }
}
