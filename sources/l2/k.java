package l2;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class k implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f79710a;

    public k(g gVar) {
        this.f79710a = gVar;
    }

    @Override // l2.g
    public boolean advancePeekPosition(int i10, boolean z10) throws IOException {
        return this.f79710a.advancePeekPosition(i10, z10);
    }

    @Override // l2.g
    public long getLength() {
        return this.f79710a.getLength();
    }

    @Override // l2.g
    public long getPeekPosition() {
        return this.f79710a.getPeekPosition();
    }

    @Override // l2.g
    public long getPosition() {
        return this.f79710a.getPosition();
    }

    @Override // l2.g
    public int peek(byte[] bArr, int i10, int i11) throws IOException {
        return this.f79710a.peek(bArr, i10, i11);
    }

    @Override // l2.g
    public boolean peekFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f79710a.peekFully(bArr, i10, i11, z10);
    }

    @Override // l2.g, f3.d
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f79710a.read(bArr, i10, i11);
    }

    @Override // l2.g
    public boolean readFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f79710a.readFully(bArr, i10, i11, z10);
    }

    @Override // l2.g
    public void resetPeekPosition() {
        this.f79710a.resetPeekPosition();
    }

    @Override // l2.g
    public <E extends Throwable> void setRetryPosition(long j10, E e10) throws Throwable {
        this.f79710a.setRetryPosition(j10, e10);
    }

    @Override // l2.g
    public int skip(int i10) throws IOException {
        return this.f79710a.skip(i10);
    }

    @Override // l2.g
    public boolean skipFully(int i10, boolean z10) throws IOException {
        return this.f79710a.skipFully(i10, z10);
    }

    @Override // l2.g
    public void advancePeekPosition(int i10) throws IOException {
        this.f79710a.advancePeekPosition(i10);
    }

    @Override // l2.g
    public void peekFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f79710a.peekFully(bArr, i10, i11);
    }

    @Override // l2.g
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f79710a.readFully(bArr, i10, i11);
    }

    @Override // l2.g
    public void skipFully(int i10) throws IOException {
        this.f79710a.skipFully(i10);
    }
}
