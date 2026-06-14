package io.bidmachine.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.PlaybackParameters;
import java.nio.ByteBuffer;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public interface AudioSink {

    public static final class UnexpectedDiscontinuityException extends Exception {
        public final long actualPresentationTimeUs;
        public final long expectedPresentationTimeUs;

        public UnexpectedDiscontinuityException(long j10, long j11) {
            super("Unexpected audio track timestamp discontinuity: expected " + j11 + ", got " + j10);
            this.actualPresentationTimeUs = j10;
            this.expectedPresentationTimeUs = j11;
        }
    }

    public static final class WriteException extends Exception {
        public final int errorCode;
        public final Format format;
        public final boolean isRecoverable;

        public WriteException(int i10, Format format, boolean z10) {
            super("AudioTrack write failed: " + i10);
            this.isRecoverable = z10;
            this.errorCode = i10;
            this.format = format;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f58733d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f58734e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f58735f;

        public a(int i10, int i11, int i12, boolean z10, boolean z11, int i13) {
            this.f58730a = i10;
            this.f58731b = i11;
            this.f58732c = i12;
            this.f58733d = z10;
            this.f58734e = z11;
            this.f58735f = i13;
        }
    }

    public interface b {
        default void onAudioCapabilitiesChanged() {
        }

        default void onAudioSinkError(Exception exc) {
        }

        default void onAudioTrackInitialized(a aVar) {
        }

        default void onAudioTrackReleased(a aVar) {
        }

        default void onOffloadBufferEmptying() {
        }

        default void onOffloadBufferFull() {
        }

        default void onPositionAdvancing(long j10) {
        }

        void onPositionDiscontinuity();

        default void onSilenceSkipped() {
        }

        void onSkipSilenceEnabledChanged(boolean z10);

        void onUnderrun(int i10, long j10, long j11);
    }

    void configure(Format format, int i10, @Nullable int[] iArr) throws ConfigurationException;

    void disableTunneling();

    void enableTunnelingV21();

    void flush();

    @Nullable
    AudioAttributes getAudioAttributes();

    long getAudioTrackBufferSizeUs();

    long getCurrentPositionUs(boolean z10);

    default io.bidmachine.media3.exoplayer.audio.b getFormatOffloadSupport(Format format) {
        return io.bidmachine.media3.exoplayer.audio.b.f58838d;
    }

    int getFormatSupport(Format format);

    PlaybackParameters getPlaybackParameters();

    boolean getSkipSilenceEnabled();

    boolean handleBuffer(ByteBuffer byteBuffer, long j10, int i10) throws WriteException, InitializationException;

    void handleDiscontinuity();

    boolean hasPendingData();

    boolean isEnded();

    void pause();

    void play();

    void playToEndOfStream() throws WriteException;

    default void release() {
    }

    void reset();

    void setAudioAttributes(AudioAttributes audioAttributes);

    void setAudioSessionId(int i10);

    void setAuxEffectInfo(io.bidmachine.media3.common.d dVar);

    default void setClock(io.bidmachine.media3.common.util.f fVar) {
    }

    void setListener(b bVar);

    @RequiresApi(29)
    default void setOffloadDelayPadding(int i10, int i11) {
    }

    @RequiresApi(29)
    default void setOffloadMode(int i10) {
    }

    default void setOutputStreamOffsetUs(long j10) {
    }

    void setPlaybackParameters(PlaybackParameters playbackParameters);

    @RequiresApi(23)
    default void setPreferredDevice(@Nullable AudioDeviceInfo audioDeviceInfo) {
    }

    void setSkipSilenceEnabled(boolean z10);

    void setVolume(float f10);

    boolean supportsFormat(Format format);

    public static final class ConfigurationException extends Exception {
        public final Format format;

        public ConfigurationException(Throwable th, Format format) {
            super(th);
            this.format = format;
        }

        public ConfigurationException(String str, Format format) {
            super(str);
            this.format = format;
        }
    }

    public static final class InitializationException extends Exception {
        public final int audioTrackState;
        public final Format format;
        public final boolean isRecoverable;

        public InitializationException(String str, int i10, Format format, boolean z10, @Nullable Throwable th) {
            super(str, th);
            this.audioTrackState = i10;
            this.isRecoverable = z10;
            this.format = format;
        }

        public InitializationException(int i10, int i11, int i12, int i13, Format format, boolean z10, @Nullable Exception exc) {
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
            sb2.append(" ");
            sb2.append(format);
            sb2.append(z10 ? " (recoverable)" : "");
            this(sb2.toString(), i10, format, z10, exc);
        }
    }

    default void setPlayerId(@Nullable b2 b2Var) {
    }
}
