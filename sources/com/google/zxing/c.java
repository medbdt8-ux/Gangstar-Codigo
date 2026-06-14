package com.google.zxing;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30467b;

    public c(int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException();
        }
        this.f30466a = i10;
        this.f30467b = i11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f30466a == cVar.f30466a && this.f30467b == cVar.f30467b;
    }

    public int getHeight() {
        return this.f30467b;
    }

    public int getWidth() {
        return this.f30466a;
    }

    public int hashCode() {
        return (this.f30466a * 32713) + this.f30467b;
    }

    public String toString() {
        return this.f30466a + "x" + this.f30467b;
    }
}
