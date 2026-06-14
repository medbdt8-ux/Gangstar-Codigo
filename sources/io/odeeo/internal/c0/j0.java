package io.odeeo.internal.c0;

import android.util.SparseArray;
import io.odeeo.internal.c0.j0;

/* JADX INFO: loaded from: classes10.dex */
public final class j0<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f70608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<V> f70609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.s0.h<V> f70610c;

    public j0() {
        this(new io.odeeo.internal.s0.h() { // from class: ya.l
            @Override // io.odeeo.internal.s0.h
            public final void accept(Object obj) {
                j0.a(obj);
            }
        });
    }

    public static /* synthetic */ void a(Object obj) {
    }

    public void appendSpan(int i10, V v10) {
        if (this.f70608a == -1) {
            io.odeeo.internal.s0.a.checkState(this.f70609b.size() == 0);
            this.f70608a = 0;
        }
        if (this.f70609b.size() > 0) {
            SparseArray<V> sparseArray = this.f70609b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            io.odeeo.internal.s0.a.checkArgument(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                io.odeeo.internal.s0.h<V> hVar = this.f70610c;
                SparseArray<V> sparseArray2 = this.f70609b;
                hVar.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f70609b.append(i10, v10);
    }

    public void clear() {
        for (int i10 = 0; i10 < this.f70609b.size(); i10++) {
            this.f70610c.accept(this.f70609b.valueAt(i10));
        }
        this.f70608a = -1;
        this.f70609b.clear();
    }

    public void discardFrom(int i10) {
        for (int size = this.f70609b.size() - 1; size >= 0 && i10 < this.f70609b.keyAt(size); size--) {
            this.f70610c.accept(this.f70609b.valueAt(size));
            this.f70609b.removeAt(size);
        }
        this.f70608a = this.f70609b.size() > 0 ? Math.min(this.f70608a, this.f70609b.size() - 1) : -1;
    }

    public void discardTo(int i10) {
        int i11 = 0;
        while (i11 < this.f70609b.size() - 1) {
            int i12 = i11 + 1;
            if (i10 < this.f70609b.keyAt(i12)) {
                return;
            }
            this.f70610c.accept(this.f70609b.valueAt(i11));
            this.f70609b.removeAt(i11);
            int i13 = this.f70608a;
            if (i13 > 0) {
                this.f70608a = i13 - 1;
            }
            i11 = i12;
        }
    }

    public V get(int i10) {
        if (this.f70608a == -1) {
            this.f70608a = 0;
        }
        while (true) {
            int i11 = this.f70608a;
            if (i11 <= 0 || i10 >= this.f70609b.keyAt(i11)) {
                break;
            }
            this.f70608a--;
        }
        while (this.f70608a < this.f70609b.size() - 1 && i10 >= this.f70609b.keyAt(this.f70608a + 1)) {
            this.f70608a++;
        }
        return this.f70609b.valueAt(this.f70608a);
    }

    public V getEndValue() {
        return this.f70609b.valueAt(r0.size() - 1);
    }

    public boolean isEmpty() {
        return this.f70609b.size() == 0;
    }

    public j0(io.odeeo.internal.s0.h<V> hVar) {
        this.f70609b = new SparseArray<>();
        this.f70610c = hVar;
        this.f70608a = -1;
    }
}
