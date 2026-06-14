package io.odeeo.internal.f;

import io.odeeo.internal.s0.g0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public interface f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f71681a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f71682e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f71683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f71684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f71685c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f71686d;

        public a(int i10, int i11, int i12) {
            this.f71683a = i10;
            this.f71684b = i11;
            this.f71685c = i12;
            this.f71686d = g0.isEncodingLinearPcm(i12) ? g0.getPcmFrameSize(i12, i11) : -1;
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f71683a + ", channelCount=" + this.f71684b + ", encoding=" + this.f71685c + ']';
        }
    }

    public static final class b extends Exception {
        public b(a aVar) {
            super("Unhandled format: " + aVar);
        }
    }

    a configure(a aVar) throws b;

    void flush();

    ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    void queueEndOfStream();

    void queueInput(ByteBuffer byteBuffer);

    void reset();
}
