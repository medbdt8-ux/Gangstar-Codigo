package io.odeeo.internal.d2;

import java.lang.Throwable;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a<V, E extends Throwable, P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CoroutineDispatcher f71554a;

    /* JADX INFO: renamed from: io.odeeo.internal.d2.a$a, reason: collision with other inner class name */
    @c(c = "io.odeeo.sdk.usecase.ResultParamUseCase$invoke$2", f = "ResultUseCase.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0952a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f71555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a<V, E, P> f71556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ P f71557c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0952a(a<V, E, P> aVar, P p10, jc.c<? super C0952a> cVar) {
            super(2, cVar);
            this.f71556b = aVar;
            this.f71557c = p10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new C0952a(this.f71556b, this.f71557c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f71555a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                a<V, E, P> aVar = this.f71556b;
                P p10 = this.f71557c;
                this.f71555a = 1;
                obj = aVar.execute(p10, this);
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
            }
            return cVar;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super io.odeeo.internal.c.c<? extends V, ? extends E>> cVar) {
            return ((C0952a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public a(@NotNull CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.f71554a = dispatcher;
    }

    @Nullable
    public abstract Object execute(P p10, @NotNull jc.c<? super io.odeeo.internal.c.c<? extends V, ? extends E>> cVar);

    @Nullable
    public final Object invoke(P p10, @NotNull jc.c<? super io.odeeo.internal.c.c<? extends V, ? extends E>> cVar) {
        return BuildersKt.withContext(this.f71554a, new C0952a(this, p10, null), cVar);
    }
}
