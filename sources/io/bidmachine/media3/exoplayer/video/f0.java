package io.bidmachine.media3.exoplayer.video;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public interface f0 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f61230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f0 f61231b;

        public a(@Nullable Handler handler, @Nullable f0 f0Var) {
            this.f61230a = f0Var != null ? (Handler) Assertions.checkNotNull(handler) : null;
            this.f61231b = f0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(String str, long j10, long j11) {
            ((f0) Util.castNonNull(this.f61231b)).onVideoDecoderInitialized(str, j10, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(String str) {
            ((f0) Util.castNonNull(this.f61231b)).onVideoDecoderReleased(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(io.bidmachine.media3.exoplayer.i iVar) {
            iVar.ensureUpdated();
            ((f0) Util.castNonNull(this.f61231b)).onVideoDisabled(iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(int i10, long j10) {
            ((f0) Util.castNonNull(this.f61231b)).onDroppedFrames(i10, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(io.bidmachine.media3.exoplayer.i iVar) {
            ((f0) Util.castNonNull(this.f61231b)).onVideoEnabled(iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(Format format, io.bidmachine.media3.exoplayer.j jVar) {
            ((f0) Util.castNonNull(this.f61231b)).onVideoInputFormatChanged(format, jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(Object obj, long j10) {
            ((f0) Util.castNonNull(this.f61231b)).onRenderedFirstFrame(obj, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(long j10, int i10) {
            ((f0) Util.castNonNull(this.f61231b)).onVideoFrameProcessingOffset(j10, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(Exception exc) {
            ((f0) Util.castNonNull(this.f61231b)).onVideoCodecError(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(VideoSize videoSize) {
            ((f0) Util.castNonNull(this.f61231b)).onVideoSizeChanged(videoSize);
        }

        public void decoderInitialized(final String str, final long j10, final long j11) {
            Handler handler = this.f61230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61204a.k(str, j10, j11);
                    }
                });
            }
        }

        public void decoderReleased(final String str) {
            Handler handler = this.f61230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61434a.l(str);
                    }
                });
            }
        }

        public void disabled(final io.bidmachine.media3.exoplayer.i iVar) {
            iVar.ensureUpdated();
            Handler handler = this.f61230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61223a.m(iVar);
                    }
                });
            }
        }

        public void droppedFrames(final int i10, final long j10) {
            Handler handler = this.f61230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61201a.n(i10, j10);
                    }
                });
            }
        }

        public void enabled(final io.bidmachine.media3.exoplayer.i iVar) {
            Handler handler = this.f61230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61227a.o(iVar);
                    }
                });
            }
        }

        public void inputFormatChanged(final Format format, @Nullable final io.bidmachine.media3.exoplayer.j jVar) {
            Handler handler = this.f61230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61423a.p(format, jVar);
                    }
                });
            }
        }

        public void renderedFirstFrame(final Object obj) {
            if (this.f61230a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f61230a.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61431a.q(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void reportVideoFrameProcessingOffset(final long j10, final int i10) {
            Handler handler = this.f61230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61428a.r(j10, i10);
                    }
                });
            }
        }

        public void videoCodecError(final Exception exc) {
            Handler handler = this.f61230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61426a.s(exc);
                    }
                });
            }
        }

        public void videoSizeChanged(final VideoSize videoSize) {
            Handler handler = this.f61230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61208a.t(videoSize);
                    }
                });
            }
        }
    }

    default void onDroppedFrames(int i10, long j10) {
    }

    default void onRenderedFirstFrame(Object obj, long j10) {
    }

    default void onVideoCodecError(Exception exc) {
    }

    default void onVideoDecoderInitialized(String str, long j10, long j11) {
    }

    default void onVideoDecoderReleased(String str) {
    }

    default void onVideoDisabled(io.bidmachine.media3.exoplayer.i iVar) {
    }

    default void onVideoEnabled(io.bidmachine.media3.exoplayer.i iVar) {
    }

    default void onVideoFrameProcessingOffset(long j10, int i10) {
    }

    default void onVideoInputFormatChanged(Format format, @Nullable io.bidmachine.media3.exoplayer.j jVar) {
    }

    default void onVideoSizeChanged(VideoSize videoSize) {
    }
}
