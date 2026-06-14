package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.video.AvcConfig;

/* JADX INFO: loaded from: classes5.dex */
final class d extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f22090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f22091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22095g;

    public d(h hVar) {
        super(hVar);
        this.f22090b = new q(NalUnitUtil.f25237a);
        this.f22091c = new q(4);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean a(q qVar) throws TagPayloadReader.UnsupportedFormatException {
        int unsignedByte = qVar.readUnsignedByte();
        int i10 = (unsignedByte >> 4) & 15;
        int i11 = unsignedByte & 15;
        if (i11 == 7) {
            this.f22095g = i10;
            return i10 != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i11);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean b(q qVar, long j10) throws ParserException {
        int unsignedByte = qVar.readUnsignedByte();
        long int24 = j10 + (((long) qVar.readInt24()) * 1000);
        if (unsignedByte == 0 && !this.f22093e) {
            q qVar2 = new q(new byte[qVar.bytesLeft()]);
            qVar.readBytes(qVar2.getData(), 0, qVar.bytesLeft());
            AvcConfig avcConfig = AvcConfig.parse(qVar2);
            this.f22092d = avcConfig.f25390b;
            this.f22065a.format(new Format.b().setSampleMimeType("video/avc").setCodecs(avcConfig.f25394f).setWidth(avcConfig.f25391c).setHeight(avcConfig.f25392d).setPixelWidthHeightRatio(avcConfig.f25393e).setInitializationData(avcConfig.f25389a).build());
            this.f22093e = true;
            return false;
        }
        if (unsignedByte != 1 || !this.f22093e) {
            return false;
        }
        int i10 = this.f22095g == 1 ? 1 : 0;
        if (!this.f22094f && i10 == 0) {
            return false;
        }
        byte[] data = this.f22091c.getData();
        data[0] = 0;
        data[1] = 0;
        data[2] = 0;
        int i11 = 4 - this.f22092d;
        int i12 = 0;
        while (qVar.bytesLeft() > 0) {
            qVar.readBytes(this.f22091c.getData(), i11, this.f22092d);
            this.f22091c.setPosition(0);
            int unsignedIntToInt = this.f22091c.readUnsignedIntToInt();
            this.f22090b.setPosition(0);
            this.f22065a.sampleData(this.f22090b, 4);
            this.f22065a.sampleData(qVar, unsignedIntToInt);
            i12 = i12 + 4 + unsignedIntToInt;
        }
        this.f22065a.sampleMetadata(int24, i10, i12, 0, null);
        this.f22094f = true;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public void seek() {
        this.f22094f = false;
    }
}
