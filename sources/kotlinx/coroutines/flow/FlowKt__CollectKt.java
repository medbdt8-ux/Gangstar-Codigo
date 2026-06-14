package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class FlowKt__CollectKt {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__CollectKt$collect$3, reason: invalid class name */
    public static final class AnonymousClass3 implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oc.p f78642a;

        public AnonymousClass3(oc.p pVar) {
            this.f78642a = pVar;
        }

        @Override // kotlinx.coroutines.flow.f
        public Object emit(T t10, jc.c<? super kotlin.m> cVar) {
            Object objInvoke = this.f78642a.invoke(t10, cVar);
            return objInvoke == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objInvoke : kotlin.m.f77947a;
        }

        public Object emit$$forInline(T t10, final jc.c<? super kotlin.m> cVar) {
            InlineMarker.mark(4);
            new ContinuationImpl(cVar) { // from class: kotlinx.coroutines.flow.FlowKt__CollectKt$collect$3$emit$1
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.emit(null, this);
                }
            };
            InlineMarker.mark(5);
            this.f78642a.invoke(t10, cVar);
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__CollectKt$collectIndexed$2, reason: invalid class name */
    public static final class AnonymousClass2 implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f78643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ oc.q f78644b;

        public AnonymousClass2(oc.q qVar) {
            this.f78644b = qVar;
        }

        @Override // kotlinx.coroutines.flow.f
        public Object emit(T t10, jc.c<? super kotlin.m> cVar) {
            oc.q qVar = this.f78644b;
            int i10 = this.f78643a;
            this.f78643a = i10 + 1;
            if (i10 < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            Object objInvoke = qVar.invoke(Boxing.boxInt(i10), t10, cVar);
            return objInvoke == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objInvoke : kotlin.m.f77947a;
        }

        public Object emit$$forInline(T t10, final jc.c<? super kotlin.m> cVar) {
            InlineMarker.mark(4);
            new ContinuationImpl(cVar) { // from class: kotlinx.coroutines.flow.FlowKt__CollectKt$collectIndexed$2$emit$1
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.emit(null, this);
                }
            };
            InlineMarker.mark(5);
            oc.q qVar = this.f78644b;
            int i10 = this.f78643a;
            this.f78643a = i10 + 1;
            if (i10 < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            qVar.invoke(Integer.valueOf(i10), t10, cVar);
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1", f = "Collect.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements oc.p {
        final /* synthetic */ e $this_launchIn;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(e eVar, jc.c cVar) {
            super(2, cVar);
            this.$this_launchIn = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new AnonymousClass1(this.$this_launchIn, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                e eVar = this.$this_launchIn;
                this.label = 1;
                if (FlowKt.collect(eVar, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @Nullable
    public static final Object collect(@NotNull e eVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objCollect = eVar.collect(kotlinx.coroutines.flow.internal.g.f78881a, cVar);
        return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
    }

    @Nullable
    public static final <T> Object collectIndexed(@NotNull e eVar, @NotNull oc.q qVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objCollect = eVar.collect(new AnonymousClass2(qVar), cVar);
        return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
    }

    @Nullable
    public static final <T> Object collectLatest(@NotNull e eVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objCollect = FlowKt.collect(FlowKt__ContextKt.buffer$default(FlowKt.mapLatest(eVar, pVar), 0, null, 2, null), cVar);
        return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
    }

    @Nullable
    public static final <T> Object emitAll(@NotNull f fVar, @NotNull e eVar, @NotNull jc.c<? super kotlin.m> cVar) {
        FlowKt.ensureActive(fVar);
        Object objCollect = eVar.collect(fVar, cVar);
        return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
    }

    @NotNull
    public static final <T> Job launchIn(@NotNull e eVar, @NotNull kotlinx.coroutines.s sVar) {
        return BuildersKt__Builders_commonKt.launch$default(sVar, null, null, new AnonymousClass1(eVar, null), 3, null);
    }

    public static final /* synthetic */ <T> Object collect(e eVar, oc.p pVar, jc.c<? super kotlin.m> cVar) {
        Object objCollect = eVar.collect(new AnonymousClass3(pVar), cVar);
        return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
    }
}
