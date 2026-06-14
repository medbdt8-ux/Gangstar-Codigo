package kotlinx.coroutines.selects;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SelectBuilderImpl<R> extends SelectImplementation<R> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CancellableContinuationImpl f79056h;

    /* JADX INFO: renamed from: kotlinx.coroutines.selects.SelectBuilderImpl$getResult$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.selects.SelectBuilderImpl$getResult$1", f = "SelectOld.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        int label;

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return SelectBuilderImpl.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SelectBuilderImpl<R> selectBuilderImpl = SelectBuilderImpl.this;
                    this.label = 1;
                    obj = selectBuilderImpl.doSelect(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SelectOldKt.a(((SelectBuilderImpl) SelectBuilderImpl.this).f79056h, obj);
                return m.f77947a;
            } catch (Throwable th) {
                SelectOldKt.b(((SelectBuilderImpl) SelectBuilderImpl.this).f79056h, th);
                return m.f77947a;
            }
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public SelectBuilderImpl(@NotNull jc.c<? super R> cVar) {
        super(cVar.getContext());
        this.f79056h = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
    }

    @Nullable
    public final Object getResult() {
        if (this.f79056h.isCompleted()) {
            return this.f79056h.getResult();
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(getContext()), null, CoroutineStart.f78398e, new AnonymousClass1(null), 1, null);
        return this.f79056h.getResult();
    }

    public final void handleBuilderException(@NotNull Throwable th) {
        CancellableContinuationImpl cancellableContinuationImpl = this.f79056h;
        Result.a aVar = Result.f77513a;
        cancellableContinuationImpl.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(th)));
    }
}
