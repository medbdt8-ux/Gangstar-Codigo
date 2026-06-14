package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.CeaUtil;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f62630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f62631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.extractor.k[] f62632c;

    public j0(List<Format> list, String str) {
        this.f62630a = list;
        this.f62631b = str;
        this.f62632c = new io.bidmachine.media3.extractor.k[list.size()];
    }

    public void consume(long j10, io.bidmachine.media3.common.util.v vVar) {
        if (vVar.bytesLeft() < 9) {
            return;
        }
        int i10 = vVar.readInt();
        int i11 = vVar.readInt();
        int unsignedByte = vVar.readUnsignedByte();
        if (i10 == 434 && i11 == 1195456820 && unsignedByte == 3) {
            CeaUtil.consumeCcData(j10, vVar, this.f62632c);
        }
    }

    public void createTracks(e8.g gVar, i0.d dVar) {
        for (int i10 = 0; i10 < this.f62632c.length; i10++) {
            dVar.generateNewId();
            io.bidmachine.media3.extractor.k kVarTrack = gVar.track(dVar.getTrackId(), 3);
            Format format = (Format) this.f62630a.get(i10);
            String str = format.f57309o;
            Assertions.checkArgument("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            kVarTrack.format(new Format.b().setId(dVar.getFormatId()).setContainerMimeType(this.f62631b).setSampleMimeType(str).setSelectionFlags(format.f57299e).setLanguage(format.f57298d).setAccessibilityChannel(format.J).setInitializationData(format.f57312r).build());
            this.f62632c[i10] = kVarTrack;
        }
    }
}
