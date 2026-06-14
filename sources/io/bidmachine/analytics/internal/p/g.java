package io.bidmachine.analytics.internal.p;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f56109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuffer f56110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f56111c;

    public g(int i10, int i11) {
        this.f56109a = i11;
        this.f56110b = new StringBuffer(i10);
    }

    public final Long a() {
        return this.f56111c;
    }

    public String toString() {
        return this.f56110b.toString();
    }

    public final void a(String str) throws IOException {
        if (this.f56110b.length() + str.length() < this.f56109a) {
            this.f56110b.append((CharSequence) str).append('\n');
            this.f56111c = Long.valueOf(System.currentTimeMillis());
        }
    }
}
