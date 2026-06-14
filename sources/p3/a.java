package p3;

import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f81518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f81519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f81520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f81521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BitMatrix f81522e;

    public int getCodeWords() {
        return this.f81521d;
    }

    public int getLayers() {
        return this.f81520c;
    }

    public BitMatrix getMatrix() {
        return this.f81522e;
    }

    public int getSize() {
        return this.f81519b;
    }

    public boolean isCompact() {
        return this.f81518a;
    }

    public void setCodeWords(int i10) {
        this.f81521d = i10;
    }

    public void setCompact(boolean z10) {
        this.f81518a = z10;
    }

    public void setLayers(int i10) {
        this.f81520c = i10;
    }

    public void setMatrix(BitMatrix bitMatrix) {
        this.f81522e = bitMatrix;
    }

    public void setSize(int i10) {
        this.f81519b = i10;
    }
}
