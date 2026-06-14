package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes7.dex */
final class m extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f30716d;

    m(int i10, String str) {
        super(i10);
        this.f30714b = str;
        this.f30716d = false;
        this.f30715c = 0;
    }

    String b() {
        return this.f30714b;
    }

    int c() {
        return this.f30715c;
    }

    boolean d() {
        return this.f30716d;
    }

    m(int i10, String str, int i11) {
        super(i10);
        this.f30716d = true;
        this.f30715c = i11;
        this.f30714b = str;
    }
}
