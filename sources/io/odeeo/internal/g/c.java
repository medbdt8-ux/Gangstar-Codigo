package io.odeeo.internal.g;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public byte[] f72022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public byte[] f72023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f72024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public int[] f72025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public int[] f72026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f72027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f72028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f72029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f72030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final b f72031j;

    @RequiresApi(24)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f72032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaCodec.CryptoInfo.Pattern f72033b;

        public b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f72032a = cryptoInfo;
            this.f72033b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        public final void a(int i10, int i11) {
            this.f72033b.set(i10, i11);
            this.f72032a.setPattern(this.f72033b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f72030i = cryptoInfo;
        this.f72031j = g0.f74881a >= 24 ? new b(cryptoInfo) : null;
    }

    public MediaCodec.CryptoInfo getFrameworkCryptoInfo() {
        return this.f72030i;
    }

    public void increaseClearDataFirstSubSampleBy(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f72025d == null) {
            int[] iArr = new int[1];
            this.f72025d = iArr;
            this.f72030i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f72025d;
        iArr2[0] = iArr2[0] + i10;
    }

    public void set(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.f72027f = i10;
        this.f72025d = iArr;
        this.f72026e = iArr2;
        this.f72023b = bArr;
        this.f72022a = bArr2;
        this.f72024c = i11;
        this.f72028g = i12;
        this.f72029h = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.f72030i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        if (g0.f74881a >= 24) {
            ((b) io.odeeo.internal.s0.a.checkNotNull(this.f72031j)).a(i12, i13);
        }
    }
}
