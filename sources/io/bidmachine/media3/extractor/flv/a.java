package io.bidmachine.media3.extractor.flv;

import androidx.media3.common.MimeTypes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.AacUtil;
import io.bidmachine.media3.extractor.flv.TagPayloadReader;
import io.bidmachine.media3.extractor.k;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
final class a extends TagPayloadReader {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f61675e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f61676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f61677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f61678d;

    public a(k kVar) {
        super(kVar);
    }

    @Override // io.bidmachine.media3.extractor.flv.TagPayloadReader
    protected boolean a(v vVar) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f61676b) {
            vVar.skipBytes(1);
        } else {
            int unsignedByte = vVar.readUnsignedByte();
            int i10 = (unsignedByte >> 4) & 15;
            this.f61678d = i10;
            if (i10 == 2) {
                this.f61674a.format(new Format.b().setContainerMimeType(MimeTypes.VIDEO_FLV).setSampleMimeType("audio/mpeg").setChannelCount(1).setSampleRate(f61675e[(unsignedByte >> 2) & 3]).build());
                this.f61677c = true;
            } else if (i10 == 7 || i10 == 8) {
                this.f61674a.format(new Format.b().setContainerMimeType(MimeTypes.VIDEO_FLV).setSampleMimeType(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").setChannelCount(1).setSampleRate(8000).build());
                this.f61677c = true;
            } else if (i10 != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f61678d);
            }
            this.f61676b = true;
        }
        return true;
    }

    @Override // io.bidmachine.media3.extractor.flv.TagPayloadReader
    protected boolean b(v vVar, long j10) throws ParserException {
        if (this.f61678d == 2) {
            int iBytesLeft = vVar.bytesLeft();
            this.f61674a.sampleData(vVar, iBytesLeft);
            this.f61674a.sampleMetadata(j10, 1, iBytesLeft, 0, null);
            return true;
        }
        int unsignedByte = vVar.readUnsignedByte();
        if (unsignedByte != 0 || this.f61677c) {
            if (this.f61678d == 10 && unsignedByte != 1) {
                return false;
            }
            int iBytesLeft2 = vVar.bytesLeft();
            this.f61674a.sampleData(vVar, iBytesLeft2);
            this.f61674a.sampleMetadata(j10, 1, iBytesLeft2, 0, null);
            return true;
        }
        int iBytesLeft3 = vVar.bytesLeft();
        byte[] bArr = new byte[iBytesLeft3];
        vVar.readBytes(bArr, 0, iBytesLeft3);
        AacUtil.b audioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArr);
        this.f61674a.format(new Format.b().setContainerMimeType(MimeTypes.VIDEO_FLV).setSampleMimeType("audio/mp4a-latm").setCodecs(audioSpecificConfig.f61466c).setChannelCount(audioSpecificConfig.f61465b).setSampleRate(audioSpecificConfig.f61464a).setInitializationData(Collections.singletonList(bArr)).build());
        this.f61677c = true;
        return false;
    }

    @Override // io.bidmachine.media3.extractor.flv.TagPayloadReader
    public void seek() {
    }
}
