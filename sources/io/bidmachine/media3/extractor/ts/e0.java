package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.BinarySearchSeeker;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class e0 extends BinarySearchSeeker {

    private static final class a implements BinarySearchSeeker.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TimestampAdjuster f62556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.bidmachine.media3.common.util.v f62557b = new io.bidmachine.media3.common.util.v();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f62558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f62559d;

        public a(int i10, TimestampAdjuster timestampAdjuster, int i11) {
            this.f62558c = i10;
            this.f62556a = timestampAdjuster;
            this.f62559d = i11;
        }

        private BinarySearchSeeker.TimestampSearchResult a(io.bidmachine.media3.common.util.v vVar, long j10, long j11) {
            int iFindSyncBytePosition;
            int iFindSyncBytePosition2;
            int iLimit = vVar.limit();
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (vVar.bytesLeft() >= 188 && (iFindSyncBytePosition2 = (iFindSyncBytePosition = TsUtil.findSyncBytePosition(vVar.getData(), vVar.getPosition(), iLimit)) + androidx.media3.extractor.ts.TsExtractor.TS_PACKET_SIZE) <= iLimit) {
                long pcrFromPacket = TsUtil.readPcrFromPacket(vVar, iFindSyncBytePosition, this.f62558c);
                if (pcrFromPacket != -9223372036854775807L) {
                    long jAdjustTsTimestamp = this.f62556a.adjustTsTimestamp(pcrFromPacket);
                    if (jAdjustTsTimestamp > j10) {
                        return j14 == -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.overestimatedResult(jAdjustTsTimestamp, j11) : BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j11 + j13);
                    }
                    if (100000 + jAdjustTsTimestamp > j10) {
                        return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j11 + ((long) iFindSyncBytePosition));
                    }
                    j13 = iFindSyncBytePosition;
                    j14 = jAdjustTsTimestamp;
                }
                vVar.setPosition(iFindSyncBytePosition2);
                j12 = iFindSyncBytePosition2;
            }
            return j14 != -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.underestimatedResult(j14, j11 + j12) : BinarySearchSeeker.TimestampSearchResult.f61508d;
        }

        @Override // io.bidmachine.media3.extractor.BinarySearchSeeker.e
        public void onSeekFinished() {
            this.f62557b.reset(Util.f58031f);
        }

        @Override // io.bidmachine.media3.extractor.BinarySearchSeeker.e
        public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(e8.f fVar, long j10) throws IOException {
            long position = fVar.getPosition();
            int iMin = (int) Math.min(this.f62559d, fVar.getLength() - position);
            this.f62557b.reset(iMin);
            fVar.peekFully(this.f62557b.getData(), 0, iMin);
            return a(this.f62557b, j10, position);
        }
    }

    public e0(TimestampAdjuster timestampAdjuster, long j10, long j11, int i10, int i11) {
        super(new BinarySearchSeeker.b(), new a(i10, timestampAdjuster, i11), j10, 0L, j10 + 1, 0L, j11, 188L, 940);
    }
}
