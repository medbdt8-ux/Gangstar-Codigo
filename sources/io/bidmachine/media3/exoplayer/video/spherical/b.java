package io.bidmachine.media3.exoplayer.video.spherical;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends io.bidmachine.media3.exoplayer.h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final DecoderInputBuffer f61362s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final v f61363t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a f61364u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f61365v;

    public b() {
        super(6);
        this.f61362s = new DecoderInputBuffer(1);
        this.f61363t = new v();
    }

    private float[] A(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f61363t.reset(byteBuffer.array(), byteBuffer.limit());
        this.f61363t.setPosition(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr[i10] = Float.intBitsToFloat(this.f61363t.readLittleEndianInt());
        }
        return fArr;
    }

    private void B() {
        a aVar = this.f61364u;
        if (aVar != null) {
            aVar.onCameraMotionReset();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ void enableMayRenderStartOfStream() {
        super.enableMayRenderStartOfStream();
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ long getDurationToProgressUs(long j10, long j11) {
        return super.getDurationToProgressUs(j10, j11);
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.h4.b
    public void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException {
        if (i10 == 8) {
            this.f61364u = (a) obj;
        } else {
            super.handleMessage(i10, obj);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isReady() {
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void m() {
        B();
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void p(long j10, boolean z10) {
        this.f61365v = Long.MIN_VALUE;
        B();
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public void render(long j10, long j11) {
        while (!hasReadStreamToEnd() && this.f61365v < 100000 + j10) {
            this.f61362s.clear();
            if (x(e(), this.f61362s, 0) != -4 || this.f61362s.isEndOfStream()) {
                return;
            }
            long j12 = this.f61362s.f58456g;
            this.f61365v = j12;
            boolean z10 = j12 < g();
            if (this.f61364u != null && !z10) {
                this.f61362s.flip();
                float[] fArrA = A((ByteBuffer) Util.castNonNull(this.f61362s.f58454e));
                if (fArrA != null) {
                    ((a) Util.castNonNull(this.f61364u)).onCameraMotion(this.f61365v - j(), fArrA);
                }
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.RendererCapabilities
    public int supportsFormat(Format format) {
        return "application/x-camera-motion".equals(format.f57309o) ? RendererCapabilities.create(4) : RendererCapabilities.create(0);
    }
}
