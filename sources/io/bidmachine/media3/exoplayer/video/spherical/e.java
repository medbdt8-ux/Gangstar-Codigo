package io.bidmachine.media3.exoplayer.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.GlUtil;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.a0;
import io.bidmachine.media3.exoplayer.video.s;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
final class e implements s, a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f61382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SurfaceTexture f61383k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f61386n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f61374a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f61375b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ProjectionRenderer f61376c = new ProjectionRenderer();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FrameRotationQueue f61377e = new FrameRotationQueue();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a0 f61378f = new a0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a0 f61379g = new a0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f61380h = new float[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f61381i = new float[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile int f61384l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f61385m = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(SurfaceTexture surfaceTexture) {
        this.f61374a.set(true);
    }

    private void c(byte[] bArr, int i10, long j10) {
        byte[] bArr2 = this.f61386n;
        int i11 = this.f61385m;
        this.f61386n = bArr;
        if (i10 == -1) {
            i10 = this.f61384l;
        }
        this.f61385m = i10;
        if (i11 == i10 && Arrays.equals(bArr2, this.f61386n)) {
            return;
        }
        byte[] bArr3 = this.f61386n;
        Projection projectionDecode = bArr3 != null ? ProjectionDecoder.decode(bArr3, this.f61385m) : null;
        if (projectionDecode == null || !ProjectionRenderer.isSupported(projectionDecode)) {
            projectionDecode = Projection.createEquirectangular(this.f61385m);
        }
        this.f61379g.add(j10, projectionDecode);
    }

    public void drawFrame(float[] fArr, boolean z10) {
        GLES20.glClear(16384);
        try {
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e10) {
            Log.e("SceneRenderer", "Failed to draw a frame", e10);
        }
        if (this.f61374a.compareAndSet(true, false)) {
            ((SurfaceTexture) Assertions.checkNotNull(this.f61383k)).updateTexImage();
            try {
                GlUtil.checkGlError();
            } catch (GlUtil.GlException e11) {
                Log.e("SceneRenderer", "Failed to draw a frame", e11);
            }
            if (this.f61375b.compareAndSet(true, false)) {
                GlUtil.setToIdentity(this.f61380h);
            }
            long timestamp = this.f61383k.getTimestamp();
            Long l10 = (Long) this.f61378f.poll(timestamp);
            if (l10 != null) {
                this.f61377e.pollRotationMatrix(this.f61380h, l10.longValue());
            }
            Projection projection = (Projection) this.f61379g.pollFloor(timestamp);
            if (projection != null) {
                this.f61376c.setProjection(projection);
            }
        }
        Matrix.multiplyMM(this.f61381i, 0, fArr, 0, this.f61380h, 0);
        this.f61376c.draw(this.f61382j, this.f61381i, z10);
    }

    public SurfaceTexture init() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.checkGlError();
            this.f61376c.init();
            GlUtil.checkGlError();
            this.f61382j = GlUtil.createExternalTexture();
        } catch (GlUtil.GlException e10) {
            Log.e("SceneRenderer", "Failed to initialize the renderer", e10);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f61382j);
        this.f61383k = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: io.bidmachine.media3.exoplayer.video.spherical.d
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f61373a.b(surfaceTexture2);
            }
        });
        return this.f61383k;
    }

    @Override // io.bidmachine.media3.exoplayer.video.spherical.a
    public void onCameraMotion(long j10, float[] fArr) {
        this.f61377e.setRotation(j10, fArr);
    }

    @Override // io.bidmachine.media3.exoplayer.video.spherical.a
    public void onCameraMotionReset() {
        this.f61378f.clear();
        this.f61377e.reset();
        this.f61375b.set(true);
    }

    @Override // io.bidmachine.media3.exoplayer.video.s
    public void onVideoFrameAboutToBeRendered(long j10, long j11, Format format, @Nullable MediaFormat mediaFormat) {
        this.f61378f.add(j11, Long.valueOf(j10));
        c(format.A, format.B, j11);
    }

    public void setDefaultStereoMode(int i10) {
        this.f61384l = i10;
    }

    public void shutdown() {
        this.f61376c.shutdown();
    }
}
