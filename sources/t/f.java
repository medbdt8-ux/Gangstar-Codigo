package t;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a {
    @Override // t.a
    public int getElementSizeInBytes() {
        return 1;
    }

    @Override // t.a
    public String getTag() {
        return "ByteArrayPool";
    }

    @Override // t.a
    public int getArrayLength(byte[] bArr) {
        return bArr.length;
    }

    @Override // t.a
    public byte[] newArray(int i10) {
        return new byte[i10];
    }
}
