package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class g extends h implements Iterator, jc.c, pc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f78131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f78132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator f78133c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private jc.c f78134e;

    private final Throwable a() {
        int i10 = this.f78131a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f78131a);
    }

    private final Object b() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // jc.c
    @NotNull
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.f77715a;
    }

    @Nullable
    public final jc.c<kotlin.m> getNextStep() {
        return this.f78134e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i10 = this.f78131a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw a();
                }
                Iterator it = this.f78133c;
                Intrinsics.checkNotNull(it);
                if (it.hasNext()) {
                    this.f78131a = 2;
                    return true;
                }
                this.f78133c = null;
            }
            this.f78131a = 5;
            jc.c cVar = this.f78134e;
            Intrinsics.checkNotNull(cVar);
            this.f78134e = null;
            cVar.resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
        }
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i10 = this.f78131a;
        if (i10 == 0 || i10 == 1) {
            return b();
        }
        if (i10 == 2) {
            this.f78131a = 1;
            Iterator it = this.f78133c;
            Intrinsics.checkNotNull(it);
            return it.next();
        }
        if (i10 != 3) {
            throw a();
        }
        this.f78131a = 0;
        Object obj = this.f78132b;
        this.f78132b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // jc.c
    public void resumeWith(@NotNull Object obj) {
        ResultKt.throwOnFailure(obj);
        this.f78131a = 4;
    }

    public final void setNextStep(@Nullable jc.c<? super kotlin.m> cVar) {
        this.f78134e = cVar;
    }

    @Override // kotlin.sequences.h
    @Nullable
    public Object yield(Object obj, @NotNull jc.c<? super kotlin.m> cVar) {
        this.f78132b = obj;
        this.f78131a = 3;
        this.f78134e = cVar;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? coroutine_suspended : kotlin.m.f77947a;
    }

    @Override // kotlin.sequences.h
    @Nullable
    public Object yieldAll(@NotNull Iterator<Object> it, @NotNull jc.c<? super kotlin.m> cVar) {
        if (!it.hasNext()) {
            return kotlin.m.f77947a;
        }
        this.f78133c = it;
        this.f78131a = 2;
        this.f78134e = cVar;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? coroutine_suspended : kotlin.m.f77947a;
    }
}
