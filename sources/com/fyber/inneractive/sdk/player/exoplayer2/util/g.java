package com.fyber.inneractive.sdk.player.exoplayer2.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f18045b = new long[32];

    public final void a(long j10) {
        int i10 = this.f18044a;
        long[] jArr = this.f18045b;
        if (i10 == jArr.length) {
            this.f18045b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f18045b;
        int i11 = this.f18044a;
        this.f18044a = i11 + 1;
        jArr2[i11] = j10;
    }
}
