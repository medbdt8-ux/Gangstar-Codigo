package io.bidmachine.media3.exoplayer.video;

import io.bidmachine.media3.container.ObuParser;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ObuParser.SequenceHeader f61200a;

    a() {
    }

    private boolean a(ObuParser.b bVar, boolean z10) {
        ObuParser.SequenceHeader sequenceHeader;
        int i10 = bVar.f58243a;
        if (i10 == 2 || i10 == 15) {
            return true;
        }
        if (i10 == 3 && !z10) {
            return false;
        }
        if ((i10 != 6 && i10 != 3) || (sequenceHeader = this.f61200a) == null) {
            return false;
        }
        ObuParser.FrameHeader frameHeader = ObuParser.FrameHeader.parse(sequenceHeader, bVar);
        return (frameHeader == null || frameHeader.isDependedOn()) ? false : true;
    }

    private void b(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((ObuParser.b) list.get(i10)).f58243a == 1) {
                this.f61200a = ObuParser.SequenceHeader.parse((ObuParser.b) list.get(i10));
            }
        }
    }

    public void queueInputBuffer(ByteBuffer byteBuffer) {
        b(ObuParser.split(byteBuffer));
    }

    public void reset() {
        this.f61200a = null;
    }

    public int sampleLimitAfterSkippingNonReferenceFrame(ByteBuffer byteBuffer, boolean z10) {
        List<ObuParser.b> listSplit = ObuParser.split(byteBuffer);
        b(listSplit);
        int size = listSplit.size() - 1;
        int i10 = 0;
        while (size >= 0 && a(listSplit.get(size), z10)) {
            if (listSplit.get(size).f58243a == 6 || listSplit.get(size).f58243a == 3) {
                i10++;
            }
            size--;
        }
        return (i10 > 1 || size + 1 >= 8) ? byteBuffer.limit() : size >= 0 ? listSplit.get(size).f58244b.limit() : byteBuffer.position();
    }
}
