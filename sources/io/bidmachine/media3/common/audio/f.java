package io.bidmachine.media3.common.audio;

import androidx.annotation.CallSuper;
import io.bidmachine.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes9.dex */
public abstract class f implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected AudioProcessor.a f57870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AudioProcessor.a f57871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f57872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f57873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f57874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f57875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f57876h;

    public f() {
        ByteBuffer byteBuffer = AudioProcessor.f57801a;
        this.f57874f = byteBuffer;
        this.f57875g = byteBuffer;
        AudioProcessor.a aVar = AudioProcessor.a.f57802e;
        this.f57872d = aVar;
        this.f57873e = aVar;
        this.f57870b = aVar;
        this.f57871c = aVar;
    }

    protected final boolean a() {
        return this.f57875g.hasRemaining();
    }

    protected final ByteBuffer b(int i10) {
        if (this.f57874f.capacity() < i10) {
            this.f57874f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f57874f.clear();
        }
        ByteBuffer byteBuffer = this.f57874f;
        this.f57875g = byteBuffer;
        return byteBuffer;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final AudioProcessor.a configure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        this.f57872d = aVar;
        this.f57873e = onConfigure(aVar);
        return isActive() ? this.f57873e : AudioProcessor.a.f57802e;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final void flush() {
        this.f57875g = AudioProcessor.f57801a;
        this.f57876h = false;
        this.f57870b = this.f57872d;
        this.f57871c = this.f57873e;
        onFlush();
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public /* bridge */ /* synthetic */ long getDurationAfterProcessorApplied(long j10) {
        return super.getDurationAfterProcessorApplied(j10);
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    @CallSuper
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.f57875g;
        this.f57875g = AudioProcessor.f57801a;
        return byteBuffer;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    @CallSuper
    public boolean isActive() {
        return this.f57873e != AudioProcessor.a.f57802e;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    @CallSuper
    public boolean isEnded() {
        return this.f57876h && this.f57875g == AudioProcessor.f57801a;
    }

    protected AudioProcessor.a onConfigure(AudioProcessor.a aVar) {
        return AudioProcessor.a.f57802e;
    }

    protected void onFlush() {
    }

    protected void onQueueEndOfStream() {
    }

    protected void onReset() {
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final void queueEndOfStream() {
        this.f57876h = true;
        onQueueEndOfStream();
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public abstract /* synthetic */ void queueInput(ByteBuffer byteBuffer);

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f57874f = AudioProcessor.f57801a;
        AudioProcessor.a aVar = AudioProcessor.a.f57802e;
        this.f57872d = aVar;
        this.f57873e = aVar;
        this.f57870b = aVar;
        this.f57871c = aVar;
        onReset();
    }
}
