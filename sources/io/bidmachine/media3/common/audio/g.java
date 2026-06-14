package io.bidmachine.media3.common.audio;

import androidx.annotation.FloatRange;
import io.bidmachine.media3.common.audio.AudioProcessor;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f57877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f57878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f57879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f57880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AudioProcessor.a f57881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AudioProcessor.a f57882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioProcessor.a f57883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AudioProcessor.a f57884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f57885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Sonic f57886k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ByteBuffer f57887l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ShortBuffer f57888m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ByteBuffer f57889n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f57890o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f57891p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f57892q;

    public g() {
        this(false);
    }

    private boolean a() {
        return Math.abs(this.f57879d - 1.0f) < 1.0E-4f && Math.abs(this.f57880e - 1.0f) < 1.0E-4f && this.f57882g.f57803a == this.f57881f.f57803a;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public AudioProcessor.a configure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f57805c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        int i10 = this.f57878c;
        if (i10 == -1) {
            i10 = aVar.f57803a;
        }
        this.f57881f = aVar;
        AudioProcessor.a aVar2 = new AudioProcessor.a(i10, aVar.f57804b, 2);
        this.f57882g = aVar2;
        this.f57885j = true;
        return aVar2;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public void flush() {
        if (isActive()) {
            AudioProcessor.a aVar = this.f57881f;
            this.f57883h = aVar;
            AudioProcessor.a aVar2 = this.f57882g;
            this.f57884i = aVar2;
            if (this.f57885j) {
                this.f57886k = new Sonic(aVar.f57803a, aVar.f57804b, this.f57879d, this.f57880e, aVar2.f57803a);
            } else {
                Sonic sonic = this.f57886k;
                if (sonic != null) {
                    sonic.flush();
                }
            }
        }
        this.f57889n = AudioProcessor.f57801a;
        this.f57890o = 0L;
        this.f57891p = 0L;
        this.f57892q = false;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public long getDurationAfterProcessorApplied(long j10) {
        return getPlayoutDuration(j10);
    }

    public long getMediaDuration(long j10) {
        if (this.f57891p < 1024) {
            return (long) (((double) this.f57879d) * j10);
        }
        long pendingInputBytes = this.f57890o - ((long) ((Sonic) Assertions.checkNotNull(this.f57886k)).getPendingInputBytes());
        int i10 = this.f57884i.f57803a;
        int i11 = this.f57883h.f57803a;
        return i10 == i11 ? Util.scaleLargeTimestamp(j10, pendingInputBytes, this.f57891p) : Util.scaleLargeTimestamp(j10, pendingInputBytes * ((long) i10), this.f57891p * ((long) i11));
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public ByteBuffer getOutput() {
        int outputSize;
        Sonic sonic = this.f57886k;
        if (sonic != null && (outputSize = sonic.getOutputSize()) > 0) {
            if (this.f57887l.capacity() < outputSize) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(outputSize).order(ByteOrder.nativeOrder());
                this.f57887l = byteBufferOrder;
                this.f57888m = byteBufferOrder.asShortBuffer();
            } else {
                this.f57887l.clear();
                this.f57888m.clear();
            }
            sonic.getOutput(this.f57888m);
            this.f57891p += (long) outputSize;
            this.f57887l.limit(outputSize);
            this.f57889n = this.f57887l;
        }
        ByteBuffer byteBuffer = this.f57889n;
        this.f57889n = AudioProcessor.f57801a;
        return byteBuffer;
    }

    public long getPlayoutDuration(long j10) {
        if (this.f57891p < 1024) {
            return (long) (j10 / ((double) this.f57879d));
        }
        long pendingInputBytes = this.f57890o - ((long) ((Sonic) Assertions.checkNotNull(this.f57886k)).getPendingInputBytes());
        int i10 = this.f57884i.f57803a;
        int i11 = this.f57883h.f57803a;
        return i10 == i11 ? Util.scaleLargeTimestamp(j10, this.f57891p, pendingInputBytes) : Util.scaleLargeTimestamp(j10, this.f57891p * ((long) i11), pendingInputBytes * ((long) i10));
    }

    public long getProcessedInputBytes() {
        return this.f57890o - ((long) ((Sonic) Assertions.checkNotNull(this.f57886k)).getPendingInputBytes());
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return this.f57882g.f57803a != -1 && (this.f57877b || !a());
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        Sonic sonic;
        return this.f57892q && ((sonic = this.f57886k) == null || sonic.getOutputSize() == 0);
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public void queueEndOfStream() {
        Sonic sonic = this.f57886k;
        if (sonic != null) {
            sonic.queueEndOfStream();
        }
        this.f57892q = true;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            Sonic sonic = (Sonic) Assertions.checkNotNull(this.f57886k);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f57890o += (long) iRemaining;
            sonic.queueInput(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public void reset() {
        this.f57879d = 1.0f;
        this.f57880e = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.f57802e;
        this.f57881f = aVar;
        this.f57882g = aVar;
        this.f57883h = aVar;
        this.f57884i = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f57801a;
        this.f57887l = byteBuffer;
        this.f57888m = byteBuffer.asShortBuffer();
        this.f57889n = byteBuffer;
        this.f57878c = -1;
        this.f57885j = false;
        this.f57886k = null;
        this.f57890o = 0L;
        this.f57891p = 0L;
        this.f57892q = false;
    }

    public void setOutputSampleRateHz(int i10) {
        Assertions.checkArgument(i10 == -1 || i10 > 0);
        this.f57878c = i10;
    }

    public void setPitch(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        Assertions.checkArgument(f10 > 0.0f);
        if (this.f57880e != f10) {
            this.f57880e = f10;
            this.f57885j = true;
        }
    }

    public void setSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        Assertions.checkArgument(f10 > 0.0f);
        if (this.f57879d != f10) {
            this.f57879d = f10;
            this.f57885j = true;
        }
    }

    g(boolean z10) {
        this.f57879d = 1.0f;
        this.f57880e = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.f57802e;
        this.f57881f = aVar;
        this.f57882g = aVar;
        this.f57883h = aVar;
        this.f57884i = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f57801a;
        this.f57887l = byteBuffer;
        this.f57888m = byteBuffer.asShortBuffer();
        this.f57889n = byteBuffer;
        this.f57878c = -1;
        this.f57877b = z10;
    }
}
