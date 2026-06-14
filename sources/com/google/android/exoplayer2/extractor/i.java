package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f22104a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f22107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22110g;

    public void outputPendingSampleMetadata(h hVar, @Nullable h.a aVar) {
        if (this.f22106c > 0) {
            hVar.sampleMetadata(this.f22107d, this.f22108e, this.f22109f, this.f22110g, aVar);
            this.f22106c = 0;
        }
    }

    public void reset() {
        this.f22105b = false;
        this.f22106c = 0;
    }

    public void sampleMetadata(h hVar, long j10, int i10, int i11, int i12, @Nullable h.a aVar) {
        Assertions.checkState(this.f22110g <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f22105b) {
            int i13 = this.f22106c;
            int i14 = i13 + 1;
            this.f22106c = i14;
            if (i13 == 0) {
                this.f22107d = j10;
                this.f22108e = i10;
                this.f22109f = 0;
            }
            this.f22109f += i11;
            this.f22110g = i12;
            if (i14 >= 16) {
                outputPendingSampleMetadata(hVar, aVar);
            }
        }
    }

    public void startSample(l2.g gVar) throws IOException {
        if (this.f22105b) {
            return;
        }
        gVar.peekFully(this.f22104a, 0, 10);
        gVar.resetPeekPosition();
        if (Ac3Util.parseTrueHdSyncframeAudioSampleCount(this.f22104a) == 0) {
            return;
        }
        this.f22105b = true;
    }
}
