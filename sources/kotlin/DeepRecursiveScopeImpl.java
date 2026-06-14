package kotlin;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class DeepRecursiveScopeImpl<T, R> extends b implements jc.c<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q f77490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f77491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private jc.c f77492c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f77493e;

    public static final class a implements jc.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f77494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeepRecursiveScopeImpl f77495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q f77496c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ jc.c f77497e;

        public a(CoroutineContext coroutineContext, DeepRecursiveScopeImpl deepRecursiveScopeImpl, q qVar, jc.c cVar) {
            this.f77494a = coroutineContext;
            this.f77495b = deepRecursiveScopeImpl;
            this.f77496c = qVar;
            this.f77497e = cVar;
        }

        @Override // jc.c
        public CoroutineContext getContext() {
            return this.f77494a;
        }

        @Override // jc.c
        public void resumeWith(Object obj) {
            this.f77495b.f77490a = this.f77496c;
            this.f77495b.f77492c = this.f77497e;
            this.f77495b.f77493e = obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepRecursiveScopeImpl(@NotNull q block, T t10) {
        super(null);
        Intrinsics.checkNotNullParameter(block, "block");
        this.f77490a = block;
        this.f77491b = t10;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.f77492c = this;
        this.f77493e = DeepRecursiveKt.f77489a;
    }

    private final jc.c a(q qVar, jc.c cVar) {
        return new a(EmptyCoroutineContext.f77715a, this, qVar, cVar);
    }

    @Override // kotlin.b
    @Nullable
    public Object callRecursive(T t10, @NotNull jc.c<? super R> cVar) {
        Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.f77492c = cVar;
        this.f77491b = t10;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return coroutine_suspended;
    }

    @Override // jc.c
    @NotNull
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.f77715a;
    }

    @Override // jc.c
    public void resumeWith(@NotNull Object obj) {
        this.f77492c = null;
        this.f77493e = obj;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final R runCallLoop() {
        while (true) {
            R r10 = (R) this.f77493e;
            jc.c cVar = this.f77492c;
            if (cVar == null) {
                ResultKt.throwOnFailure(r10);
                return r10;
            }
            if (Result.m8233equalsimpl0(DeepRecursiveKt.f77489a, r10)) {
                try {
                    q qVar = this.f77490a;
                    Object obj = this.f77491b;
                    Object objWrapWithContinuationImpl = !(qVar instanceof BaseContinuationImpl) ? kotlin.coroutines.intrinsics.a.wrapWithContinuationImpl(qVar, this, obj, cVar) : ((q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(qVar, 3)).invoke(this, obj, cVar);
                    if (objWrapWithContinuationImpl != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                        cVar.resumeWith(Result.m8231constructorimpl(objWrapWithContinuationImpl));
                    }
                } catch (Throwable th) {
                    Result.a aVar = Result.f77513a;
                    cVar.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(th)));
                }
            } else {
                this.f77493e = DeepRecursiveKt.f77489a;
                cVar.resumeWith(r10);
            }
        }
    }

    @Override // kotlin.b
    @Nullable
    public <U, S> Object callRecursive(@NotNull kotlin.a aVar, U u10, @NotNull jc.c<? super S> cVar) {
        q block$kotlin_stdlib = aVar.getBlock$kotlin_stdlib();
        Intrinsics.checkNotNull(block$kotlin_stdlib, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<kotlin.DeepRecursiveScope<*, *>, kotlin.Any?, kotlin.Any?>");
        q qVar = this.f77490a;
        if (block$kotlin_stdlib != qVar) {
            this.f77490a = block$kotlin_stdlib;
            Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.f77492c = a(qVar, cVar);
        } else {
            Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.f77492c = cVar;
        }
        this.f77491b = u10;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return coroutine_suspended;
    }
}
