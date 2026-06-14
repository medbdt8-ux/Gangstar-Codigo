package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f22529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.extractor.h[] f22530b;

    public b0(List<Format> list) {
        this.f22529a = list;
        this.f22530b = new com.google.android.exoplayer2.extractor.h[list.size()];
    }

    public void consume(long j10, com.google.android.exoplayer2.util.q qVar) {
        CeaUtil.consume(j10, qVar, this.f22530b);
    }

    public void createTracks(l2.h hVar, g0.d dVar) {
        for (int i10 = 0; i10 < this.f22530b.length; i10++) {
            dVar.generateNewId();
            com.google.android.exoplayer2.extractor.h hVarTrack = hVar.track(dVar.getTrackId(), 3);
            Format format = (Format) this.f22529a.get(i10);
            String str = format.f21098m;
            Assertions.checkArgument("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption mime type provided: " + str);
            String formatId = format.f21087a;
            if (formatId == null) {
                formatId = dVar.getFormatId();
            }
            hVarTrack.format(new Format.b().setId(formatId).setSampleMimeType(str).setSelectionFlags(format.f21090e).setLanguage(format.f21089c).setAccessibilityChannel(format.E).setInitializationData(format.f21100o).build());
            this.f22530b[i10] = hVarTrack;
        }
    }
}
