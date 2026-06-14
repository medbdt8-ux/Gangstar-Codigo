package io.ktor.util.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f69940a = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "consensus");

    @NotNull
    private volatile /* synthetic */ Object consensus = LockFreeLinkedListKt.f69922e;

    private final Object a(Object obj) {
        return tryDecide(obj) ? obj : this.consensus;
    }

    public abstract void complete(Object obj, @Nullable Object obj2);

    public final boolean isDecided() {
        return this.consensus != LockFreeLinkedListKt.f69922e;
    }

    @Override // io.ktor.util.internal.d
    @Nullable
    public final Object perform(@Nullable Object obj) {
        Object objA = this.consensus;
        if (objA == LockFreeLinkedListKt.f69922e) {
            objA = a(prepare(obj));
        }
        complete(obj, objA);
        return objA;
    }

    @Nullable
    public abstract Object prepare(Object obj);

    public final boolean tryDecide(@Nullable Object obj) {
        if (obj != LockFreeLinkedListKt.f69922e) {
            return androidx.concurrent.futures.a.a(f69940a, this, LockFreeLinkedListKt.f69922e, obj);
        }
        throw new IllegalStateException("Check failed.");
    }
}
