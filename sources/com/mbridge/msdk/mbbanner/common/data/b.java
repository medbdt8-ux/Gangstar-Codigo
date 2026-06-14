package com.mbridge.msdk.mbbanner.common.data;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f43179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f43180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43181c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f43182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f43183e;

    public b(String str, String str2, int i10, int i11) {
        this.f43179a = str;
        this.f43180b = str2;
        this.f43182d = i10;
        this.f43183e = i11;
    }

    public void a(int i10) {
        this.f43182d = i10;
    }

    public void b(String str) {
        this.f43180b = str;
    }

    public int c() {
        return this.f43182d;
    }

    public String d() {
        return this.f43180b;
    }

    public String a() {
        return this.f43181c;
    }

    public int b() {
        return this.f43183e;
    }

    public void a(String str) {
        this.f43181c = str;
    }
}
