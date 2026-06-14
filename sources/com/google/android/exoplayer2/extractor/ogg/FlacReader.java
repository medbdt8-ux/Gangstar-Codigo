package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacMetadataReader;
import com.google.android.exoplayer2.extractor.e;
import com.google.android.exoplayer2.extractor.ogg.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class FlacReader extends g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.e f22422n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f22423o;

    private static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.exoplayer2.extractor.e f22424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e.a f22425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f22426c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f22427d = -1;

        public a(com.google.android.exoplayer2.extractor.e eVar, e.a aVar) {
            this.f22424a = eVar;
            this.f22425b = aVar;
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.f
        public com.google.android.exoplayer2.extractor.g createSeekMap() {
            Assertions.checkState(this.f22426c != -1);
            return new com.google.android.exoplayer2.extractor.d(this.f22424a, this.f22426c);
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.f
        public long read(l2.g gVar) {
            long j10 = this.f22427d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f22427d = -1L;
            return j11;
        }

        public void setFirstFrameOffset(long j10) {
            this.f22426c = j10;
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.f
        public void startSeek(long j10) {
            long[] jArr = this.f22425b.f22059a;
            this.f22427d = jArr[Util.binarySearchFloor(jArr, j10, true, true)];
        }
    }

    FlacReader() {
    }

    private int n(q qVar) {
        int i10 = (qVar.getData()[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            qVar.skipBytes(4);
            qVar.readUtf8EncodedLong();
        }
        int frameBlockSizeSamplesFromKey = FlacFrameReader.readFrameBlockSizeSamplesFromKey(qVar, i10);
        qVar.setPosition(0);
        return frameBlockSizeSamplesFromKey;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean verifyBitstreamType(q qVar) {
        return qVar.bytesLeft() >= 5 && qVar.readUnsignedByte() == 127 && qVar.readUnsignedInt() == 1179402563;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    protected long f(q qVar) {
        if (o(qVar.getData())) {
            return n(qVar);
        }
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    protected boolean h(q qVar, long j10, g.b bVar) {
        byte[] data = qVar.getData();
        com.google.android.exoplayer2.extractor.e eVar = this.f22422n;
        if (eVar == null) {
            com.google.android.exoplayer2.extractor.e eVar2 = new com.google.android.exoplayer2.extractor.e(data, 17);
            this.f22422n = eVar2;
            bVar.f22487a = eVar2.getFormat(Arrays.copyOfRange(data, 9, qVar.limit()), null);
            return true;
        }
        if ((data[0] & 127) == 3) {
            e.a seekTableMetadataBlock = FlacMetadataReader.readSeekTableMetadataBlock(qVar);
            com.google.android.exoplayer2.extractor.e eVarCopyWithSeekTable = eVar.copyWithSeekTable(seekTableMetadataBlock);
            this.f22422n = eVarCopyWithSeekTable;
            this.f22423o = new a(eVarCopyWithSeekTable, seekTableMetadataBlock);
            return true;
        }
        if (!o(data)) {
            return true;
        }
        a aVar = this.f22423o;
        if (aVar != null) {
            aVar.setFirstFrameOffset(j10);
            bVar.f22488b = this.f22423o;
        }
        Assertions.checkNotNull(bVar.f22487a);
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f22422n = null;
            this.f22423o = null;
        }
    }
}
