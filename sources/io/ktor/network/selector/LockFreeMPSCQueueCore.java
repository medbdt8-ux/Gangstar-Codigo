package io.ktor.network.selector;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class LockFreeMPSCQueueCore {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f69684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f69685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReferenceArray f69686c;

    @NotNull
    private volatile /* synthetic */ Object nextRef = null;

    @NotNull
    private volatile /* synthetic */ long stateRef = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f69680d = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f69683g = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f69681e = AtomicReferenceFieldUpdater.newUpdater(LockFreeMPSCQueueCore.class, Object.class, "nextRef");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f69682f = AtomicLongFieldUpdater.newUpdater(LockFreeMPSCQueueCore.class, "stateRef");

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int a(long j10) {
            return (j10 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long b(long j10, int i10) {
            return d(j10, 1073741823L) | ((long) i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long c(long j10, int i10) {
            return d(j10, 1152921503533105152L) | (((long) i10) << 30);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long d(long j10, long j11) {
            return j10 & (~j11);
        }

        private Companion() {
        }
    }

    public static final class a {
        a() {
        }

        public String toString() {
            return "REMOVE_FROZEN";
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f69687a;

        public b(int i10) {
            this.f69687a = i10;
        }
    }

    public LockFreeMPSCQueueCore(int i10) {
        this.f69684a = i10;
        int i11 = i10 - 1;
        this.f69685b = i11;
        this.f69686c = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    private final LockFreeMPSCQueueCore a(long j10) {
        LockFreeMPSCQueueCore lockFreeMPSCQueueCore = new LockFreeMPSCQueueCore(this.f69684a * 2);
        int i10 = (int) (1073741823 & j10);
        int i11 = (int) ((1152921503533105152L & j10) >> 30);
        while (true) {
            int i12 = this.f69685b;
            if ((i10 & i12) == (i11 & i12)) {
                lockFreeMPSCQueueCore.stateRef = f69680d.d(j10, 1152921504606846976L);
                return lockFreeMPSCQueueCore;
            }
            AtomicReferenceArray atomicReferenceArray = lockFreeMPSCQueueCore.f69686c;
            int i13 = lockFreeMPSCQueueCore.f69685b & i10;
            Object bVar = this.f69686c.get(i12 & i10);
            if (bVar == null) {
                bVar = new b(i10);
            }
            atomicReferenceArray.set(i13, bVar);
            i10++;
        }
    }

    private final LockFreeMPSCQueueCore b(long j10) {
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore = (LockFreeMPSCQueueCore) this.nextRef;
            if (lockFreeMPSCQueueCore != null) {
                return lockFreeMPSCQueueCore;
            }
            androidx.concurrent.futures.a.a(f69681e, this, null, a(j10));
        }
    }

    private final LockFreeMPSCQueueCore c(int i10, Object obj) {
        Object obj2 = this.f69686c.get(this.f69685b & i10);
        if (!(obj2 instanceof b) || ((b) obj2).f69687a != i10) {
            return null;
        }
        this.f69686c.set(i10 & this.f69685b, obj);
        return this;
    }

    private final long d() {
        long j10;
        long j11;
        do {
            j10 = this.stateRef;
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            j11 = j10 | 1152921504606846976L;
        } while (!f69682f.compareAndSet(this, j10, j11));
        return j11;
    }

    private final LockFreeMPSCQueueCore e(int i10, int i11) {
        long j10;
        int i12;
        do {
            j10 = this.stateRef;
            i12 = (int) (1073741823 & j10);
            if (i12 != i10) {
                throw new IllegalStateException("This queue can have only one consumer");
            }
            if ((1152921504606846976L & j10) != 0) {
                return next();
            }
        } while (!f69682f.compareAndSet(this, j10, f69680d.b(j10, i11)));
        this.f69686c.set(this.f69685b & i12, null);
        return null;
    }

    public final int addLast(@NotNull Object element) {
        long j10;
        int i10;
        Intrinsics.checkNotNullParameter(element, "element");
        do {
            j10 = this.stateRef;
            if ((3458764513820540928L & j10) != 0) {
                return f69680d.a(j10);
            }
            i10 = (int) ((1152921503533105152L & j10) >> 30);
            int i11 = this.f69685b;
            if (((i10 + 2) & i11) == (((int) (1073741823 & j10)) & i11)) {
                return 1;
            }
        } while (!f69682f.compareAndSet(this, j10, f69680d.c(j10, (i10 + 1) & 1073741823)));
        this.f69686c.set(this.f69685b & i10, element);
        LockFreeMPSCQueueCore lockFreeMPSCQueueCoreC = this;
        while ((lockFreeMPSCQueueCoreC.stateRef & 1152921504606846976L) != 0 && (lockFreeMPSCQueueCoreC = lockFreeMPSCQueueCoreC.next().c(i10, element)) != null) {
        }
        return 0;
    }

    public final boolean close() {
        long j10;
        do {
            j10 = this.stateRef;
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!f69682f.compareAndSet(this, j10, j10 | 2305843009213693952L));
        return true;
    }

    public final boolean isEmpty() {
        long j10 = this.stateRef;
        return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }

    @NotNull
    public final LockFreeMPSCQueueCore next() {
        return b(d());
    }

    @Nullable
    public final Object removeFirstOrNull() {
        Object obj;
        long j10 = this.stateRef;
        if ((1152921504606846976L & j10) != 0) {
            return f69683g;
        }
        int i10 = (int) (1073741823 & j10);
        int i11 = this.f69685b;
        if ((((int) ((1152921503533105152L & j10) >> 30)) & i11) == (i10 & i11) || (obj = this.f69686c.get(i11 & i10)) == null || (obj instanceof b)) {
            return null;
        }
        int i12 = (i10 + 1) & 1073741823;
        if (f69682f.compareAndSet(this, j10, f69680d.b(j10, i12))) {
            this.f69686c.set(this.f69685b & i10, null);
            return obj;
        }
        LockFreeMPSCQueueCore lockFreeMPSCQueueCoreE = this;
        do {
            lockFreeMPSCQueueCoreE = lockFreeMPSCQueueCoreE.e(i10, i12);
        } while (lockFreeMPSCQueueCoreE != null);
        return obj;
    }
}
