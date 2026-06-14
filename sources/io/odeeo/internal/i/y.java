package io.odeeo.internal.i;

import androidx.annotation.Nullable;
import io.odeeo.internal.i.x;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f72577a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f72578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f72579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f72580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f72581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f72582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f72583g;

    public void outputPendingSampleMetadata(x xVar, @Nullable x.a aVar) {
        if (this.f72579c > 0) {
            xVar.sampleMetadata(this.f72580d, this.f72581e, this.f72582f, this.f72583g, aVar);
            this.f72579c = 0;
        }
    }

    public void reset() {
        this.f72578b = false;
        this.f72579c = 0;
    }

    public void sampleMetadata(x xVar, long j10, int i10, int i11, int i12, @Nullable x.a aVar) {
        io.odeeo.internal.s0.a.checkState(this.f72583g <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f72578b) {
            int i13 = this.f72579c;
            int i14 = i13 + 1;
            this.f72579c = i14;
            if (i13 == 0) {
                this.f72580d = j10;
                this.f72581e = i10;
                this.f72582f = 0;
            }
            this.f72582f += i11;
            this.f72583g = i12;
            if (i14 >= 16) {
                outputPendingSampleMetadata(xVar, aVar);
            }
        }
    }

    public void startSample(i iVar) throws IOException {
        if (this.f72578b) {
            return;
        }
        iVar.peekFully(this.f72577a, 0, 10);
        iVar.resetPeekPosition();
        if (io.odeeo.internal.f.b.parseTrueHdSyncframeAudioSampleCount(this.f72577a) == 0) {
            return;
        }
        this.f72578b = true;
    }
}
