package com.bykv.vk.openvk.preload.a;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Class<? extends d> f11287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.a.b.a f11288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f11289c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Class<? extends d> f11290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.bykv.vk.openvk.preload.a.b.a f11291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object[] f11292c;

        private a() {
        }

        public static a a() {
            return new a();
        }

        public final h b() {
            return new h(this, (byte) 0);
        }

        public final a a(Class<? extends d> cls) {
            if (cls != null) {
                this.f11290a = cls;
                return this;
            }
            throw new IllegalArgumentException("interceptor class == null");
        }

        public final a a(com.bykv.vk.openvk.preload.a.b.a aVar) {
            this.f11291b = aVar;
            return this;
        }

        public final a a(Object... objArr) {
            this.f11292c = objArr;
            return this;
        }
    }

    /* synthetic */ h(a aVar, byte b10) {
        this(aVar);
    }

    final com.bykv.vk.openvk.preload.a.b.a a() {
        return this.f11288b;
    }

    final Object[] b() {
        return this.f11289c;
    }

    private h(a aVar) {
        this.f11287a = aVar.f11290a;
        this.f11288b = aVar.f11291b;
        this.f11289c = aVar.f11292c;
        if (this.f11287a == null) {
            throw new IllegalArgumentException("Interceptor class == null");
        }
    }
}
