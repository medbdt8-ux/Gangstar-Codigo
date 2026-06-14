package io.bidmachine.media3.extractor.text;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.f;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.h;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.k;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f62275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SubtitleParser.a f62276b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SubtitleParser f62282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Format f62283i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f62284j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v8.c f62277c = new v8.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f62279e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f62280f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f62281g = Util.f58031f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f62278d = new v();

    public e(k kVar, SubtitleParser.a aVar) {
        this.f62275a = kVar;
        this.f62276b = aVar;
    }

    private void b(int i10) {
        int length = this.f62281g.length;
        int i11 = this.f62280f;
        if (length - i11 >= i10) {
            return;
        }
        int i12 = i11 - this.f62279e;
        int iMax = Math.max(i12 * 2, i10 + i12);
        byte[] bArr = this.f62281g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f62279e, bArr2, 0, i12);
        this.f62279e = 0;
        this.f62280f = i12;
        this.f62281g = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void c(v8.d dVar, long j10, int i10) {
        Assertions.checkStateNotNull(this.f62283i);
        byte[] bArrEncode = this.f62277c.encode(dVar.f82868a, dVar.f82870c);
        this.f62278d.reset(bArrEncode);
        this.f62275a.sampleData(this.f62278d, bArrEncode.length);
        long j11 = dVar.f82869b;
        if (j11 == -9223372036854775807L) {
            Assertions.checkState(this.f62283i.f57314t == Long.MAX_VALUE);
        } else {
            long j12 = this.f62283i.f57314t;
            j10 = j12 == Long.MAX_VALUE ? j10 + j11 : j11 + j12;
        }
        this.f62275a.sampleMetadata(j10, i10 | 1, bArrEncode.length, 0, null);
    }

    @Override // io.bidmachine.media3.extractor.k
    public /* bridge */ /* synthetic */ void durationUs(long j10) {
        super.durationUs(j10);
    }

    @Override // io.bidmachine.media3.extractor.k
    public void format(Format format) {
        Assertions.checkNotNull(format.f57309o);
        Assertions.checkArgument(MimeTypes.getTrackType(format.f57309o) == 3);
        if (!format.equals(this.f62283i)) {
            this.f62283i = format;
            this.f62282h = this.f62276b.supportsFormat(format) ? this.f62276b.create(format) : null;
        }
        if (this.f62282h == null) {
            this.f62275a.format(format);
        } else {
            this.f62275a.format(format.buildUpon().setSampleMimeType("application/x-media3-cues").setCodecs(format.f57309o).setSubsampleOffsetUs(Long.MAX_VALUE).setCueReplacementBehavior(this.f62276b.getCueReplacementBehavior(format)).build());
        }
    }

    public void resetSubtitleParser() {
        SubtitleParser subtitleParser = this.f62282h;
        if (subtitleParser != null) {
            subtitleParser.reset();
        }
    }

    @Override // io.bidmachine.media3.extractor.k
    public /* bridge */ /* synthetic */ int sampleData(f fVar, int i10, boolean z10) throws IOException {
        return super.sampleData(fVar, i10, z10);
    }

    @Override // io.bidmachine.media3.extractor.k
    public void sampleMetadata(final long j10, final int i10, int i11, int i12, @Nullable k.a aVar) {
        if (this.f62282h == null) {
            this.f62275a.sampleMetadata(j10, i10, i11, i12, aVar);
            return;
        }
        Assertions.checkArgument(aVar == null, "DRM on subtitles is not supported");
        int i13 = (this.f62280f - i12) - i11;
        try {
            this.f62282h.parse(this.f62281g, i13, i11, SubtitleParser.OutputOptions.allCues(), new h() { // from class: io.bidmachine.media3.extractor.text.d
                @Override // io.bidmachine.media3.common.util.h
                public final void accept(Object obj) {
                    this.f62272a.c(j10, i10, (v8.d) obj);
                }
            });
        } catch (RuntimeException e10) {
            if (!this.f62284j) {
                throw e10;
            }
            Log.w("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e10);
        }
        int i14 = i13 + i11;
        this.f62279e = i14;
        if (i14 == this.f62280f) {
            this.f62279e = 0;
            this.f62280f = 0;
        }
    }

    public void shouldSuppressParsingErrors(boolean z10) {
        this.f62284j = z10;
    }

    @Override // io.bidmachine.media3.extractor.k
    public /* bridge */ /* synthetic */ void sampleData(v vVar, int i10) {
        super.sampleData(vVar, i10);
    }

    @Override // io.bidmachine.media3.extractor.k
    public int sampleData(f fVar, int i10, boolean z10, int i11) throws IOException {
        if (this.f62282h == null) {
            return this.f62275a.sampleData(fVar, i10, z10, i11);
        }
        b(i10);
        int i12 = fVar.read(this.f62281g, this.f62280f, i10);
        if (i12 != -1) {
            this.f62280f += i12;
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // io.bidmachine.media3.extractor.k
    public void sampleData(v vVar, int i10, int i11) {
        if (this.f62282h == null) {
            this.f62275a.sampleData(vVar, i10, i11);
            return;
        }
        b(i10);
        vVar.readBytes(this.f62281g, this.f62280f, i10);
        this.f62280f += i10;
    }
}
