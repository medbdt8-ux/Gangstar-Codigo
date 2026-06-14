package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1", f = "Share.kt", i = {0}, l = {337}, m = "invokeSuspend", n = {"state"}, s = {"L$0"})
final class FlowKt__ShareKt$launchSharingDeferred$1 extends SuspendLambda implements oc.p {
    final /* synthetic */ CompletableDeferred $result;
    final /* synthetic */ e $upstream;
    private /* synthetic */ Object L$0;
    int label;

    static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef f78725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.s f78726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CompletableDeferred f78727c;

        a(Ref$ObjectRef ref$ObjectRef, kotlinx.coroutines.s sVar, CompletableDeferred completableDeferred) {
            this.f78725a = ref$ObjectRef;
            this.f78726b = sVar;
            this.f78727c = completableDeferred;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [T, kotlinx.coroutines.flow.m, kotlinx.coroutines.flow.u] */
        @Override // kotlinx.coroutines.flow.f
        public final Object emit(Object obj, jc.c<? super kotlin.m> cVar) {
            Ref$ObjectRef ref$ObjectRef = this.f78725a;
            m mVar = (m) ref$ObjectRef.element;
            if (mVar != null) {
                mVar.setValue(obj);
            } else {
                kotlinx.coroutines.s sVar = this.f78726b;
                CompletableDeferred completableDeferred = this.f78727c;
                ?? MutableStateFlow = StateFlowKt.MutableStateFlow(obj);
                Result.a aVar = Result.f77513a;
                completableDeferred.complete(Result.m8230boximpl(Result.m8231constructorimpl(new o(MutableStateFlow, JobKt.getJob(sVar.getCoroutineContext())))));
                ref$ObjectRef.element = MutableStateFlow;
            }
            return kotlin.m.f77947a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__ShareKt$launchSharingDeferred$1(e eVar, CompletableDeferred completableDeferred, jc.c cVar) {
        super(2, cVar);
        this.$upstream = eVar;
        this.$result = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        FlowKt__ShareKt$launchSharingDeferred$1 flowKt__ShareKt$launchSharingDeferred$1 = new FlowKt__ShareKt$launchSharingDeferred$1(this.$upstream, this.$result, cVar);
        flowKt__ShareKt$launchSharingDeferred$1.L$0 = obj;
        return flowKt__ShareKt$launchSharingDeferred$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.s sVar = (kotlinx.coroutines.s) this.L$0;
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                e eVar = this.$upstream;
                a aVar = new a(ref$ObjectRef2, sVar, this.$result);
                this.L$0 = ref$ObjectRef2;
                this.label = 1;
                if (eVar.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ref$ObjectRef = ref$ObjectRef2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ref$ObjectRef = (Ref$ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (ref$ObjectRef.element == 0) {
                CompletableDeferred completableDeferred = this.$result;
                Result.a aVar2 = Result.f77513a;
                completableDeferred.complete(Result.m8230boximpl(Result.m8231constructorimpl(ResultKt.createFailure(new NoSuchElementException("Flow is empty")))));
            }
            return kotlin.m.f77947a;
        } catch (Throwable th) {
            this.$result.completeExceptionally(th);
            throw th;
        }
    }

    @Override // oc.p
    public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
        return ((FlowKt__ShareKt$launchSharingDeferred$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
