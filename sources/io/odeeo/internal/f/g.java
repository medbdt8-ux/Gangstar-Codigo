package io.odeeo.internal.f;

import android.os.Handler;
import androidx.annotation.Nullable;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public interface g {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Handler f71687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final g f71688b;

        public a(@Nullable Handler handler, @Nullable g gVar) {
            this.f71687a = gVar != null ? (Handler) io.odeeo.internal.s0.a.checkNotNull(handler) : null;
            this.f71688b = gVar;
        }

        public void audioCodecError(final Exception exc) {
            Handler handler = this.f71687a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: db.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54379a.a(exc);
                    }
                });
            }
        }

        public void audioSinkError(final Exception exc) {
            Handler handler = this.f71687a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: db.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54402a.b(exc);
                    }
                });
            }
        }

        public void decoderInitialized(final String str, final long j10, final long j11) {
            Handler handler = this.f71687a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: db.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54396a.a(str, j10, j11);
                    }
                });
            }
        }

        public void decoderReleased(final String str) {
            Handler handler = this.f71687a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: db.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54392a.a(str);
                    }
                });
            }
        }

        public void disabled(final io.odeeo.internal.g.e eVar) {
            eVar.ensureUpdated();
            Handler handler = this.f71687a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: db.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54394a.a(eVar);
                    }
                });
            }
        }

        public void enabled(final io.odeeo.internal.g.e eVar) {
            Handler handler = this.f71687a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: db.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54400a.b(eVar);
                    }
                });
            }
        }

        public void inputFormatChanged(final io.odeeo.internal.d.t tVar, @Nullable final io.odeeo.internal.g.i iVar) {
            Handler handler = this.f71687a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: db.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54385a.a(tVar, iVar);
                    }
                });
            }
        }

        public void positionAdvancing(final long j10) {
            Handler handler = this.f71687a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: db.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54390a.a(j10);
                    }
                });
            }
        }

        public void skipSilenceEnabledChanged(final boolean z10) {
            Handler handler = this.f71687a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: db.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54388a.a(z10);
                    }
                });
            }
        }

        public void underrun(final int i10, final long j10, final long j11) {
            Handler handler = this.f71687a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: db.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54381a.a(i10, j10, j11);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String str, long j10, long j11) {
            ((g) g0.castNonNull(this.f71688b)).onAudioDecoderInitialized(str, j10, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(io.odeeo.internal.g.e eVar) {
            ((g) g0.castNonNull(this.f71688b)).onAudioEnabled(eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Exception exc) {
            ((g) g0.castNonNull(this.f71688b)).onAudioSinkError(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(io.odeeo.internal.d.t tVar, io.odeeo.internal.g.i iVar) {
            ((g) g0.castNonNull(this.f71688b)).onAudioInputFormatChanged(tVar);
            ((g) g0.castNonNull(this.f71688b)).onAudioInputFormatChanged(tVar, iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(long j10) {
            ((g) g0.castNonNull(this.f71688b)).onAudioPositionAdvancing(j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i10, long j10, long j11) {
            ((g) g0.castNonNull(this.f71688b)).onAudioUnderrun(i10, j10, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String str) {
            ((g) g0.castNonNull(this.f71688b)).onAudioDecoderReleased(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(io.odeeo.internal.g.e eVar) {
            eVar.ensureUpdated();
            ((g) g0.castNonNull(this.f71688b)).onAudioDisabled(eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(boolean z10) {
            ((g) g0.castNonNull(this.f71688b)).onSkipSilenceEnabledChanged(z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Exception exc) {
            ((g) g0.castNonNull(this.f71688b)).onAudioCodecError(exc);
        }
    }

    default void onAudioCodecError(Exception exc) {
    }

    default void onAudioDecoderInitialized(String str, long j10, long j11) {
    }

    default void onAudioDecoderReleased(String str) {
    }

    default void onAudioDisabled(io.odeeo.internal.g.e eVar) {
    }

    default void onAudioEnabled(io.odeeo.internal.g.e eVar) {
    }

    @Deprecated
    default void onAudioInputFormatChanged(io.odeeo.internal.d.t tVar) {
    }

    default void onAudioPositionAdvancing(long j10) {
    }

    default void onAudioSinkError(Exception exc) {
    }

    default void onAudioUnderrun(int i10, long j10, long j11) {
    }

    default void onSkipSilenceEnabledChanged(boolean z10) {
    }

    default void onAudioInputFormatChanged(io.odeeo.internal.d.t tVar, @Nullable io.odeeo.internal.g.i iVar) {
    }
}
