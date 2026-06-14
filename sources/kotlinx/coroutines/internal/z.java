package kotlinx.coroutines.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f78996b = AtomicIntegerFieldUpdater.newUpdater(z.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a0[] f78997a;

    private final a0[] b() {
        a0[] a0VarArr = this.f78997a;
        if (a0VarArr == null) {
            a0[] a0VarArr2 = new a0[4];
            this.f78997a = a0VarArr2;
            return a0VarArr2;
        }
        if (getSize() < a0VarArr.length) {
            return a0VarArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(a0VarArr, getSize() * 2);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        a0[] a0VarArr3 = (a0[]) objArrCopyOf;
        this.f78997a = a0VarArr3;
        return a0VarArr3;
    }

    private final void c(int i10) {
        f78996b.set(this, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void d(int r6) {
        /*
            r5 = this;
        L0:
            int r0 = r6 * 2
            int r1 = r0 + 1
            int r2 = r5.getSize()
            if (r1 < r2) goto Lb
            return
        Lb:
            kotlinx.coroutines.internal.a0[] r2 = r5.f78997a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r0 = r0 + 2
            int r3 = r5.getSize()
            if (r0 >= r3) goto L2b
            r3 = r2[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r2[r1]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            r1 = r2[r6]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r2 = r2[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r1 = r1.compareTo(r2)
            if (r1 > 0) goto L3f
            return
        L3f:
            r5.f(r6, r0)
            r6 = r0
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.z.d(int):void");
    }

    private final void e(int i10) {
        while (i10 > 0) {
            a0[] a0VarArr = this.f78997a;
            Intrinsics.checkNotNull(a0VarArr);
            int i11 = (i10 - 1) / 2;
            a0 a0Var = a0VarArr[i11];
            Intrinsics.checkNotNull(a0Var);
            a0 a0Var2 = a0VarArr[i10];
            Intrinsics.checkNotNull(a0Var2);
            if (((Comparable) a0Var).compareTo(a0Var2) <= 0) {
                return;
            }
            f(i10, i11);
            i10 = i11;
        }
    }

    private final void f(int i10, int i11) {
        a0[] a0VarArr = this.f78997a;
        Intrinsics.checkNotNull(a0VarArr);
        a0 a0Var = a0VarArr[i11];
        Intrinsics.checkNotNull(a0Var);
        a0 a0Var2 = a0VarArr[i10];
        Intrinsics.checkNotNull(a0Var2);
        a0VarArr[i10] = a0Var;
        a0VarArr[i11] = a0Var2;
        a0Var.setIndex(i10);
        a0Var2.setIndex(i11);
    }

    public final void addImpl(@NotNull a0 a0Var) {
        a0Var.setHeap(this);
        a0[] a0VarArrB = b();
        int size = getSize();
        c(size + 1);
        a0VarArrB[size] = a0Var;
        a0Var.setIndex(size);
        e(size);
    }

    public final void addLast(@NotNull a0 a0Var) {
        synchronized (this) {
            addImpl(a0Var);
            kotlin.m mVar = kotlin.m.f77947a;
        }
    }

    public final boolean addLastIf(@NotNull a0 a0Var, @NotNull oc.l lVar) {
        boolean z10;
        synchronized (this) {
            try {
                if (((Boolean) lVar.invoke(firstImpl())).booleanValue()) {
                    addImpl(a0Var);
                    z10 = true;
                } else {
                    z10 = false;
                }
                InlineMarker.finallyStart(1);
            } catch (Throwable th) {
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
                throw th;
            }
        }
        InlineMarker.finallyEnd(1);
        return z10;
    }

    @Nullable
    public final a0 find(@NotNull oc.l lVar) {
        a0 a0Var;
        synchronized (this) {
            try {
                int size = getSize();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        break;
                    }
                    a0[] a0VarArr = this.f78997a;
                    a0Var = a0VarArr != null ? a0VarArr[i10] : null;
                    Intrinsics.checkNotNull(a0Var);
                    if (((Boolean) lVar.invoke(a0Var)).booleanValue()) {
                        break;
                    }
                    i10++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a0Var;
    }

    @Nullable
    public final a0 firstImpl() {
        a0[] a0VarArr = this.f78997a;
        if (a0VarArr != null) {
            return a0VarArr[0];
        }
        return null;
    }

    public final int getSize() {
        return f78996b.get(this);
    }

    public final boolean isEmpty() {
        return getSize() == 0;
    }

    @Nullable
    public final a0 peek() {
        a0 a0VarFirstImpl;
        synchronized (this) {
            a0VarFirstImpl = firstImpl();
        }
        return a0VarFirstImpl;
    }

    public final boolean remove(@NotNull a0 a0Var) {
        boolean z10;
        synchronized (this) {
            if (a0Var.getHeap() == null) {
                z10 = false;
            } else {
                removeAtImpl(a0Var.getIndex());
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlinx.coroutines.internal.a0 removeAtImpl(int r6) {
        /*
            r5 = this;
            kotlinx.coroutines.internal.a0[] r0 = r5.f78997a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r5.getSize()
            r2 = -1
            int r1 = r1 + r2
            r5.c(r1)
            int r1 = r5.getSize()
            if (r6 >= r1) goto L3d
            int r1 = r5.getSize()
            r5.f(r6, r1)
            int r1 = r6 + (-1)
            int r1 = r1 / 2
            if (r6 <= 0) goto L3a
            r3 = r0[r6]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r0[r1]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L3a
            r5.f(r6, r1)
            r5.e(r1)
            goto L3d
        L3a:
            r5.d(r6)
        L3d:
            int r6 = r5.getSize()
            r6 = r0[r6]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r1 = 0
            r6.setHeap(r1)
            r6.setIndex(r2)
            int r2 = r5.getSize()
            r0[r2] = r1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.z.removeAtImpl(int):kotlinx.coroutines.internal.a0");
    }

    @Nullable
    public final a0 removeFirstIf(@NotNull oc.l lVar) {
        synchronized (this) {
            try {
                a0 a0VarFirstImpl = firstImpl();
                if (a0VarFirstImpl == null) {
                    InlineMarker.finallyStart(2);
                    InlineMarker.finallyEnd(2);
                    return null;
                }
                a0 a0VarRemoveAtImpl = ((Boolean) lVar.invoke(a0VarFirstImpl)).booleanValue() ? removeAtImpl(0) : null;
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
                return a0VarRemoveAtImpl;
            } catch (Throwable th) {
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
                throw th;
            }
        }
    }

    @Nullable
    public final a0 removeFirstOrNull() {
        a0 a0VarRemoveAtImpl;
        synchronized (this) {
            a0VarRemoveAtImpl = getSize() > 0 ? removeAtImpl(0) : null;
        }
        return a0VarRemoveAtImpl;
    }
}
