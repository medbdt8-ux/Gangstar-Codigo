package io.bidmachine.media3.common.audio;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public interface AudioProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f57801a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class UnhandledAudioFormatException extends Exception {
        public final a inputAudioFormat;

        public UnhandledAudioFormatException(a aVar) {
            this("Unhandled input format:", aVar);
        }

        public UnhandledAudioFormatException(String str, a aVar) {
            super(str + " " + aVar);
            this.inputAudioFormat = aVar;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f57802e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f57805c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f57806d;

        public a(Format format) {
            this(format.F, format.E, format.G);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f57803a == aVar.f57803a && this.f57804b == aVar.f57804b && this.f57805c == aVar.f57805c;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f57803a), Integer.valueOf(this.f57804b), Integer.valueOf(this.f57805c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f57803a + ", channelCount=" + this.f57804b + ", encoding=" + this.f57805c + ']';
        }

        public a(int i10, int i11, int i12) {
            this.f57803a = i10;
            this.f57804b = i11;
            this.f57805c = i12;
            this.f57806d = Util.isEncodingLinearPcm(i12) ? Util.getPcmFrameSize(i12, i11) : -1;
        }
    }

    a configure(a aVar) throws UnhandledAudioFormatException;

    void flush();

    default long getDurationAfterProcessorApplied(long j10) {
        return j10;
    }

    ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    void queueEndOfStream();

    void queueInput(ByteBuffer byteBuffer);

    void reset();
}
