package io.odeeo.internal.k2;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import io.odeeo.internal.k2.x;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class x<T> extends MediatorLiveData<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f72925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.s f72926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Job f72927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f72928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public T f72929e;

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.util.ThrottledLiveData$1$1", f = "ThrottledLiveData.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f72930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f72931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ x<T> f72932c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j10, x<T> xVar, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f72931b = j10;
            this.f72932c = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new a(this.f72931b, this.f72932c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f72930a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = this.f72931b;
                this.f72930a = 1;
                if (DelayKt.delay(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Object obj2 = this.f72932c.f72929e;
            if (obj2 != null) {
                this.f72932c.a(obj2);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public /* synthetic */ x(LiveData liveData, long j10, kotlinx.coroutines.s sVar, int i10, kotlin.jvm.internal.l lVar) {
        this(liveData, (i10 & 2) != 0 ? 2000L : j10, (i10 & 4) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : sVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(x this$0, Object obj) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        long jCurrentTimeMillis = System.currentTimeMillis() - this$0.f72928d;
        this$0.f72929e = obj;
        Job job = this$0.f72927c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        long j10 = this$0.f72925a;
        if (jCurrentTimeMillis >= j10) {
            this$0.a(obj);
        } else {
            this$0.f72927c = BuildersKt__Builders_commonKt.launch$default(this$0.f72926b, null, null, new a(j10 - jCurrentTimeMillis, this$0, null), 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x(@NotNull LiveData<T> source, long j10, @NotNull kotlinx.coroutines.s scope) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f72925a = j10;
        this.f72926b = scope;
        addSource(source, new Observer() { // from class: lb.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                x.a(this.f79781a, obj);
            }
        });
    }

    public final void a(T t10) {
        this.f72928d = System.currentTimeMillis();
        postValue(t10);
        Job job = this.f72927c;
        if (job == null) {
            return;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }
}
