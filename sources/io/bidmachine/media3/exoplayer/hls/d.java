package io.bidmachine.media3.exoplayer.hls;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.FileTypes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.extractor.mp4.FragmentedMp4Extractor;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import io.bidmachine.media3.extractor.ts.TsExtractor;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f59563g = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f59564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SubtitleParser.a f59565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f59566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f59567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f59568f;

    public d() {
        this(0, true);
    }

    private static void a(int i10, List list) {
        if (Ints.indexOf(f59563g, i10) == -1 || list.contains(Integer.valueOf(i10))) {
            return;
        }
        list.add(Integer.valueOf(i10));
    }

    private e8.e b(int i10, Format format, List list, TimestampAdjuster timestampAdjuster) {
        if (i10 == 0) {
            return new io.bidmachine.media3.extractor.ts.b();
        }
        if (i10 == 1) {
            return new io.bidmachine.media3.extractor.ts.e();
        }
        if (i10 == 2) {
            return new io.bidmachine.media3.extractor.ts.h();
        }
        if (i10 == 7) {
            return new io.bidmachine.media3.extractor.mp3.e(0, 0L);
        }
        if (i10 == 8) {
            return c(this.f59565c, this.f59566d, timestampAdjuster, format, list, this.f59567e);
        }
        if (i10 == 11) {
            return d(this.f59564b, this.f59568f, format, list, timestampAdjuster, this.f59565c, this.f59566d);
        }
        if (i10 != 13) {
            return null;
        }
        return new t(format.f57298d, timestampAdjuster, this.f59565c, this.f59566d);
    }

    private static FragmentedMp4Extractor c(SubtitleParser.a aVar, boolean z10, TimestampAdjuster timestampAdjuster, Format format, List list, int i10) {
        int i11 = e(format) ? 4 : 0;
        if (!z10) {
            aVar = SubtitleParser.a.f62169a;
            i11 |= 32;
        }
        SubtitleParser.a aVar2 = aVar;
        int iCodecsToParseWithinGopSampleDependenciesAsFlags = i11 | FragmentedMp4Extractor.codecsToParseWithinGopSampleDependenciesAsFlags(i10);
        if (list == null) {
            list = ImmutableList.of();
        }
        return new FragmentedMp4Extractor(aVar2, iCodecsToParseWithinGopSampleDependenciesAsFlags, timestampAdjuster, null, list, null);
    }

    private static TsExtractor d(int i10, boolean z10, Format format, List list, TimestampAdjuster timestampAdjuster, SubtitleParser.a aVar, boolean z11) {
        int i11;
        int i12 = i10 | 16;
        if (list != null) {
            i12 = i10 | 48;
        } else {
            list = z10 ? Collections.singletonList(new Format.b().setSampleMimeType("application/cea-608").build()) : Collections.emptyList();
        }
        String str = format.f57305k;
        if (!TextUtils.isEmpty(str)) {
            if (!MimeTypes.containsCodecsCorrespondingToMimeType(str, "audio/mp4a-latm")) {
                i12 |= 2;
            }
            if (!MimeTypes.containsCodecsCorrespondingToMimeType(str, "video/avc")) {
                i12 |= 4;
            }
        }
        if (z11) {
            i11 = 0;
        } else {
            aVar = SubtitleParser.a.f62169a;
            i11 = 1;
        }
        return new TsExtractor(2, i11, aVar, timestampAdjuster, new io.bidmachine.media3.extractor.ts.i(i12, list), androidx.media3.extractor.ts.TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    private static boolean e(Format format) {
        io.bidmachine.media3.common.r rVar = format.f57306l;
        if (rVar == null) {
            return false;
        }
        for (int i10 = 0; i10 < rVar.length(); i10++) {
            if (rVar.get(i10) instanceof r) {
                return !((r) r2).f59837c.isEmpty();
            }
        }
        return false;
    }

    private static boolean f(e8.e eVar, e8.f fVar) {
        try {
            boolean zSniff = eVar.sniff(fVar);
            fVar.resetPeekPosition();
            return zSniff;
        } catch (EOFException unused) {
            fVar.resetPeekPosition();
            return false;
        } catch (Throwable th) {
            fVar.resetPeekPosition();
            throw th;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.hls.g
    public /* bridge */ /* synthetic */ i createExtractor(Uri uri, Format format, @Nullable List list, TimestampAdjuster timestampAdjuster, Map map, e8.f fVar, b2 b2Var) throws IOException {
        return createExtractor(uri, format, (List<Format>) list, timestampAdjuster, (Map<String, List<String>>) map, fVar, b2Var);
    }

    @Override // io.bidmachine.media3.exoplayer.hls.g
    public Format getOutputTextFormat(Format format) {
        String str;
        if (!this.f59566d || !this.f59565c.supportsFormat(format)) {
            return format;
        }
        Format.b cueReplacementBehavior = format.buildUpon().setSampleMimeType("application/x-media3-cues").setCueReplacementBehavior(this.f59565c.getCueReplacementBehavior(format));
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

    public d(int i10, boolean z10) {
        this.f59564b = i10;
        this.f59568f = z10;
        this.f59565c = new io.bidmachine.media3.extractor.text.a();
    }

    @Override // io.bidmachine.media3.exoplayer.hls.g
    public b createExtractor(Uri uri, Format format, @Nullable List<Format> list, TimestampAdjuster timestampAdjuster, Map<String, List<String>> map, e8.f fVar, b2 b2Var) throws IOException {
        int iInferFileTypeFromMimeType = FileTypes.inferFileTypeFromMimeType(format.f57309o);
        int iInferFileTypeFromResponseHeaders = FileTypes.inferFileTypeFromResponseHeaders(map);
        int iInferFileTypeFromUri = FileTypes.inferFileTypeFromUri(uri);
        int[] iArr = f59563g;
        ArrayList arrayList = new ArrayList(iArr.length);
        a(iInferFileTypeFromMimeType, arrayList);
        a(iInferFileTypeFromResponseHeaders, arrayList);
        a(iInferFileTypeFromUri, arrayList);
        for (int i10 : iArr) {
            a(i10, arrayList);
        }
        fVar.resetPeekPosition();
        e8.e eVar = null;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            int iIntValue = ((Integer) arrayList.get(i11)).intValue();
            e8.e eVar2 = (e8.e) Assertions.checkNotNull(b(iIntValue, format, list, timestampAdjuster));
            if (f(eVar2, fVar)) {
                return new b(eVar2, format, timestampAdjuster, this.f59565c, this.f59566d);
            }
            if (eVar == null && (iIntValue == iInferFileTypeFromMimeType || iIntValue == iInferFileTypeFromResponseHeaders || iIntValue == iInferFileTypeFromUri || iIntValue == 11)) {
                eVar = eVar2;
            }
        }
        return new b((e8.e) Assertions.checkNotNull(eVar), format, timestampAdjuster, this.f59565c, this.f59566d);
    }

    @Override // io.bidmachine.media3.exoplayer.hls.g
    public d experimentalParseSubtitlesDuringExtraction(boolean z10) {
        this.f59566d = z10;
        return this;
    }

    @Override // io.bidmachine.media3.exoplayer.hls.g
    public d experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
        this.f59567e = i10;
        return this;
    }

    @Override // io.bidmachine.media3.exoplayer.hls.g
    public d setSubtitleParserFactory(SubtitleParser.a aVar) {
        this.f59565c = aVar;
        return this;
    }
}
