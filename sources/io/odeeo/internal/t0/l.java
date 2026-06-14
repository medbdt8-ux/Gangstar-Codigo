package io.odeeo.internal.t0;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public interface l {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Handler f75230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final l f75231b;

        public a(@Nullable Handler handler, @Nullable l lVar) {
            this.f75230a = lVar != null ? (Handler) io.odeeo.internal.s0.a.checkNotNull(handler) : null;
            this.f75231b = lVar;
        }

        public void decoderInitialized(final String str, final long j10, final long j11) {
            Handler handler = this.f75230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bc.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4966a.a(str, j10, j11);
                    }
                });
            }
        }

        public void decoderReleased(final String str) {
            Handler handler = this.f75230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bc.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4988a.a(str);
                    }
                });
            }
        }

        public void disabled(final io.odeeo.internal.g.e eVar) {
            eVar.ensureUpdated();
            Handler handler = this.f75230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bc.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4984a.a(eVar);
                    }
                });
            }
        }

        public void droppedFrames(final int i10, final long j10) {
            Handler handler = this.f75230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bc.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4981a.a(i10, j10);
                    }
                });
            }
        }

        public void enabled(final io.odeeo.internal.g.e eVar) {
            Handler handler = this.f75230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bc.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4979a.b(eVar);
                    }
                });
            }
        }

        public void inputFormatChanged(final t tVar, @Nullable final io.odeeo.internal.g.i iVar) {
            Handler handler = this.f75230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bc.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4976a.a(tVar, iVar);
                    }
                });
            }
        }

        public void renderedFirstFrame(final Object obj) {
            if (this.f75230a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f75230a.post(new Runnable() { // from class: bc.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4973a.a(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void reportVideoFrameProcessingOffset(final long j10, final int i10) {
            Handler handler = this.f75230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bc.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4970a.a(j10, i10);
                    }
                });
            }
        }

        public void videoCodecError(final Exception exc) {
            Handler handler = this.f75230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bc.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4964a.a(exc);
                    }
                });
            }
        }

        public void videoSizeChanged(final m mVar) {
            Handler handler = this.f75230a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bc.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4986a.a(mVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String str, long j10, long j11) {
            ((l) g0.castNonNull(this.f75231b)).onVideoDecoderInitialized(str, j10, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(io.odeeo.internal.g.e eVar) {
            ((l) g0.castNonNull(this.f75231b)).onVideoEnabled(eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(t tVar, io.odeeo.internal.g.i iVar) {
            ((l) g0.castNonNull(this.f75231b)).onVideoInputFormatChanged(tVar);
            ((l) g0.castNonNull(this.f75231b)).onVideoInputFormatChanged(tVar, iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i10, long j10) {
            ((l) g0.castNonNull(this.f75231b)).onDroppedFrames(i10, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(long j10, int i10) {
            ((l) g0.castNonNull(this.f75231b)).onVideoFrameProcessingOffset(j10, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(m mVar) {
            ((l) g0.castNonNull(this.f75231b)).onVideoSizeChanged(mVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Object obj, long j10) {
            ((l) g0.castNonNull(this.f75231b)).onRenderedFirstFrame(obj, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String str) {
            ((l) g0.castNonNull(this.f75231b)).onVideoDecoderReleased(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(io.odeeo.internal.g.e eVar) {
            eVar.ensureUpdated();
            ((l) g0.castNonNull(this.f75231b)).onVideoDisabled(eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Exception exc) {
            ((l) g0.castNonNull(this.f75231b)).onVideoCodecError(exc);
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

    default void onVideoDisabled(io.odeeo.internal.g.e eVar) {
    }

    default void onVideoEnabled(io.odeeo.internal.g.e eVar) {
    }

    default void onVideoFrameProcessingOffset(long j10, int i10) {
    }

    @Deprecated
    default void onVideoInputFormatChanged(t tVar) {
    }

    default void onVideoSizeChanged(m mVar) {
    }

    default void onVideoInputFormatChanged(t tVar, @Nullable io.odeeo.internal.g.i iVar) {
    }
}
