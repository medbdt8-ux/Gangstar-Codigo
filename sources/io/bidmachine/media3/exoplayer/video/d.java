package io.bidmachine.media3.exoplayer.video;

import android.graphics.Bitmap;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.common.MimeTypes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.j4;
import io.bidmachine.media3.exoplayer.video.VideoSink;
import io.bidmachine.media3.exoplayer.video.u;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
final class d implements VideoSink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f61210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.f f61211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f61212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue f61213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Surface f61214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Format f61215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f61216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f61217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private VideoSink.a f61218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Executor f61219j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private s f61220k;

    /* JADX INFO: Access modifiers changed from: private */
    final class b implements u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Format f61221a;

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            d.this.f61218i.onFrameDropped(d.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(VideoSize videoSize) {
            d.this.f61218i.onVideoSizeChanged(d.this, videoSize);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            d.this.f61218i.onFirstFrameRendered(d.this);
        }

        @Override // io.bidmachine.media3.exoplayer.video.u.a
        public void dropFrame() {
            d.this.f61219j.execute(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f61232a.d();
                }
            });
            ((VideoSink.b) d.this.f61213d.remove()).skip();
        }

        @Override // io.bidmachine.media3.exoplayer.video.u.a
        public void onVideoSizeChanged(final VideoSize videoSize) {
            this.f61221a = new Format.b().setWidth(videoSize.f57789a).setHeight(videoSize.f57790b).setSampleMimeType(MimeTypes.VIDEO_RAW).build();
            d.this.f61219j.execute(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f61225a.e(videoSize);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.video.u.a
        public void renderFrame(long j10, long j11, boolean z10) {
            if (z10 && d.this.f61214e != null) {
                d.this.f61219j.execute(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61229a.f();
                    }
                });
            }
            Format formatBuild = this.f61221a;
            if (formatBuild == null) {
                formatBuild = new Format.b().build();
            }
            d.this.f61220k.onVideoFrameAboutToBeRendered(j11, d.this.f61211b.nanoTime(), formatBuild, null);
            ((VideoSink.b) d.this.f61213d.remove()).render(j10);
        }
    }

    public d(t tVar, io.bidmachine.media3.common.util.f fVar) {
        this.f61210a = tVar;
        tVar.setClock(fVar);
        this.f61211b = fVar;
        this.f61212c = new u(new b(), tVar);
        this.f61213d = new ArrayDeque();
        this.f61215f = new Format.b().build();
        this.f61216g = -9223372036854775807L;
        this.f61218i = VideoSink.a.f61199a;
        this.f61219j = new Executor() { // from class: io.bidmachine.media3.exoplayer.video.b
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                d.i(runnable);
            }
        };
        this.f61220k = new s() { // from class: io.bidmachine.media3.exoplayer.video.c
            @Override // io.bidmachine.media3.exoplayer.video.s
            public final void onVideoFrameAboutToBeRendered(long j10, long j11, Format format, MediaFormat mediaFormat) {
                d.j(j10, j11, format, mediaFormat);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(Runnable runnable) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(long j10, long j11, Format format, MediaFormat mediaFormat) {
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void clearOutputSurfaceInfo() {
        this.f61214e = null;
        this.f61210a.setOutputSurface(null);
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void enableMayRenderStartOfStream() {
        this.f61210a.allowReleaseFirstFrameBeforeStarted();
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void flush(boolean z10) {
        if (z10) {
            this.f61210a.reset();
        }
        this.f61212c.flush();
        this.f61213d.clear();
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public Surface getInputSurface() {
        return (Surface) Assertions.checkStateNotNull(this.f61214e);
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public boolean handleInputBitmap(Bitmap bitmap, io.bidmachine.media3.common.util.c0 c0Var) {
        throw new UnsupportedOperationException();
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public boolean handleInputFrame(long j10, boolean z10, VideoSink.b bVar) {
        this.f61213d.add(bVar);
        this.f61212c.onFrameAvailableForRendering(j10 - this.f61217h);
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public boolean initialize(Format format) {
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public boolean isEnded() {
        return this.f61212c.isEnded();
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public boolean isInitialized() {
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public boolean isReady(boolean z10) {
        return this.f61210a.isReady(z10);
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void join(boolean z10) {
        this.f61210a.join(z10);
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void onInputStreamChanged(int i10, Format format, List<Object> list) {
        Assertions.checkState(list.isEmpty());
        int i11 = format.f57316v;
        Format format2 = this.f61215f;
        if (i11 != format2.f57316v || format.f57317w != format2.f57317w) {
            this.f61212c.onVideoSizeChanged(i11, format.f57317w);
        }
        float f10 = format.f57318x;
        if (f10 != this.f61215f.f57318x) {
            this.f61210a.setFrameRate(f10);
        }
        this.f61215f = format;
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void onRendererDisabled() {
        this.f61210a.onDisabled();
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void onRendererEnabled(boolean z10) {
        this.f61210a.onEnabled(z10);
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void onRendererStarted() {
        this.f61210a.onStarted();
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void onRendererStopped() {
        this.f61210a.onStopped();
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void release() {
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void render(long j10, long j11) throws VideoSink.VideoSinkException {
        try {
            this.f61212c.render(j10, j11);
        } catch (ExoPlaybackException e10) {
            throw new VideoSink.VideoSinkException(e10, this.f61215f);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void setChangeFrameRateStrategy(int i10) {
        this.f61210a.setChangeFrameRateStrategy(i10);
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void setListener(VideoSink.a aVar, Executor executor) {
        this.f61218i = aVar;
        this.f61219j = executor;
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void setOutputSurfaceInfo(Surface surface, io.bidmachine.media3.common.util.x xVar) {
        this.f61214e = surface;
        this.f61210a.setOutputSurface(surface);
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void setPlaybackSpeed(float f10) {
        this.f61210a.setPlaybackSpeed(f10);
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void setStreamTimestampInfo(long j10, long j11) {
        if (j10 != this.f61216g) {
            this.f61212c.onStreamStartPositionChanged(j10);
            this.f61216g = j10;
        }
        this.f61217h = j11;
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void setVideoEffects(List<Object> list) {
        throw new UnsupportedOperationException();
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void setVideoFrameMetadataListener(s sVar) {
        this.f61220k = sVar;
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void setWakeupListener(j4.a aVar) {
        throw new UnsupportedOperationException();
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void signalEndOfCurrentInputStream() {
        this.f61212c.signalEndOfInput();
    }

    @Override // io.bidmachine.media3.exoplayer.video.VideoSink
    public void signalEndOfInput() {
    }
}
