package io.bidmachine.media3.extractor.flv;

import androidx.media3.common.MimeTypes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.container.NalUnitUtil;
import io.bidmachine.media3.extractor.AvcConfig;
import io.bidmachine.media3.extractor.flv.TagPayloadReader;
import io.bidmachine.media3.extractor.k;

/* JADX INFO: loaded from: classes9.dex */
final class d extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f61699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f61700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f61701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f61702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f61703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f61704g;

    public d(k kVar) {
        super(kVar);
        this.f61699b = new v(NalUnitUtil.f58156a);
        this.f61700c = new v(4);
    }

    @Override // io.bidmachine.media3.extractor.flv.TagPayloadReader
    protected boolean a(v vVar) throws TagPayloadReader.UnsupportedFormatException {
        int unsignedByte = vVar.readUnsignedByte();
        int i10 = (unsignedByte >> 4) & 15;
        int i11 = unsignedByte & 15;
        if (i11 == 7) {
            this.f61704g = i10;
            return i10 != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i11);
    }

    @Override // io.bidmachine.media3.extractor.flv.TagPayloadReader
    protected boolean b(v vVar, long j10) throws ParserException {
        int unsignedByte = vVar.readUnsignedByte();
        long int24 = j10 + (((long) vVar.readInt24()) * 1000);
        if (unsignedByte == 0 && !this.f61702e) {
            v vVar2 = new v(new byte[vVar.bytesLeft()]);
            vVar.readBytes(vVar2.getData(), 0, vVar.bytesLeft());
            AvcConfig avcConfig = AvcConfig.parse(vVar2);
            this.f61701d = avcConfig.f61493b;
            this.f61674a.format(new Format.b().setContainerMimeType(MimeTypes.VIDEO_FLV).setSampleMimeType("video/avc").setCodecs(avcConfig.f61503l).setWidth(avcConfig.f61494c).setHeight(avcConfig.f61495d).setPixelWidthHeightRatio(avcConfig.f61502k).setInitializationData(avcConfig.f61492a).build());
            this.f61702e = true;
            return false;
        }
        if (unsignedByte != 1 || !this.f61702e) {
            return false;
        }
        int i10 = this.f61704g == 1 ? 1 : 0;
        if (!this.f61703f && i10 == 0) {
            return false;
        }
        byte[] data = this.f61700c.getData();
        data[0] = 0;
        data[1] = 0;
        data[2] = 0;
        int i11 = 4 - this.f61701d;
        int i12 = 0;
        while (vVar.bytesLeft() > 0) {
            vVar.readBytes(this.f61700c.getData(), i11, this.f61701d);
            this.f61700c.setPosition(0);
            int unsignedIntToInt = this.f61700c.readUnsignedIntToInt();
            this.f61699b.setPosition(0);
            this.f61674a.sampleData(this.f61699b, 4);
            this.f61674a.sampleData(vVar, unsignedIntToInt);
            i12 = i12 + 4 + unsignedIntToInt;
        }
        this.f61674a.sampleMetadata(int24, i10, i12, 0, null);
        this.f61703f = true;
        return true;
    }

    @Override // io.bidmachine.media3.extractor.flv.TagPayloadReader
    public void seek() {
        this.f61703f = false;
    }
}
