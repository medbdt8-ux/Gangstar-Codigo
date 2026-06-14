package io.bidmachine.media3.exoplayer;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public abstract class h implements j4, RendererCapabilities {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f59405b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l4 f59407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f59408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r7.b2 f59409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private io.bidmachine.media3.common.util.f f59410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f59411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.source.w0 f59412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Format[] f59413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f59414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f59415m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f59417o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f59418p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RendererCapabilities.a f59420r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f59404a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i3 f59406c = new i3();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f59416n = Long.MIN_VALUE;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Timeline f59419q = Timeline.f57639a;

    public h(int i10) {
        this.f59405b = i10;
    }

    private void y(long j10, boolean z10) {
        this.f59417o = false;
        this.f59415m = j10;
        this.f59416n = j10;
        p(j10, z10);
    }

    protected final ExoPlaybackException a(Throwable th, Format format, int i10) {
        return b(th, format, false, i10);
    }

    protected final ExoPlaybackException b(Throwable th, Format format, boolean z10, int i10) {
        int formatSupport;
        if (format == null || this.f59418p) {
            formatSupport = 4;
        } else {
            this.f59418p = true;
            try {
                formatSupport = RendererCapabilities.getFormatSupport(supportsFormat(format));
            } catch (ExoPlaybackException unused) {
                formatSupport = 4;
            } finally {
                this.f59418p = false;
            }
        }
        return ExoPlaybackException.createForRenderer(th, getName(), f(), format, formatSupport, z10, i10);
    }

    protected final io.bidmachine.media3.common.util.f c() {
        return (io.bidmachine.media3.common.util.f) Assertions.checkNotNull(this.f59410h);
    }

    @Override // io.bidmachine.media3.exoplayer.RendererCapabilities
    public final void clearListener() {
        synchronized (this.f59404a) {
            this.f59420r = null;
        }
    }

    protected final l4 d() {
        return (l4) Assertions.checkNotNull(this.f59407e);
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void disable() {
        Assertions.checkState(this.f59411i == 1);
        this.f59406c.clear();
        this.f59411i = 0;
        this.f59412j = null;
        this.f59413k = null;
        this.f59417o = false;
        m();
    }

    protected final i3 e() {
        this.f59406c.clear();
        return this.f59406c;
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void enable(l4 l4Var, Format[] formatArr, io.bidmachine.media3.exoplayer.source.w0 w0Var, long j10, boolean z10, boolean z11, long j11, long j12, z.b bVar) throws ExoPlaybackException {
        Assertions.checkState(this.f59411i == 0);
        this.f59407e = l4Var;
        this.f59411i = 1;
        n(z10, z11);
        replaceStream(formatArr, w0Var, j11, j12, bVar);
        y(j11, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ void enableMayRenderStartOfStream() {
        super.enableMayRenderStartOfStream();
    }

    protected final int f() {
        return this.f59408f;
    }

    protected final long g() {
        return this.f59415m;
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final RendererCapabilities getCapabilities() {
        return this;
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ long getDurationToProgressUs(long j10, long j11) {
        return super.getDurationToProgressUs(j10, j11);
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    @Nullable
    public m3 getMediaClock() {
        return null;
    }

    @Override // io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.RendererCapabilities
    public abstract /* synthetic */ String getName();

    @Override // io.bidmachine.media3.exoplayer.j4
    public final long getReadingPositionUs() {
        return this.f59416n;
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final int getState() {
        return this.f59411i;
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    @Nullable
    public final io.bidmachine.media3.exoplayer.source.w0 getStream() {
        return this.f59412j;
    }

    @Override // io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.RendererCapabilities
    public final int getTrackType() {
        return this.f59405b;
    }

    protected final r7.b2 h() {
        return (r7.b2) Assertions.checkNotNull(this.f59409g);
    }

    @Override // io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.h4.b
    public void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException {
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final boolean hasReadStreamToEnd() {
        return this.f59416n == Long.MIN_VALUE;
    }

    protected final Format[] i() {
        return (Format[]) Assertions.checkNotNull(this.f59413k);
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void init(int i10, r7.b2 b2Var, io.bidmachine.media3.common.util.f fVar) {
        this.f59408f = i10;
        this.f59409g = b2Var;
        this.f59410h = fVar;
        o();
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final boolean isCurrentStreamFinal() {
        return this.f59417o;
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public abstract /* synthetic */ boolean isEnded();

    @Override // io.bidmachine.media3.exoplayer.j4
    public abstract /* synthetic */ boolean isReady();

    protected final long j() {
        return this.f59414l;
    }

    protected final Timeline k() {
        return this.f59419q;
    }

    protected final boolean l() {
        return hasReadStreamToEnd() ? this.f59417o : ((io.bidmachine.media3.exoplayer.source.w0) Assertions.checkNotNull(this.f59412j)).isReady();
    }

    protected void m() {
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void maybeThrowStreamError() throws IOException {
        ((io.bidmachine.media3.exoplayer.source.w0) Assertions.checkNotNull(this.f59412j)).maybeThrowError();
    }

    protected void n(boolean z10, boolean z11) {
    }

    protected void o() {
    }

    protected void p(long j10, boolean z10) {
    }

    protected void q() {
    }

    protected final void r() {
        RendererCapabilities.a aVar;
        synchronized (this.f59404a) {
            aVar = this.f59420r;
        }
        if (aVar != null) {
            aVar.onRendererCapabilitiesChanged(this);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void release() {
        Assertions.checkState(this.f59411i == 0);
        q();
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public abstract /* synthetic */ void render(long j10, long j11) throws ExoPlaybackException;

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void replaceStream(Format[] formatArr, io.bidmachine.media3.exoplayer.source.w0 w0Var, long j10, long j11, z.b bVar) throws ExoPlaybackException {
        Assertions.checkState(!this.f59417o);
        this.f59412j = w0Var;
        if (this.f59416n == Long.MIN_VALUE) {
            this.f59416n = j10;
        }
        this.f59413k = formatArr;
        this.f59414l = j11;
        v(formatArr, j10, j11, bVar);
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void reset() {
        Assertions.checkState(this.f59411i == 0);
        this.f59406c.clear();
        s();
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void resetPosition(long j10) throws ExoPlaybackException {
        y(j10, false);
    }

    protected void s() {
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void setCurrentStreamFinal() {
        this.f59417o = true;
    }

    @Override // io.bidmachine.media3.exoplayer.RendererCapabilities
    public final void setListener(RendererCapabilities.a aVar) {
        synchronized (this.f59404a) {
            this.f59420r = aVar;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void setTimeline(Timeline timeline) {
        if (Objects.equals(this.f59419q, timeline)) {
            return;
        }
        this.f59419q = timeline;
        w(timeline);
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void start() throws ExoPlaybackException {
        Assertions.checkState(this.f59411i == 1);
        this.f59411i = 2;
        t();
    }

    @Override // io.bidmachine.media3.exoplayer.j4
    public final void stop() {
        Assertions.checkState(this.f59411i == 2);
        this.f59411i = 1;
        u();
    }

    public abstract /* synthetic */ int supportsFormat(Format format) throws ExoPlaybackException;

    @Override // io.bidmachine.media3.exoplayer.RendererCapabilities
    public int supportsMixedMimeTypeAdaptation() throws ExoPlaybackException {
        return 0;
    }

    protected void t() {
    }

    protected void u() {
    }

    protected void v(Format[] formatArr, long j10, long j11, z.b bVar) {
    }

    protected void w(Timeline timeline) {
    }

    protected final int x(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        int data = ((io.bidmachine.media3.exoplayer.source.w0) Assertions.checkNotNull(this.f59412j)).readData(i3Var, decoderInputBuffer, i10);
        if (data == -4) {
            if (decoderInputBuffer.isEndOfStream()) {
                this.f59416n = Long.MIN_VALUE;
                return this.f59417o ? -4 : -3;
            }
            long j10 = decoderInputBuffer.f58456g + this.f59414l;
            decoderInputBuffer.f58456g = j10;
            this.f59416n = Math.max(this.f59416n, j10);
        } else if (data == -5) {
            Format format = (Format) Assertions.checkNotNull(i3Var.f59870b);
            if (format.f57314t != Long.MAX_VALUE) {
                i3Var.f59870b = format.buildUpon().setSubsampleOffsetUs(format.f57314t + this.f59414l).build();
            }
        }
        return data;
    }

    protected int z(long j10) {
        return ((io.bidmachine.media3.exoplayer.source.w0) Assertions.checkNotNull(this.f59412j)).skipData(j10 - this.f59414l);
    }
}
