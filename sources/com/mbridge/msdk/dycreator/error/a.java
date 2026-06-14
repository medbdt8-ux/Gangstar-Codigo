package com.mbridge.msdk.dycreator.error;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f41999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f42000b;

    public a(b bVar) {
        if (bVar != null) {
            this.f41999a = bVar.d();
            this.f42000b = bVar.g();
        }
    }

    public String toString() {
        return "DyError{errorCode=" + this.f41999a + '}';
    }

    public a(int i10, String str) {
        this.f41999a = i10;
        this.f42000b = str;
    }
}
