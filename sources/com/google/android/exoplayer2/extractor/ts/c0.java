package com.google.android.exoplayer2.extractor.ts;

import androidx.media3.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class c0 extends BinarySearchSeeker {

    private static final class a implements BinarySearchSeeker.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TimestampAdjuster f22543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.q f22544b = new com.google.android.exoplayer2.util.q();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f22545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f22546d;

        public a(int i10, TimestampAdjuster timestampAdjuster, int i11) {
            this.f22545c = i10;
            this.f22543a = timestampAdjuster;
            this.f22546d = i11;
        }

        private BinarySearchSeeker.TimestampSearchResult a(com.google.android.exoplayer2.util.q qVar, long j10, long j11) {
            int iFindSyncBytePosition;
            int iFindSyncBytePosition2;
            int iLimit = qVar.limit();
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (qVar.bytesLeft() >= 188 && (iFindSyncBytePosition2 = (iFindSyncBytePosition = TsUtil.findSyncBytePosition(qVar.getData(), qVar.getPosition(), iLimit)) + TsExtractor.TS_PACKET_SIZE) <= iLimit) {
                long pcrFromPacket = TsUtil.readPcrFromPacket(qVar, iFindSyncBytePosition, this.f22545c);
                if (pcrFromPacket != -9223372036854775807L) {
                    long jAdjustTsTimestamp = this.f22543a.adjustTsTimestamp(pcrFromPacket);
                    if (jAdjustTsTimestamp > j10) {
                        return j14 == -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.overestimatedResult(jAdjustTsTimestamp, j11) : BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j11 + j13);
                    }
                    if (100000 + jAdjustTsTimestamp > j10) {
                        return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j11 + ((long) iFindSyncBytePosition));
                    }
                    j13 = iFindSyncBytePosition;
                    j14 = jAdjustTsTimestamp;
                }
                qVar.setPosition(iFindSyncBytePosition2);
                j12 = iFindSyncBytePosition2;
            }
            return j14 != -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.underestimatedResult(j14, j11 + j12) : BinarySearchSeeker.TimestampSearchResult.f21943d;
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.e
        public void onSeekFinished() {
            this.f22544b.reset(Util.f25292f);
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.e
        public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(l2.g gVar, long j10) throws IOException {
            long position = gVar.getPosition();
            int iMin = (int) Math.min(this.f22546d, gVar.getLength() - position);
            this.f22544b.reset(iMin);
            gVar.peekFully(this.f22544b.getData(), 0, iMin);
            return a(this.f22544b, j10, position);
        }
    }

    public c0(TimestampAdjuster timestampAdjuster, long j10, long j11, int i10, int i11) {
        super(new BinarySearchSeeker.b(), new a(i10, timestampAdjuster, i11), j10, 0L, j10 + 1, 0L, j11, 188L, 940);
    }
}
