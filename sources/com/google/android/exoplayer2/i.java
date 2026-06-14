package com.google.android.exoplayer2;

import androidx.media3.exoplayer.DefaultLoadControl;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public class i implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f3.h f22946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f22947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f22949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f22950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f22951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f22952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f22953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f22954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f22956k;

    public i() {
        this(new f3.h(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    private static void a(int i10, int i11, String str, String str2) {
        Assertions.checkArgument(i10 >= i11, str + " cannot be less than " + str2);
    }

    private static int c(int i10) {
        switch (i10) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return DefaultLoadControl.DEFAULT_MUXED_BUFFER_SIZE;
            case 1:
                return 13107200;
            case 2:
                return DefaultLoadControl.DEFAULT_VIDEO_BUFFER_SIZE;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    private void d(boolean z10) {
        int i10 = this.f22951f;
        if (i10 == -1) {
            i10 = 13107200;
        }
        this.f22955j = i10;
        this.f22956k = false;
        if (z10) {
            this.f22946a.reset();
        }
    }

    protected int b(h3[] h3VarArr, com.google.android.exoplayer2.trackselection.q[] qVarArr) {
        int iC = 0;
        for (int i10 = 0; i10 < h3VarArr.length; i10++) {
            if (qVarArr[i10] != null) {
                iC += c(h3VarArr[i10].getTrackType());
            }
        }
        return Math.max(13107200, iC);
    }

    @Override // com.google.android.exoplayer2.h2
    public f3.b getAllocator() {
        return this.f22946a;
    }

    @Override // com.google.android.exoplayer2.h2
    public long getBackBufferDurationUs() {
        return this.f22953h;
    }

    @Override // com.google.android.exoplayer2.h2
    public void onPrepared() {
        d(false);
    }

    @Override // com.google.android.exoplayer2.h2
    public void onReleased() {
        d(true);
    }

    @Override // com.google.android.exoplayer2.h2
    public void onStopped() {
        d(true);
    }

    @Override // com.google.android.exoplayer2.h2
    public void onTracksSelected(h3[] h3VarArr, com.google.android.exoplayer2.source.b1 b1Var, com.google.android.exoplayer2.trackselection.q[] qVarArr) {
        int iB = this.f22951f;
        if (iB == -1) {
            iB = b(h3VarArr, qVarArr);
        }
        this.f22955j = iB;
        this.f22946a.setTargetBufferSize(iB);
    }

    @Override // com.google.android.exoplayer2.h2
    public boolean retainBackBufferFromKeyframe() {
        return this.f22954i;
    }

    @Override // com.google.android.exoplayer2.h2
    public boolean shouldContinueLoading(long j10, long j11, float f10) {
        boolean z10 = true;
        boolean z11 = this.f22946a.getTotalBytesAllocated() >= this.f22955j;
        long jMin = this.f22947b;
        if (f10 > 1.0f) {
            jMin = Math.min(Util.getMediaDurationForPlayoutDuration(jMin, f10), this.f22948c);
        }
        if (j11 < Math.max(jMin, 500000L)) {
            if (!this.f22952g && z11) {
                z10 = false;
            }
            this.f22956k = z10;
            if (!z10 && j11 < 500000) {
                Log.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j11 >= this.f22948c || z11) {
            this.f22956k = false;
        }
        return this.f22956k;
    }

    @Override // com.google.android.exoplayer2.h2
    public boolean shouldStartPlayback(long j10, float f10, boolean z10, long j11) {
        long playoutDurationForMediaDuration = Util.getPlayoutDurationForMediaDuration(j10, f10);
        long jMin = z10 ? this.f22950e : this.f22949d;
        if (j11 != -9223372036854775807L) {
            jMin = Math.min(j11 / 2, jMin);
        }
        return jMin <= 0 || playoutDurationForMediaDuration >= jMin || (!this.f22952g && this.f22946a.getTotalBytesAllocated() >= this.f22955j);
    }

    protected i(f3.h hVar, int i10, int i11, int i12, int i13, int i14, boolean z10, int i15, boolean z11) {
        a(i12, 0, "bufferForPlaybackMs", "0");
        a(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i10, i12, "minBufferMs", "bufferForPlaybackMs");
        a(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i11, i10, "maxBufferMs", "minBufferMs");
        a(i15, 0, "backBufferDurationMs", "0");
        this.f22946a = hVar;
        this.f22947b = Util.msToUs(i10);
        this.f22948c = Util.msToUs(i11);
        this.f22949d = Util.msToUs(i12);
        this.f22950e = Util.msToUs(i13);
        this.f22951f = i14;
        this.f22955j = i14 == -1 ? 13107200 : i14;
        this.f22952g = z10;
        this.f22953h = Util.msToUs(i15);
        this.f22954i = z11;
    }
}
