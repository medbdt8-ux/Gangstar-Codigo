package io.odeeo.internal.o;

import io.odeeo.internal.i.v;

/* JADX INFO: loaded from: classes10.dex */
public interface e extends v {

    public static class a extends v.b implements e {
        public a() {
            super(-9223372036854775807L);
        }

        @Override // io.odeeo.internal.o.e
        public long getDataEndPosition() {
            return -1L;
        }

        @Override // io.odeeo.internal.o.e
        public long getTimeUs(long j10) {
            return 0L;
        }
    }

    long getDataEndPosition();

    @Override // io.odeeo.internal.i.v
    /* synthetic */ long getDurationUs();

    @Override // io.odeeo.internal.i.v
    /* synthetic */ v.a getSeekPoints(long j10);

    long getTimeUs(long j10);

    @Override // io.odeeo.internal.i.v
    /* synthetic */ boolean isSeekable();
}
