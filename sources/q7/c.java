package q7;

import android.media.MediaCodec;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f81917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f81918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f81919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f81920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f81921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f81923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f81924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f81925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f81926j;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f81927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f81928b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i10, int i11) {
            this.f81928b.set(i10, i11);
            this.f81927a.setPattern(this.f81928b);
        }

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f81927a = cryptoInfo;
            this.f81928b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f81925i = cryptoInfo;
        this.f81926j = Util.f58026a >= 24 ? new b(cryptoInfo) : null;
    }

    public MediaCodec.CryptoInfo getFrameworkCryptoInfo() {
        return this.f81925i;
    }

    public void increaseClearDataFirstSubSampleBy(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f81920d == null) {
            int[] iArr = new int[1];
            this.f81920d = iArr;
            this.f81925i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f81920d;
        iArr2[0] = iArr2[0] + i10;
    }

    public void set(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.f81922f = i10;
        this.f81920d = iArr;
        this.f81921e = iArr2;
        this.f81918b = bArr;
        this.f81917a = bArr2;
        this.f81919c = i11;
        this.f81923g = i12;
        this.f81924h = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.f81925i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        if (Util.f58026a >= 24) {
            ((b) Assertions.checkNotNull(this.f81926j)).b(i12, i13);
        }
    }
}
