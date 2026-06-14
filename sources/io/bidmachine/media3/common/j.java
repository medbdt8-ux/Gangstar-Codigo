package io.bidmachine.media3.common;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f57901a;

    public boolean contains(int i10) {
        return this.f57901a.get(i10);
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
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (Util.f58026a >= 24) {
            return this.f57901a.equals(jVar.f57901a);
        }
        if (size() != jVar.size()) {
            return false;
        }
        for (int i10 = 0; i10 < size(); i10++) {
            if (get(i10) != jVar.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public int get(int i10) {
        Assertions.checkIndex(i10, 0, size());
        return this.f57901a.keyAt(i10);
    }

    public int hashCode() {
        if (Util.f58026a >= 24) {
            return this.f57901a.hashCode();
        }
        int size = size();
        for (int i10 = 0; i10 < size(); i10++) {
            size = (size * 31) + get(i10);
        }
        return size;
    }

    public int size() {
        return this.f57901a.size();
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f57902a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f57903b;

        public b add(int i10) {
            Assertions.checkState(!this.f57903b);
            this.f57902a.append(i10, true);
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

        public j build() {
            Assertions.checkState(!this.f57903b);
            this.f57903b = true;
            return new j(this.f57902a);
        }

        public b remove(int i10) {
            Assertions.checkState(!this.f57903b);
            this.f57902a.delete(i10);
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

        public b addAll(j jVar) {
            for (int i10 = 0; i10 < jVar.size(); i10++) {
                add(jVar.get(i10));
            }
            return this;
        }
    }

    private j(SparseBooleanArray sparseBooleanArray) {
        this.f57901a = sparseBooleanArray;
    }
}
