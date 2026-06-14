package io.odeeo.internal.s0;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f74908a;

    public boolean contains(int i10) {
        return this.f74908a.get(i10);
    }

    public boolean containsAny(int... iArr) {
        for (int i10 : iArr) {
            if (contains(i10)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (g0.f74881a >= 24) {
            return this.f74908a.equals(lVar.f74908a);
        }
        if (size() != lVar.size()) {
            return false;
        }
        for (int i10 = 0; i10 < size(); i10++) {
            if (get(i10) != lVar.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public int get(int i10) {
        io.odeeo.internal.s0.a.checkIndex(i10, 0, size());
        return this.f74908a.keyAt(i10);
    }

    public int hashCode() {
        if (g0.f74881a >= 24) {
            return this.f74908a.hashCode();
        }
        int size = size();
        for (int i10 = 0; i10 < size(); i10++) {
            size = (size * 31) + get(i10);
        }
        return size;
    }

    public int size() {
        return this.f74908a.size();
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseBooleanArray f74909a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f74910b;

        public b add(int i10) {
            io.odeeo.internal.s0.a.checkState(!this.f74910b);
            this.f74909a.append(i10, true);
            return this;
        }

        public b addAll(int... iArr) {
            for (int i10 : iArr) {
                add(i10);
            }
            return this;
        }

        public b addIf(int i10, boolean z10) {
            return z10 ? add(i10) : this;
        }

        public l build() {
            io.odeeo.internal.s0.a.checkState(!this.f74910b);
            this.f74910b = true;
            return new l(this.f74909a);
        }

        public b remove(int i10) {
            io.odeeo.internal.s0.a.checkState(!this.f74910b);
            this.f74909a.delete(i10);
            return this;
        }

        public b removeAll(int... iArr) {
            for (int i10 : iArr) {
                remove(i10);
            }
            return this;
        }

        public b removeIf(int i10, boolean z10) {
            return z10 ? remove(i10) : this;
        }

        public b addAll(l lVar) {
            for (int i10 = 0; i10 < lVar.size(); i10++) {
                add(lVar.get(i10));
            }
            return this;
        }
    }

    public l(SparseBooleanArray sparseBooleanArray) {
        this.f74908a = sparseBooleanArray;
    }
}
