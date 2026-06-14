package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.CeaUtil;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.List;
import n7.e;

/* JADX INFO: loaded from: classes9.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f62548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f62549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.extractor.k[] f62550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n7.e f62551d = new n7.e(new e.b() { // from class: io.bidmachine.media3.extractor.ts.c0
        @Override // n7.e.b
        public final void consume(long j10, io.bidmachine.media3.common.util.v vVar) {
            this.f62547a.b(j10, vVar);
        }
    });

    public d0(List<Format> list, String str) {
        this.f62548a = list;
        this.f62549b = str;
        this.f62550c = new io.bidmachine.media3.extractor.k[list.size()];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(long j10, io.bidmachine.media3.common.util.v vVar) {
        CeaUtil.consume(j10, vVar, this.f62550c);
    }

    public void clear() {
        this.f62551d.flush();
    }

    public void consume(long j10, io.bidmachine.media3.common.util.v vVar) {
        this.f62551d.add(j10, vVar);
    }

    public void createTracks(e8.g gVar, i0.d dVar) {
        for (int i10 = 0; i10 < this.f62550c.length; i10++) {
            dVar.generateNewId();
            io.bidmachine.media3.extractor.k kVarTrack = gVar.track(dVar.getTrackId(), 3);
            Format format = (Format) this.f62548a.get(i10);
            String str = format.f57309o;
            Assertions.checkArgument("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            String formatId = format.f57295a;
            if (formatId == null) {
                formatId = dVar.getFormatId();
            }
            kVarTrack.format(new Format.b().setId(formatId).setContainerMimeType(this.f62549b).setSampleMimeType(str).setSelectionFlags(format.f57299e).setLanguage(format.f57298d).setAccessibilityChannel(format.J).setInitializationData(format.f57312r).build());
            this.f62550c[i10] = kVarTrack;
        }
    }

    public void flush() {
        this.f62551d.flush();
    }

    public void setReorderingQueueSize(int i10) {
        this.f62551d.setMaxSize(i10);
    }
}
