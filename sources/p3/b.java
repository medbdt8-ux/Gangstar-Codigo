package p3;

/* JADX INFO: loaded from: classes7.dex */
final class b extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f81523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f81524d;

    b(f fVar, int i10, int i11) {
        super(fVar);
        this.f81523c = i10;
        this.f81524d = i11;
    }

    @Override // p3.f
    public void appendTo(r3.a aVar, byte[] bArr) {
        int i10 = this.f81524d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 == 0 || (i11 == 31 && i10 <= 62)) {
                aVar.appendBits(31, 5);
                if (i10 > 62) {
                    aVar.appendBits(i10 - 31, 16);
                } else if (i11 == 0) {
                    aVar.appendBits(Math.min(i10, 31), 5);
                } else {
                    aVar.appendBits(i10 - 31, 5);
                }
            }
            aVar.appendBits(bArr[this.f81523c + i11], 8);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<");
        sb2.append(this.f81523c);
        sb2.append("::");
        sb2.append((this.f81523c + this.f81524d) - 1);
        sb2.append('>');
        return sb2.toString();
    }
}
