package com.bumptech.glide.util.pool;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class StateVerifier {

    private static class b extends StateVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f11272a;

        b() {
            super();
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        public void setRecycled(boolean z10) {
            this.f11272a = z10;
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        public void throwIfRecycled() {
            if (this.f11272a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    @NonNull
    public static StateVerifier newInstance() {
        return new b();
    }

    abstract void setRecycled(boolean z10);

    public abstract void throwIfRecycled();

    private StateVerifier() {
    }
}
