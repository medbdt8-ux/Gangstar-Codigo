package io.bidmachine.media3.exoplayer.dash;

import a8.l;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableMap;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.exoplayer.dash.manifest.DashManifestParser;
import io.bidmachine.media3.exoplayer.dash.manifest.Representation;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;
import io.bidmachine.media3.extractor.mkv.MatroskaExtractor;
import io.bidmachine.media3.extractor.mp4.FragmentedMp4Extractor;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class DashUtil {
    private static Representation a(s7.f fVar, int i10) {
        int adaptationSetIndex = fVar.getAdaptationSetIndex(i10);
        if (adaptationSetIndex == -1) {
            return null;
        }
        List list = ((s7.a) fVar.f82476c.get(adaptationSetIndex)).f82445c;
        if (list.isEmpty()) {
            return null;
        }
        return (Representation) list.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void b(a8.f fVar, io.bidmachine.media3.datasource.a aVar, Representation representation, int i10, boolean z10) throws IOException {
        s7.h hVar = (s7.h) Assertions.checkNotNull(representation.getInitializationUri());
        if (z10) {
            s7.h indexUri = representation.getIndexUri();
            if (indexUri == null) {
                return;
            }
            s7.h hVarAttemptMerge = hVar.attemptMerge(indexUri, ((s7.b) representation.f59151c.get(i10)).f82449a);
            if (hVarAttemptMerge == null) {
                c(aVar, representation, i10, fVar, hVar);
                hVar = indexUri;
            } else {
                hVar = hVarAttemptMerge;
            }
        }
        c(aVar, representation, i10, fVar, hVar);
    }

    public static DataSpec buildDataSpec(Representation representation, String str, s7.h hVar, int i10, Map<String, String> map) {
        return new DataSpec.b().setUri(hVar.resolveUri(str)).setPosition(hVar.f82484a).setLength(hVar.f82485b).setKey(resolveCacheKey(representation, hVar)).setFlags(i10).setHttpRequestHeaders(map).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void c(io.bidmachine.media3.datasource.a aVar, Representation representation, int i10, a8.f fVar, s7.h hVar) throws IOException {
        new l(aVar, buildDataSpec(representation, ((s7.b) representation.f59151c.get(i10)).f82449a, hVar, 0, ImmutableMap.of()), representation.f59150b, 0, null, fVar).load();
    }

    private static a8.f d(int i10, Format format) {
        String str = format.f57308n;
        return new a8.d((str == null || !(str.startsWith("video/webm") || str.startsWith("audio/webm"))) ? new FragmentedMp4Extractor(SubtitleParser.a.f62169a, 32) : new MatroskaExtractor(SubtitleParser.a.f62169a, 2), i10, format);
    }

    @Nullable
    public static io.bidmachine.media3.extractor.a loadChunkIndex(io.bidmachine.media3.datasource.a aVar, int i10, Representation representation, int i11) throws IOException {
        if (representation.getInitializationUri() == null) {
            return null;
        }
        a8.f fVarD = d(i10, representation.f59150b);
        try {
            b(fVarD, aVar, representation, i11, true);
            fVarD.release();
            return fVarD.getChunkIndex();
        } catch (Throwable th) {
            fVarD.release();
            throw th;
        }
    }

    @Nullable
    public static Format loadFormatWithDrmInitData(io.bidmachine.media3.datasource.a aVar, s7.f fVar) throws IOException {
        int i10 = 2;
        Representation representationA = a(fVar, 2);
        if (representationA == null) {
            i10 = 1;
            representationA = a(fVar, 1);
            if (representationA == null) {
                return null;
            }
        }
        Format format = representationA.f59150b;
        Format formatLoadSampleFormat = loadSampleFormat(aVar, i10, representationA);
        return formatLoadSampleFormat == null ? format : formatLoadSampleFormat.withManifestFormatInfo(format);
    }

    public static void loadInitializationData(a8.f fVar, io.bidmachine.media3.datasource.a aVar, Representation representation, boolean z10) throws IOException {
        b(fVar, aVar, representation, 0, z10);
    }

    public static s7.c loadManifest(io.bidmachine.media3.datasource.a aVar, Uri uri) throws IOException {
        return (s7.c) ParsingLoadable.load(aVar, new DashManifestParser(), uri, 4);
    }

    @Nullable
    public static Format loadSampleFormat(io.bidmachine.media3.datasource.a aVar, int i10, Representation representation, int i11) throws IOException {
        if (representation.getInitializationUri() == null) {
            return null;
        }
        a8.f fVarD = d(i10, representation.f59150b);
        try {
            b(fVarD, aVar, representation, i11, false);
            fVarD.release();
            return ((Format[]) Assertions.checkStateNotNull(fVarD.getSampleFormats()))[0];
        } catch (Throwable th) {
            fVarD.release();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String resolveCacheKey(Representation representation, s7.h hVar) {
        String cacheKey = representation.getCacheKey();
        return cacheKey != null ? cacheKey : hVar.resolveUri(((s7.b) representation.f59151c.get(0)).f82449a).toString();
    }

    @Nullable
    public static io.bidmachine.media3.extractor.a loadChunkIndex(io.bidmachine.media3.datasource.a aVar, int i10, Representation representation) throws IOException {
        return loadChunkIndex(aVar, i10, representation, 0);
    }

    @Nullable
    public static Format loadSampleFormat(io.bidmachine.media3.datasource.a aVar, int i10, Representation representation) throws IOException {
        return loadSampleFormat(aVar, i10, representation, 0);
    }

    @Deprecated
    public static DataSpec buildDataSpec(Representation representation, String str, s7.h hVar, int i10) {
        return buildDataSpec(representation, str, hVar, i10, ImmutableMap.of());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static DataSpec buildDataSpec(Representation representation, s7.h hVar, int i10) {
        return buildDataSpec(representation, ((s7.b) representation.f59151c.get(0)).f82449a, hVar, i10, ImmutableMap.of());
    }
}
