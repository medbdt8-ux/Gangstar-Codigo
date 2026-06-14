package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.util.q;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
final class a extends TagPayloadReader {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f22066e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22069d;

    public a(h hVar) {
        super(hVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean a(q qVar) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f22067b) {
            qVar.skipBytes(1);
        } else {
            int unsignedByte = qVar.readUnsignedByte();
            int i10 = (unsignedByte >> 4) & 15;
            this.f22069d = i10;
            if (i10 == 2) {
                this.f22065a.format(new Format.b().setSampleMimeType("audio/mpeg").setChannelCount(1).setSampleRate(f22066e[(unsignedByte >> 2) & 3]).build());
                this.f22068c = true;
            } else if (i10 == 7 || i10 == 8) {
                this.f22065a.format(new Format.b().setSampleMimeType(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").setChannelCount(1).setSampleRate(8000).build());
                this.f22068c = true;
            } else if (i10 != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f22069d);
            }
            this.f22067b = true;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean b(q qVar, long j10) throws ParserException {
        if (this.f22069d == 2) {
            int iBytesLeft = qVar.bytesLeft();
            this.f22065a.sampleData(qVar, iBytesLeft);
            this.f22065a.sampleMetadata(j10, 1, iBytesLeft, 0, null);
            return true;
        }
        int unsignedByte = qVar.readUnsignedByte();
        if (unsignedByte != 0 || this.f22068c) {
            if (this.f22069d == 10 && unsignedByte != 1) {
                return false;
            }
            int iBytesLeft2 = qVar.bytesLeft();
            this.f22065a.sampleData(qVar, iBytesLeft2);
            this.f22065a.sampleMetadata(j10, 1, iBytesLeft2, 0, null);
            return true;
        }
        int iBytesLeft3 = qVar.bytesLeft();
        byte[] bArr = new byte[iBytesLeft3];
        qVar.readBytes(bArr, 0, iBytesLeft3);
        AacUtil.b audioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArr);
        this.f22065a.format(new Format.b().setSampleMimeType("audio/mp4a-latm").setCodecs(audioSpecificConfig.f21406c).setChannelCount(audioSpecificConfig.f21405b).setSampleRate(audioSpecificConfig.f21404a).setInitializationData(Collections.singletonList(bArr)).build());
        this.f22068c = true;
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public void seek() {
    }
}
