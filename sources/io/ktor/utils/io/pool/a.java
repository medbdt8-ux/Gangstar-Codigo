package io.ktor.utils.io.pool;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.common.util.concurrent.a1;
import io.ktor.utils.io.pool.ObjectPool;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a implements ObjectPool {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f70090g = AtomicLongFieldUpdater.newUpdater(a.class, ViewHierarchyConstants.DIMENSION_TOP_KEY);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f70091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f70092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f70093c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReferenceArray f70094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f70095f;

    @NotNull
    private volatile /* synthetic */ long top;

    public a(int i10) {
        this.f70091a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("capacity should be positive but it is " + i10).toString());
        }
        if (i10 > 536870911) {
            throw new IllegalArgumentException(("capacity should be less or equal to 536870911 but it is " + i10).toString());
        }
        this.top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i10 * 4) - 1) * 2;
        this.f70092b = iHighestOneBit;
        this.f70093c = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        this.f70094e = new AtomicReferenceArray(iHighestOneBit + 1);
        this.f70095f = new int[iHighestOneBit + 1];
    }

    private final int d() {
        long j10;
        long j11;
        int i10;
        do {
            j10 = this.top;
            if (j10 == 0) {
                return 0;
            }
            j11 = ((j10 >> 32) & 4294967295L) + 1;
            i10 = (int) (4294967295L & j10);
            if (i10 == 0) {
                return 0;
            }
        } while (!f70090g.compareAndSet(this, j10, (j11 << 32) | ((long) this.f70095f[i10])));
        return i10;
    }

    private final void e(int i10) {
        long j10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("index should be positive");
        }
        do {
            j10 = this.top;
            this.f70095f[i10] = (int) (4294967295L & j10);
        } while (!f70090g.compareAndSet(this, j10, ((((j10 >> 32) & 4294967295L) + 1) << 32) | ((long) i10)));
    }

    private final Object h() {
        int iD = d();
        if (iD == 0) {
            return null;
        }
        return this.f70094e.getAndSet(iD, null);
    }

    private final boolean i(Object obj) {
        int iIdentityHashCode = ((System.identityHashCode(obj) * (-1640531527)) >>> this.f70093c) + 1;
        for (int i10 = 0; i10 < 8; i10++) {
            if (a1.a(this.f70094e, iIdentityHashCode, null, obj)) {
                e(iIdentityHashCode);
                return true;
            }
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = this.f70092b;
            }
        }
        return false;
    }

    protected void a(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    @NotNull
    public final Object borrow() {
        Object objClearInstance;
        Object objH = h();
        return (objH == null || (objClearInstance = clearInstance(objH)) == null) ? produceInstance() : objClearInstance;
    }

    protected Object clearInstance(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        return instance;
    }

    @Override // io.ktor.utils.io.pool.ObjectPool, java.lang.AutoCloseable
    public void close() {
        ObjectPool.DefaultImpls.close(this);
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void dispose() {
        while (true) {
            Object objH = h();
            if (objH == null) {
                return;
            } else {
                a(objH);
            }
        }
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final int getCapacity() {
        return this.f70091a;
    }

    protected abstract Object produceInstance();

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void recycle(@NotNull Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        validateInstance(instance);
        if (i(instance)) {
            return;
        }
        a(instance);
    }

    protected void validateInstance(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }
}
