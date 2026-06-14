package com.fyber.inneractive.sdk.player.exoplayer2.util;

import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18043d;

    public f(byte[] bArr) {
        m mVar = new m(bArr);
        mVar.b(Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE);
        mVar.a(16);
        mVar.a(16);
        mVar.a(24);
        mVar.a(24);
        this.f18040a = mVar.a(20);
        this.f18041b = mVar.a(3) + 1;
        this.f18042c = mVar.a(5) + 1;
        this.f18043d = ((((long) mVar.a(4)) & 15) << 32) | (((long) mVar.a(32)) & 4294967295L);
    }
}
