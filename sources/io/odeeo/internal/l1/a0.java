package io.odeeo.internal.l1;

import io.odeeo.sdk.OdeeoSDK;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a0 implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public Job f72972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.m f72973b;

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.SessionManagerApplicationStateProvider$startTracking$1", f = "ApplicationStateProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f72974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f72975b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ oc.l f72977d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(oc.l lVar, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f72977d = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            a aVar = a0.this.new a(this.f72977d, cVar);
            aVar.f72975b = ((Boolean) obj).booleanValue();
            return aVar;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (jc.c<? super kotlin.m>) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f72974a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            io.odeeo.internal.e1.a aVar = this.f72975b ? io.odeeo.internal.e1.a.BACKGROUND : io.odeeo.internal.e1.a.FOREGROUND;
            a0.this.f72973b.setValue(aVar);
            this.f72977d.invoke(aVar);
            return kotlin.m.f77947a;
        }

        @Nullable
        public final Object invoke(boolean z10, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((a) create(Boolean.valueOf(z10), cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public a0() {
        this.f72973b = StateFlowKt.MutableStateFlow(OdeeoSDK.INSTANCE.isSdkCurrenlyPaused$odeeoSdk_release() ? io.odeeo.internal.e1.a.BACKGROUND : io.odeeo.internal.e1.a.FOREGROUND);
    }

    @Override // io.odeeo.internal.l1.h
    @NotNull
    public kotlinx.coroutines.flow.u getApplicationStateFlow() {
        return FlowKt.asStateFlow(this.f72973b);
    }

    @Override // io.odeeo.internal.l1.h
    public void startTracking(@NotNull kotlinx.coroutines.s scope, @NotNull oc.l onStateChange) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onStateChange, "onStateChange");
        stopTracking();
        this.f72972a = FlowKt.launchIn(FlowKt.onEach(OdeeoSDK.INSTANCE.isPausedFlow$odeeoSdk_release(), new a(onStateChange, null)), scope);
    }

    @Override // io.odeeo.internal.l1.h
    public void stopTracking() {
        Job job = this.f72972a;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f72972a = null;
    }
}
