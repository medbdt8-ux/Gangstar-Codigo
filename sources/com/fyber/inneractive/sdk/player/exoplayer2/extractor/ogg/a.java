package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg;

import androidx.work.WorkRequest;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements com.fyber.inneractive.sdk.player.exoplayer2.extractor.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f17243a;

    public a(b bVar) {
        this.f17243a = bVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final boolean a() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long c() {
        b bVar = this.f17243a;
        return (bVar.f17249f * 1000000) / ((long) bVar.f17247d.f17290i);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long a(long j10) {
        if (j10 == 0) {
            return this.f17243a.f17245b;
        }
        b bVar = this.f17243a;
        long j11 = (((long) bVar.f17247d.f17290i) * j10) / 1000000;
        long j12 = bVar.f17245b;
        long j13 = bVar.f17246c;
        long j14 = ((((j13 - j12) * j11) / bVar.f17249f) - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) + j12;
        if (j14 >= j12) {
            j12 = j14;
        }
        return j12 >= j13 ? j13 - 1 : j12;
    }
}
