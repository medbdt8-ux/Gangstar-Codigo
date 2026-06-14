package io.ktor.network.selector;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f69702a = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "curRef");

    @NotNull
    private volatile /* synthetic */ Object curRef = new LockFreeMPSCQueueCore(8);

    public final boolean addLast(@NotNull Object element) {
        Intrinsics.checkNotNullParameter(element, "element");
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore = (LockFreeMPSCQueueCore) this.curRef;
            int iAddLast = lockFreeMPSCQueueCore.addLast(element);
            if (iAddLast == 0) {
                return true;
            }
            if (iAddLast == 1) {
                androidx.concurrent.futures.a.a(f69702a, this, lockFreeMPSCQueueCore, lockFreeMPSCQueueCore.next());
            } else if (iAddLast == 2) {
                return false;
            }
        }
    }

    public final void close() {
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore = (LockFreeMPSCQueueCore) this.curRef;
            if (lockFreeMPSCQueueCore.close()) {
                return;
            } else {
                androidx.concurrent.futures.a.a(f69702a, this, lockFreeMPSCQueueCore, lockFreeMPSCQueueCore.next());
            }
        }
    }

    public final boolean isEmpty() {
        return ((LockFreeMPSCQueueCore) this.curRef).isEmpty();
    }

    @Nullable
    public final Object removeFirstOrNull() {
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore = (LockFreeMPSCQueueCore) this.curRef;
            Object objRemoveFirstOrNull = lockFreeMPSCQueueCore.removeFirstOrNull();
            if (objRemoveFirstOrNull != LockFreeMPSCQueueCore.f69683g) {
                return objRemoveFirstOrNull;
            }
            androidx.concurrent.futures.a.a(f69702a, this, lockFreeMPSCQueueCore, lockFreeMPSCQueueCore.next());
        }
    }
}
