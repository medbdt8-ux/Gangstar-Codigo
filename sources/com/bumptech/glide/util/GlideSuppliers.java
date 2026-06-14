package com.bumptech.glide.util;

/* JADX INFO: loaded from: classes.dex */
public final class GlideSuppliers {

    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile Object f11261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f11262b;

        a(b bVar) {
            this.f11262b = bVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // com.bumptech.glide.util.GlideSuppliers.b
        public T get() {
            if (this.f11261a == null) {
                synchronized (this) {
                    try {
                        if (this.f11261a == null) {
                            this.f11261a = Preconditions.checkNotNull(this.f11262b.get());
                        }
                    } finally {
                    }
                }
            }
            return this.f11261a;
        }
    }

    public interface b {
        Object get();
    }

    public static <T> b memorize(b bVar) {
        return new a(bVar);
    }
}
