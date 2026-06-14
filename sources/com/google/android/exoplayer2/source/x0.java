package com.google.android.exoplayer2.source;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f23948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d f23949c;

    public x0() {
        this(new com.google.android.exoplayer2.util.d() { // from class: com.google.android.exoplayer2.source.w0
            @Override // com.google.android.exoplayer2.util.d
            public final void accept(Object obj) {
                x0.b(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Object obj) {
    }

    public void appendSpan(int i10, Object obj) {
        if (this.f23947a == -1) {
            Assertions.checkState(this.f23948b.size() == 0);
            this.f23947a = 0;
        }
        if (this.f23948b.size() > 0) {
            SparseArray sparseArray = this.f23948b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            Assertions.checkArgument(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                com.google.android.exoplayer2.util.d dVar = this.f23949c;
                SparseArray sparseArray2 = this.f23948b;
                dVar.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f23948b.append(i10, obj);
    }

    public void clear() {
        for (int i10 = 0; i10 < this.f23948b.size(); i10++) {
            this.f23949c.accept(this.f23948b.valueAt(i10));
        }
        this.f23947a = -1;
        this.f23948b.clear();
    }

    public void discardFrom(int i10) {
        for (int size = this.f23948b.size() - 1; size >= 0 && i10 < this.f23948b.keyAt(size); size--) {
            this.f23949c.accept(this.f23948b.valueAt(size));
            this.f23948b.removeAt(size);
        }
        this.f23947a = this.f23948b.size() > 0 ? Math.min(this.f23947a, this.f23948b.size() - 1) : -1;
    }

    public void discardTo(int i10) {
        int i11 = 0;
        while (i11 < this.f23948b.size() - 1) {
            int i12 = i11 + 1;
            if (i10 < this.f23948b.keyAt(i12)) {
                return;
            }
            this.f23949c.accept(this.f23948b.valueAt(i11));
            this.f23948b.removeAt(i11);
            int i13 = this.f23947a;
            if (i13 > 0) {
                this.f23947a = i13 - 1;
            }
            i11 = i12;
        }
    }

    public Object get(int i10) {
        if (this.f23947a == -1) {
            this.f23947a = 0;
        }
        while (true) {
            int i11 = this.f23947a;
            if (i11 <= 0 || i10 >= this.f23948b.keyAt(i11)) {
                break;
            }
            this.f23947a--;
        }
        while (this.f23947a < this.f23948b.size() - 1 && i10 >= this.f23948b.keyAt(this.f23947a + 1)) {
            this.f23947a++;
        }
        return this.f23948b.valueAt(this.f23947a);
    }

    public Object getEndValue() {
        return this.f23948b.valueAt(r0.size() - 1);
    }

    public boolean isEmpty() {
        return this.f23948b.size() == 0;
    }

    public x0(com.google.android.exoplayer2.util.d dVar) {
        this.f23948b = new SparseArray();
        this.f23949c = dVar;
        this.f23947a = -1;
    }
}
