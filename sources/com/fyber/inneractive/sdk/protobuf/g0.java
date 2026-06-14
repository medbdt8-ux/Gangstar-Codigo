package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18408b;

    public g0(int i10, Object obj) {
        this.f18407a = obj;
        this.f18408b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f18407a == g0Var.f18407a && this.f18408b == g0Var.f18408b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f18407a) * 65535) + this.f18408b;
    }
}
