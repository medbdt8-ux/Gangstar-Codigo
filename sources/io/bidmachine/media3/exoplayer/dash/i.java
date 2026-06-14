package io.bidmachine.media3.exoplayer.dash;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.source.w0;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class i implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Format f59109a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f59111c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f59112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s7.e f59113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f59114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f59115h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n8.c f59110b = new n8.c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f59116i = -9223372036854775807L;

    public i(s7.e eVar, Format format, boolean z10) {
        this.f59109a = format;
        this.f59113f = eVar;
        this.f59111c = eVar.f82470b;
        updateEventStream(eVar, z10);
    }

    public String eventStreamId() {
        return this.f59113f.id();
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public boolean isReady() {
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public void maybeThrowError() throws IOException {
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public int readData(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        int i11 = this.f59115h;
        boolean z10 = i11 == this.f59111c.length;
        if (z10 && !this.f59112e) {
            decoderInputBuffer.setFlags(4);
            return -4;
        }
        if ((i10 & 2) != 0 || !this.f59114g) {
            i3Var.f59870b = this.f59109a;
            this.f59114g = true;
            return -5;
        }
        if (z10) {
            return -3;
        }
        if ((i10 & 1) == 0) {
            this.f59115h = i11 + 1;
        }
        if ((i10 & 4) == 0) {
            byte[] bArrEncode = this.f59110b.encode(this.f59113f.f82469a[i11]);
            decoderInputBuffer.ensureSpaceForWrite(bArrEncode.length);
            decoderInputBuffer.f58454e.put(bArrEncode);
        }
        decoderInputBuffer.f58456g = this.f59111c[i11];
        decoderInputBuffer.setFlags(1);
        return -4;
    }

    public void seekToUs(long j10) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.f59111c, j10, true, false);
        this.f59115h = iBinarySearchCeil;
        if (!this.f59112e || iBinarySearchCeil != this.f59111c.length) {
            j10 = -9223372036854775807L;
        }
        this.f59116i = j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public int skipData(long j10) {
        int iMax = Math.max(this.f59115h, Util.binarySearchCeil(this.f59111c, j10, true, false));
        int i10 = iMax - this.f59115h;
        this.f59115h = iMax;
        return i10;
    }

    public void updateEventStream(s7.e eVar, boolean z10) {
        int i10 = this.f59115h;
        long j10 = i10 == 0 ? -9223372036854775807L : this.f59111c[i10 - 1];
        this.f59112e = z10;
        this.f59113f = eVar;
        long[] jArr = eVar.f82470b;
        this.f59111c = jArr;
        long j11 = this.f59116i;
        if (j11 != -9223372036854775807L) {
            seekToUs(j11);
        } else if (j10 != -9223372036854775807L) {
            this.f59115h = Util.binarySearchCeil(jArr, j10, false, false);
        }
    }
}
