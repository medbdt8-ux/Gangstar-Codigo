package o3;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import r3.d;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f80094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f80095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f80096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f80097f;

    public a(BitMatrix bitMatrix, ResultPoint[] resultPointArr, boolean z10, int i10, int i11) {
        this(bitMatrix, resultPointArr, z10, i10, i11, 0);
    }

    public int getErrorsCorrected() {
        return this.f80097f;
    }

    public int getNbDatablocks() {
        return this.f80095d;
    }

    public int getNbLayers() {
        return this.f80096e;
    }

    public boolean isCompact() {
        return this.f80094c;
    }

    public a(BitMatrix bitMatrix, ResultPoint[] resultPointArr, boolean z10, int i10, int i11, int i12) {
        super(bitMatrix, resultPointArr);
        this.f80094c = z10;
        this.f80095d = i10;
        this.f80096e = i11;
        this.f80097f = i12;
    }
}
