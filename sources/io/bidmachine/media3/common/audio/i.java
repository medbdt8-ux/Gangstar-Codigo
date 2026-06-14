package io.bidmachine.media3.common.audio;

import io.bidmachine.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
class i implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f57893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f57894c;

    public i(Object obj, boolean z10) {
        this.f57893b = obj;
        this.f57894c = new g(z10);
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final AudioProcessor.a configure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        AudioProcessor.a aVarConfigure;
        synchronized (this.f57893b) {
            aVarConfigure = this.f57894c.configure(aVar);
        }
        return aVarConfigure;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final void flush() {
        synchronized (this.f57893b) {
            this.f57894c.flush();
        }
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public long getDurationAfterProcessorApplied(long j10) {
        return getPlayoutDuration(j10);
    }

    public final long getMediaDuration(long j10) {
        long mediaDuration;
        synchronized (this.f57893b) {
            mediaDuration = this.f57894c.getMediaDuration(j10);
        }
        return mediaDuration;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final ByteBuffer getOutput() {
        ByteBuffer output;
        synchronized (this.f57893b) {
            output = this.f57894c.getOutput();
        }
        return output;
    }

    public final long getPlayoutDuration(long j10) {
        long playoutDuration;
        synchronized (this.f57893b) {
            playoutDuration = this.f57894c.getPlayoutDuration(j10);
        }
        return playoutDuration;
    }

    public final long getProcessedInputBytes() {
        long processedInputBytes;
        synchronized (this.f57893b) {
            processedInputBytes = this.f57894c.getProcessedInputBytes();
        }
        return processedInputBytes;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final boolean isActive() {
        boolean zIsActive;
        synchronized (this.f57893b) {
            zIsActive = this.f57894c.isActive();
        }
        return zIsActive;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final boolean isEnded() {
        boolean zIsEnded;
        synchronized (this.f57893b) {
            zIsEnded = this.f57894c.isEnded();
        }
        return zIsEnded;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final void queueEndOfStream() {
        synchronized (this.f57893b) {
            this.f57894c.queueEndOfStream();
        }
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final void queueInput(ByteBuffer byteBuffer) {
        synchronized (this.f57893b) {
            this.f57894c.queueInput(byteBuffer);
        }
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final void reset() {
        synchronized (this.f57893b) {
            this.f57894c.reset();
        }
    }

    public final void setOutputSampleRateHz(int i10) {
        synchronized (this.f57893b) {
            this.f57894c.setOutputSampleRateHz(i10);
        }
    }

    public final void setPitch(float f10) {
        synchronized (this.f57893b) {
            this.f57894c.setPitch(f10);
        }
    }

    public final void setSpeed(float f10) {
        synchronized (this.f57893b) {
            this.f57894c.setSpeed(f10);
        }
    }
}
