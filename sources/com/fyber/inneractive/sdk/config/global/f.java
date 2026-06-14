package com.fyber.inneractive.sdk.config.global;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15311b;

    public f(boolean z10, String str) {
        this.f15310a = str;
        this.f15311b = z10;
    }

    @Override // com.fyber.inneractive.sdk.config.global.d
    public final boolean a(e eVar) {
        String str = this.f15310a;
        if (str != null) {
            return str.equalsIgnoreCase("android") ? !this.f15311b : this.f15311b;
        }
        return false;
    }

    public final String toString() {
        return "os - " + this.f15310a + " include: " + this.f15311b;
    }
}
