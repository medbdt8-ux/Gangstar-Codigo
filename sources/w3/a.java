package w3;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BitMatrix f83050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f83051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f83052c;

    public a(BitMatrix bitMatrix, List<ResultPoint[]> list, int i10) {
        this.f83050a = bitMatrix;
        this.f83051b = list;
        this.f83052c = i10;
    }

    public BitMatrix getBits() {
        return this.f83050a;
    }

    public List<ResultPoint[]> getPoints() {
        return this.f83051b;
    }

    public int getRotation() {
        return this.f83052c;
    }

    public a(BitMatrix bitMatrix, List<ResultPoint[]> list) {
        this(bitMatrix, list, 0);
    }
}
