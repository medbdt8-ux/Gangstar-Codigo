package io.bidmachine.media3.exoplayer;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
class m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j4 f59976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f59977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j4 f59978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f59979d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f59980e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f59981f = false;

    public m4(j4 j4Var, @Nullable j4 j4Var2, int i10) {
        this.f59976a = j4Var;
        this.f59977b = i10;
        this.f59978c = j4Var2;
    }

    private void a(j4 j4Var, m mVar) {
        Assertions.checkState(this.f59976a == j4Var || this.f59978c == j4Var);
        if (h(j4Var)) {
            mVar.onRendererDisabled(j4Var);
            b(j4Var);
            j4Var.disable();
        }
    }

    private void b(j4 j4Var) {
        if (j4Var.getState() == 2) {
            j4Var.stop();
        }
    }

    private static Format[] c(io.bidmachine.media3.exoplayer.trackselection.t tVar) {
        int length = tVar != null ? tVar.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i10 = 0; i10 < length; i10++) {
            formatArr[i10] = ((io.bidmachine.media3.exoplayer.trackselection.t) Assertions.checkNotNull(tVar)).getFormat(i10);
        }
        return formatArr;
    }

    private j4 d(n3 n3Var) {
        if (n3Var != null && n3Var.f60131c[this.f59977b] != null) {
            if (this.f59976a.getStream() == n3Var.f60131c[this.f59977b]) {
                return this.f59976a;
            }
            j4 j4Var = this.f59978c;
            if (j4Var != null && j4Var.getStream() == n3Var.f60131c[this.f59977b]) {
                return this.f59978c;
            }
        }
        return null;
    }

    private boolean e(n3 n3Var, j4 j4Var) {
        if (j4Var == null) {
            return true;
        }
        io.bidmachine.media3.exoplayer.source.w0 w0Var = n3Var.f60131c[this.f59977b];
        if (j4Var.getStream() == null) {
            return true;
        }
        if (j4Var.getStream() == w0Var && (w0Var == null || j4Var.hasReadStreamToEnd() || f(j4Var, n3Var))) {
            return true;
        }
        n3 next = n3Var.getNext();
        return next != null && next.f60131c[this.f59977b] == j4Var.getStream();
    }

    private boolean f(j4 j4Var, n3 n3Var) {
        n3 next = n3Var.getNext();
        return n3Var.f60136h.f60155g && next != null && next.f60134f && ((j4Var instanceof b8.i) || (j4Var instanceof x7.c) || j4Var.getReadingPositionUs() >= next.getStartPositionRendererTime());
    }

    private boolean g() {
        int i10 = this.f59979d;
        return i10 == 2 || i10 == 4;
    }

    private static boolean h(j4 j4Var) {
        return j4Var.getState() != 0;
    }

    private boolean i() {
        return this.f59979d == 3;
    }

    private void j(j4 j4Var, io.bidmachine.media3.exoplayer.source.w0 w0Var, m mVar, long j10, boolean z10) throws ExoPlaybackException {
        if (h(j4Var)) {
            if (w0Var != j4Var.getStream()) {
                a(j4Var, mVar);
            } else if (z10) {
                j4Var.resetPosition(j10);
            }
        }
    }

    private void k(boolean z10) {
        if (z10) {
            if (this.f59980e) {
                this.f59976a.reset();
                this.f59980e = false;
                return;
            }
            return;
        }
        if (this.f59981f) {
            ((j4) Assertions.checkNotNull(this.f59978c)).reset();
            this.f59981f = false;
        }
    }

    private int l(j4 j4Var, n3 n3Var, io.bidmachine.media3.exoplayer.trackselection.z zVar, m mVar) throws ExoPlaybackException {
        if (j4Var == null || !h(j4Var) || ((j4Var == this.f59976a && g()) || (j4Var == this.f59978c && i()))) {
            return 1;
        }
        io.bidmachine.media3.exoplayer.source.w0 stream = j4Var.getStream();
        io.bidmachine.media3.exoplayer.source.w0[] w0VarArr = n3Var.f60131c;
        int i10 = this.f59977b;
        boolean z10 = stream != w0VarArr[i10];
        boolean zIsRendererEnabled = zVar.isRendererEnabled(i10);
        if (zIsRendererEnabled && !z10) {
            return 1;
        }
        if (!j4Var.isCurrentStreamFinal()) {
            j4Var.replaceStream(c(zVar.f60984c[this.f59977b]), (io.bidmachine.media3.exoplayer.source.w0) Assertions.checkNotNull(n3Var.f60131c[this.f59977b]), n3Var.getStartPositionRendererTime(), n3Var.getRendererOffset(), n3Var.f60136h.f60149a);
            return 3;
        }
        if (!j4Var.isEnded()) {
            return 0;
        }
        a(j4Var, mVar);
        if (!zIsRendererEnabled || isPrewarming()) {
            k(j4Var == this.f59976a);
        }
        return 1;
    }

    private void m(j4 j4Var, long j10) {
        j4Var.setCurrentStreamFinal();
        if (j4Var instanceof b8.i) {
            ((b8.i) j4Var).setFinalStreamEndPositionUs(j10);
        }
    }

    private void n(boolean z10) throws ExoPlaybackException {
        if (z10) {
            ((j4) Assertions.checkNotNull(this.f59978c)).handleMessage(17, this.f59976a);
        } else {
            this.f59976a.handleMessage(17, Assertions.checkNotNull(this.f59978c));
        }
    }

    public boolean allowsPlayback(n3 n3Var) {
        j4 j4VarD = d(n3Var);
        return j4VarD == null || j4VarD.hasReadStreamToEnd() || j4VarD.isReady() || j4VarD.isEnded();
    }

    public void disable(m mVar) throws ExoPlaybackException {
        a(this.f59976a, mVar);
        j4 j4Var = this.f59978c;
        if (j4Var != null) {
            boolean z10 = h(j4Var) && this.f59979d != 3;
            a(this.f59978c, mVar);
            k(false);
            if (z10) {
                n(true);
            }
        }
        this.f59979d = 0;
    }

    public void disablePrewarming(m mVar) {
        if (isPrewarming()) {
            int i10 = this.f59979d;
            boolean z10 = i10 == 4 || i10 == 2;
            int i11 = i10 != 4 ? 0 : 1;
            a(z10 ? this.f59976a : (j4) Assertions.checkNotNull(this.f59978c), mVar);
            k(z10);
            this.f59979d = i11;
        }
    }

    public void enable(l4 l4Var, io.bidmachine.media3.exoplayer.trackselection.t tVar, io.bidmachine.media3.exoplayer.source.w0 w0Var, long j10, boolean z10, boolean z11, long j11, long j12, z.b bVar, m mVar) throws ExoPlaybackException {
        Format[] formatArrC = c(tVar);
        int i10 = this.f59979d;
        if (i10 == 0 || i10 == 2 || i10 == 4) {
            this.f59980e = true;
            this.f59976a.enable(l4Var, formatArrC, w0Var, j10, z10, z11, j11, j12, bVar);
            mVar.onRendererEnabled(this.f59976a);
        } else {
            this.f59981f = true;
            ((j4) Assertions.checkNotNull(this.f59978c)).enable(l4Var, formatArrC, w0Var, j10, z10, z11, j11, j12, bVar);
            mVar.onRendererEnabled(this.f59978c);
        }
    }

    public void enableMayRenderStartOfStream() {
        if (h(this.f59976a)) {
            this.f59976a.enableMayRenderStartOfStream();
            return;
        }
        j4 j4Var = this.f59978c;
        if (j4Var == null || !h(j4Var)) {
            return;
        }
        this.f59978c.enableMayRenderStartOfStream();
    }

    public int getEnabledRendererCount() {
        boolean zH = h(this.f59976a);
        j4 j4Var = this.f59978c;
        return (zH ? 1 : 0) + ((j4Var == null || !h(j4Var)) ? 0 : 1);
    }

    public long getMinDurationToProgressUs(long j10, long j11) {
        long durationToProgressUs = h(this.f59976a) ? this.f59976a.getDurationToProgressUs(j10, j11) : Long.MAX_VALUE;
        j4 j4Var = this.f59978c;
        return (j4Var == null || !h(j4Var)) ? durationToProgressUs : Math.min(durationToProgressUs, this.f59978c.getDurationToProgressUs(j10, j11));
    }

    public long getReadingPositionUs(@Nullable n3 n3Var) {
        j4 j4VarD = d(n3Var);
        Objects.requireNonNull(j4VarD);
        return j4VarD.getReadingPositionUs();
    }

    public int getTrackType() {
        return this.f59976a.getTrackType();
    }

    public void handleMessage(int i10, @Nullable Object obj, n3 n3Var) throws ExoPlaybackException {
        ((j4) Assertions.checkNotNull(d(n3Var))).handleMessage(i10, obj);
    }

    public boolean hasFinishedReadingFromPeriod(n3 n3Var) {
        return e(n3Var, this.f59976a) && e(n3Var, this.f59978c);
    }

    public boolean hasReadPeriodToEnd(n3 n3Var) {
        return ((j4) Assertions.checkNotNull(d(n3Var))).hasReadStreamToEnd();
    }

    public boolean hasSecondary() {
        return this.f59978c != null;
    }

    public boolean isEnded() {
        boolean zIsEnded = h(this.f59976a) ? this.f59976a.isEnded() : true;
        j4 j4Var = this.f59978c;
        return (j4Var == null || !h(j4Var)) ? zIsEnded : zIsEnded & this.f59978c.isEnded();
    }

    public boolean isPrewarming() {
        return g() || i();
    }

    public boolean isReadingFromPeriod(@Nullable n3 n3Var) {
        return d(n3Var) != null;
    }

    public boolean isRendererEnabled() {
        int i10 = this.f59979d;
        return (i10 == 0 || i10 == 2 || i10 == 4) ? h(this.f59976a) : h((j4) Assertions.checkNotNull(this.f59978c));
    }

    public boolean isRendererPrewarming(int i10) {
        return (g() && i10 == this.f59977b) || (i() && i10 != this.f59977b);
    }

    public void maybeDisableOrResetPosition(io.bidmachine.media3.exoplayer.source.w0 w0Var, m mVar, long j10, boolean z10) throws ExoPlaybackException {
        j(this.f59976a, w0Var, mVar, j10, z10);
        j4 j4Var = this.f59978c;
        if (j4Var != null) {
            j(j4Var, w0Var, mVar, j10, z10);
        }
    }

    public void maybeHandlePrewarmingTransition() throws ExoPlaybackException {
        int i10 = this.f59979d;
        if (i10 == 3 || i10 == 4) {
            n(i10 == 4);
            this.f59979d = this.f59979d != 4 ? 1 : 0;
        } else if (i10 == 2) {
            this.f59979d = 0;
        }
    }

    public void maybeSetOldStreamToFinal(io.bidmachine.media3.exoplayer.trackselection.z zVar, io.bidmachine.media3.exoplayer.trackselection.z zVar2, long j10) {
        int i10;
        boolean zIsRendererEnabled = zVar.isRendererEnabled(this.f59977b);
        boolean zIsRendererEnabled2 = zVar2.isRendererEnabled(this.f59977b);
        j4 j4Var = (this.f59978c == null || (i10 = this.f59979d) == 3 || (i10 == 0 && h(this.f59976a))) ? this.f59976a : (j4) Assertions.checkNotNull(this.f59978c);
        if (!zIsRendererEnabled || j4Var.isCurrentStreamFinal()) {
            return;
        }
        boolean z10 = getTrackType() == -2;
        l4[] l4VarArr = zVar.f60983b;
        int i11 = this.f59977b;
        l4 l4Var = l4VarArr[i11];
        l4 l4Var2 = zVar2.f60983b[i11];
        if (!zIsRendererEnabled2 || !Objects.equals(l4Var2, l4Var) || z10 || isPrewarming()) {
            m(j4Var, j10);
        }
    }

    public void maybeThrowStreamError(n3 n3Var) throws IOException {
        ((j4) Assertions.checkNotNull(d(n3Var))).maybeThrowStreamError();
    }

    public void release() {
        this.f59976a.release();
        this.f59980e = false;
        j4 j4Var = this.f59978c;
        if (j4Var != null) {
            j4Var.release();
            this.f59981f = false;
        }
    }

    public void render(long j10, long j11) throws ExoPlaybackException {
        if (h(this.f59976a)) {
            this.f59976a.render(j10, j11);
        }
        j4 j4Var = this.f59978c;
        if (j4Var == null || !h(j4Var)) {
            return;
        }
        this.f59978c.render(j10, j11);
    }

    public int replaceStreamsOrDisableRendererForTransition(n3 n3Var, io.bidmachine.media3.exoplayer.trackselection.z zVar, m mVar) throws ExoPlaybackException {
        int iL = l(this.f59976a, n3Var, zVar, mVar);
        return iL == 1 ? l(this.f59978c, n3Var, zVar, mVar) : iL;
    }

    public void reset() {
        if (!h(this.f59976a)) {
            k(true);
        }
        j4 j4Var = this.f59978c;
        if (j4Var == null || h(j4Var)) {
            return;
        }
        k(false);
    }

    public void resetPosition(n3 n3Var, long j10) throws ExoPlaybackException {
        j4 j4VarD = d(n3Var);
        if (j4VarD != null) {
            j4VarD.resetPosition(j10);
        }
    }

    public void setAllNonPrewarmingRendererStreamsFinal(long j10) {
        int i10;
        if (h(this.f59976a) && (i10 = this.f59979d) != 4 && i10 != 2) {
            m(this.f59976a, j10);
        }
        j4 j4Var = this.f59978c;
        if (j4Var == null || !h(j4Var) || this.f59979d == 3) {
            return;
        }
        m(this.f59978c, j10);
    }

    public void setCurrentStreamFinal(n3 n3Var, long j10) {
        m((j4) Assertions.checkNotNull(d(n3Var)), j10);
    }

    public void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        this.f59976a.setPlaybackSpeed(f10, f11);
        j4 j4Var = this.f59978c;
        if (j4Var != null) {
            j4Var.setPlaybackSpeed(f10, f11);
        }
    }

    public void setTimeline(Timeline timeline) {
        this.f59976a.setTimeline(timeline);
        j4 j4Var = this.f59978c;
        if (j4Var != null) {
            j4Var.setTimeline(timeline);
        }
    }

    public void setVideoOutput(@Nullable Object obj) throws ExoPlaybackException {
        if (getTrackType() != 2) {
            return;
        }
        int i10 = this.f59979d;
        if (i10 == 4 || i10 == 1) {
            ((j4) Assertions.checkNotNull(this.f59978c)).handleMessage(1, obj);
        } else {
            this.f59976a.handleMessage(1, obj);
        }
    }

    public void setVolume(float f10) throws ExoPlaybackException {
        if (getTrackType() != 1) {
            return;
        }
        this.f59976a.handleMessage(2, Float.valueOf(f10));
        j4 j4Var = this.f59978c;
        if (j4Var != null) {
            j4Var.handleMessage(2, Float.valueOf(f10));
        }
    }

    public void start() throws ExoPlaybackException {
        if (this.f59976a.getState() == 1 && this.f59979d != 4) {
            this.f59976a.start();
            return;
        }
        j4 j4Var = this.f59978c;
        if (j4Var == null || j4Var.getState() != 1 || this.f59979d == 3) {
            return;
        }
        this.f59978c.start();
    }

    public void startPrewarming() {
        int i10;
        Assertions.checkState(!isPrewarming());
        if (h(this.f59976a)) {
            i10 = 3;
        } else {
            j4 j4Var = this.f59978c;
            i10 = (j4Var == null || !h(j4Var)) ? 2 : 4;
        }
        this.f59979d = i10;
    }

    public void stop() {
        if (h(this.f59976a)) {
            b(this.f59976a);
        }
        j4 j4Var = this.f59978c;
        if (j4Var == null || !h(j4Var)) {
            return;
        }
        b(this.f59978c);
    }
}
