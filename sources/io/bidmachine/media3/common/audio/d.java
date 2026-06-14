package io.bidmachine.media3.common.audio;

import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.audio.AudioProcessor;
import io.bidmachine.media3.common.util.Assertions;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableList f57864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f57865b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f57866c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f57867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f57868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f57869f;

    public d(ImmutableList<AudioProcessor> immutableList) {
        this.f57864a = immutableList;
        AudioProcessor.a aVar = AudioProcessor.a.f57802e;
        this.f57867d = aVar;
        this.f57868e = aVar;
        this.f57869f = false;
    }

    private int a() {
        return this.f57866c.length - 1;
    }

    private void b(ByteBuffer byteBuffer) {
        boolean z10;
        for (boolean z11 = true; z11; z11 = z10) {
            z10 = false;
            int i10 = 0;
            while (i10 <= a()) {
                if (!this.f57866c[i10].hasRemaining()) {
                    AudioProcessor audioProcessor = (AudioProcessor) this.f57865b.get(i10);
                    if (!audioProcessor.isEnded()) {
                        ByteBuffer byteBuffer2 = i10 > 0 ? this.f57866c[i10 - 1] : byteBuffer.hasRemaining() ? byteBuffer : AudioProcessor.f57801a;
                        long jRemaining = byteBuffer2.remaining();
                        audioProcessor.queueInput(byteBuffer2);
                        this.f57866c[i10] = audioProcessor.getOutput();
                        z10 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f57866c[i10].hasRemaining();
                    } else if (!this.f57866c[i10].hasRemaining() && i10 < a()) {
                        ((AudioProcessor) this.f57865b.get(i10 + 1)).queueEndOfStream();
                    }
                }
                i10++;
            }
        }
    }

    public AudioProcessor.a configure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.equals(AudioProcessor.a.f57802e)) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        for (int i10 = 0; i10 < this.f57864a.size(); i10++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f57864a.get(i10);
            AudioProcessor.a aVarConfigure = audioProcessor.configure(aVar);
            if (audioProcessor.isActive()) {
                Assertions.checkState(!aVarConfigure.equals(AudioProcessor.a.f57802e));
                aVar = aVarConfigure;
            }
        }
        this.f57868e = aVar;
        return aVar;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f57864a.size() != dVar.f57864a.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f57864a.size(); i10++) {
            if (this.f57864a.get(i10) != dVar.f57864a.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public void flush() {
        this.f57865b.clear();
        this.f57867d = this.f57868e;
        this.f57869f = false;
        for (int i10 = 0; i10 < this.f57864a.size(); i10++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f57864a.get(i10);
            audioProcessor.flush();
            if (audioProcessor.isActive()) {
                this.f57865b.add(audioProcessor);
            }
        }
        this.f57866c = new ByteBuffer[this.f57865b.size()];
        for (int i11 = 0; i11 <= a(); i11++) {
            this.f57866c[i11] = ((AudioProcessor) this.f57865b.get(i11)).getOutput();
        }
    }

    public ByteBuffer getOutput() {
        if (!isOperational()) {
            return AudioProcessor.f57801a;
        }
        ByteBuffer byteBuffer = this.f57866c[a()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        b(AudioProcessor.f57801a);
        return this.f57866c[a()];
    }

    public AudioProcessor.a getOutputAudioFormat() {
        return this.f57867d;
    }

    public int hashCode() {
        return this.f57864a.hashCode();
    }

    public boolean isEnded() {
        return this.f57869f && ((AudioProcessor) this.f57865b.get(a())).isEnded() && !this.f57866c[a()].hasRemaining();
    }

    public boolean isOperational() {
        return !this.f57865b.isEmpty();
    }

    public void queueEndOfStream() {
        if (!isOperational() || this.f57869f) {
            return;
        }
        this.f57869f = true;
        ((AudioProcessor) this.f57865b.get(0)).queueEndOfStream();
    }

    public void queueInput(ByteBuffer byteBuffer) {
        if (!isOperational() || this.f57869f) {
            return;
        }
        b(byteBuffer);
    }

    public void reset() {
        for (int i10 = 0; i10 < this.f57864a.size(); i10++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f57864a.get(i10);
            audioProcessor.flush();
            audioProcessor.reset();
        }
        this.f57866c = new ByteBuffer[0];
        AudioProcessor.a aVar = AudioProcessor.a.f57802e;
        this.f57867d = aVar;
        this.f57868e = aVar;
        this.f57869f = false;
    }
}
