package x7;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.h;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.source.z;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends h implements Handler.Callback {
    private long A;
    private r B;
    private long C;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a f83248s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final b f83249t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Handler f83250u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final l8.b f83251v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f83252w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private l8.a f83253x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f83254y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f83255z;

    public c(b bVar, @Nullable Looper looper) {
        this(bVar, looper, a.f83247a);
    }

    private void A(r rVar, List list) {
        for (int i10 = 0; i10 < rVar.length(); i10++) {
            Format wrappedMetadataFormat = rVar.get(i10).getWrappedMetadataFormat();
            if (wrappedMetadataFormat == null || !this.f83248s.supportsFormat(wrappedMetadataFormat)) {
                list.add(rVar.get(i10));
            } else {
                l8.a aVarCreateDecoder = this.f83248s.createDecoder(wrappedMetadataFormat);
                byte[] bArr = (byte[]) Assertions.checkNotNull(rVar.get(i10).getWrappedMetadataBytes());
                this.f83251v.clear();
                this.f83251v.ensureSpaceForWrite(bArr.length);
                ((ByteBuffer) Util.castNonNull(this.f83251v.f58454e)).put(bArr);
                this.f83251v.flip();
                r rVarDecode = aVarCreateDecoder.decode(this.f83251v);
                if (rVarDecode != null) {
                    A(rVarDecode, list);
                }
            }
        }
    }

    private long B(long j10) {
        Assertions.checkState(j10 != -9223372036854775807L);
        Assertions.checkState(this.C != -9223372036854775807L);
        return j10 - this.C;
    }

    private void C(r rVar) {
        Handler handler = this.f83250u;
        if (handler != null) {
            handler.obtainMessage(1, rVar).sendToTarget();
        } else {
            D(rVar);
        }
    }

    private void D(r rVar) {
        this.f83249t.onMetadata(rVar);
    }

    private boolean E(long j10) {
        boolean z10;
        r rVar = this.B;
        if (rVar == null || (!this.f83252w && rVar.f57905b > B(j10))) {
            z10 = false;
        } else {
            C(this.B);
            this.B = null;
            z10 = true;
        }
        if (this.f83254y && this.B == null) {
            this.f83255z = true;
        }
        return z10;
    }

    private void F() {
        if (this.f83254y || this.B != null) {
            return;
        }
        this.f83251v.clear();
        i3 i3VarE = e();
        int iX = x(i3VarE, this.f83251v, 0);
        if (iX != -4) {
            if (iX == -5) {
                this.A = ((Format) Assertions.checkNotNull(i3VarE.f59870b)).f57314t;
                return;
            }
            return;
        }
        if (this.f83251v.isEndOfStream()) {
            this.f83254y = true;
            return;
        }
        if (this.f83251v.f58456g >= g()) {
            l8.b bVar = this.f83251v;
            bVar.f79739k = this.A;
            bVar.flip();
            r rVarDecode = ((l8.a) Util.castNonNull(this.f83253x)).decode(this.f83251v);
            if (rVarDecode != null) {
                ArrayList arrayList = new ArrayList(rVarDecode.length());
                A(rVarDecode, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.B = new r(B(this.f83251v.f58456g), arrayList);
            }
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
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        D((r) message.obj);
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isEnded() {
        return this.f83255z;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isReady() {
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void m() {
        this.B = null;
        this.f83253x = null;
        this.C = -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void p(long j10, boolean z10) {
        this.B = null;
        this.f83254y = false;
        this.f83255z = false;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public void render(long j10, long j11) {
        boolean zE = true;
        while (zE) {
            F();
            zE = E(j10);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.RendererCapabilities
    public int supportsFormat(Format format) {
        if (this.f83248s.supportsFormat(format)) {
            return RendererCapabilities.create(format.N == 0 ? 4 : 2);
        }
        return RendererCapabilities.create(0);
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void v(Format[] formatArr, long j10, long j11, z.b bVar) {
        this.f83253x = this.f83248s.createDecoder(formatArr[0]);
        r rVar = this.B;
        if (rVar != null) {
            this.B = rVar.copyWithPresentationTimeUs((rVar.f57905b + this.C) - j11);
        }
        this.C = j11;
    }

    public c(b bVar, @Nullable Looper looper, a aVar) {
        this(bVar, looper, aVar, false);
    }

    public c(b bVar, @Nullable Looper looper, a aVar, boolean z10) {
        super(5);
        this.f83249t = (b) Assertions.checkNotNull(bVar);
        this.f83250u = looper == null ? null : Util.createHandler(looper, this);
        this.f83248s = (a) Assertions.checkNotNull(aVar);
        this.f83252w = z10;
        this.f83251v = new l8.b();
        this.C = -9223372036854775807L;
    }
}
