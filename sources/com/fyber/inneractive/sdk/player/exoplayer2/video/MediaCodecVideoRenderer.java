package com.fyber.inneractive.sdk.player.exoplayer2.video;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.work.WorkRequest;
import com.fyber.inneractive.sdk.player.exoplayer2.decoder.DecoderCounters;
import com.fyber.inneractive.sdk.player.exoplayer2.util.w;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.fyber.inneractive.sdk.player.exoplayer2.video.VideoRendererEventListener;
import com.ironsource.C3411b4;
import com.unity3d.services.core.di.ServiceProvider;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public class MediaCodecVideoRenderer extends com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final int[] f18107q0 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public final h P;
    public final VideoRendererEventListener.EventDispatcher Q;
    public final long R;
    public final int S;
    public final boolean T;
    public com.fyber.inneractive.sdk.player.exoplayer2.o[] U;
    public e V;
    public Surface W;
    public int X;
    public boolean Y;
    public long Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f18108a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f18109b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f18110c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f18111d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f18112e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f18113f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f18114g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f18115h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f18116i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f18117j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f18118k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f18119l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f18120m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f18121n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f18122o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public f f18123p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCodecVideoRenderer(Handler handler, VideoRendererEventListener videoRendererEventListener) {
        super(2, false);
        boolean z10 = false;
        this.R = 5000L;
        this.S = -1;
        this.P = new h();
        this.Q = new VideoRendererEventListener.EventDispatcher(handler, videoRendererEventListener);
        if (z.f18094a <= 22 && "foster".equals(z.f18095b) && "NVIDIA".equals(z.f18096c)) {
            z10 = true;
        }
        this.T = z10;
        this.Z = -9223372036854775807L;
        this.f18113f0 = -1;
        this.f18114g0 = -1;
        this.f18116i0 = -1.0f;
        this.f18112e0 = -1.0f;
        this.X = 1;
        this.f18117j0 = -1;
        this.f18118k0 = -1;
        this.f18120m0 = -1.0f;
        this.f18119l0 = -1;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.o[] oVarArr) {
        this.U = oVarArr;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final int b(com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.d dVar, com.fyber.inneractive.sdk.player.exoplayer2.o oVar) {
        boolean z10;
        int i10;
        int i11;
        String str = oVar.f17725f;
        if (!"video".equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(str))) {
            return 0;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVar2 = oVar.f17728i;
        if (dVar2 != null) {
            z10 = false;
            for (int i12 = 0; i12 < dVar2.f16663c; i12++) {
                z10 |= dVar2.f16661a[i12].f16660e;
            }
        } else {
            z10 = false;
        }
        dVar.getClass();
        com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.a aVarA = com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.j.a(z10, str);
        if (aVarA == null) {
            return 1;
        }
        boolean zA = aVarA.a(oVar.f17722c);
        if (zA && (i10 = oVar.f17729j) > 0 && (i11 = oVar.f17730k) > 0) {
            if (z.f18094a >= 21) {
                zA = aVarA.a(i10, i11, oVar.f17731l);
            } else {
                boolean z11 = i10 * i11 <= com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.j.a();
                if (!z11) {
                    Log.d("MediaCodecVideoRenderer", "FalseCheck [legacyFrameSize, " + oVar.f17729j + "x" + oVar.f17730k + "] [" + z.f18098e + C3411b4.j.f36702e);
                }
                zA = z11;
            }
        }
        return (zA ? 3 : 2) | (aVarA.f17650b ? 8 : 4) | (aVarA.f17651c ? 16 : 0);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c, com.fyber.inneractive.sdk.player.exoplayer2.a
    public final boolean f() {
        if ((this.Y || super.q()) && super.f()) {
            this.Z = -9223372036854775807L;
            return true;
        }
        if (this.Z == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.Z) {
            return true;
        }
        this.Z = -9223372036854775807L;
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void g() {
        this.f18113f0 = -1;
        this.f18114g0 = -1;
        this.f18116i0 = -1.0f;
        this.f18112e0 = -1.0f;
        this.f18117j0 = -1;
        this.f18118k0 = -1;
        this.f18120m0 = -1.0f;
        this.f18119l0 = -1;
        r();
        h hVar = this.P;
        if (hVar.f18146b) {
            hVar.f18145a.f18142b.sendEmptyMessage(2);
        }
        this.f18123p0 = null;
        try {
            this.f17660n = null;
            o();
        } finally {
            this.N.ensureUpdated();
            this.Q.disabled(this.N);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void h() {
        DecoderCounters decoderCounters = new DecoderCounters();
        this.N = decoderCounters;
        int i10 = this.f16506b.f17853a;
        this.f18122o0 = i10;
        this.f18121n0 = i10 != 0;
        this.Q.enabled(decoderCounters);
        h hVar = this.P;
        hVar.f18152h = false;
        if (hVar.f18146b) {
            hVar.f18145a.f18142b.sendEmptyMessage(1);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void i() {
        this.f18109b0 = 0;
        this.f18108a0 = SystemClock.elapsedRealtime();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void j() {
        this.Z = -9223372036854775807L;
        if (this.f18109b0 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.Q.droppedFrames(this.f18109b0, jElapsedRealtime - this.f18108a0);
            this.f18109b0 = 0;
            this.f18108a0 = jElapsedRealtime;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final void m() {
        if (z.f18094a >= 23 || !this.f18121n0 || this.Y) {
            return;
        }
        this.Y = true;
        this.Q.renderedFirstFrame(this.W);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final boolean q() {
        Surface surface;
        return super.q() && (surface = this.W) != null && surface.isValid();
    }

    public final void r() {
        MediaCodec mediaCodec;
        this.Y = false;
        if (z.f18094a < 23 || !this.f18121n0 || (mediaCodec = this.f17661o) == null) {
            return;
        }
        this.f18123p0 = new f(this, mediaCodec);
    }

    public final void s() {
        int i10 = this.f18113f0;
        if (i10 == -1 && this.f18114g0 == -1) {
            return;
        }
        if (this.f18117j0 == i10 && this.f18118k0 == this.f18114g0 && this.f18119l0 == this.f18115h0 && this.f18120m0 == this.f18116i0) {
            return;
        }
        this.Q.videoSizeChanged(i10, this.f18114g0, this.f18115h0, this.f18116i0);
        this.f18117j0 = this.f18113f0;
        this.f18118k0 = this.f18114g0;
        this.f18119l0 = this.f18115h0;
        this.f18120m0 = this.f18116i0;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c, com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void a(boolean z10, long j10) throws com.fyber.inneractive.sdk.player.exoplayer2.d {
        super.a(z10, j10);
        r();
        this.f18110c0 = 0;
        if (z10) {
            this.Z = this.R > 0 ? SystemClock.elapsedRealtime() + this.R : -9223372036854775807L;
        } else {
            this.Z = -9223372036854775807L;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void a(int i10, Object obj) throws com.fyber.inneractive.sdk.player.exoplayer2.d {
        if (i10 != 1) {
            if (i10 == 4) {
                int iIntValue = ((Integer) obj).intValue();
                this.X = iIntValue;
                MediaCodec mediaCodec = this.f17661o;
                if (mediaCodec != null) {
                    mediaCodec.setVideoScalingMode(iIntValue);
                    return;
                }
                return;
            }
            return;
        }
        Surface surface = (Surface) obj;
        if (this.W == surface) {
            if (surface != null) {
                int i11 = this.f18117j0;
                if (i11 != -1 || this.f18118k0 != -1) {
                    this.Q.videoSizeChanged(i11, this.f18118k0, this.f18119l0, this.f18120m0);
                }
                if (this.Y) {
                    this.Q.renderedFirstFrame(this.W);
                    return;
                }
                return;
            }
            return;
        }
        this.W = surface;
        int i12 = this.f16507c;
        if (i12 == 1 || i12 == 2) {
            MediaCodec mediaCodec2 = this.f17661o;
            if (z.f18094a >= 23 && mediaCodec2 != null && surface != null) {
                mediaCodec2.setOutputSurface(surface);
            } else {
                o();
                l();
            }
        }
        if (surface != null) {
            int i13 = this.f18117j0;
            if (i13 != -1 || this.f18118k0 != -1) {
                this.Q.videoSizeChanged(i13, this.f18118k0, this.f18119l0, this.f18120m0);
            }
            r();
            if (i12 == 2) {
                this.Z = this.R > 0 ? SystemClock.elapsedRealtime() + this.R : -9223372036854775807L;
                return;
            }
            return;
        }
        this.f18117j0 = -1;
        this.f18118k0 = -1;
        this.f18120m0 = -1.0f;
        this.f18119l0 = -1;
        r();
    }

    public static boolean b(boolean z10, com.fyber.inneractive.sdk.player.exoplayer2.o oVar, com.fyber.inneractive.sdk.player.exoplayer2.o oVar2) {
        if (!oVar.f17725f.equals(oVar2.f17725f)) {
            return false;
        }
        int i10 = oVar.f17732m;
        if (i10 == -1) {
            i10 = 0;
        }
        int i11 = oVar2.f17732m;
        if (i11 == -1) {
            i11 = 0;
        }
        if (i10 == i11) {
            return z10 || (oVar.f17729j == oVar2.f17729j && oVar.f17730k == oVar2.f17730k);
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.a aVar, MediaCodec mediaCodec, com.fyber.inneractive.sdk.player.exoplayer2.o oVar) {
        e eVar;
        String str;
        Point point;
        int i10;
        com.fyber.inneractive.sdk.player.exoplayer2.o[] oVarArr = this.U;
        int iMax = oVar.f17729j;
        int iMax2 = oVar.f17730k;
        int iMax3 = oVar.f17726g;
        if (iMax3 == -1) {
            iMax3 = a(oVar.f17725f, iMax, iMax2);
        }
        if (oVarArr.length == 1) {
            eVar = new e(iMax, iMax2, iMax3);
        } else {
            boolean z10 = false;
            for (com.fyber.inneractive.sdk.player.exoplayer2.o oVar2 : oVarArr) {
                if (b(aVar.f17650b, oVar, oVar2)) {
                    int i11 = oVar2.f17729j;
                    z10 |= i11 == -1 || oVar2.f17730k == -1;
                    iMax = Math.max(iMax, i11);
                    iMax2 = Math.max(iMax2, oVar2.f17730k);
                    int iA = oVar2.f17726g;
                    if (iA == -1) {
                        iA = a(oVar2.f17725f, oVar2.f17729j, oVar2.f17730k);
                    }
                    iMax3 = Math.max(iMax3, iA);
                }
            }
            if (z10) {
                StringBuilder sb2 = new StringBuilder("Resolutions unknown. Codec max resolution: ");
                sb2.append(iMax);
                String str2 = "x";
                sb2.append("x");
                sb2.append(iMax2);
                Log.w("MediaCodecVideoRenderer", sb2.toString());
                int i12 = oVar.f17730k;
                int i13 = oVar.f17729j;
                boolean z11 = i12 > i13;
                int i14 = z11 ? i12 : i13;
                if (z11) {
                    i12 = i13;
                }
                float f10 = i12 / i14;
                int[] iArr = f18107q0;
                int i15 = 0;
                while (i15 < 9) {
                    int i16 = iArr[i15];
                    int[] iArr2 = iArr;
                    int i17 = (int) (i16 * f10);
                    if (i16 <= i14 || i17 <= i12) {
                        break;
                    }
                    int i18 = i12;
                    float f11 = f10;
                    if (z.f18094a >= 21) {
                        int i19 = z11 ? i17 : i16;
                        if (!z11) {
                            i16 = i17;
                        }
                        point = aVar.a(i19, i16);
                        str = str2;
                        if (aVar.a(point.x, point.y, oVar.f17731l)) {
                            break;
                        }
                        i15++;
                        iArr = iArr2;
                        i12 = i18;
                        f10 = f11;
                        str2 = str;
                    } else {
                        str = str2;
                        int i20 = ((i16 + 15) / 16) * 16;
                        int i21 = ((i17 + 15) / 16) * 16;
                        if (i20 * i21 <= com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.j.a()) {
                            int i22 = z11 ? i21 : i20;
                            if (!z11) {
                                i20 = i21;
                            }
                            point = new Point(i22, i20);
                        } else {
                            i15++;
                            iArr = iArr2;
                            i12 = i18;
                            f10 = f11;
                            str2 = str;
                        }
                    }
                }
                str = str2;
                point = null;
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    iMax3 = Math.max(iMax3, a(oVar.f17725f, iMax, iMax2));
                    Log.w("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + str + iMax2);
                }
            }
            eVar = new e(iMax, iMax2, iMax3);
        }
        this.V = eVar;
        boolean z12 = this.T;
        int i23 = this.f18122o0;
        MediaFormat mediaFormatA = oVar.a();
        mediaFormatA.setInteger("max-width", eVar.f18136a);
        mediaFormatA.setInteger("max-height", eVar.f18137b);
        int i24 = eVar.f18138c;
        if (i24 != -1) {
            mediaFormatA.setInteger("max-input-size", i24);
        }
        if (z12) {
            i10 = 0;
            mediaFormatA.setInteger("auto-frc", 0);
        } else {
            i10 = 0;
        }
        if (i23 != 0) {
            mediaFormatA.setFeatureEnabled("tunneled-playback", true);
            mediaFormatA.setInteger("audio-session-id", i23);
        }
        mediaCodec.configure(mediaFormatA, this.W, (MediaCrypto) null, i10);
        if (z.f18094a < 23 || !this.f18121n0) {
            return;
        }
        this.f18123p0 = new f(this, mediaCodec);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final void a(String str, long j10, long j11) {
        this.Q.decoderInitialized(str, j10, j11);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.o oVar) throws com.fyber.inneractive.sdk.player.exoplayer2.d {
        super.a(oVar);
        this.Q.inputFormatChanged(oVar);
        float f10 = oVar.f17733n;
        if (f10 == -1.0f) {
            f10 = 1.0f;
        }
        this.f18112e0 = f10;
        int i10 = oVar.f17732m;
        if (i10 == -1) {
            i10 = 0;
        }
        this.f18111d0 = i10;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final void a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        if (z10) {
            integer = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            integer = mediaFormat.getInteger("width");
        }
        this.f18113f0 = integer;
        if (z10) {
            integer2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        } else {
            integer2 = mediaFormat.getInteger("height");
        }
        this.f18114g0 = integer2;
        float f10 = this.f18112e0;
        this.f18116i0 = f10;
        if (z.f18094a >= 21) {
            int i10 = this.f18111d0;
            if (i10 == 90 || i10 == 270) {
                int i11 = this.f18113f0;
                this.f18113f0 = integer2;
                this.f18114g0 = i11;
                this.f18116i0 = 1.0f / f10;
            }
        } else {
            this.f18115h0 = this.f18111d0;
        }
        mediaCodec.setVideoScalingMode(this.X);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final boolean a(boolean z10, com.fyber.inneractive.sdk.player.exoplayer2.o oVar, com.fyber.inneractive.sdk.player.exoplayer2.o oVar2) {
        if (b(z10, oVar, oVar2)) {
            int i10 = oVar2.f17729j;
            e eVar = this.V;
            if (i10 <= eVar.f18136a && oVar2.f17730k <= eVar.f18137b && oVar2.f17726g <= eVar.f18138c) {
                return true;
            }
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final boolean a(long j10, long j11, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i10, long j12, boolean z10) {
        long j13;
        long j14;
        long j15;
        if (z10) {
            w.a("skipVideoBuffer");
            mediaCodec.releaseOutputBuffer(i10, false);
            w.a();
            this.N.skippedOutputBufferCount++;
            return true;
        }
        if (!this.Y) {
            if (z.f18094a >= 21) {
                long jNanoTime = System.nanoTime();
                s();
                w.a("releaseOutputBuffer");
                mediaCodec.releaseOutputBuffer(i10, jNanoTime);
                w.a();
                this.N.renderedOutputBufferCount++;
                this.f18110c0 = 0;
                if (!this.Y) {
                    this.Y = true;
                    this.Q.renderedFirstFrame(this.W);
                }
            } else {
                s();
                w.a("releaseOutputBuffer");
                mediaCodec.releaseOutputBuffer(i10, true);
                w.a();
                this.N.renderedOutputBufferCount++;
                this.f18110c0 = 0;
                if (!this.Y) {
                    this.Y = true;
                    this.Q.renderedFirstFrame(this.W);
                }
            }
            return true;
        }
        if (this.f16507c != 2) {
            return false;
        }
        long jElapsedRealtime = (j12 - j10) - ((SystemClock.elapsedRealtime() * 1000) - j11);
        long jNanoTime2 = System.nanoTime();
        long j16 = (jElapsedRealtime * 1000) + jNanoTime2;
        h hVar = this.P;
        long j17 = j12 * 1000;
        if (hVar.f18152h) {
            if (j12 != hVar.f18149e) {
                hVar.f18155k++;
                hVar.f18150f = hVar.f18151g;
            }
            long j18 = hVar.f18155k;
            if (j18 >= 6) {
                long j19 = hVar.f18154j;
                j13 = hVar.f18150f + ((j17 - j19) / j18);
                if (Math.abs((j16 - hVar.f18153i) - (j13 - j19)) > 20000000) {
                    hVar.f18152h = false;
                } else {
                    j14 = (hVar.f18153i + j13) - hVar.f18154j;
                }
            } else {
                if (Math.abs((j16 - hVar.f18153i) - (j17 - hVar.f18154j)) > 20000000) {
                    hVar.f18152h = false;
                }
            }
            j13 = j17;
            j14 = j16;
        } else {
            j13 = j17;
            j14 = j16;
        }
        if (!hVar.f18152h) {
            hVar.f18154j = j17;
            hVar.f18153i = j16;
            hVar.f18155k = 0L;
            hVar.f18152h = true;
        }
        hVar.f18149e = j12;
        hVar.f18151g = j13;
        g gVar = hVar.f18145a;
        if (gVar != null && gVar.f18141a != 0) {
            long j20 = hVar.f18145a.f18141a;
            long j21 = hVar.f18147c;
            long j22 = (((j14 - j20) / j21) * j21) + j20;
            if (j14 <= j22) {
                j15 = j22 - j21;
            } else {
                j15 = j22;
                j22 = j21 + j22;
            }
            if (j22 - j14 >= j14 - j15) {
                j22 = j15;
            }
            j14 = j22 - hVar.f18148d;
        }
        long j23 = (j14 - jNanoTime2) / 1000;
        if (j23 < -30000) {
            w.a("dropVideoBuffer");
            mediaCodec.releaseOutputBuffer(i10, false);
            w.a();
            DecoderCounters decoderCounters = this.N;
            decoderCounters.droppedOutputBufferCount++;
            this.f18109b0++;
            int i11 = this.f18110c0 + 1;
            this.f18110c0 = i11;
            decoderCounters.maxConsecutiveDroppedOutputBufferCount = Math.max(i11, decoderCounters.maxConsecutiveDroppedOutputBufferCount);
            int i12 = this.f18109b0;
            if (i12 != this.S || i12 <= 0) {
                return true;
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.Q.droppedFrames(this.f18109b0, jElapsedRealtime2 - this.f18108a0);
            this.f18109b0 = 0;
            this.f18108a0 = jElapsedRealtime2;
            return true;
        }
        if (z.f18094a >= 21) {
            if (j23 >= ServiceProvider.SCAR_SIGNALS_FETCH_TIMEOUT) {
                return false;
            }
            s();
            w.a("releaseOutputBuffer");
            mediaCodec.releaseOutputBuffer(i10, j14);
            w.a();
            this.N.renderedOutputBufferCount++;
            this.f18110c0 = 0;
            if (!this.Y) {
                this.Y = true;
                this.Q.renderedFirstFrame(this.W);
            }
            return true;
        }
        if (j23 >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            return false;
        }
        if (j23 > 11000) {
            try {
                Thread.sleep((j23 - WorkRequest.MIN_BACKOFF_MILLIS) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        s();
        w.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i10, true);
        w.a();
        this.N.renderedOutputBufferCount++;
        this.f18110c0 = 0;
        if (!this.Y) {
            this.Y = true;
            this.Q.renderedFirstFrame(this.W);
        }
        return true;
    }

    public static int a(String str, int i10, int i11) {
        int i12;
        int i13 = 4;
        if (i10 == -1 || i11 == -1) {
            return -1;
        }
        str.getClass();
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                i12 = i11 * i10;
                i13 = 2;
                break;
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                i12 = i11 * i10;
                break;
            case "video/avc":
                if (!"BRAVIA 4K 2015".equals(z.f18097d)) {
                    i12 = ((i11 + 15) / 16) * ((i10 + 15) / 16) * 256;
                    i13 = 2;
                    break;
                }
                break;
        }
        return -1;
    }
}
