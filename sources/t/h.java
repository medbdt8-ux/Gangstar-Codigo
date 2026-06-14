package t;

/* JADX INFO: loaded from: classes.dex */
public final class h implements a {
    @Override // t.a
    public int getElementSizeInBytes() {
        return 4;
    }

    @Override // t.a
    public String getTag() {
        return "IntegerArrayPool";
    }

    @Override // t.a
    public int getArrayLength(int[] iArr) {
        return iArr.length;
    }

    @Override // t.a
    public int[] newArray(int i10) {
        return new int[i10];
    }
}
