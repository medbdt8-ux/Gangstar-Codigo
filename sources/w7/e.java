package w7;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.media3.common.PlaybackException;
import androidx.work.WorkRequest;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.TraceUtil;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.h;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.image.ImageDecoderException;
import io.bidmachine.media3.exoplayer.image.ImageOutput;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import w7.c;

/* JADX INFO: loaded from: classes9.dex */
public class e extends h {
    private int A;
    private int B;
    private Format C;
    private c D;
    private DecoderInputBuffer E;
    private ImageOutput F;
    private Bitmap G;
    private boolean H;
    private b I;
    private b J;
    private int K;
    private boolean L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final c.a f83091s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final DecoderInputBuffer f83092t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ArrayDeque f83093u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f83094v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f83095w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f83096x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f83097y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f83098z;

    private static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f83099c = new a(-9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f83100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f83101b;

        public a(long j10, long j11) {
            this.f83100a = j10;
            this.f83101b = j11;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f83102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f83103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f83104c;

        public b(int i10, long j10) {
            this.f83102a = i10;
            this.f83103b = j10;
        }

        public long getPresentationTimeUs() {
            return this.f83103b;
        }

        @Nullable
        public Bitmap getTileBitmap() {
            return this.f83104c;
        }

        public int getTileIndex() {
            return this.f83102a;
        }

        public boolean hasTileBitmap() {
            return this.f83104c != null;
        }

        public void setTileBitmap(Bitmap bitmap) {
            this.f83104c = bitmap;
        }
    }

    public e(c.a aVar, @Nullable ImageOutput imageOutput) {
        super(4);
        this.f83091s = aVar;
        this.F = E(imageOutput);
        this.f83092t = DecoderInputBuffer.newNoDataInstance();
        this.f83096x = a.f83099c;
        this.f83093u = new ArrayDeque();
        this.f83098z = -9223372036854775807L;
        this.f83097y = -9223372036854775807L;
        this.A = 0;
        this.B = 1;
    }

    private boolean A(Format format) {
        int iSupportsFormat = this.f83091s.supportsFormat(format);
        return iSupportsFormat == RendererCapabilities.create(4) || iSupportsFormat == RendererCapabilities.create(3);
    }

    private Bitmap B(int i10) {
        Assertions.checkStateNotNull(this.G);
        int width = this.G.getWidth() / ((Format) Assertions.checkStateNotNull(this.C)).L;
        int height = this.G.getHeight() / ((Format) Assertions.checkStateNotNull(this.C)).M;
        int i11 = this.C.L;
        return Bitmap.createBitmap(this.G, (i10 % i11) * width, (i10 / i11) * height, width, height);
    }

    private boolean C(long j10, long j11) throws ImageDecoderException, ExoPlaybackException {
        if (this.G != null && this.I == null) {
            return false;
        }
        if (this.B == 0 && getState() != 2) {
            return false;
        }
        if (this.G == null) {
            Assertions.checkStateNotNull(this.D);
            d dVarDequeueOutputBuffer = this.D.dequeueOutputBuffer();
            if (dVarDequeueOutputBuffer == null) {
                return false;
            }
            if (((d) Assertions.checkStateNotNull(dVarDequeueOutputBuffer)).isEndOfStream()) {
                if (this.A == 3) {
                    M();
                    Assertions.checkStateNotNull(this.C);
                    I();
                } else {
                    ((d) Assertions.checkStateNotNull(dVarDequeueOutputBuffer)).release();
                    if (this.f83093u.isEmpty()) {
                        this.f83095w = true;
                    }
                }
                return false;
            }
            Assertions.checkStateNotNull(dVarDequeueOutputBuffer.f83090f, "Non-EOS buffer came back from the decoder without bitmap.");
            this.G = dVarDequeueOutputBuffer.f83090f;
            ((d) Assertions.checkStateNotNull(dVarDequeueOutputBuffer)).release();
        }
        if (!this.H || this.G == null || this.I == null) {
            return false;
        }
        Assertions.checkStateNotNull(this.C);
        Format format = this.C;
        int i10 = format.L;
        boolean z10 = ((i10 == 1 && format.M == 1) || i10 == -1 || format.M == -1) ? false : true;
        if (!this.I.hasTileBitmap()) {
            b bVar = this.I;
            bVar.setTileBitmap(z10 ? B(bVar.getTileIndex()) : (Bitmap) Assertions.checkStateNotNull(this.G));
        }
        if (!L(j10, j11, (Bitmap) Assertions.checkStateNotNull(this.I.getTileBitmap()), this.I.getPresentationTimeUs())) {
            return false;
        }
        K(((b) Assertions.checkStateNotNull(this.I)).getPresentationTimeUs());
        this.B = 3;
        if (!z10 || ((b) Assertions.checkStateNotNull(this.I)).getTileIndex() == (((Format) Assertions.checkStateNotNull(this.C)).M * ((Format) Assertions.checkStateNotNull(this.C)).L) - 1) {
            this.G = null;
        }
        this.I = this.J;
        this.J = null;
        return true;
    }

    private boolean D(long j10) throws ImageDecoderException {
        if (this.H && this.I != null) {
            return false;
        }
        i3 i3VarE = e();
        c cVar = this.D;
        if (cVar == null || this.A == 3 || this.f83094v) {
            return false;
        }
        if (this.E == null) {
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) cVar.dequeueInputBuffer();
            this.E = decoderInputBuffer;
            if (decoderInputBuffer == null) {
                return false;
            }
        }
        if (this.A == 2) {
            Assertions.checkStateNotNull(this.E);
            this.E.setFlags(4);
            ((c) Assertions.checkStateNotNull(this.D)).queueInputBuffer(this.E);
            this.E = null;
            this.A = 3;
            return false;
        }
        int iX = x(i3VarE, this.E, 0);
        if (iX == -5) {
            this.C = (Format) Assertions.checkStateNotNull(i3VarE.f59870b);
            this.L = true;
            this.A = 2;
            return true;
        }
        if (iX != -4) {
            if (iX == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.E.flip();
        ByteBuffer byteBuffer = this.E.f58454e;
        boolean z10 = (byteBuffer != null && byteBuffer.remaining() > 0) || ((DecoderInputBuffer) Assertions.checkStateNotNull(this.E)).isEndOfStream();
        if (z10) {
            ((c) Assertions.checkStateNotNull(this.D)).queueInputBuffer((DecoderInputBuffer) Assertions.checkStateNotNull(this.E));
            this.K = 0;
        }
        H(j10, (DecoderInputBuffer) Assertions.checkStateNotNull(this.E));
        if (((DecoderInputBuffer) Assertions.checkStateNotNull(this.E)).isEndOfStream()) {
            this.f83094v = true;
            this.E = null;
            return false;
        }
        this.f83098z = Math.max(this.f83098z, ((DecoderInputBuffer) Assertions.checkStateNotNull(this.E)).f58456g);
        if (z10) {
            this.E = null;
        } else {
            ((DecoderInputBuffer) Assertions.checkStateNotNull(this.E)).clear();
        }
        return !this.H;
    }

    private static ImageOutput E(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.f59882a : imageOutput;
    }

    private boolean F(b bVar) {
        return ((Format) Assertions.checkStateNotNull(this.C)).L == -1 || this.C.M == -1 || bVar.getTileIndex() == (((Format) Assertions.checkStateNotNull(this.C)).M * this.C.L) - 1;
    }

    private void G(int i10) {
        this.B = Math.min(this.B, i10);
    }

    private void H(long j10, DecoderInputBuffer decoderInputBuffer) {
        boolean z10 = true;
        if (decoderInputBuffer.isEndOfStream()) {
            this.H = true;
            return;
        }
        b bVar = new b(this.K, decoderInputBuffer.f58456g);
        this.J = bVar;
        this.K++;
        if (!this.H) {
            long presentationTimeUs = bVar.getPresentationTimeUs();
            boolean z11 = presentationTimeUs - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS <= j10 && j10 <= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS + presentationTimeUs;
            b bVar2 = this.I;
            boolean z12 = bVar2 != null && bVar2.getPresentationTimeUs() <= j10 && j10 < presentationTimeUs;
            boolean zF = F((b) Assertions.checkStateNotNull(this.J));
            if (!z11 && !z12 && !zF) {
                z10 = false;
            }
            this.H = z10;
            if (z12 && !z11) {
                return;
            }
        }
        this.I = this.J;
        this.J = null;
    }

    private boolean I() throws ExoPlaybackException {
        if (!J()) {
            return false;
        }
        if (!this.L) {
            return true;
        }
        if (!A((Format) Assertions.checkNotNull(this.C))) {
            throw a(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.C, PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED);
        }
        c cVar = this.D;
        if (cVar != null) {
            cVar.release();
        }
        this.D = this.f83091s.createImageDecoder();
        this.L = false;
        return true;
    }

    private void K(long j10) {
        this.f83097y = j10;
        while (!this.f83093u.isEmpty() && j10 >= ((a) this.f83093u.peek()).f83100a) {
            this.f83096x = (a) this.f83093u.removeFirst();
        }
    }

    private void M() {
        this.E = null;
        this.A = 0;
        this.f83098z = -9223372036854775807L;
        c cVar = this.D;
        if (cVar != null) {
            cVar.release();
            this.D = null;
        }
    }

    private void N(ImageOutput imageOutput) {
        this.F = E(imageOutput);
    }

    private boolean O() {
        boolean z10 = getState() == 2;
        int i10 = this.B;
        if (i10 == 0) {
            return z10;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    protected boolean J() {
        return true;
    }

    protected boolean L(long j10, long j11, Bitmap bitmap, long j12) {
        long j13 = j12 - j10;
        if (!O() && j13 >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            return false;
        }
        this.F.onImageAvailable(j12 - this.f83096x.f83101b, bitmap);
        return true;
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
        return "ImageRenderer";
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.h4.b
    public void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException {
        if (i10 != 15) {
            super.handleMessage(i10, obj);
        } else {
            N(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isEnded() {
        return this.f83095w;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isReady() {
        int i10 = this.B;
        return i10 == 3 || (i10 == 0 && this.H);
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void m() {
        this.C = null;
        this.f83096x = a.f83099c;
        this.f83093u.clear();
        M();
        this.F.onDisabled();
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void n(boolean z10, boolean z11) {
        this.B = z11 ? 1 : 0;
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void p(long j10, boolean z10) {
        G(1);
        this.f83095w = false;
        this.f83094v = false;
        this.G = null;
        this.I = null;
        this.J = null;
        this.H = false;
        this.E = null;
        c cVar = this.D;
        if (cVar != null) {
            cVar.flush();
        }
        this.f83093u.clear();
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void q() {
        M();
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public void render(long j10, long j11) throws ExoPlaybackException {
        if (this.f83095w) {
            return;
        }
        if (this.C == null) {
            i3 i3VarE = e();
            this.f83092t.clear();
            int iX = x(i3VarE, this.f83092t, 2);
            if (iX != -5) {
                if (iX == -4) {
                    Assertions.checkState(this.f83092t.isEndOfStream());
                    this.f83094v = true;
                    this.f83095w = true;
                    return;
                }
                return;
            }
            this.C = (Format) Assertions.checkStateNotNull(i3VarE.f59870b);
            this.L = true;
        }
        if (this.D != null || I()) {
            try {
                TraceUtil.beginSection("drainAndFeedDecoder");
                while (C(j10, j11)) {
                }
                while (D(j10)) {
                }
                TraceUtil.endSection();
            } catch (ImageDecoderException e10) {
                throw a(e10, null, PlaybackException.ERROR_CODE_DECODING_FAILED);
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void s() {
        M();
        G(1);
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.RendererCapabilities
    public int supportsFormat(Format format) {
        return this.f83091s.supportsFormat(format);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r2 >= r5) goto L14;
     */
    @Override // io.bidmachine.media3.exoplayer.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void v(io.bidmachine.media3.common.Format[] r5, long r6, long r8, io.bidmachine.media3.exoplayer.source.z.b r10) {
        /*
            r4 = this;
            super.v(r5, r6, r8, r10)
            w7.e$a r5 = r4.f83096x
            long r5 = r5.f83101b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L36
            java.util.ArrayDeque r5 = r4.f83093u
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L29
            long r5 = r4.f83098z
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 == 0) goto L36
            long r2 = r4.f83097y
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 == 0) goto L29
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 < 0) goto L29
            goto L36
        L29:
            java.util.ArrayDeque r5 = r4.f83093u
            w7.e$a r6 = new w7.e$a
            long r0 = r4.f83098z
            r6.<init>(r0, r8)
            r5.add(r6)
            goto L3d
        L36:
            w7.e$a r5 = new w7.e$a
            r5.<init>(r0, r8)
            r4.f83096x = r5
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w7.e.v(io.bidmachine.media3.common.Format[], long, long, io.bidmachine.media3.exoplayer.source.z$b):void");
    }
}
