package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.BinarySearchSeeker;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class x extends BinarySearchSeeker {

    private static final class b implements BinarySearchSeeker.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TimestampAdjuster f62855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.bidmachine.media3.common.util.v f62856b;

        private BinarySearchSeeker.TimestampSearchResult a(io.bidmachine.media3.common.util.v vVar, long j10, long j11) {
            int position = -1;
            int position2 = -1;
            long j12 = -9223372036854775807L;
            while (vVar.bytesLeft() >= 4) {
                if (x.g(vVar.getData(), vVar.getPosition()) != 442) {
                    vVar.skipBytes(1);
                } else {
                    vVar.skipBytes(4);
                    long scrValueFromPack = PsDurationReader.readScrValueFromPack(vVar);
                    if (scrValueFromPack != -9223372036854775807L) {
                        long jAdjustTsTimestamp = this.f62855a.adjustTsTimestamp(scrValueFromPack);
                        if (jAdjustTsTimestamp > j10) {
                            return j12 == -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.overestimatedResult(jAdjustTsTimestamp, j11) : BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j11 + ((long) position2));
                        }
                        if (100000 + jAdjustTsTimestamp > j10) {
                            return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j11 + ((long) vVar.getPosition()));
                        }
                        position2 = vVar.getPosition();
                        j12 = jAdjustTsTimestamp;
                    }
                    b(vVar);
                    position = vVar.getPosition();
                }
            }
            return j12 != -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.underestimatedResult(j12, j11 + ((long) position)) : BinarySearchSeeker.TimestampSearchResult.f61508d;
        }

        private static void b(io.bidmachine.media3.common.util.v vVar) {
            int iG;
            int iLimit = vVar.limit();
            if (vVar.bytesLeft() < 10) {
                vVar.setPosition(iLimit);
                return;
            }
            vVar.skipBytes(9);
            int unsignedByte = vVar.readUnsignedByte() & 7;
            if (vVar.bytesLeft() < unsignedByte) {
                vVar.setPosition(iLimit);
                return;
            }
            vVar.skipBytes(unsignedByte);
            if (vVar.bytesLeft() < 4) {
                vVar.setPosition(iLimit);
                return;
            }
            if (x.g(vVar.getData(), vVar.getPosition()) == 443) {
                vVar.skipBytes(4);
                int unsignedShort = vVar.readUnsignedShort();
                if (vVar.bytesLeft() < unsignedShort) {
                    vVar.setPosition(iLimit);
                    return;
                }
                vVar.skipBytes(unsignedShort);
            }
            while (vVar.bytesLeft() >= 4 && (iG = x.g(vVar.getData(), vVar.getPosition())) != 442 && iG != 441 && (iG >>> 8) == 1) {
                vVar.skipBytes(4);
                if (vVar.bytesLeft() < 2) {
                    vVar.setPosition(iLimit);
                    return;
                }
                vVar.setPosition(Math.min(vVar.limit(), vVar.getPosition() + vVar.readUnsignedShort()));
            }
        }

        @Override // io.bidmachine.media3.extractor.BinarySearchSeeker.e
        public void onSeekFinished() {
            this.f62856b.reset(Util.f58031f);
        }

        @Override // io.bidmachine.media3.extractor.BinarySearchSeeker.e
        public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(e8.f fVar, long j10) throws IOException {
            long position = fVar.getPosition();
            int iMin = (int) Math.min(20000L, fVar.getLength() - position);
            this.f62856b.reset(iMin);
            fVar.peekFully(this.f62856b.getData(), 0, iMin);
            return a(this.f62856b, j10, position);
        }

        private b(TimestampAdjuster timestampAdjuster) {
            this.f62855a = timestampAdjuster;
            this.f62856b = new io.bidmachine.media3.common.util.v();
        }
    }

    public x(TimestampAdjuster timestampAdjuster, long j10, long j11) {
        super(new BinarySearchSeeker.b(), new b(timestampAdjuster), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
