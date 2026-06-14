package p3;

/* JADX INFO: loaded from: classes7.dex */
final class d extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f81532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f81533d;

    d(f fVar, int i10, int i11) {
        super(fVar);
        this.f81532c = (short) i10;
        this.f81533d = (short) i11;
    }

    @Override // p3.f
    void appendTo(r3.a aVar, byte[] bArr) {
        aVar.appendBits(this.f81532c, this.f81533d);
    }

    public String toString() {
        short s10 = this.f81532c;
        short s11 = this.f81533d;
        return '<' + Integer.toBinaryString((s10 & ((1 << s11) - 1)) | (1 << s11) | (1 << this.f81533d)).substring(1) + '>';
    }
}
