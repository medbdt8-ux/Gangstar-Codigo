package io.ktor.util.pipeline;

import io.ktor.util.debug.ContextUtilsKt;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class PipelineKt {

    /* JADX INFO: renamed from: io.ktor.util.pipeline.PipelineKt$execute$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.util.pipeline.PipelineKt$execute$2", f = "Pipeline.kt", i = {}, l = {510}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements l {
        final /* synthetic */ TContext $context;
        final /* synthetic */ a $this_execute;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(a aVar, TContext tcontext, jc.c<? super AnonymousClass2> cVar) {
            super(1, cVar);
            this.$this_execute = aVar;
            this.$context = tcontext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(jc.c<?> cVar) {
            return new AnonymousClass2(this.$this_execute, this.$context, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = this.$this_execute;
                Object obj2 = this.$context;
                m mVar = m.f77947a;
                this.label = 1;
                if (aVar.execute(obj2, mVar, this) == coroutine_suspended) {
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

        @Override // oc.l
        public final Object invoke(jc.c<? super m> cVar) {
            return ((AnonymousClass2) create(cVar)).invokeSuspend(m.f77947a);
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.pipeline.PipelineKt$intercept$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.util.pipeline.PipelineKt$intercept$1", f = "Pipeline.kt", i = {}, l = {528}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements q {
        final /* synthetic */ q $block;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(q qVar, jc.c<? super AnonymousClass1> cVar) {
            super(3, cVar);
            this.$block = qVar;
        }

        @Override // oc.q
        public final Object invoke(b bVar, Object obj, jc.c<? super m> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, cVar);
            anonymousClass1.L$0 = bVar;
            anonymousClass1.L$1 = obj;
            return anonymousClass1.invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = (b) this.L$0;
                Object obj2 = this.L$1;
                Intrinsics.reifiedOperationMarker(3, "TSubject");
                if (obj2 == null) {
                    return m.f77947a;
                }
                if (bVar == null) {
                    bVar = null;
                }
                if (bVar != null) {
                    q qVar = this.$block;
                    this.L$0 = null;
                    this.label = 1;
                    if (qVar.invoke(bVar, obj2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    @Nullable
    public static final <TContext> Object execute(@NotNull a aVar, @NotNull TContext tcontext, @NotNull jc.c<? super m> cVar) {
        Object objInitContextInDebugMode = ContextUtilsKt.initContextInDebugMode(new AnonymousClass2(aVar, tcontext, null), cVar);
        return objInitContextInDebugMode == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objInitContextInDebugMode : m.f77947a;
    }

    public static final /* synthetic */ <TSubject, TContext> void intercept(a aVar, c phase, q block) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.needClassReification();
        aVar.intercept(phase, new AnonymousClass1(block, null));
    }
}
