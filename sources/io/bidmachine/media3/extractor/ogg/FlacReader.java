package io.bidmachine.media3.extractor.ogg;

import androidx.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.FlacFrameReader;
import io.bidmachine.media3.extractor.FlacMetadataReader;
import io.bidmachine.media3.extractor.e;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.ogg.g;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class FlacReader extends g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private io.bidmachine.media3.extractor.e f62099n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f62100o;

    private static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private io.bidmachine.media3.extractor.e f62101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e.a f62102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f62103c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f62104d = -1;

        public a(io.bidmachine.media3.extractor.e eVar, e.a aVar) {
            this.f62101a = eVar;
            this.f62102b = aVar;
        }

        @Override // io.bidmachine.media3.extractor.ogg.f
        public h createSeekMap() {
            Assertions.checkState(this.f62103c != -1);
            return new io.bidmachine.media3.extractor.d(this.f62101a, this.f62103c);
        }

        @Override // io.bidmachine.media3.extractor.ogg.f
        public long read(e8.f fVar) {
            long j10 = this.f62104d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f62104d = -1L;
            return j11;
        }

        public void setFirstFrameOffset(long j10) {
            this.f62103c = j10;
        }

        @Override // io.bidmachine.media3.extractor.ogg.f
        public void startSeek(long j10) {
            long[] jArr = this.f62102b.f61671a;
            this.f62104d = jArr[Util.binarySearchFloor(jArr, j10, true, true)];
        }
    }

    FlacReader() {
    }

    private int n(v vVar) {
        int i10 = (vVar.getData()[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            vVar.skipBytes(4);
            vVar.readUtf8EncodedLong();
        }
        int frameBlockSizeSamplesFromKey = FlacFrameReader.readFrameBlockSizeSamplesFromKey(vVar, i10);
        vVar.setPosition(0);
        return frameBlockSizeSamplesFromKey;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean verifyBitstreamType(v vVar) {
        return vVar.bytesLeft() >= 5 && vVar.readUnsignedByte() == 127 && vVar.readUnsignedInt() == 1179402563;
    }

    @Override // io.bidmachine.media3.extractor.ogg.g
    protected long f(v vVar) {
        if (o(vVar.getData())) {
            return n(vVar);
        }
        return -1L;
    }

    @Override // io.bidmachine.media3.extractor.ogg.g
    protected boolean i(v vVar, long j10, g.b bVar) {
        byte[] data = vVar.getData();
        io.bidmachine.media3.extractor.e eVar = this.f62099n;
        if (eVar == null) {
            io.bidmachine.media3.extractor.e eVar2 = new io.bidmachine.media3.extractor.e(data, 17);
            this.f62099n = eVar2;
            bVar.f62164a = eVar2.getFormat(Arrays.copyOfRange(data, 9, vVar.limit()), null).buildUpon().setContainerMimeType(MimeTypes.AUDIO_OGG).build();
            return true;
        }
        if ((data[0] & 127) == 3) {
            e.a seekTableMetadataBlock = FlacMetadataReader.readSeekTableMetadataBlock(vVar);
            io.bidmachine.media3.extractor.e eVarCopyWithSeekTable = eVar.copyWithSeekTable(seekTableMetadataBlock);
            this.f62099n = eVarCopyWithSeekTable;
            this.f62100o = new a(eVarCopyWithSeekTable, seekTableMetadataBlock);
            return true;
        }
        if (!o(data)) {
            return true;
        }
        a aVar = this.f62100o;
        if (aVar != null) {
            aVar.setFirstFrameOffset(j10);
            bVar.f62165b = this.f62100o;
        }
        Assertions.checkNotNull(bVar.f62164a);
        return false;
    }

    @Override // io.bidmachine.media3.extractor.ogg.g
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f62099n = null;
            this.f62100o = null;
        }
    }
}
