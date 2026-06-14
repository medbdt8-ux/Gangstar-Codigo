package io.bidmachine.media3.exoplayer.audio;

import android.os.Handler;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.audio.AudioSink;

/* JADX INFO: loaded from: classes9.dex */
public interface o {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f58882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o f58883b;

        public a(@Nullable Handler handler, @Nullable o oVar) {
            this.f58882a = oVar != null ? (Handler) Assertions.checkNotNull(handler) : null;
            this.f58883b = oVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(Exception exc) {
            ((o) Util.castNonNull(this.f58883b)).onAudioCodecError(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(Exception exc) {
            ((o) Util.castNonNull(this.f58883b)).onAudioSinkError(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(AudioSink.a aVar) {
            ((o) Util.castNonNull(this.f58883b)).onAudioTrackInitialized(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(AudioSink.a aVar) {
            ((o) Util.castNonNull(this.f58883b)).onAudioTrackReleased(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(String str, long j10, long j11) {
            ((o) Util.castNonNull(this.f58883b)).onAudioDecoderInitialized(str, j10, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(String str) {
            ((o) Util.castNonNull(this.f58883b)).onAudioDecoderReleased(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(io.bidmachine.media3.exoplayer.i iVar) {
            iVar.ensureUpdated();
            ((o) Util.castNonNull(this.f58883b)).onAudioDisabled(iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(io.bidmachine.media3.exoplayer.i iVar) {
            ((o) Util.castNonNull(this.f58883b)).onAudioEnabled(iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(Format format, io.bidmachine.media3.exoplayer.j jVar) {
            ((o) Util.castNonNull(this.f58883b)).onAudioInputFormatChanged(format, jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(long j10) {
            ((o) Util.castNonNull(this.f58883b)).onAudioPositionAdvancing(j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(boolean z10) {
            ((o) Util.castNonNull(this.f58883b)).onSkipSilenceEnabledChanged(z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(int i10, long j10, long j11) {
            ((o) Util.castNonNull(this.f58883b)).onAudioUnderrun(i10, j10, j11);
        }

        public void audioCodecError(final Exception exc) {
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58870a.m(exc);
                    }
                });
            }
        }

        public void audioSinkError(final Exception exc) {
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58858a.n(exc);
                    }
                });
            }
        }

        public void audioTrackInitialized(final AudioSink.a aVar) {
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58860a.o(aVar);
                    }
                });
            }
        }

        public void audioTrackReleased(final AudioSink.a aVar) {
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58864a.p(aVar);
                    }
                });
            }
        }

        public void decoderInitialized(final String str, final long j10, final long j11) {
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58874a.q(str, j10, j11);
                    }
                });
            }
        }

        public void decoderReleased(final String str) {
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58872a.r(str);
                    }
                });
            }
        }

        public void disabled(final io.bidmachine.media3.exoplayer.i iVar) {
            iVar.ensureUpdated();
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58862a.s(iVar);
                    }
                });
            }
        }

        public void enabled(final io.bidmachine.media3.exoplayer.i iVar) {
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58868a.t(iVar);
                    }
                });
            }
        }

        public void inputFormatChanged(final Format format, @Nullable final io.bidmachine.media3.exoplayer.j jVar) {
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58855a.u(format, jVar);
                    }
                });
            }
        }

        public void positionAdvancing(final long j10) {
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58866a.v(j10);
                    }
                });
            }
        }

        public void skipSilenceEnabledChanged(final boolean z10) {
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58846a.w(z10);
                    }
                });
            }
        }

        public void underrun(final int i10, final long j10, final long j11) {
            Handler handler = this.f58882a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58878a.x(i10, j10, j11);
                    }
                });
            }
        }
    }

    default void onAudioCodecError(Exception exc) {
    }

    default void onAudioDecoderInitialized(String str, long j10, long j11) {
    }

    default void onAudioDecoderReleased(String str) {
    }

    default void onAudioDisabled(io.bidmachine.media3.exoplayer.i iVar) {
    }

    default void onAudioEnabled(io.bidmachine.media3.exoplayer.i iVar) {
    }

    default void onAudioInputFormatChanged(Format format, @Nullable io.bidmachine.media3.exoplayer.j jVar) {
    }

    default void onAudioPositionAdvancing(long j10) {
    }

    default void onAudioSinkError(Exception exc) {
    }

    default void onAudioTrackInitialized(AudioSink.a aVar) {
    }

    default void onAudioTrackReleased(AudioSink.a aVar) {
    }

    default void onAudioUnderrun(int i10, long j10, long j11) {
    }

    default void onSkipSilenceEnabledChanged(boolean z10) {
    }
}
