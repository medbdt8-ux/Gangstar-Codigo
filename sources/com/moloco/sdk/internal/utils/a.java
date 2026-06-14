package com.moloco.sdk.internal.utils;

import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.s;
import kotlinx.coroutines.sync.Mutex;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: com.moloco.sdk.internal.utils.a$a, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.utils.CoroutineUtilsKt$withReentrantLock$2", f = "CoroutineUtils.kt", i = {0, 1}, l = {54, 37}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    public static final class C0623a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f49561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Mutex f49562d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ l f49563e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0623a(Mutex mutex, l lVar, jc.c<? super C0623a> cVar) {
            super(2, cVar);
            this.f49562d = mutex;
            this.f49563e = lVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super T> cVar) {
            return ((C0623a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return new C0623a(this.f49562d, this.f49563e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            l lVar;
            Mutex mutex2;
            Throwable th;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49561c;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = this.f49562d;
                    lVar = this.f49563e;
                    this.f49559a = mutex;
                    this.f49560b = lVar;
                    this.f49561c = 1;
                    if (mutex.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) this.f49559a;
                        try {
                            ResultKt.throwOnFailure(obj);
                            mutex2.unlock(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2.unlock(null);
                            throw th;
                        }
                    }
                    lVar = (l) this.f49560b;
                    Mutex mutex3 = (Mutex) this.f49559a;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                }
                this.f49559a = mutex;
                this.f49560b = null;
                this.f49561c = 2;
                Object objInvoke = lVar.invoke(this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex;
                obj = objInvoke;
                mutex2.unlock(null);
                return obj;
            } catch (Throwable th3) {
                mutex2 = mutex;
                th = th3;
                mutex2.unlock(null);
                throw th;
            }
        }
    }

    public static /* synthetic */ void a(s sVar, CoroutineContext context, CoroutineStart start, p block, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = EmptyCoroutineContext.f77715a;
        }
        if ((i10 & 2) != 0) {
            start = CoroutineStart.f78395a;
        }
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt.launch(sVar, context, start, block);
    }

    public static final void a(@NotNull s sVar, @NotNull CoroutineContext context, @NotNull CoroutineStart start, @NotNull p block) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt.launch(sVar, context, start, block);
    }

    @Nullable
    public static final <T> Object a(@NotNull Mutex mutex, @NotNull l lVar, @NotNull jc.c<? super T> cVar) {
        d dVar = new d(mutex);
        return cVar.getContext().get(dVar) != null ? lVar.invoke(cVar) : BuildersKt.withContext(new f(dVar), new C0623a(mutex, lVar, null), cVar);
    }
}
