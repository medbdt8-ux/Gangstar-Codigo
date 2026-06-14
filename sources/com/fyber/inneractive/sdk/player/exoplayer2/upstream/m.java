package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.t f17979a = new com.fyber.inneractive.sdk.player.exoplayer2.util.t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17984f;

    public final synchronized void a() {
        com.fyber.inneractive.sdk.player.exoplayer2.util.s sVar;
        int i10;
        float f10;
        try {
            if (this.f17980b <= 0) {
                throw new IllegalStateException();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i11 = (int) (jElapsedRealtime - this.f17981c);
            long j10 = i11;
            this.f17983e += j10;
            long j11 = this.f17984f;
            long j12 = this.f17982d;
            this.f17984f = j11 + j12;
            if (i11 > 0) {
                float f11 = (8000 * j12) / j10;
                com.fyber.inneractive.sdk.player.exoplayer2.util.t tVar = this.f17979a;
                int iSqrt = (int) Math.sqrt(j12);
                if (tVar.f18082d != 1) {
                    Collections.sort(tVar.f18080b, com.fyber.inneractive.sdk.player.exoplayer2.util.t.f18077h);
                    tVar.f18082d = 1;
                }
                int i12 = tVar.f18085g;
                if (i12 > 0) {
                    com.fyber.inneractive.sdk.player.exoplayer2.util.s[] sVarArr = tVar.f18081c;
                    int i13 = i12 - 1;
                    tVar.f18085g = i13;
                    sVar = sVarArr[i13];
                } else {
                    sVar = new com.fyber.inneractive.sdk.player.exoplayer2.util.s();
                }
                int i14 = tVar.f18083e;
                tVar.f18083e = i14 + 1;
                sVar.f18074a = i14;
                sVar.f18075b = iSqrt;
                sVar.f18076c = f11;
                tVar.f18080b.add(sVar);
                tVar.f18084f += iSqrt;
                while (true) {
                    int i15 = tVar.f18084f;
                    int i16 = tVar.f18079a;
                    i10 = 0;
                    if (i15 <= i16) {
                        break;
                    }
                    int i17 = i15 - i16;
                    com.fyber.inneractive.sdk.player.exoplayer2.util.s sVar2 = (com.fyber.inneractive.sdk.player.exoplayer2.util.s) tVar.f18080b.get(0);
                    int i18 = sVar2.f18075b;
                    if (i18 <= i17) {
                        tVar.f18084f -= i18;
                        tVar.f18080b.remove(0);
                        int i19 = tVar.f18085g;
                        if (i19 < 5) {
                            com.fyber.inneractive.sdk.player.exoplayer2.util.s[] sVarArr2 = tVar.f18081c;
                            tVar.f18085g = i19 + 1;
                            sVarArr2[i19] = sVar2;
                        }
                    } else {
                        sVar2.f18075b = i18 - i17;
                        tVar.f18084f -= i17;
                    }
                }
                if (this.f17983e >= 2000 || this.f17984f >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    com.fyber.inneractive.sdk.player.exoplayer2.util.t tVar2 = this.f17979a;
                    if (tVar2.f18082d != 0) {
                        Collections.sort(tVar2.f18080b, com.fyber.inneractive.sdk.player.exoplayer2.util.t.f18078i);
                        tVar2.f18082d = 0;
                    }
                    float f12 = 0.5f * tVar2.f18084f;
                    int i20 = 0;
                    while (true) {
                        if (i10 < tVar2.f18080b.size()) {
                            com.fyber.inneractive.sdk.player.exoplayer2.util.s sVar3 = (com.fyber.inneractive.sdk.player.exoplayer2.util.s) tVar2.f18080b.get(i10);
                            i20 += sVar3.f18075b;
                            if (i20 >= f12) {
                                f10 = sVar3.f18076c;
                                break;
                            }
                            i10++;
                        } else if (tVar2.f18080b.isEmpty()) {
                            f10 = Float.NaN;
                        } else {
                            ArrayList arrayList = tVar2.f18080b;
                            f10 = ((com.fyber.inneractive.sdk.player.exoplayer2.util.s) arrayList.get(arrayList.size() - 1)).f18076c;
                        }
                    }
                    Float.isNaN(f10);
                }
            }
            int i21 = this.f17980b - 1;
            this.f17980b = i21;
            if (i21 > 0) {
                this.f17981c = jElapsedRealtime;
            }
            this.f17982d = 0L;
        } catch (Throwable th) {
            throw th;
        }
    }
}
