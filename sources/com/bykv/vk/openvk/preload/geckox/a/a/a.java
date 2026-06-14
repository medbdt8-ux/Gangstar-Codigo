package com.bykv.vk.openvk.preload.geckox.a.a;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f11327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c f11328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f11329c;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a.a$a, reason: collision with other inner class name */
    public static final class C0166a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f11331b = b.f11333a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f11332c;

        public final C0166a a() {
            this.f11330a = 20;
            return this;
        }

        public final a b() {
            return new a(this, (byte) 0);
        }

        public final C0166a a(b bVar) {
            if (bVar == null) {
                bVar = b.f11333a;
            }
            this.f11331b = bVar;
            return this;
        }
    }

    /* synthetic */ a(C0166a c0166a, byte b10) {
        this(c0166a);
    }

    public final b a() {
        return this.f11329c;
    }

    private a(C0166a c0166a) {
        this.f11327a = c0166a.f11330a;
        this.f11329c = c0166a.f11331b;
        this.f11328b = c0166a.f11332c;
    }
}
