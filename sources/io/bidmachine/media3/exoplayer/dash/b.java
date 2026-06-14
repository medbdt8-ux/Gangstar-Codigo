package io.bidmachine.media3.exoplayer.dash;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.exoplayer.dash.j;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.trackselection.t;
import io.bidmachine.media3.exoplayer.upstream.d;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public interface b extends a8.i {

    public interface a {
        b createDashChunkSource(c8.h hVar, s7.c cVar, BaseUrlExclusionList baseUrlExclusionList, int i10, int[] iArr, t tVar, int i11, long j10, boolean z10, List<Format> list, @Nullable j.c cVar2, @Nullable p7.i iVar, b2 b2Var, @Nullable c8.c cVar3);

        default a experimentalParseSubtitlesDuringExtraction(boolean z10) {
            return this;
        }

        default a experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
            return this;
        }

        default Format getOutputTextFormat(Format format) {
            return format;
        }

        default a setSubtitleParserFactory(SubtitleParser.a aVar) {
            return this;
        }
    }

    @Override // a8.i
    /* synthetic */ long getAdjustedSeekPositionUs(long j10, o4 o4Var);

    @Override // a8.i
    /* synthetic */ void getNextChunk(l3 l3Var, long j10, List list, a8.g gVar);

    @Override // a8.i
    /* synthetic */ int getPreferredQueueSize(long j10, List list);

    @Override // a8.i
    /* synthetic */ void maybeThrowError() throws IOException;

    @Override // a8.i
    /* synthetic */ void onChunkLoadCompleted(a8.e eVar);

    @Override // a8.i
    /* synthetic */ boolean onChunkLoadError(a8.e eVar, boolean z10, d.c cVar, io.bidmachine.media3.exoplayer.upstream.d dVar);

    @Override // a8.i
    /* synthetic */ void release();

    @Override // a8.i
    /* synthetic */ boolean shouldCancelLoad(long j10, a8.e eVar, List list);

    void updateManifest(s7.c cVar, int i10);

    void updateTrackSelection(t tVar);
}
