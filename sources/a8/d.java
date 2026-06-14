package a8;

import a8.f;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.k;
import io.bidmachine.media3.extractor.mkv.MatroskaExtractor;
import io.bidmachine.media3.extractor.mp4.FragmentedMp4Extractor;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements e8.g, f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f3334k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final e8.n f3335l = new e8.n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e8.e f3336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Format f3338c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray f3339e = new SparseArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f.b f3341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f3342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.bidmachine.media3.extractor.h f3343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Format[] f3344j;

    private static final class a implements io.bidmachine.media3.extractor.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Format f3347c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final io.bidmachine.media3.extractor.c f3348d = new io.bidmachine.media3.extractor.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Format f3349e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private io.bidmachine.media3.extractor.k f3350f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f3351g;

        public a(int i10, int i11, @Nullable Format format) {
            this.f3345a = i10;
            this.f3346b = i11;
            this.f3347c = format;
        }

        public void bind(@Nullable f.b bVar, long j10) {
            if (bVar == null) {
                this.f3350f = this.f3348d;
                return;
            }
            this.f3351g = j10;
            io.bidmachine.media3.extractor.k kVarTrack = bVar.track(this.f3345a, this.f3346b);
            this.f3350f = kVarTrack;
            Format format = this.f3349e;
            if (format != null) {
                kVarTrack.format(format);
            }
        }

        @Override // io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ void durationUs(long j10) {
            super.durationUs(j10);
        }

        @Override // io.bidmachine.media3.extractor.k
        public void format(Format format) {
            Format format2 = this.f3347c;
            if (format2 != null) {
                format = format.withManifestFormatInfo(format2);
            }
            this.f3349e = format;
            ((io.bidmachine.media3.extractor.k) Util.castNonNull(this.f3350f)).format(this.f3349e);
        }

        @Override // io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10) throws IOException {
            return super.sampleData(fVar, i10, z10);
        }

        @Override // io.bidmachine.media3.extractor.k
        public void sampleMetadata(long j10, int i10, int i11, int i12, @Nullable k.a aVar) {
            long j11 = this.f3351g;
            if (j11 != -9223372036854775807L && j10 >= j11) {
                this.f3350f = this.f3348d;
            }
            ((io.bidmachine.media3.extractor.k) Util.castNonNull(this.f3350f)).sampleMetadata(j10, i10, i11, i12, aVar);
        }

        @Override // io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ void sampleData(v vVar, int i10) {
            super.sampleData(vVar, i10);
        }

        @Override // io.bidmachine.media3.extractor.k
        public int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10, int i11) throws IOException {
            return ((io.bidmachine.media3.extractor.k) Util.castNonNull(this.f3350f)).sampleData(fVar, i10, z10);
        }

        @Override // io.bidmachine.media3.extractor.k
        public void sampleData(v vVar, int i10, int i11) {
            ((io.bidmachine.media3.extractor.k) Util.castNonNull(this.f3350f)).sampleData(vVar, i10);
        }
    }

    public static final class b implements f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SubtitleParser.a f3352a = new io.bidmachine.media3.extractor.text.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3354c;

        @Override // a8.f.a
        @Nullable
        public f createProgressiveMediaExtractor(int i10, Format format, boolean z10, List<Format> list, @Nullable io.bidmachine.media3.extractor.k kVar, b2 b2Var) {
            e8.e fragmentedMp4Extractor;
            String str = format.f57308n;
            if (!MimeTypes.isText(str)) {
                if (MimeTypes.isMatroska(str)) {
                    fragmentedMp4Extractor = new MatroskaExtractor(this.f3352a, this.f3353b ? 1 : 3);
                } else if (Objects.equals(str, androidx.media3.common.MimeTypes.IMAGE_JPEG)) {
                    fragmentedMp4Extractor = new io.bidmachine.media3.extractor.jpeg.a(1);
                } else if (Objects.equals(str, androidx.media3.common.MimeTypes.IMAGE_PNG)) {
                    fragmentedMp4Extractor = new u8.a();
                } else {
                    int i11 = z10 ? 4 : 0;
                    if (!this.f3353b) {
                        i11 |= 32;
                    }
                    fragmentedMp4Extractor = new FragmentedMp4Extractor(this.f3352a, i11 | FragmentedMp4Extractor.codecsToParseWithinGopSampleDependenciesAsFlags(this.f3354c), null, null, list, kVar);
                }
            } else {
                if (!this.f3353b) {
                    return null;
                }
                fragmentedMp4Extractor = new io.bidmachine.media3.extractor.text.b(this.f3352a.create(format), format);
            }
            return new d(fragmentedMp4Extractor, i10, format);
        }

        @Override // a8.f.a
        public Format getOutputTextFormat(Format format) {
            String str;
            if (!this.f3353b || !this.f3352a.supportsFormat(format)) {
                return format;
            }
            Format.b cueReplacementBehavior = format.buildUpon().setSampleMimeType("application/x-media3-cues").setCueReplacementBehavior(this.f3352a.getCueReplacementBehavior(format));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(format.f57309o);
            if (format.f57305k != null) {
                str = " " + format.f57305k;
            } else {
                str = "";
            }
            sb2.append(str);
            return cueReplacementBehavior.setCodecs(sb2.toString()).setSubsampleOffsetUs(Long.MAX_VALUE).build();
        }

        @Override // a8.f.a
        public b experimentalParseSubtitlesDuringExtraction(boolean z10) {
            this.f3353b = z10;
            return this;
        }

        @Override // a8.f.a
        public b experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
            this.f3354c = i10;
            return this;
        }

        @Override // a8.f.a
        public b setSubtitleParserFactory(SubtitleParser.a aVar) {
            this.f3352a = (SubtitleParser.a) Assertions.checkNotNull(aVar);
            return this;
        }
    }

    public d(e8.e eVar, int i10, Format format) {
        this.f3336a = eVar;
        this.f3337b = i10;
        this.f3338c = format;
    }

    @Override // e8.g
    public void endTracks() {
        Format[] formatArr = new Format[this.f3339e.size()];
        for (int i10 = 0; i10 < this.f3339e.size(); i10++) {
            formatArr[i10] = (Format) Assertions.checkStateNotNull(((a) this.f3339e.valueAt(i10)).f3349e);
        }
        this.f3344j = formatArr;
    }

    @Override // a8.f
    @Nullable
    public io.bidmachine.media3.extractor.a getChunkIndex() {
        io.bidmachine.media3.extractor.h hVar = this.f3343i;
        if (hVar instanceof io.bidmachine.media3.extractor.a) {
            return (io.bidmachine.media3.extractor.a) hVar;
        }
        return null;
    }

    @Override // a8.f
    @Nullable
    public Format[] getSampleFormats() {
        return this.f3344j;
    }

    @Override // a8.f
    public void init(@Nullable f.b bVar, long j10, long j11) {
        this.f3341g = bVar;
        this.f3342h = j11;
        if (!this.f3340f) {
            this.f3336a.init(this);
            if (j10 != -9223372036854775807L) {
                this.f3336a.seek(0L, j10);
            }
            this.f3340f = true;
            return;
        }
        e8.e eVar = this.f3336a;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        eVar.seek(0L, j10);
        for (int i10 = 0; i10 < this.f3339e.size(); i10++) {
            ((a) this.f3339e.valueAt(i10)).bind(bVar, j11);
        }
    }

    @Override // a8.f
    public boolean read(e8.f fVar) throws IOException {
        int i10 = this.f3336a.read(fVar, f3335l);
        Assertions.checkState(i10 != 1);
        return i10 == 0;
    }

    @Override // a8.f
    public void release() {
        this.f3336a.release();
    }

    @Override // e8.g
    public void seekMap(io.bidmachine.media3.extractor.h hVar) {
        this.f3343i = hVar;
    }

    @Override // e8.g
    public io.bidmachine.media3.extractor.k track(int i10, int i11) {
        a aVar = (a) this.f3339e.get(i10);
        if (aVar == null) {
            Assertions.checkState(this.f3344j == null);
            aVar = new a(i10, i11, i11 == this.f3337b ? this.f3338c : null);
            aVar.bind(this.f3341g, this.f3342h);
            this.f3339e.put(i10, aVar);
        }
        return aVar;
    }
}
