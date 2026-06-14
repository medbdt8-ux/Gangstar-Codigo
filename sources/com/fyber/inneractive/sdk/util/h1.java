package com.fyber.inneractive.sdk.util;

/* JADX INFO: loaded from: classes5.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18805b;

    public h1(int i10, int i11) {
        this.f18804a = i10;
        this.f18805b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h1.class != obj.getClass()) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f18804a == h1Var.f18804a && this.f18805b == h1Var.f18805b;
    }

    public final int hashCode() {
        return (this.f18804a * 31) + this.f18805b;
    }
}
