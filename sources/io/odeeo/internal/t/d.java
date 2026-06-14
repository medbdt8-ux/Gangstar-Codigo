package io.odeeo.internal.t;

import androidx.annotation.IntRange;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class d extends io.odeeo.internal.g.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f75042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f75043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f75044k;

    public d() {
        super(2);
        this.f75044k = 32;
    }

    public final boolean a(io.odeeo.internal.g.g gVar) {
        ByteBuffer byteBuffer;
        if (!hasSamples()) {
            return true;
        }
        if (this.f75043j >= this.f75044k || gVar.isDecodeOnly() != isDecodeOnly()) {
            return false;
        }
        ByteBuffer byteBuffer2 = gVar.f72046c;
        return byteBuffer2 == null || (byteBuffer = this.f72046c) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public boolean append(io.odeeo.internal.g.g gVar) {
        io.odeeo.internal.s0.a.checkArgument(!gVar.isEncrypted());
        io.odeeo.internal.s0.a.checkArgument(!gVar.hasSupplementalData());
        io.odeeo.internal.s0.a.checkArgument(!gVar.isEndOfStream());
        if (!a(gVar)) {
            return false;
        }
        int i10 = this.f75043j;
        this.f75043j = i10 + 1;
        if (i10 == 0) {
            this.f72048e = gVar.f72048e;
            if (gVar.isKeyFrame()) {
                setFlags(1);
            }
        }
        if (gVar.isDecodeOnly()) {
            setFlags(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = gVar.f72046c;
        if (byteBuffer != null) {
            ensureSpaceForWrite(byteBuffer.remaining());
            this.f72046c.put(byteBuffer);
        }
        this.f75042i = gVar.f72048e;
        return true;
    }

    @Override // io.odeeo.internal.g.g, io.odeeo.internal.g.a
    public void clear() {
        super.clear();
        this.f75043j = 0;
    }

    public long getFirstSampleTimeUs() {
        return this.f72048e;
    }

    public long getLastSampleTimeUs() {
        return this.f75042i;
    }

    public int getSampleCount() {
        return this.f75043j;
    }

    public boolean hasSamples() {
        return this.f75043j > 0;
    }

    public void setMaxSampleCount(@IntRange(from = 1) int i10) {
        io.odeeo.internal.s0.a.checkArgument(i10 > 0);
        this.f75044k = i10;
    }
}
