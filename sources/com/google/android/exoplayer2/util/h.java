package com.google.android.exoplayer2.util;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f25324a;

    public boolean contains(int i10) {
        return this.f25324a.get(i10);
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
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Util.f25287a >= 24) {
            return this.f25324a.equals(hVar.f25324a);
        }
        if (size() != hVar.size()) {
            return false;
        }
        for (int i10 = 0; i10 < size(); i10++) {
            if (get(i10) != hVar.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public int get(int i10) {
        Assertions.checkIndex(i10, 0, size());
        return this.f25324a.keyAt(i10);
    }

    public int hashCode() {
        if (Util.f25287a >= 24) {
            return this.f25324a.hashCode();
        }
        int size = size();
        for (int i10 = 0; i10 < size(); i10++) {
            size = (size * 31) + get(i10);
        }
        return size;
    }

    public int size() {
        return this.f25324a.size();
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f25325a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f25326b;

        public b add(int i10) {
            Assertions.checkState(!this.f25326b);
            this.f25325a.append(i10, true);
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

        public h build() {
            Assertions.checkState(!this.f25326b);
            this.f25326b = true;
            return new h(this.f25325a);
        }

        public b remove(int i10) {
            Assertions.checkState(!this.f25326b);
            this.f25325a.delete(i10);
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

        public b addAll(h hVar) {
            for (int i10 = 0; i10 < hVar.size(); i10++) {
                add(hVar.get(i10));
            }
            return this;
        }
    }

    private h(SparseBooleanArray sparseBooleanArray) {
        this.f25324a = sparseBooleanArray;
    }
}
