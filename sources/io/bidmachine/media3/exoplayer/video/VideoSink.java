package io.bidmachine.media3.exoplayer.video;

import android.graphics.Bitmap;
import android.view.Surface;
import androidx.annotation.FloatRange;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.exoplayer.j4;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public interface VideoSink {

    public static final class VideoSinkException extends Exception {
        public final Format format;

        public VideoSinkException(Throwable th, Format format) {
            super(th);
            this.format = format;
        }
    }

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f61199a = new C0851a();

        /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.video.VideoSink$a$a, reason: collision with other inner class name */
        class C0851a implements a {
            C0851a() {
            }

            @Override // io.bidmachine.media3.exoplayer.video.VideoSink.a
            public void onError(VideoSink videoSink, VideoSinkException videoSinkException) {
            }

            @Override // io.bidmachine.media3.exoplayer.video.VideoSink.a
            public void onFirstFrameRendered(VideoSink videoSink) {
            }

            @Override // io.bidmachine.media3.exoplayer.video.VideoSink.a
            public void onFrameDropped(VideoSink videoSink) {
            }

            @Override // io.bidmachine.media3.exoplayer.video.VideoSink.a
            public void onVideoSizeChanged(VideoSink videoSink, VideoSize videoSize) {
            }
        }

        void onError(VideoSink videoSink, VideoSinkException videoSinkException);

        void onFirstFrameRendered(VideoSink videoSink);

        void onFrameDropped(VideoSink videoSink);

        void onVideoSizeChanged(VideoSink videoSink, VideoSize videoSize);
    }

    public interface b {
        void render(long j10);

        void skip();
    }

    void clearOutputSurfaceInfo();

    void enableMayRenderStartOfStream();

    void flush(boolean z10);

    Surface getInputSurface();

    boolean handleInputBitmap(Bitmap bitmap, io.bidmachine.media3.common.util.c0 c0Var);

    boolean handleInputFrame(long j10, boolean z10, b bVar);

    boolean initialize(Format format) throws VideoSinkException;

    boolean isEnded();

    boolean isInitialized();

    boolean isReady(boolean z10);

    void join(boolean z10);

    void onInputStreamChanged(int i10, Format format, List<Object> list);

    void onRendererDisabled();

    void onRendererEnabled(boolean z10);

    void onRendererStarted();

    void onRendererStopped();

    void release();

    void render(long j10, long j11) throws VideoSinkException;

    void setChangeFrameRateStrategy(int i10);

    void setListener(a aVar, Executor executor);

    void setOutputSurfaceInfo(Surface surface, io.bidmachine.media3.common.util.x xVar);

    void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10);

    void setStreamTimestampInfo(long j10, long j11);

    void setVideoEffects(List<Object> list);

    void setVideoFrameMetadataListener(s sVar);

    void setWakeupListener(j4.a aVar);

    void signalEndOfCurrentInputStream();

    void signalEndOfInput();
}
