package e8;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f54612a;

    public j(f fVar) {
        this.f54612a = fVar;
    }

    @Override // e8.f
    public boolean advancePeekPosition(int i10, boolean z10) throws IOException {
        return this.f54612a.advancePeekPosition(i10, z10);
    }

    @Override // e8.f
    public long getLength() {
        return this.f54612a.getLength();
    }

    @Override // e8.f
    public long getPeekPosition() {
        return this.f54612a.getPeekPosition();
    }

    @Override // e8.f
    public long getPosition() {
        return this.f54612a.getPosition();
    }

    @Override // e8.f
    public int peek(byte[] bArr, int i10, int i11) throws IOException {
        return this.f54612a.peek(bArr, i10, i11);
    }

    @Override // e8.f
    public boolean peekFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f54612a.peekFully(bArr, i10, i11, z10);
    }

    @Override // e8.f, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f54612a.read(bArr, i10, i11);
    }

    @Override // e8.f
    public boolean readFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f54612a.readFully(bArr, i10, i11, z10);
    }

    @Override // e8.f
    public void resetPeekPosition() {
        this.f54612a.resetPeekPosition();
    }

    @Override // e8.f
    public <E extends Throwable> void setRetryPosition(long j10, E e10) throws Throwable {
        this.f54612a.setRetryPosition(j10, e10);
    }

    @Override // e8.f
    public int skip(int i10) throws IOException {
        return this.f54612a.skip(i10);
    }

    @Override // e8.f
    public boolean skipFully(int i10, boolean z10) throws IOException {
        return this.f54612a.skipFully(i10, z10);
    }

    @Override // e8.f
    public void advancePeekPosition(int i10) throws IOException {
        this.f54612a.advancePeekPosition(i10);
    }

    @Override // e8.f
    public void peekFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f54612a.peekFully(bArr, i10, i11);
    }

    @Override // e8.f
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f54612a.readFully(bArr, i10, i11);
    }

    @Override // e8.f
    public void skipFully(int i10) throws IOException {
        this.f54612a.skipFully(i10);
    }
}
