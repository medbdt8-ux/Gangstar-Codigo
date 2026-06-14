package io.bidmachine.media3.extractor;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f61750a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f61751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f61752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f61753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f61754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f61755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f61756g;

    public void outputPendingSampleMetadata(k kVar, @Nullable k.a aVar) {
        if (this.f61752c > 0) {
            kVar.sampleMetadata(this.f61753d, this.f61754e, this.f61755f, this.f61756g, aVar);
            this.f61752c = 0;
        }
    }

    public void reset() {
        this.f61751b = false;
        this.f61752c = 0;
    }

    public void sampleMetadata(k kVar, long j10, int i10, int i11, int i12, @Nullable k.a aVar) {
        Assertions.checkState(this.f61756g <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f61751b) {
            int i13 = this.f61752c;
            int i14 = i13 + 1;
            this.f61752c = i14;
            if (i13 == 0) {
                this.f61753d = j10;
                this.f61754e = i10;
                this.f61755f = 0;
            }
            this.f61755f += i11;
            this.f61756g = i12;
            if (i14 >= 16) {
                outputPendingSampleMetadata(kVar, aVar);
            }
        }
    }

    public void startSample(e8.f fVar) throws IOException {
        if (this.f61751b) {
            return;
        }
        fVar.peekFully(this.f61750a, 0, 10);
        fVar.resetPeekPosition();
        if (Ac3Util.parseTrueHdSyncframeAudioSampleCount(this.f61750a) == 0) {
            return;
        }
        this.f61751b = true;
    }
}
