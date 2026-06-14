package io.odeeo.internal.f;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.k0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public interface h {

    public static final class b extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f71690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f71691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.d.t f71692c;

        public b(int i10, int i11, int i12, int i13, io.odeeo.internal.d.t tVar, boolean z10, @Nullable Exception exc) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AudioTrack init failed ");
            sb2.append(i10);
            sb2.append(" ");
            sb2.append("Config(");
            sb2.append(i11);
            sb2.append(", ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(i13);
            sb2.append(")");
            sb2.append(z10 ? " (recoverable)" : "");
            super(sb2.toString(), exc);
            this.f71690a = i10;
            this.f71691b = z10;
            this.f71692c = tVar;
        }
    }

    public interface c {
        default void onAudioSinkError(Exception exc) {
        }

        default void onOffloadBufferEmptying() {
        }

        default void onOffloadBufferFull(long j10) {
        }

        default void onPositionAdvancing(long j10) {
        }

        void onPositionDiscontinuity();

        void onSkipSilenceEnabledChanged(boolean z10);

        void onUnderrun(int i10, long j10, long j11);
    }

    public static final class d extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f71693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f71694b;

        public d(long j10, long j11) {
            super("Unexpected audio track timestamp discontinuity: expected " + j11 + ", got " + j10);
            this.f71693a = j10;
            this.f71694b = j11;
        }
    }

    public static final class e extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f71695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f71696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.d.t f71697c;

        public e(int i10, io.odeeo.internal.d.t tVar, boolean z10) {
            super("AudioTrack write failed: " + i10);
            this.f71696b = z10;
            this.f71695a = i10;
            this.f71697c = tVar;
        }
    }

    void configure(io.odeeo.internal.d.t tVar, int i10, @Nullable int[] iArr) throws a;

    void disableTunneling();

    void enableTunnelingV21();

    void experimentalFlushWithoutAudioTrackRelease();

    void flush();

    long getCurrentPositionUs(boolean z10);

    int getFormatSupport(io.odeeo.internal.d.t tVar);

    k0 getPlaybackParameters();

    boolean getSkipSilenceEnabled();

    boolean handleBuffer(ByteBuffer byteBuffer, long j10, int i10) throws b, e;

    void handleDiscontinuity();

    boolean hasPendingData();

    boolean isEnded();

    void pause();

    void play();

    void playToEndOfStream() throws e;

    void reset();

    void setAudioAttributes(io.odeeo.internal.f.d dVar);

    void setAudioSessionId(int i10);

    void setAuxEffectInfo(k kVar);

    void setListener(c cVar);

    void setPlaybackParameters(k0 k0Var);

    void setSkipSilenceEnabled(boolean z10);

    void setVolume(float f10);

    boolean supportsFormat(io.odeeo.internal.d.t tVar);

    public static final class a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.d.t f71689a;

        public a(Throwable th, io.odeeo.internal.d.t tVar) {
            super(th);
            this.f71689a = tVar;
        }

        public a(String str, io.odeeo.internal.d.t tVar) {
            super(str);
            this.f71689a = tVar;
        }
    }
}
