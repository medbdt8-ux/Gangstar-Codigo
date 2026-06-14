package io.bidmachine.media3.exoplayer.hls;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import io.bidmachine.media3.extractor.text.webvtt.WebvttParserUtil;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public final class t implements e8.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f59845i = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f59846j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimestampAdjuster f59848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f59849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SubtitleParser.a f59850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f59851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e8.g f59852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f59853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f59854h;

    @Deprecated
    public t(@Nullable String str, TimestampAdjuster timestampAdjuster) {
        this(str, timestampAdjuster, SubtitleParser.a.f62169a, false);
    }

    private io.bidmachine.media3.extractor.k a(long j10) {
        io.bidmachine.media3.extractor.k kVarTrack = this.f59852f.track(0, 3);
        kVarTrack.format(new Format.b().setSampleMimeType("text/vtt").setLanguage(this.f59847a).setSubsampleOffsetUs(j10).build());
        this.f59852f.endTracks();
        return kVarTrack;
    }

    private void b() throws ParserException {
        v vVar = new v(this.f59853g);
        WebvttParserUtil.validateWebvttHeaderLine(vVar);
        long jPtsToUs = 0;
        long timestampUs = 0;
        for (String line = vVar.readLine(); !TextUtils.isEmpty(line); line = vVar.readLine()) {
            if (line.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f59845i.matcher(line);
                if (!matcher.find()) {
                    throw ParserException.createForMalformedContainer("X-TIMESTAMP-MAP doesn't contain local timestamp: " + line, null);
                }
                Matcher matcher2 = f59846j.matcher(line);
                if (!matcher2.find()) {
                    throw ParserException.createForMalformedContainer("X-TIMESTAMP-MAP doesn't contain media timestamp: " + line, null);
                }
                timestampUs = WebvttParserUtil.parseTimestampUs((String) Assertions.checkNotNull(matcher.group(1)));
                jPtsToUs = TimestampAdjuster.ptsToUs(Long.parseLong((String) Assertions.checkNotNull(matcher2.group(1))));
            }
        }
        Matcher matcherFindNextCueHeader = WebvttParserUtil.findNextCueHeader(vVar);
        if (matcherFindNextCueHeader == null) {
            a(0L);
            return;
        }
        long timestampUs2 = WebvttParserUtil.parseTimestampUs((String) Assertions.checkNotNull(matcherFindNextCueHeader.group(1)));
        long jAdjustTsTimestamp = this.f59848b.adjustTsTimestamp(TimestampAdjuster.usToWrappedPts((jPtsToUs + timestampUs2) - timestampUs));
        io.bidmachine.media3.extractor.k kVarA = a(jAdjustTsTimestamp - timestampUs2);
        this.f59849c.reset(this.f59853g, this.f59854h);
        kVarA.sampleData(this.f59849c, this.f59854h);
        kVarA.sampleMetadata(jAdjustTsTimestamp, 1, this.f59854h, 0, null);
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e8.e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(e8.g gVar) {
        if (this.f59851e) {
            gVar = new io.bidmachine.media3.extractor.text.c(gVar, this.f59850d);
        }
        this.f59852f = gVar;
        gVar.seekMap(new h.b(-9223372036854775807L));
    }

    @Override // e8.e
    public int read(e8.f fVar, e8.n nVar) throws IOException {
        Assertions.checkNotNull(this.f59852f);
        int length = (int) fVar.getLength();
        int i10 = this.f59854h;
        byte[] bArr = this.f59853g;
        if (i10 == bArr.length) {
            this.f59853g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f59853g;
        int i11 = this.f59854h;
        int i12 = fVar.read(bArr2, i11, bArr2.length - i11);
        if (i12 != -1) {
            int i13 = this.f59854h + i12;
            this.f59854h = i13;
            if (length == -1 || i13 != length) {
                return 0;
            }
        }
        b();
        return -1;
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        throw new IllegalStateException();
    }

    @Override // e8.e
    public boolean sniff(e8.f fVar) throws IOException {
        fVar.peekFully(this.f59853g, 0, 6, false);
        this.f59849c.reset(this.f59853g, 6);
        if (WebvttParserUtil.isWebvttHeaderLine(this.f59849c)) {
            return true;
        }
        fVar.peekFully(this.f59853g, 6, 3, false);
        this.f59849c.reset(this.f59853g, 9);
        return WebvttParserUtil.isWebvttHeaderLine(this.f59849c);
    }

    public t(@Nullable String str, TimestampAdjuster timestampAdjuster, SubtitleParser.a aVar, boolean z10) {
        this.f59847a = str;
        this.f59848b = timestampAdjuster;
        this.f59849c = new v();
        this.f59853g = new byte[1024];
        this.f59850d = aVar;
        this.f59851e = z10;
    }
}
