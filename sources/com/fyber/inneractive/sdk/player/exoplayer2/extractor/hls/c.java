package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls;

import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f16744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f16746k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f16747l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f16748m;

    public c(com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar, com.fyber.inneractive.sdk.player.exoplayer2.o oVar, int i10, Object obj, byte[] bArr, String str) {
        super(3, i10, -9223372036854775807L, -9223372036854775807L, oVar, hVar, kVar, obj);
        this.f16744i = bArr;
        this.f16747l = str;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final boolean a() {
        return this.f16746k;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final void b() {
        this.f16746k = true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a
    public final long c() {
        return this.f16745j;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final void load() {
        try {
            this.f17770h.a(this.f17763a);
            int i10 = 0;
            this.f16745j = 0;
            while (i10 != -1 && !this.f16746k) {
                byte[] bArr = this.f16744i;
                if (bArr == null) {
                    this.f16744i = new byte[16384];
                } else if (bArr.length < this.f16745j + 16384) {
                    this.f16744i = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i10 = this.f17770h.read(this.f16744i, this.f16745j, 16384);
                if (i10 != -1) {
                    this.f16745j += i10;
                }
            }
            if (!this.f16746k) {
                this.f16748m = Arrays.copyOf(this.f16744i, this.f16745j);
            }
            z.a(this.f17770h);
        } catch (Throwable th) {
            z.a(this.f17770h);
            throw th;
        }
    }
}
