package k2;

import android.media.MediaCodec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f77364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f77365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f77366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f77367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f77368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f77369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f77370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f77371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f77372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f77373j;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f77374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f77375b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i10, int i11) {
            this.f77375b.set(i10, i11);
            this.f77374a.setPattern(this.f77375b);
        }

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f77374a = cryptoInfo;
            this.f77375b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f77372i = cryptoInfo;
        this.f77373j = Util.f25287a >= 24 ? new b(cryptoInfo) : null;
    }

    public MediaCodec.CryptoInfo getFrameworkCryptoInfo() {
        return this.f77372i;
    }

    public void increaseClearDataFirstSubSampleBy(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f77367d == null) {
            int[] iArr = new int[1];
            this.f77367d = iArr;
            this.f77372i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f77367d;
        iArr2[0] = iArr2[0] + i10;
    }

    public void set(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.f77369f = i10;
        this.f77367d = iArr;
        this.f77368e = iArr2;
        this.f77365b = bArr;
        this.f77364a = bArr2;
        this.f77366c = i11;
        this.f77370g = i12;
        this.f77371h = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.f77372i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        if (Util.f25287a >= 24) {
            ((b) Assertions.checkNotNull(this.f77373j)).b(i12, i13);
        }
    }
}
