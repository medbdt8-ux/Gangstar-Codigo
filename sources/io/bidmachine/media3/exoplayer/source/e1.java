package io.bidmachine.media3.exoplayer.source;

import android.util.SparseArray;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f60591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f60592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.h f60593c;

    public e1() {
        this(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.source.d1
            @Override // io.bidmachine.media3.common.util.h
            public final void accept(Object obj) {
                e1.b(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Object obj) {
    }

    public void appendSpan(int i10, Object obj) {
        if (this.f60591a == -1) {
            Assertions.checkState(this.f60592b.size() == 0);
            this.f60591a = 0;
        }
        if (this.f60592b.size() > 0) {
            SparseArray sparseArray = this.f60592b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            Assertions.checkArgument(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                io.bidmachine.media3.common.util.h hVar = this.f60593c;
                SparseArray sparseArray2 = this.f60592b;
                hVar.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f60592b.append(i10, obj);
    }

    public void clear() {
        for (int i10 = 0; i10 < this.f60592b.size(); i10++) {
            this.f60593c.accept(this.f60592b.valueAt(i10));
        }
        this.f60591a = -1;
        this.f60592b.clear();
    }

    public void discardFrom(int i10) {
        for (int size = this.f60592b.size() - 1; size >= 0 && i10 < this.f60592b.keyAt(size); size--) {
            this.f60593c.accept(this.f60592b.valueAt(size));
            this.f60592b.removeAt(size);
        }
        this.f60591a = this.f60592b.size() > 0 ? Math.min(this.f60591a, this.f60592b.size() - 1) : -1;
    }

    public void discardTo(int i10) {
        int i11 = 0;
        while (i11 < this.f60592b.size() - 1) {
            int i12 = i11 + 1;
            if (i10 < this.f60592b.keyAt(i12)) {
                return;
            }
            this.f60593c.accept(this.f60592b.valueAt(i11));
            this.f60592b.removeAt(i11);
            int i13 = this.f60591a;
            if (i13 > 0) {
                this.f60591a = i13 - 1;
            }
            i11 = i12;
        }
    }

    public Object get(int i10) {
        if (this.f60591a == -1) {
            this.f60591a = 0;
        }
        while (true) {
            int i11 = this.f60591a;
            if (i11 <= 0 || i10 >= this.f60592b.keyAt(i11)) {
                break;
            }
            this.f60591a--;
        }
        while (this.f60591a < this.f60592b.size() - 1 && i10 >= this.f60592b.keyAt(this.f60591a + 1)) {
            this.f60591a++;
        }
        return this.f60592b.valueAt(this.f60591a);
    }

    public Object getEndValue() {
        return this.f60592b.valueAt(r0.size() - 1);
    }

    public boolean isEmpty() {
        return this.f60592b.size() == 0;
    }

    public e1(io.bidmachine.media3.common.util.h hVar) {
        this.f60592b = new SparseArray();
        this.f60593c = hVar;
        this.f60591a = -1;
    }
}
