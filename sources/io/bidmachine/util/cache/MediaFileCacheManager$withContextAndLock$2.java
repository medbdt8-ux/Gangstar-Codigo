package io.bidmachine.util.cache;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import kotlinx.coroutines.sync.Mutex;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.cache.MediaFileCacheManager$withContextAndLock$2", f = "MediaFileCacheManager.kt", i = {0, 0, 1}, l = {601, 402}, m = "invokeSuspend", n = {"$this$withContext", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
final class MediaFileCacheManager$withContextAndLock$2 extends SuspendLambda implements p {
    final /* synthetic */ p $block;
    final /* synthetic */ Mutex $mutex;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$withContextAndLock$2(Mutex mutex, p pVar, jc.c cVar) {
        super(2, cVar);
        this.$mutex = mutex;
        this.$block = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        MediaFileCacheManager$withContextAndLock$2 mediaFileCacheManager$withContextAndLock$2 = new MediaFileCacheManager$withContextAndLock$2(this.$mutex, this.$block, cVar);
        mediaFileCacheManager$withContextAndLock$2.L$0 = obj;
        return mediaFileCacheManager$withContextAndLock$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        s sVar;
        Mutex mutex;
        p pVar;
        Mutex mutex2;
        Throwable th;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                sVar = (s) this.L$0;
                mutex = this.$mutex;
                pVar = this.$block;
                this.L$0 = sVar;
                this.L$1 = mutex;
                this.L$2 = pVar;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) this.L$0;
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
                pVar = (p) this.L$2;
                Mutex mutex3 = (Mutex) this.L$1;
                sVar = (s) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
            }
            this.L$0 = mutex;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            Object objInvoke = pVar.invoke(sVar, this);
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

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<Object> cVar) {
        return ((MediaFileCacheManager$withContextAndLock$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
