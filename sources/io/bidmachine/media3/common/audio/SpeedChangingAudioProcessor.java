package io.bidmachine.media3.common.audio;

import androidx.annotation.IntRange;
import io.bidmachine.media3.common.audio.AudioProcessor;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.SpeedProviderUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.b0;
import io.bidmachine.media3.common.util.q;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes9.dex */
public final class SpeedChangingAudioProcessor implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f57836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f57837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f57838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Queue f57839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f57840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f57841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f57842h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AudioProcessor.a f57843i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AudioProcessor.a f57844j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AudioProcessor.a f57845k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f57846l;

    public SpeedChangingAudioProcessor(h hVar) {
        AudioProcessor.a aVar = AudioProcessor.a.f57802e;
        this.f57844j = aVar;
        this.f57845k = aVar;
        this.f57843i = aVar;
        Object obj = new Object();
        this.f57836b = obj;
        this.f57837c = new i(obj, true);
        this.f57838d = new q();
        this.f57839e = new ArrayDeque();
        d(true);
    }

    private static long a(h hVar, int i10, long j10) {
        return Util.sampleCountToDurationUs(getSampleCountAfterProcessorApplied(hVar, i10, Util.scaleLargeValue(j10, i10, 1000000L, RoundingMode.HALF_EVEN)), i10);
    }

    static long b(h hVar, int i10, long j10) {
        Assertions.checkArgument(i10 > 0);
        Assertions.checkArgument(j10 >= 0);
        long j11 = j10;
        long j12 = 0;
        while (j11 > 0) {
            long nextSpeedChangeSamplePosition = SpeedProviderUtil.getNextSpeedChangeSamplePosition(hVar, j12, i10);
            float sampleAlignedSpeed = SpeedProviderUtil.getSampleAlignedSpeed(hVar, j12, i10);
            long expectedFrameCountAfterProcessorApplied = Sonic.getExpectedFrameCountAfterProcessorApplied(i10, i10, sampleAlignedSpeed, sampleAlignedSpeed, nextSpeedChangeSamplePosition - j12);
            if (nextSpeedChangeSamplePosition == -1 || expectedFrameCountAfterProcessorApplied > j11) {
                j12 += Sonic.j(i10, i10, sampleAlignedSpeed, sampleAlignedSpeed, j11);
                j11 = 0;
            } else {
                j11 -= expectedFrameCountAfterProcessorApplied;
                j12 = nextSpeedChangeSamplePosition;
            }
        }
        return j12;
    }

    private void c() {
        synchronized (this.f57836b) {
            try {
                if (this.f57843i.f57803a == -1) {
                    return;
                }
                if (this.f57839e.isEmpty()) {
                    return;
                }
                long jRemove = this.f57838d.remove();
                coil.intercept.a.a(this.f57839e.remove());
                a(null, this.f57843i.f57803a, jRemove);
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void d(boolean z10) {
        if (z10) {
            this.f57840f = 1.0f;
        }
        this.f57841g = 0L;
        this.f57842h = false;
    }

    private void e(float f10) {
        if (f10 != this.f57840f) {
            this.f57840f = f10;
            this.f57837c.setSpeed(f10);
            this.f57837c.setPitch(f10);
            this.f57837c.flush();
            this.f57842h = false;
        }
    }

    public static long getSampleCountAfterProcessorApplied(h hVar, @IntRange(from = 1) int i10, @IntRange(from = 0) long j10) {
        Assertions.checkArgument(hVar != null);
        Assertions.checkArgument(i10 > 0);
        long j11 = 0;
        Assertions.checkArgument(j10 >= 0);
        long expectedFrameCountAfterProcessorApplied = 0;
        while (j11 < j10) {
            long nextSpeedChangeSamplePosition = SpeedProviderUtil.getNextSpeedChangeSamplePosition(hVar, j11, i10);
            if (nextSpeedChangeSamplePosition == -1 || nextSpeedChangeSamplePosition > j10) {
                nextSpeedChangeSamplePosition = j10;
            }
            float sampleAlignedSpeed = SpeedProviderUtil.getSampleAlignedSpeed(hVar, j11, i10);
            expectedFrameCountAfterProcessorApplied += Sonic.getExpectedFrameCountAfterProcessorApplied(i10, i10, sampleAlignedSpeed, sampleAlignedSpeed, nextSpeedChangeSamplePosition - j11);
            j11 = nextSpeedChangeSamplePosition;
        }
        return expectedFrameCountAfterProcessorApplied;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public AudioProcessor.a configure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        this.f57844j = aVar;
        AudioProcessor.a aVarConfigure = this.f57837c.configure(aVar);
        this.f57845k = aVarConfigure;
        return aVarConfigure;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public void flush() {
        this.f57846l = false;
        d(false);
        synchronized (this.f57836b) {
            this.f57843i = this.f57844j;
            this.f57837c.flush();
            c();
        }
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public long getDurationAfterProcessorApplied(long j10) {
        return SpeedProviderUtil.getDurationAfterSpeedProviderApplied(null, j10);
    }

    public long getMediaDurationUs(long j10) {
        int i10;
        synchronized (this.f57836b) {
            i10 = this.f57843i.f57803a;
        }
        return i10 == -1 ? j10 : Util.sampleCountToDurationUs(b(null, i10, Util.scaleLargeValue(j10, i10, 1000000L, RoundingMode.HALF_EVEN)), i10);
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public ByteBuffer getOutput() {
        return this.f57837c.getOutput();
    }

    public void getSpeedAdjustedTimeAsync(long j10, b0 b0Var) {
        synchronized (this.f57836b) {
            try {
                int i10 = this.f57843i.f57803a;
                if (i10 != -1) {
                    b0Var.a(a(null, i10, j10));
                } else {
                    this.f57838d.add(j10);
                    this.f57839e.add(b0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return !this.f57845k.equals(AudioProcessor.a.f57802e);
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        return this.f57846l && this.f57837c.isEnded();
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public void queueEndOfStream() {
        this.f57846l = true;
        if (this.f57842h) {
            return;
        }
        this.f57837c.queueEndOfStream();
        this.f57842h = true;
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        AudioProcessor.a aVar;
        int i10;
        synchronized (this.f57836b) {
            aVar = this.f57843i;
        }
        float sampleAlignedSpeed = SpeedProviderUtil.getSampleAlignedSpeed(null, this.f57841g, aVar.f57803a);
        long nextSpeedChangeSamplePosition = SpeedProviderUtil.getNextSpeedChangeSamplePosition(null, this.f57841g, aVar.f57803a);
        e(sampleAlignedSpeed);
        int iLimit = byteBuffer.limit();
        if (nextSpeedChangeSamplePosition != -1) {
            i10 = (int) ((nextSpeedChangeSamplePosition - this.f57841g) * ((long) aVar.f57806d));
            byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + i10));
        } else {
            i10 = -1;
        }
        long jPosition = byteBuffer.position();
        this.f57837c.queueInput(byteBuffer);
        if (i10 != -1 && ((long) byteBuffer.position()) - jPosition == i10) {
            this.f57837c.queueEndOfStream();
            this.f57842h = true;
        }
        long jPosition2 = ((long) byteBuffer.position()) - jPosition;
        Assertions.checkState(jPosition2 % ((long) aVar.f57806d) == 0, "A frame was not queued completely.");
        this.f57841g += jPosition2 / ((long) aVar.f57806d);
        byteBuffer.limit(iLimit);
    }

    @Override // io.bidmachine.media3.common.audio.AudioProcessor
    public void reset() {
        flush();
        AudioProcessor.a aVar = AudioProcessor.a.f57802e;
        this.f57844j = aVar;
        this.f57845k = aVar;
        synchronized (this.f57836b) {
            this.f57843i = aVar;
            this.f57838d.clear();
            this.f57839e.clear();
        }
        d(true);
        this.f57837c.reset();
    }
}
