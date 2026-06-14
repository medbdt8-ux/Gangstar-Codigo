package com.google.android.exoplayer2.audio;

import androidx.annotation.CallSuper;
import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public abstract class q implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected AudioProcessor.a f21603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AudioProcessor.a f21604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f21605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f21606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f21607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f21608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f21609h;

    public q() {
        ByteBuffer byteBuffer = AudioProcessor.f21445a;
        this.f21607f = byteBuffer;
        this.f21608g = byteBuffer;
        AudioProcessor.a aVar = AudioProcessor.a.f21446e;
        this.f21605d = aVar;
        this.f21606e = aVar;
        this.f21603b = aVar;
        this.f21604c = aVar;
    }

    protected final boolean a() {
        return this.f21608g.hasRemaining();
    }

    protected void b() {
    }

    protected void c() {
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final AudioProcessor.a configure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        this.f21605d = aVar;
        this.f21606e = onConfigure(aVar);
        return isActive() ? this.f21606e : AudioProcessor.a.f21446e;
    }

    protected void d() {
    }

    protected final ByteBuffer e(int i10) {
        if (this.f21607f.capacity() < i10) {
            this.f21607f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f21607f.clear();
        }
        ByteBuffer byteBuffer = this.f21607f;
        this.f21608g = byteBuffer;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void flush() {
        this.f21608g = AudioProcessor.f21445a;
        this.f21609h = false;
        this.f21603b = this.f21605d;
        this.f21604c = this.f21606e;
        b();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    @CallSuper
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.f21608g;
        this.f21608g = AudioProcessor.f21445a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f21606e != AudioProcessor.a.f21446e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    @CallSuper
    public boolean isEnded() {
        return this.f21609h && this.f21608g == AudioProcessor.f21445a;
    }

    protected AudioProcessor.a onConfigure(AudioProcessor.a aVar) {
        return AudioProcessor.a.f21446e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void queueEndOfStream() {
        this.f21609h = true;
        c();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public abstract /* synthetic */ void queueInput(ByteBuffer byteBuffer);

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f21607f = AudioProcessor.f21445a;
        AudioProcessor.a aVar = AudioProcessor.a.f21446e;
        this.f21605d = aVar;
        this.f21606e = aVar;
        this.f21603b = aVar;
        this.f21604c = aVar;
        d();
    }
}
