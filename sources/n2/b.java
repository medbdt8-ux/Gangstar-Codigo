package n2;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.e;
import java.io.IOException;
import java.util.Objects;
import l2.g;

/* JADX INFO: loaded from: classes5.dex */
final class b extends BinarySearchSeeker {

    /* JADX INFO: renamed from: n2.b$b, reason: collision with other inner class name */
    private static final class C1091b implements BinarySearchSeeker.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f79976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f79977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FlacFrameReader.a f79978c;

        private long a(g gVar) throws IOException {
            while (gVar.getPeekPosition() < gVar.getLength() - 6 && !FlacFrameReader.checkFrameHeaderFromPeek(gVar, this.f79976a, this.f79977b, this.f79978c)) {
                gVar.advancePeekPosition(1);
            }
            if (gVar.getPeekPosition() < gVar.getLength() - 6) {
                return this.f79978c.f21962a;
            }
            gVar.advancePeekPosition((int) (gVar.getLength() - gVar.getPeekPosition()));
            return this.f79976a.f22056j;
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.e
        public /* bridge */ /* synthetic */ void onSeekFinished() {
            super.onSeekFinished();
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.e
        public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(g gVar, long j10) throws IOException {
            long position = gVar.getPosition();
            long jA = a(gVar);
            long peekPosition = gVar.getPeekPosition();
            gVar.advancePeekPosition(Math.max(6, this.f79976a.f22049c));
            long jA2 = a(gVar);
            return (jA > j10 || jA2 <= j10) ? jA2 <= j10 ? BinarySearchSeeker.TimestampSearchResult.underestimatedResult(jA2, gVar.getPeekPosition()) : BinarySearchSeeker.TimestampSearchResult.overestimatedResult(jA, position) : BinarySearchSeeker.TimestampSearchResult.targetFoundResult(peekPosition);
        }

        private C1091b(e eVar, int i10) {
            this.f79976a = eVar;
            this.f79977b = i10;
            this.f79978c = new FlacFrameReader.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final e eVar, int i10, long j10, long j11) {
        super(new BinarySearchSeeker.d() { // from class: n2.a
            @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.d
            public final long timeUsToTargetTime(long j12) {
                return eVar.getSampleNumber(j12);
            }
        }, new C1091b(eVar, i10), eVar.getDurationUs(), 0L, eVar.f22056j, j10, j11, eVar.getApproxBytesPerFrame(), Math.max(6, eVar.f22049c));
        Objects.requireNonNull(eVar);
    }
}
