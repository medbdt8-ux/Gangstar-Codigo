package kotlinx.coroutines.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f78972e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78973f = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f78974g = AtomicLongFieldUpdater.newUpdater(m.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f78975h = new u("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f78976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f78977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f78978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f78979d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final int addFailReason(long j10) {
            return (j10 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long updateHead(long j10, int i10) {
            return wo(j10, 1073741823L) | ((long) i10);
        }

        public final long updateTail(long j10, int i10) {
            return wo(j10, 1152921503533105152L) | (((long) i10) << 30);
        }

        public final <T> T withState(long j10, @NotNull oc.p pVar) {
            return (T) pVar.invoke(Integer.valueOf((int) (1073741823 & j10)), Integer.valueOf((int) ((j10 & 1152921503533105152L) >> 30)));
        }

        public final long wo(long j10, long j11) {
            return j10 & (~j11);
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f78980a;

        public b(int i10) {
            this.f78980a = i10;
        }
    }

    public m(int i10, boolean z10) {
        this.f78976a = i10;
        this.f78977b = z10;
        int i11 = i10 - 1;
        this.f78978c = i11;
        this.f78979d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    private final m a(long j10) {
        m mVar = new m(this.f78976a * 2, this.f78977b);
        int i10 = (int) (1073741823 & j10);
        int i11 = (int) ((1152921503533105152L & j10) >> 30);
        while (true) {
            int i12 = this.f78978c;
            if ((i10 & i12) == (i12 & i11)) {
                f78974g.set(mVar, f78972e.wo(j10, 1152921504606846976L));
                return mVar;
            }
            Object bVar = d().get(this.f78978c & i10);
            if (bVar == null) {
                bVar = new b(i10);
            }
            mVar.d().set(mVar.f78978c & i10, bVar);
            i10++;
        }
    }

    private final m b(long j10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f78973f;
        while (true) {
            m mVar = (m) atomicReferenceFieldUpdater.get(this);
            if (mVar != null) {
                return mVar;
            }
            androidx.concurrent.futures.a.a(f78973f, this, null, a(j10));
        }
    }

    private final m c(int i10, Object obj) {
        Object obj2 = d().get(this.f78978c & i10);
        if (!(obj2 instanceof b) || ((b) obj2).f78980a != i10) {
            return null;
        }
        d().set(i10 & this.f78978c, obj);
        return this;
    }

    private final /* synthetic */ AtomicReferenceArray d() {
        return this.f78979d;
    }

    private final long g() {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f78974g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            j11 = j10 | 1152921504606846976L;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j11));
        return j11;
    }

    private final m h(int i10, int i11) {
        long j10;
        int i12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f78974g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            i12 = (int) (1073741823 & j10);
            if ((1152921504606846976L & j10) != 0) {
                return next();
            }
        } while (!f78974g.compareAndSet(this, j10, f78972e.updateHead(j10, i11)));
        d().set(this.f78978c & i12, null);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int addLast(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = f()
        L4:
            long r3 = r0.get(r12)
            r1 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r1 = r1 & r3
            r7 = 0
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 == 0) goto L18
            kotlinx.coroutines.internal.m$a r13 = kotlinx.coroutines.internal.m.f78972e
            int r13 = r13.addFailReason(r3)
            return r13
        L18:
            r1 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r1 = r1 & r3
            int r1 = (int) r1
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r5 = r5 & r3
            r2 = 30
            long r5 = r5 >> r2
            int r9 = (int) r5
            int r10 = r12.f78978c
            int r2 = r9 + 2
            r2 = r2 & r10
            r5 = r1 & r10
            r6 = 1
            if (r2 != r5) goto L32
            return r6
        L32:
            boolean r2 = r12.f78977b
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r2 != 0) goto L53
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r12.d()
            r11 = r9 & r10
            java.lang.Object r2 = r2.get(r11)
            if (r2 == 0) goto L53
            int r2 = r12.f78976a
            r3 = 1024(0x400, float:1.435E-42)
            if (r2 < r3) goto L52
            int r9 = r9 - r1
            r1 = r9 & r5
            int r2 = r2 >> 1
            if (r1 <= r2) goto L4
        L52:
            return r6
        L53:
            int r1 = r9 + 1
            r1 = r1 & r5
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = f()
            kotlinx.coroutines.internal.m$a r5 = kotlinx.coroutines.internal.m.f78972e
            long r5 = r5.updateTail(r3, r1)
            r1 = r2
            r2 = r12
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L4
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r12.d()
            r1 = r9 & r10
            r0.set(r1, r13)
            r0 = r12
        L72:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = f()
            long r1 = r1.get(r0)
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 == 0) goto L8b
            kotlinx.coroutines.internal.m r0 = r0.next()
            kotlinx.coroutines.internal.m r0 = r0.c(r9, r13)
            if (r0 != 0) goto L72
        L8b:
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.m.addLast(java.lang.Object):int");
    }

    public final boolean close() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f78974g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j10 | 2305843009213693952L));
        return true;
    }

    public final int getSize() {
        long j10 = f78974g.get(this);
        return (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j10))) & 1073741823;
    }

    public final boolean isClosed() {
        return (f78974g.get(this) & 2305843009213693952L) != 0;
    }

    public final boolean isEmpty() {
        long j10 = f78974g.get(this);
        return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }

    @NotNull
    public final <R> List<R> map(@NotNull oc.l lVar) {
        ArrayList arrayList = new ArrayList(this.f78976a);
        long j10 = f78974g.get(this);
        int i10 = (int) (1073741823 & j10);
        int i11 = (int) ((j10 & 1152921503533105152L) >> 30);
        while (true) {
            int i12 = this.f78978c;
            if ((i10 & i12) == (i12 & i11)) {
                return arrayList;
            }
            Object obj = d().get(this.f78978c & i10);
            if (obj != null && !(obj instanceof b)) {
                arrayList.add(lVar.invoke(obj));
            }
            i10++;
        }
    }

    @NotNull
    public final m next() {
        return b(g());
    }

    @Nullable
    public final Object removeFirstOrNull() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f78974g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j10) != 0) {
                return f78975h;
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = this.f78978c;
            if ((((int) ((1152921503533105152L & j10) >> 30)) & i11) == (i11 & i10)) {
                return null;
            }
            Object obj = d().get(this.f78978c & i10);
            if (obj == null) {
                if (this.f78977b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i12 = (i10 + 1) & 1073741823;
                if (f78974g.compareAndSet(this, j10, f78972e.updateHead(j10, i12))) {
                    d().set(this.f78978c & i10, null);
                    return obj;
                }
                if (this.f78977b) {
                    m mVarH = this;
                    do {
                        mVarH = mVarH.h(i10, i12);
                    } while (mVarH != null);
                    return obj;
                }
            }
        }
    }
}
