package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ConcurrentLinkedListNode<N extends ConcurrentLinkedListNode<N>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78917a = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78918b = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public ConcurrentLinkedListNode(@Nullable N n10) {
        this._prev$volatile = n10;
    }

    private final ConcurrentLinkedListNode a() {
        ConcurrentLinkedListNode prev = getPrev();
        while (prev != null && prev.isRemoved()) {
            prev = (ConcurrentLinkedListNode) f78918b.get(prev);
        }
        return prev;
    }

    private final ConcurrentLinkedListNode b() {
        ConcurrentLinkedListNode next = getNext();
        Intrinsics.checkNotNull(next);
        while (next.isRemoved()) {
            ConcurrentLinkedListNode next2 = next.getNext();
            if (next2 == null) {
                return next;
            }
            next = next2;
        }
        return next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object c() {
        return f78917a.get(this);
    }

    public final void cleanPrev() {
        f78918b.set(this, null);
    }

    @Nullable
    public final N getNext() {
        Object objC = c();
        if (objC == ConcurrentLinkedListKt.f78916a) {
            return null;
        }
        return (N) objC;
    }

    @Nullable
    public final N getPrev() {
        return (N) f78918b.get(this);
    }

    public abstract boolean isRemoved();

    public final boolean isTail() {
        return getNext() == null;
    }

    public final boolean markAsClosed() {
        return androidx.concurrent.futures.a.a(f78917a, this, null, ConcurrentLinkedListKt.f78916a);
    }

    @Nullable
    public final N nextOrIfClosed(@NotNull oc.a aVar) {
        Object objC = c();
        if (objC != ConcurrentLinkedListKt.f78916a) {
            return (N) objC;
        }
        aVar.invoke();
        throw new KotlinNothingValueException();
    }

    public final void remove() {
        Object obj;
        if (isTail()) {
            return;
        }
        while (true) {
            ConcurrentLinkedListNode concurrentLinkedListNodeA = a();
            ConcurrentLinkedListNode concurrentLinkedListNodeB = b();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78918b;
            do {
                obj = atomicReferenceFieldUpdater.get(concurrentLinkedListNodeB);
            } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, concurrentLinkedListNodeB, obj, ((ConcurrentLinkedListNode) obj) == null ? null : concurrentLinkedListNodeA));
            if (concurrentLinkedListNodeA != null) {
                f78917a.set(concurrentLinkedListNodeA, concurrentLinkedListNodeB);
            }
            if (!concurrentLinkedListNodeB.isRemoved() || concurrentLinkedListNodeB.isTail()) {
                if (concurrentLinkedListNodeA == null || !concurrentLinkedListNodeA.isRemoved()) {
                    return;
                }
            }
        }
    }

    public final boolean trySetNext(@NotNull N n10) {
        return androidx.concurrent.futures.a.a(f78917a, this, null, n10);
    }
}
