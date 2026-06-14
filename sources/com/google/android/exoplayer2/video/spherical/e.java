package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.x;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
final class e implements com.google.android.exoplayer2.video.d, a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f25613j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SurfaceTexture f25614k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f25617n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f25605a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f25606b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ProjectionRenderer f25607c = new ProjectionRenderer();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FrameRotationQueue f25608e = new FrameRotationQueue();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f25609f = new x();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f25610g = new x();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f25611h = new float[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f25612i = new float[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile int f25615l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f25616m = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(SurfaceTexture surfaceTexture) {
        this.f25605a.set(true);
    }

    private void c(byte[] bArr, int i10, long j10) {
        byte[] bArr2 = this.f25617n;
        int i11 = this.f25616m;
        this.f25617n = bArr;
        if (i10 == -1) {
            i10 = this.f25615l;
        }
        this.f25616m = i10;
        if (i11 == i10 && Arrays.equals(bArr2, this.f25617n)) {
            return;
        }
        byte[] bArr3 = this.f25617n;
        Projection projectionDecode = bArr3 != null ? ProjectionDecoder.decode(bArr3, this.f25616m) : null;
        if (projectionDecode == null || !ProjectionRenderer.isSupported(projectionDecode)) {
            projectionDecode = Projection.createEquirectangular(this.f25616m);
        }
        this.f25610g.add(j10, projectionDecode);
    }

    public void drawFrame(float[] fArr, boolean z10) {
        GLES20.glClear(16384);
        try {
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e10) {
            Log.e("SceneRenderer", "Failed to draw a frame", e10);
        }
        if (this.f25605a.compareAndSet(true, false)) {
            ((SurfaceTexture) Assertions.checkNotNull(this.f25614k)).updateTexImage();
            try {
                GlUtil.checkGlError();
            } catch (GlUtil.GlException e11) {
                Log.e("SceneRenderer", "Failed to draw a frame", e11);
            }
            if (this.f25606b.compareAndSet(true, false)) {
                GlUtil.setToIdentity(this.f25611h);
            }
            long timestamp = this.f25614k.getTimestamp();
            Long l10 = (Long) this.f25609f.poll(timestamp);
            if (l10 != null) {
                this.f25608e.pollRotationMatrix(this.f25611h, l10.longValue());
            }
            Projection projection = (Projection) this.f25610g.pollFloor(timestamp);
            if (projection != null) {
                this.f25607c.setProjection(projection);
            }
        }
        Matrix.multiplyMM(this.f25612i, 0, fArr, 0, this.f25611h, 0);
        this.f25607c.draw(this.f25613j, this.f25612i, z10);
    }

    public SurfaceTexture init() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.checkGlError();
            this.f25607c.init();
            GlUtil.checkGlError();
            this.f25613j = GlUtil.createExternalTexture();
        } catch (GlUtil.GlException e10) {
            Log.e("SceneRenderer", "Failed to initialize the renderer", e10);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f25613j);
        this.f25614k = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.google.android.exoplayer2.video.spherical.d
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f25604a.b(surfaceTexture2);
            }
        });
        return this.f25614k;
    }

    @Override // com.google.android.exoplayer2.video.spherical.a
    public void onCameraMotion(long j10, float[] fArr) {
        this.f25608e.setRotation(j10, fArr);
    }

    @Override // com.google.android.exoplayer2.video.spherical.a
    public void onCameraMotionReset() {
        this.f25609f.clear();
        this.f25608e.reset();
        this.f25606b.set(true);
    }

    @Override // com.google.android.exoplayer2.video.d
    public void onVideoFrameAboutToBeRendered(long j10, long j11, Format format, @Nullable MediaFormat mediaFormat) {
        this.f25609f.add(j11, Long.valueOf(j10));
        c(format.f21108w, format.f21109x, j11);
    }

    public void setDefaultStereoMode(int i10) {
        this.f25615l = i10;
    }

    public void shutdown() {
        this.f25607c.shutdown();
    }
}
