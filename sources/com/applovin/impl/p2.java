package com.applovin.impl;

/* JADX INFO: loaded from: classes3.dex */
public class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8606d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f8610d;

        a() {
        }

        public p2 a() {
            return new p2(this.f8607a, this.f8608b, this.f8609c, this.f8610d);
        }

        public a b(int i10) {
            this.f8609c = i10;
            return this;
        }

        public String toString() {
            return "LicenseVerificationObject.LicenseVerificationObjectBuilder(signedData=" + this.f8607a + ", signature=" + this.f8608b + ", responseCode=" + this.f8609c + ", nonce=" + this.f8610d + ")";
        }

        public a a(int i10) {
            this.f8610d = i10;
            return this;
        }

        public a b(String str) {
            this.f8607a = str;
            return this;
        }

        public a a(String str) {
            this.f8608b = str;
            return this;
        }
    }

    p2(String str, String str2, int i10, int i11) {
        this.f8603a = str;
        this.f8604b = str2;
        this.f8605c = i10;
        this.f8606d = i11;
    }

    protected boolean a(Object obj) {
        return obj instanceof p2;
    }

    public int b() {
        return this.f8606d;
    }

    public int c() {
        return this.f8605c;
    }

    public String d() {
        return this.f8604b;
    }

    public String e() {
        return this.f8603a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p2)) {
            return false;
        }
        p2 p2Var = (p2) obj;
        if (!p2Var.a(this) || c() != p2Var.c() || b() != p2Var.b()) {
            return false;
        }
        String strE = e();
        String strE2 = p2Var.e();
        if (strE != null ? !strE.equals(strE2) : strE2 != null) {
            return false;
        }
        String strD = d();
        String strD2 = p2Var.d();
        return strD != null ? strD.equals(strD2) : strD2 == null;
    }

    public int hashCode() {
        int iC = ((c() + 59) * 59) + b();
        String strE = e();
        int iHashCode = (iC * 59) + (strE == null ? 43 : strE.hashCode());
        String strD = d();
        return (iHashCode * 59) + (strD != null ? strD.hashCode() : 43);
    }

    public String toString() {
        return "LicenseVerificationObject(signedData=" + e() + ", signature=" + d() + ", responseCode=" + c() + ", nonce=" + b() + ")";
    }

    public static a a() {
        return new a();
    }
}
