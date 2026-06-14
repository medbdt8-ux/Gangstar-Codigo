package io.bidmachine.analytics.internal.b;

import io.bidmachine.analytics.internal.c.InterfaceC4014b;
import io.bidmachine.analytics.internal.d.C4015a;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.b.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes9.dex */
public final class C4011a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC4014b f55905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C4015a f55906b;

    public C4011a(InterfaceC4014b interfaceC4014b, C4015a c4015a) {
        this.f55905a = interfaceC4014b;
        this.f55906b = c4015a;
    }

    public final C4015a a() {
        return this.f55906b;
    }

    public final byte[] a(byte[] bArr) {
        return this.f55905a.a(this.f55906b.a(), bArr);
    }
}
