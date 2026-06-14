package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f implements h3, RendererCapabilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22895a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i3 f22897c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i2.u1 f22899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.exoplayer2.source.q0 f22901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Format[] f22902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f22903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f22904k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f22906m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f22907n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d2 f22896b = new d2();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f22905l = Long.MIN_VALUE;

    public f(int i10) {
        this.f22895a = i10;
    }

    private void q(long j10, boolean z10) {
        this.f22906m = false;
        this.f22904k = j10;
        this.f22905l = j10;
        k(j10, z10);
    }

    protected final ExoPlaybackException a(Throwable th, Format format, int i10) {
        return b(th, format, false, i10);
    }

    protected final ExoPlaybackException b(Throwable th, Format format, boolean z10, int i10) {
        int formatSupport;
        if (format == null || this.f22907n) {
            formatSupport = 4;
        } else {
            this.f22907n = true;
            try {
                formatSupport = RendererCapabilities.getFormatSupport(supportsFormat(format));
            } catch (ExoPlaybackException unused) {
                formatSupport = 4;
            } finally {
                this.f22907n = false;
            }
        }
        return ExoPlaybackException.createForRenderer(th, getName(), e(), format, formatSupport, z10, i10);
    }

    protected final i3 c() {
        return (i3) Assertions.checkNotNull(this.f22897c);
    }

    protected final d2 d() {
        this.f22896b.clear();
        return this.f22896b;
    }

    @Override // com.google.android.exoplayer2.h3
    public final void disable() {
        Assertions.checkState(this.f22900g == 1);
        this.f22896b.clear();
        this.f22900g = 0;
        this.f22901h = null;
        this.f22902i = null;
        this.f22906m = false;
        i();
    }

    protected final int e() {
        return this.f22898e;
    }

    @Override // com.google.android.exoplayer2.h3
    public final void enable(i3 i3Var, Format[] formatArr, com.google.android.exoplayer2.source.q0 q0Var, long j10, boolean z10, boolean z11, long j11, long j12) throws ExoPlaybackException {
        Assertions.checkState(this.f22900g == 0);
        this.f22897c = i3Var;
        this.f22900g = 1;
        j(z10, z11);
        replaceStream(formatArr, q0Var, j11, j12);
        q(j10, z10);
    }

    protected final i2.u1 f() {
        return (i2.u1) Assertions.checkNotNull(this.f22899f);
    }

    protected final Format[] g() {
        return (Format[]) Assertions.checkNotNull(this.f22902i);
    }

    @Override // com.google.android.exoplayer2.h3
    public final RendererCapabilities getCapabilities() {
        return this;
    }

    @Override // com.google.android.exoplayer2.h3
    @Nullable
    public com.google.android.exoplayer2.util.n getMediaClock() {
        return null;
    }

    @Override // com.google.android.exoplayer2.h3, com.google.android.exoplayer2.RendererCapabilities
    public abstract /* synthetic */ String getName();

    @Override // com.google.android.exoplayer2.h3
    public final long getReadingPositionUs() {
        return this.f22905l;
    }

    @Override // com.google.android.exoplayer2.h3
    public final int getState() {
        return this.f22900g;
    }

    @Override // com.google.android.exoplayer2.h3
    @Nullable
    public final com.google.android.exoplayer2.source.q0 getStream() {
        return this.f22901h;
    }

    @Override // com.google.android.exoplayer2.h3, com.google.android.exoplayer2.RendererCapabilities
    public final int getTrackType() {
        return this.f22895a;
    }

    protected final boolean h() {
        return hasReadStreamToEnd() ? this.f22906m : ((com.google.android.exoplayer2.source.q0) Assertions.checkNotNull(this.f22901h)).isReady();
    }

    @Override // com.google.android.exoplayer2.h3, com.google.android.exoplayer2.d3.b
    public void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.h3
    public final boolean hasReadStreamToEnd() {
        return this.f22905l == Long.MIN_VALUE;
    }

    protected void i() {
    }

    @Override // com.google.android.exoplayer2.h3
    public final void init(int i10, i2.u1 u1Var) {
        this.f22898e = i10;
        this.f22899f = u1Var;
    }

    @Override // com.google.android.exoplayer2.h3
    public final boolean isCurrentStreamFinal() {
        return this.f22906m;
    }

    @Override // com.google.android.exoplayer2.h3
    public abstract /* synthetic */ boolean isEnded();

    @Override // com.google.android.exoplayer2.h3
    public abstract /* synthetic */ boolean isReady();

    protected void j(boolean z10, boolean z11) {
    }

    protected void k(long j10, boolean z10) {
    }

    protected void l() {
    }

    protected void m() {
    }

    @Override // com.google.android.exoplayer2.h3
    public final void maybeThrowStreamError() throws IOException {
        ((com.google.android.exoplayer2.source.q0) Assertions.checkNotNull(this.f22901h)).maybeThrowError();
    }

    protected void n() {
    }

    protected void o(Format[] formatArr, long j10, long j11) {
    }

    protected final int p(d2 d2Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        int data = ((com.google.android.exoplayer2.source.q0) Assertions.checkNotNull(this.f22901h)).readData(d2Var, decoderInputBuffer, i10);
        if (data == -4) {
            if (decoderInputBuffer.isEndOfStream()) {
                this.f22905l = Long.MIN_VALUE;
                return this.f22906m ? -4 : -3;
            }
            long j10 = decoderInputBuffer.f21780f + this.f22903j;
            decoderInputBuffer.f21780f = j10;
            this.f22905l = Math.max(this.f22905l, j10);
        } else if (data == -5) {
            Format format = (Format) Assertions.checkNotNull(d2Var.f21762b);
            if (format.f21102q != Long.MAX_VALUE) {
                d2Var.f21762b = format.buildUpon().setSubsampleOffsetUs(format.f21102q + this.f22903j).build();
            }
        }
        return data;
    }

    protected int r(long j10) {
        return ((com.google.android.exoplayer2.source.q0) Assertions.checkNotNull(this.f22901h)).skipData(j10 - this.f22903j);
    }

    @Override // com.google.android.exoplayer2.h3
    public abstract /* synthetic */ void render(long j10, long j11) throws ExoPlaybackException;

    @Override // com.google.android.exoplayer2.h3
    public final void replaceStream(Format[] formatArr, com.google.android.exoplayer2.source.q0 q0Var, long j10, long j11) throws ExoPlaybackException {
        Assertions.checkState(!this.f22906m);
        this.f22901h = q0Var;
        if (this.f22905l == Long.MIN_VALUE) {
            this.f22905l = j10;
        }
        this.f22902i = formatArr;
        this.f22903j = j11;
        o(formatArr, j10, j11);
    }

    @Override // com.google.android.exoplayer2.h3
    public final void reset() {
        Assertions.checkState(this.f22900g == 0);
        this.f22896b.clear();
        l();
    }

    @Override // com.google.android.exoplayer2.h3
    public final void resetPosition(long j10) throws ExoPlaybackException {
        q(j10, false);
    }

    @Override // com.google.android.exoplayer2.h3
    public final void setCurrentStreamFinal() {
        this.f22906m = true;
    }

    @Override // com.google.android.exoplayer2.h3
    public /* bridge */ /* synthetic */ void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
    }

    @Override // com.google.android.exoplayer2.h3
    public final void start() throws ExoPlaybackException {
        Assertions.checkState(this.f22900g == 1);
        this.f22900g = 2;
        m();
    }

    @Override // com.google.android.exoplayer2.h3
    public final void stop() {
        Assertions.checkState(this.f22900g == 2);
        this.f22900g = 1;
        n();
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public abstract /* synthetic */ int supportsFormat(Format format) throws ExoPlaybackException;

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int supportsMixedMimeTypeAdaptation() throws ExoPlaybackException {
        return 0;
    }
}
