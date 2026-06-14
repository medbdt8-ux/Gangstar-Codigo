package com.google.android.exoplayer2.video.spherical;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends com.google.android.exoplayer2.f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final DecoderInputBuffer f25592o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final q f25593p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f25594q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f25595r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f25596s;

    public b() {
        super(6);
        this.f25592o = new DecoderInputBuffer(1);
        this.f25593p = new q();
    }

    private float[] s(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f25593p.reset(byteBuffer.array(), byteBuffer.limit());
        this.f25593p.setPosition(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr[i10] = Float.intBitsToFloat(this.f25593p.readLittleEndianInt());
        }
        return fArr;
    }

    private void t() {
        a aVar = this.f25595r;
        if (aVar != null) {
            aVar.onCameraMotionReset();
        }
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3, com.google.android.exoplayer2.d3.b
    public void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException {
        if (i10 == 8) {
            this.f25595r = (a) obj;
        } else {
            super.handleMessage(i10, obj);
        }
    }

    @Override // com.google.android.exoplayer2.f
    protected void i() {
        t();
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.f
    protected void k(long j10, boolean z10) {
        this.f25596s = Long.MIN_VALUE;
        t();
    }

    @Override // com.google.android.exoplayer2.f
    protected void o(Format[] formatArr, long j10, long j11) {
        this.f25594q = j11;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public void render(long j10, long j11) {
        while (!hasReadStreamToEnd() && this.f25596s < 100000 + j10) {
            this.f25592o.clear();
            if (p(d(), this.f25592o, 0) != -4 || this.f25592o.isEndOfStream()) {
                return;
            }
            DecoderInputBuffer decoderInputBuffer = this.f25592o;
            this.f25596s = decoderInputBuffer.f21780f;
            if (this.f25595r != null && !decoderInputBuffer.isDecodeOnly()) {
                this.f25592o.flip();
                float[] fArrS = s((ByteBuffer) Util.castNonNull(this.f25592o.f21778c));
                if (fArrS != null) {
                    ((a) Util.castNonNull(this.f25595r)).onCameraMotion(this.f25596s - this.f25594q, fArrS);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public /* bridge */ /* synthetic */ void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.RendererCapabilities
    public int supportsFormat(Format format) {
        return "application/x-camera-motion".equals(format.f21098m) ? RendererCapabilities.create(4) : RendererCapabilities.create(0);
    }
}
