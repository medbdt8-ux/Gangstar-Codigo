package io.odeeo.internal.i;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class q implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f72556a;

    public q(i iVar) {
        this.f72556a = iVar;
    }

    @Override // io.odeeo.internal.i.i
    public boolean advancePeekPosition(int i10, boolean z10) throws IOException {
        return this.f72556a.advancePeekPosition(i10, z10);
    }

    @Override // io.odeeo.internal.i.i
    public long getLength() {
        return this.f72556a.getLength();
    }

    @Override // io.odeeo.internal.i.i
    public long getPeekPosition() {
        return this.f72556a.getPeekPosition();
    }

    @Override // io.odeeo.internal.i.i
    public long getPosition() {
        return this.f72556a.getPosition();
    }

    @Override // io.odeeo.internal.i.i
    public int peek(byte[] bArr, int i10, int i11) throws IOException {
        return this.f72556a.peek(bArr, i10, i11);
    }

    @Override // io.odeeo.internal.i.i
    public boolean peekFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f72556a.peekFully(bArr, i10, i11, z10);
    }

    @Override // io.odeeo.internal.i.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f72556a.read(bArr, i10, i11);
    }

    @Override // io.odeeo.internal.i.i
    public boolean readFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f72556a.readFully(bArr, i10, i11, z10);
    }

    @Override // io.odeeo.internal.i.i
    public void resetPeekPosition() {
        this.f72556a.resetPeekPosition();
    }

    @Override // io.odeeo.internal.i.i
    public <E extends Throwable> void setRetryPosition(long j10, E e10) throws Throwable {
        this.f72556a.setRetryPosition(j10, e10);
    }

    @Override // io.odeeo.internal.i.i
    public int skip(int i10) throws IOException {
        return this.f72556a.skip(i10);
    }

    @Override // io.odeeo.internal.i.i
    public boolean skipFully(int i10, boolean z10) throws IOException {
        return this.f72556a.skipFully(i10, z10);
    }

    @Override // io.odeeo.internal.i.i
    public void advancePeekPosition(int i10) throws IOException {
        this.f72556a.advancePeekPosition(i10);
    }

    @Override // io.odeeo.internal.i.i
    public void peekFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f72556a.peekFully(bArr, i10, i11);
    }

    @Override // io.odeeo.internal.i.i
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f72556a.readFully(bArr, i10, i11);
    }

    @Override // io.odeeo.internal.i.i
    public void skipFully(int i10) throws IOException {
        this.f72556a.skipFully(i10);
    }
}
