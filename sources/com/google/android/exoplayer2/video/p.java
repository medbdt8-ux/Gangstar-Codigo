package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public interface p {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f25529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p f25530b;

        public a(@Nullable Handler handler, @Nullable p pVar) {
            this.f25529a = pVar != null ? (Handler) Assertions.checkNotNull(handler) : null;
            this.f25530b = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(String str, long j10, long j11) {
            ((p) Util.castNonNull(this.f25530b)).onVideoDecoderInitialized(str, j10, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(String str) {
            ((p) Util.castNonNull(this.f25530b)).onVideoDecoderReleased(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(k2.e eVar) {
            eVar.ensureUpdated();
            ((p) Util.castNonNull(this.f25530b)).onVideoDisabled(eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(int i10, long j10) {
            ((p) Util.castNonNull(this.f25530b)).onDroppedFrames(i10, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(k2.e eVar) {
            ((p) Util.castNonNull(this.f25530b)).onVideoEnabled(eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(Format format, k2.g gVar) {
            ((p) Util.castNonNull(this.f25530b)).onVideoInputFormatChanged(format);
            ((p) Util.castNonNull(this.f25530b)).onVideoInputFormatChanged(format, gVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(Object obj, long j10) {
            ((p) Util.castNonNull(this.f25530b)).onRenderedFirstFrame(obj, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(long j10, int i10) {
            ((p) Util.castNonNull(this.f25530b)).onVideoFrameProcessingOffset(j10, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(Exception exc) {
            ((p) Util.castNonNull(this.f25530b)).onVideoCodecError(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(r rVar) {
            ((p) Util.castNonNull(this.f25530b)).onVideoSizeChanged(rVar);
        }

        public void decoderInitialized(final String str, final long j10, final long j11) {
            Handler handler = this.f25529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25517a.k(str, j10, j11);
                    }
                });
            }
        }

        public void decoderReleased(final String str) {
            Handler handler = this.f25529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25511a.l(str);
                    }
                });
            }
        }

        public void disabled(final k2.e eVar) {
            eVar.ensureUpdated();
            Handler handler = this.f25529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25513a.m(eVar);
                    }
                });
            }
        }

        public void droppedFrames(final int i10, final long j10) {
            Handler handler = this.f25529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25505a.n(i10, j10);
                    }
                });
            }
        }

        public void enabled(final k2.e eVar) {
            Handler handler = this.f25529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25521a.o(eVar);
                    }
                });
            }
        }

        public void inputFormatChanged(final Format format, @Nullable final k2.g gVar) {
            Handler handler = this.f25529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25523a.p(format, gVar);
                    }
                });
            }
        }

        public void renderedFirstFrame(final Object obj) {
            if (this.f25529a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f25529a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25508a.q(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void reportVideoFrameProcessingOffset(final long j10, final int i10) {
            Handler handler = this.f25529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25526a.r(j10, i10);
                    }
                });
            }
        }

        public void videoCodecError(final Exception exc) {
            Handler handler = this.f25529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25515a.s(exc);
                    }
                });
            }
        }

        public void videoSizeChanged(final r rVar) {
            Handler handler = this.f25529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25503a.t(rVar);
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

    default void onVideoFrameProcessingOffset(long j10, int i10) {
    }

    @Deprecated
    default void onVideoInputFormatChanged(Format format) {
    }

    default void onVideoSizeChanged(r rVar) {
    }

    default void onVideoInputFormatChanged(Format format, @Nullable k2.g gVar) {
    }

    default void onVideoDisabled(k2.e eVar) {
    }

    default void onVideoEnabled(k2.e eVar) {
    }
}
