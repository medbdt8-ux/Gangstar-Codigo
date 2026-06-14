package i8;

import e8.f;
import io.bidmachine.media3.extractor.BinarySearchSeeker;
import io.bidmachine.media3.extractor.FlacFrameReader;
import io.bidmachine.media3.extractor.e;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
final class b extends BinarySearchSeeker {

    /* JADX INFO: renamed from: i8.b$b, reason: collision with other inner class name */
    private static final class C0783b implements BinarySearchSeeker.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f55321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f55322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FlacFrameReader.a f55323c;

        private long a(f fVar) throws IOException {
            while (fVar.getPeekPosition() < fVar.getLength() - 6 && !FlacFrameReader.checkFrameHeaderFromPeek(fVar, this.f55321a, this.f55322b, this.f55323c)) {
                fVar.advancePeekPosition(1);
            }
            if (fVar.getPeekPosition() < fVar.getLength() - 6) {
                return this.f55323c.f61545a;
            }
            fVar.advancePeekPosition((int) (fVar.getLength() - fVar.getPeekPosition()));
            return this.f55321a.f61668j;
        }

        @Override // io.bidmachine.media3.extractor.BinarySearchSeeker.e
        public /* bridge */ /* synthetic */ void onSeekFinished() {
            super.onSeekFinished();
        }

        @Override // io.bidmachine.media3.extractor.BinarySearchSeeker.e
        public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(f fVar, long j10) throws IOException {
            long position = fVar.getPosition();
            long jA = a(fVar);
            long peekPosition = fVar.getPeekPosition();
            fVar.advancePeekPosition(Math.max(6, this.f55321a.f61661c));
            long jA2 = a(fVar);
            return (jA > j10 || jA2 <= j10) ? jA2 <= j10 ? BinarySearchSeeker.TimestampSearchResult.underestimatedResult(jA2, fVar.getPeekPosition()) : BinarySearchSeeker.TimestampSearchResult.overestimatedResult(jA, position) : BinarySearchSeeker.TimestampSearchResult.targetFoundResult(peekPosition);
        }

        private C0783b(e eVar, int i10) {
            this.f55321a = eVar;
            this.f55322b = i10;
            this.f55323c = new FlacFrameReader.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final e eVar, int i10, long j10, long j11) {
        super(new BinarySearchSeeker.d() { // from class: i8.a
            @Override // io.bidmachine.media3.extractor.BinarySearchSeeker.d
            public final long timeUsToTargetTime(long j12) {
                return eVar.getSampleNumber(j12);
            }
        }, new C0783b(eVar, i10), eVar.getDurationUs(), 0L, eVar.f61668j, j10, j11, eVar.getApproxBytesPerFrame(), Math.max(6, eVar.f61661c));
        Objects.requireNonNull(eVar);
    }
}
