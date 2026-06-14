package io.odeeo.internal.q;

import androidx.media3.extractor.OpusUtil;
import com.applovin.shadow.okio.Utf8;
import io.odeeo.internal.d.t;
import io.odeeo.internal.f.s;
import io.odeeo.internal.q.h;
import io.odeeo.internal.s0.x;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class g extends h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f73996o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f73997n;

    public static boolean verifyBitstreamType(x xVar) {
        int iBytesLeft = xVar.bytesLeft();
        byte[] bArr = f73996o;
        if (iBytesLeft < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        xVar.readBytes(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // io.odeeo.internal.q.h
    public void a(boolean z10) {
        super.a(z10);
        if (z10) {
            this.f73997n = false;
        }
    }

    @Override // io.odeeo.internal.q.h
    public long a(x xVar) {
        return b(a(xVar.getData()));
    }

    @Override // io.odeeo.internal.q.h
    public boolean a(x xVar, long j10, h.b bVar) {
        if (!this.f73997n) {
            byte[] bArrCopyOf = Arrays.copyOf(xVar.getData(), xVar.limit());
            bVar.f74011a = new t.b().setSampleMimeType("audio/opus").setChannelCount(s.getChannelCount(bArrCopyOf)).setSampleRate(OpusUtil.SAMPLE_RATE).setInitializationData(s.buildInitializationData(bArrCopyOf)).build();
            this.f73997n = true;
            return true;
        }
        io.odeeo.internal.s0.a.checkNotNull(bVar.f74011a);
        boolean z10 = xVar.readInt() == 1332770163;
        xVar.setPosition(0);
        return z10;
    }

    public final long a(byte[] bArr) {
        int i10;
        byte b10 = bArr[0];
        int i11 = b10 & 255;
        int i12 = b10 & 3;
        if (i12 != 0) {
            i10 = 2;
            if (i12 != 1 && i12 != 2) {
                i10 = bArr[1] & Utf8.REPLACEMENT_BYTE;
            }
        } else {
            i10 = 1;
        }
        int i13 = i11 >> 3;
        int i14 = i13 & 3;
        return ((long) i10) * ((long) (i13 >= 16 ? 2500 << i14 : i13 >= 12 ? 10000 << (i13 & 1) : i14 == 3 ? 60000 : 10000 << i14));
    }
}
