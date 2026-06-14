package io.odeeo.internal.l;

import io.odeeo.internal.d.g0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.f.a;
import io.odeeo.internal.i.x;
import io.odeeo.internal.l.d;
import java.util.Collections;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f72934e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f72935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f72936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f72937d;

    public a(x xVar) {
        super(xVar);
    }

    @Override // io.odeeo.internal.l.d
    public boolean a(io.odeeo.internal.s0.x xVar) throws d.a {
        if (this.f72935b) {
            xVar.skipBytes(1);
        } else {
            int unsignedByte = xVar.readUnsignedByte();
            int i10 = (unsignedByte >> 4) & 15;
            this.f72937d = i10;
            if (i10 == 2) {
                this.f72958a.format(new t.b().setSampleMimeType("audio/mpeg").setChannelCount(1).setSampleRate(f72934e[(unsignedByte >> 2) & 3]).build());
                this.f72936c = true;
            } else if (i10 == 7 || i10 == 8) {
                this.f72958a.format(new t.b().setSampleMimeType(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").setChannelCount(1).setSampleRate(8000).build());
                this.f72936c = true;
            } else if (i10 != 10) {
                throw new d.a("Audio format not supported: " + this.f72937d);
            }
            this.f72935b = true;
        }
        return true;
    }

    @Override // io.odeeo.internal.l.d
    public void seek() {
    }

    @Override // io.odeeo.internal.l.d
    public boolean a(io.odeeo.internal.s0.x xVar, long j10) throws g0 {
        if (this.f72937d == 2) {
            int iBytesLeft = xVar.bytesLeft();
            this.f72958a.sampleData(xVar, iBytesLeft);
            this.f72958a.sampleMetadata(j10, 1, iBytesLeft, 0, null);
            return true;
        }
        int unsignedByte = xVar.readUnsignedByte();
        if (unsignedByte == 0 && !this.f72936c) {
            int iBytesLeft2 = xVar.bytesLeft();
            byte[] bArr = new byte[iBytesLeft2];
            xVar.readBytes(bArr, 0, iBytesLeft2);
            a.b audioSpecificConfig = io.odeeo.internal.f.a.parseAudioSpecificConfig(bArr);
            this.f72958a.format(new t.b().setSampleMimeType("audio/mp4a-latm").setCodecs(audioSpecificConfig.f71646c).setChannelCount(audioSpecificConfig.f71645b).setSampleRate(audioSpecificConfig.f71644a).setInitializationData(Collections.singletonList(bArr)).build());
            this.f72936c = true;
            return false;
        }
        if (this.f72937d == 10 && unsignedByte != 1) {
            return false;
        }
        int iBytesLeft3 = xVar.bytesLeft();
        this.f72958a.sampleData(xVar, iBytesLeft3);
        this.f72958a.sampleMetadata(j10, 1, iBytesLeft3, 0, null);
        return true;
    }
}
