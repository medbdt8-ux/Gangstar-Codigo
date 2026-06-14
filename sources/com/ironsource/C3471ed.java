package com.ironsource;

/* JADX INFO: renamed from: com.ironsource.ed, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3471ed {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f37043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f37044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EnumC3539id f37046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f37047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f37048f;

    /* JADX INFO: renamed from: com.ironsource.ed$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f37049a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f37050b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f37051c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private EnumC3539id f37052d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f37053e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f37054f = 0;

        public a a(boolean z10) {
            this.f37049a = z10;
            return this;
        }

        public a a(boolean z10, EnumC3539id enumC3539id, int i10) {
            this.f37050b = z10;
            if (enumC3539id == null) {
                enumC3539id = EnumC3539id.PER_DAY;
            }
            this.f37052d = enumC3539id;
            this.f37053e = i10;
            return this;
        }

        public a a(boolean z10, int i10) {
            this.f37051c = z10;
            this.f37054f = i10;
            return this;
        }

        public C3471ed a() {
            return new C3471ed(this.f37049a, this.f37050b, this.f37051c, this.f37052d, this.f37053e, this.f37054f);
        }
    }

    public EnumC3539id a() {
        return this.f37046d;
    }

    public int b() {
        return this.f37047e;
    }

    public int c() {
        return this.f37048f;
    }

    public boolean d() {
        return this.f37044b;
    }

    public boolean e() {
        return this.f37043a;
    }

    public boolean f() {
        return this.f37045c;
    }

    private C3471ed(boolean z10, boolean z11, boolean z12, EnumC3539id enumC3539id, int i10, int i11) {
        this.f37043a = z10;
        this.f37044b = z11;
        this.f37045c = z12;
        this.f37046d = enumC3539id;
        this.f37047e = i10;
        this.f37048f = i11;
    }
}
