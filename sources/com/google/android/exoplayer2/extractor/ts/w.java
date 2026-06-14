package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class w extends BinarySearchSeeker {

    private static final class b implements BinarySearchSeeker.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TimestampAdjuster f22829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.q f22830b;

        private BinarySearchSeeker.TimestampSearchResult a(com.google.android.exoplayer2.util.q qVar, long j10, long j11) {
            int position = -1;
            int position2 = -1;
            long j12 = -9223372036854775807L;
            while (qVar.bytesLeft() >= 4) {
                if (w.g(qVar.getData(), qVar.getPosition()) != 442) {
                    qVar.skipBytes(1);
                } else {
                    qVar.skipBytes(4);
                    long scrValueFromPack = PsDurationReader.readScrValueFromPack(qVar);
                    if (scrValueFromPack != -9223372036854775807L) {
                        long jAdjustTsTimestamp = this.f22829a.adjustTsTimestamp(scrValueFromPack);
                        if (jAdjustTsTimestamp > j10) {
                            return j12 == -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.overestimatedResult(jAdjustTsTimestamp, j11) : BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j11 + ((long) position2));
                        }
                        if (100000 + jAdjustTsTimestamp > j10) {
                            return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j11 + ((long) qVar.getPosition()));
                        }
                        position2 = qVar.getPosition();
                        j12 = jAdjustTsTimestamp;
                    }
                    b(qVar);
                    position = qVar.getPosition();
                }
            }
            return j12 != -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.underestimatedResult(j12, j11 + ((long) position)) : BinarySearchSeeker.TimestampSearchResult.f21943d;
        }

        private static void b(com.google.android.exoplayer2.util.q qVar) {
            int iG;
            int iLimit = qVar.limit();
            if (qVar.bytesLeft() < 10) {
                qVar.setPosition(iLimit);
                return;
            }
            qVar.skipBytes(9);
            int unsignedByte = qVar.readUnsignedByte() & 7;
            if (qVar.bytesLeft() < unsignedByte) {
                qVar.setPosition(iLimit);
                return;
            }
            qVar.skipBytes(unsignedByte);
            if (qVar.bytesLeft() < 4) {
                qVar.setPosition(iLimit);
                return;
            }
            if (w.g(qVar.getData(), qVar.getPosition()) == 443) {
                qVar.skipBytes(4);
                int unsignedShort = qVar.readUnsignedShort();
                if (qVar.bytesLeft() < unsignedShort) {
                    qVar.setPosition(iLimit);
                    return;
                }
                qVar.skipBytes(unsignedShort);
            }
            while (qVar.bytesLeft() >= 4 && (iG = w.g(qVar.getData(), qVar.getPosition())) != 442 && iG != 441 && (iG >>> 8) == 1) {
                qVar.skipBytes(4);
                if (qVar.bytesLeft() < 2) {
                    qVar.setPosition(iLimit);
                    return;
                }
                qVar.setPosition(Math.min(qVar.limit(), qVar.getPosition() + qVar.readUnsignedShort()));
            }
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.e
        public void onSeekFinished() {
            this.f22830b.reset(Util.f25292f);
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.e
        public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(l2.g gVar, long j10) throws IOException {
            long position = gVar.getPosition();
            int iMin = (int) Math.min(20000L, gVar.getLength() - position);
            this.f22830b.reset(iMin);
            gVar.peekFully(this.f22830b.getData(), 0, iMin);
            return a(this.f22830b, j10, position);
        }

        private b(TimestampAdjuster timestampAdjuster) {
            this.f22829a = timestampAdjuster;
            this.f22830b = new com.google.android.exoplayer2.util.q();
        }
    }

    public w(TimestampAdjuster timestampAdjuster, long j10, long j11) {
        super(new BinarySearchSeeker.b(), new b(timestampAdjuster), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
