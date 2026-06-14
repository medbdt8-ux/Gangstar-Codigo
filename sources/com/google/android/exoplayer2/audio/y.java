package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class y implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f21662c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f21663d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f21664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AudioProcessor.a f21665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AudioProcessor.a f21666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioProcessor.a f21667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f21668i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private x f21669j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ByteBuffer f21670k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ShortBuffer f21671l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f21672m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f21673n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f21674o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f21675p;

    public y() {
        AudioProcessor.a aVar = AudioProcessor.a.f21446e;
        this.f21664e = aVar;
        this.f21665f = aVar;
        this.f21666g = aVar;
        this.f21667h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f21445a;
        this.f21670k = byteBuffer;
        this.f21671l = byteBuffer.asShortBuffer();
        this.f21672m = byteBuffer;
        this.f21661b = -1;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public AudioProcessor.a configure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f21449c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        int i10 = this.f21661b;
        if (i10 == -1) {
            i10 = aVar.f21447a;
        }
        this.f21664e = aVar;
        AudioProcessor.a aVar2 = new AudioProcessor.a(i10, aVar.f21448b, 2);
        this.f21665f = aVar2;
        this.f21668i = true;
        return aVar2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        if (isActive()) {
            AudioProcessor.a aVar = this.f21664e;
            this.f21666g = aVar;
            AudioProcessor.a aVar2 = this.f21665f;
            this.f21667h = aVar2;
            if (this.f21668i) {
                this.f21669j = new x(aVar.f21447a, aVar.f21448b, this.f21662c, this.f21663d, aVar2.f21447a);
            } else {
                x xVar = this.f21669j;
                if (xVar != null) {
                    xVar.flush();
                }
            }
        }
        this.f21672m = AudioProcessor.f21445a;
        this.f21673n = 0L;
        this.f21674o = 0L;
        this.f21675p = false;
    }

    public long getMediaDuration(long j10) {
        if (this.f21674o < 1024) {
            return (long) (((double) this.f21662c) * j10);
        }
        long pendingInputBytes = this.f21673n - ((long) ((x) Assertions.checkNotNull(this.f21669j)).getPendingInputBytes());
        int i10 = this.f21667h.f21447a;
        int i11 = this.f21666g.f21447a;
        return i10 == i11 ? Util.scaleLargeTimestamp(j10, pendingInputBytes, this.f21674o) : Util.scaleLargeTimestamp(j10, pendingInputBytes * ((long) i10), this.f21674o * ((long) i11));
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer getOutput() {
        int outputSize;
        x xVar = this.f21669j;
        if (xVar != null && (outputSize = xVar.getOutputSize()) > 0) {
            if (this.f21670k.capacity() < outputSize) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(outputSize).order(ByteOrder.nativeOrder());
                this.f21670k = byteBufferOrder;
                this.f21671l = byteBufferOrder.asShortBuffer();
            } else {
                this.f21670k.clear();
                this.f21671l.clear();
            }
            xVar.getOutput(this.f21671l);
            this.f21674o += (long) outputSize;
            this.f21670k.limit(outputSize);
            this.f21672m = this.f21670k;
        }
        ByteBuffer byteBuffer = this.f21672m;
        this.f21672m = AudioProcessor.f21445a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f21665f.f21447a != -1 && (Math.abs(this.f21662c - 1.0f) >= 1.0E-4f || Math.abs(this.f21663d - 1.0f) >= 1.0E-4f || this.f21665f.f21447a != this.f21664e.f21447a);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        x xVar;
        return this.f21675p && ((xVar = this.f21669j) == null || xVar.getOutputSize() == 0);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueEndOfStream() {
        x xVar = this.f21669j;
        if (xVar != null) {
            xVar.queueEndOfStream();
        }
        this.f21675p = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            x xVar = (x) Assertions.checkNotNull(this.f21669j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f21673n += (long) iRemaining;
            xVar.queueInput(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        this.f21662c = 1.0f;
        this.f21663d = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.f21446e;
        this.f21664e = aVar;
        this.f21665f = aVar;
        this.f21666g = aVar;
        this.f21667h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f21445a;
        this.f21670k = byteBuffer;
        this.f21671l = byteBuffer.asShortBuffer();
        this.f21672m = byteBuffer;
        this.f21661b = -1;
        this.f21668i = false;
        this.f21669j = null;
        this.f21673n = 0L;
        this.f21674o = 0L;
        this.f21675p = false;
    }

    public void setOutputSampleRateHz(int i10) {
        this.f21661b = i10;
    }

    public void setPitch(float f10) {
        if (this.f21663d != f10) {
            this.f21663d = f10;
            this.f21668i = true;
        }
    }

    public void setSpeed(float f10) {
        if (this.f21662c != f10) {
            this.f21662c = f10;
            this.f21668i = true;
        }
    }
}
