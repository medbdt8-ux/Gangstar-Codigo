package kotlinx.coroutines.flow;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class FlowKt__MigrationKt {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__MigrationKt$delayEach$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$delayEach$1", f = "Migration.kt", i = {}, l = {TypedValues.CycleType.TYPE_WAVE_PERIOD}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements oc.p {
        final /* synthetic */ long $timeMillis;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j10, jc.c cVar) {
            super(2, cVar);
            this.$timeMillis = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new AnonymousClass1(this.$timeMillis, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = this.$timeMillis;
                this.label = 1;
                if (DelayKt.delay(j10, this) == coroutine_suspended) {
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
        public final Object invoke(T t10, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(t10, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__MigrationKt$delayFlow$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$delayFlow$1", f = "Migration.kt", i = {}, l = {411}, m = "invokeSuspend", n = {}, s = {})
    static final class C41581 extends SuspendLambda implements oc.p {
        final /* synthetic */ long $timeMillis;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C41581(long j10, jc.c cVar) {
            super(2, cVar);
            this.$timeMillis = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new C41581(this.$timeMillis, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = this.$timeMillis;
                this.label = 1;
                if (DelayKt.delay(j10, this) == coroutine_suspended) {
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
        public final Object invoke(f fVar, jc.c<? super kotlin.m> cVar) {
            return ((C41581) create(fVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__MigrationKt$onErrorReturn$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$onErrorReturn$2", f = "Migration.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements oc.q {
        final /* synthetic */ T $fallback;
        final /* synthetic */ oc.l $predicate;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(oc.l lVar, Object obj, jc.c cVar) {
            super(3, cVar);
            this.$predicate = lVar;
            this.$fallback = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                f fVar = (f) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if (!((Boolean) this.$predicate.invoke(th)).booleanValue()) {
                    throw th;
                }
                Object obj2 = this.$fallback;
                this.L$0 = null;
                this.label = 1;
                if (fVar.emit(obj2, this) == coroutine_suspended) {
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

        @Override // oc.q
        public final Object invoke(f fVar, Throwable th, jc.c<? super kotlin.m> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$predicate, this.$fallback, cVar);
            anonymousClass2.L$0 = fVar;
            anonymousClass2.L$1 = th;
            return anonymousClass2.invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(Throwable th) {
        return true;
    }

    @NotNull
    public static final <T> e cache(@NotNull e eVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T1, T2, R> e combineLatest(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.q qVar) {
        return FlowKt.combine(eVar, eVar2, qVar);
    }

    @NotNull
    public static final <T, R> e compose(@NotNull e eVar, @NotNull oc.l lVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T, R> e concatMap(@NotNull e eVar, @NotNull oc.l lVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e concatWith(@NotNull e eVar, T t10) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e delayEach(@NotNull e eVar, long j10) {
        return FlowKt.onEach(eVar, new AnonymousClass1(j10, null));
    }

    @NotNull
    public static final <T> e delayFlow(@NotNull e eVar, long j10) {
        return FlowKt.onStart(eVar, new C41581(j10, null));
    }

    @NotNull
    public static final <T, R> e flatMap(@NotNull e eVar, @NotNull oc.p pVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e flatten(@NotNull e eVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    public static final <T> void forEach(@NotNull e eVar, @NotNull oc.p pVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e merge(@NotNull e eVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final Void noImpl() {
        throw new UnsupportedOperationException("Not implemented, should not be called");
    }

    @NotNull
    public static final <T> e observeOn(@NotNull e eVar, @NotNull CoroutineContext coroutineContext) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e onErrorResume(@NotNull e eVar, @NotNull e eVar2) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e onErrorResumeNext(@NotNull e eVar, @NotNull e eVar2) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e onErrorReturn(@NotNull e eVar, T t10) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ e onErrorReturn$default(e eVar, Object obj, oc.l lVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            lVar = new oc.l() { // from class: kotlinx.coroutines.flow.k
                @Override // oc.l
                public final Object invoke(Object obj3) {
                    return Boolean.valueOf(FlowKt__MigrationKt.b((Throwable) obj3));
                }
            };
        }
        return FlowKt.onErrorReturn(eVar, obj, lVar);
    }

    @NotNull
    public static final <T> e publish(@NotNull e eVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e publishOn(@NotNull e eVar, @NotNull CoroutineContext coroutineContext) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e replay(@NotNull e eVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T, R> e scanFold(@NotNull e eVar, R r10, @NotNull oc.q qVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e scanReduce(@NotNull e eVar, @NotNull oc.q qVar) {
        return FlowKt.runningReduce(eVar, qVar);
    }

    @NotNull
    public static final <T> e skip(@NotNull e eVar, int i10) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e startWith(@NotNull e eVar, T t10) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    public static final <T> void subscribe(@NotNull e eVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e subscribeOn(@NotNull e eVar, @NotNull CoroutineContext coroutineContext) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T, R> e switchMap(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt.transformLatest(eVar, new FlowKt__MigrationKt$switchMap$$inlined$flatMapLatest$1(pVar, null));
    }

    @NotNull
    public static final <T1, T2, T3, R> e combineLatest(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull oc.r rVar) {
        return FlowKt.combine(eVar, eVar2, eVar3, rVar);
    }

    @NotNull
    public static final <T> e concatWith(@NotNull e eVar, @NotNull e eVar2) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e onErrorReturn(@NotNull e eVar, T t10, @NotNull oc.l lVar) {
        return FlowKt.m8840catch(eVar, new AnonymousClass2(lVar, t10, null));
    }

    @NotNull
    public static final <T> e publish(@NotNull e eVar, int i10) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e replay(@NotNull e eVar, int i10) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T> e startWith(@NotNull e eVar, @NotNull e eVar2) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    public static final <T> void subscribe(@NotNull e eVar, @NotNull oc.p pVar) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T1, T2, T3, T4, R> e combineLatest(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull oc.s sVar) {
        return FlowKt.combine(eVar, eVar2, eVar3, eVar4, sVar);
    }

    public static final <T> void subscribe(@NotNull e eVar, @NotNull oc.p pVar, @NotNull oc.p pVar2) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final <T1, T2, T3, T4, T5, R> e combineLatest(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull e eVar5, @NotNull oc.t tVar) {
        return FlowKt.combine(eVar, eVar2, eVar3, eVar4, eVar5, tVar);
    }
}
