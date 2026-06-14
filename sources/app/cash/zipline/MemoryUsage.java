package app.cash.zipline;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class MemoryUsage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f4630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f4631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f4632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f4633i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f4634j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f4635k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f4636l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f4637m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f4638n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f4639o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f4640p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f4641q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f4642r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f4643s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f4644t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f4645u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f4646v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f4647w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f4648x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final long f4649y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final long f4650z;

    public MemoryUsage(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35) {
        this.f4625a = j10;
        this.f4626b = j11;
        this.f4627c = j12;
        this.f4628d = j13;
        this.f4629e = j14;
        this.f4630f = j15;
        this.f4631g = j16;
        this.f4632h = j17;
        this.f4633i = j18;
        this.f4634j = j19;
        this.f4635k = j20;
        this.f4636l = j21;
        this.f4637m = j22;
        this.f4638n = j23;
        this.f4639o = j24;
        this.f4640p = j25;
        this.f4641q = j26;
        this.f4642r = j27;
        this.f4643s = j28;
        this.f4644t = j29;
        this.f4645u = j30;
        this.f4646v = j31;
        this.f4647w = j32;
        this.f4648x = j33;
        this.f4649y = j34;
        this.f4650z = j35;
    }

    public final long component1() {
        return this.f4625a;
    }

    public final long component10() {
        return this.f4634j;
    }

    public final long component11() {
        return this.f4635k;
    }

    public final long component12() {
        return this.f4636l;
    }

    public final long component13() {
        return this.f4637m;
    }

    public final long component14() {
        return this.f4638n;
    }

    public final long component15() {
        return this.f4639o;
    }

    public final long component16() {
        return this.f4640p;
    }

    public final long component17() {
        return this.f4641q;
    }

    public final long component18() {
        return this.f4642r;
    }

    public final long component19() {
        return this.f4643s;
    }

    public final long component2() {
        return this.f4626b;
    }

    public final long component20() {
        return this.f4644t;
    }

    public final long component21() {
        return this.f4645u;
    }

    public final long component22() {
        return this.f4646v;
    }

    public final long component23() {
        return this.f4647w;
    }

    public final long component24() {
        return this.f4648x;
    }

    public final long component25() {
        return this.f4649y;
    }

    public final long component26() {
        return this.f4650z;
    }

    public final long component3() {
        return this.f4627c;
    }

    public final long component4() {
        return this.f4628d;
    }

    public final long component5() {
        return this.f4629e;
    }

    public final long component6() {
        return this.f4630f;
    }

    public final long component7() {
        return this.f4631g;
    }

    public final long component8() {
        return this.f4632h;
    }

    public final long component9() {
        return this.f4633i;
    }

    @NotNull
    public final MemoryUsage copy(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35) {
        return new MemoryUsage(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemoryUsage)) {
            return false;
        }
        MemoryUsage memoryUsage = (MemoryUsage) obj;
        return this.f4625a == memoryUsage.f4625a && this.f4626b == memoryUsage.f4626b && this.f4627c == memoryUsage.f4627c && this.f4628d == memoryUsage.f4628d && this.f4629e == memoryUsage.f4629e && this.f4630f == memoryUsage.f4630f && this.f4631g == memoryUsage.f4631g && this.f4632h == memoryUsage.f4632h && this.f4633i == memoryUsage.f4633i && this.f4634j == memoryUsage.f4634j && this.f4635k == memoryUsage.f4635k && this.f4636l == memoryUsage.f4636l && this.f4637m == memoryUsage.f4637m && this.f4638n == memoryUsage.f4638n && this.f4639o == memoryUsage.f4639o && this.f4640p == memoryUsage.f4640p && this.f4641q == memoryUsage.f4641q && this.f4642r == memoryUsage.f4642r && this.f4643s == memoryUsage.f4643s && this.f4644t == memoryUsage.f4644t && this.f4645u == memoryUsage.f4645u && this.f4646v == memoryUsage.f4646v && this.f4647w == memoryUsage.f4647w && this.f4648x == memoryUsage.f4648x && this.f4649y == memoryUsage.f4649y && this.f4650z == memoryUsage.f4650z;
    }

    public final long getArraysCount() {
        return this.f4646v;
    }

    public final long getAtomsCount() {
        return this.f4630f;
    }

    public final long getAtomsSize() {
        return this.f4631g;
    }

    public final long getBinaryObjectsCount() {
        return this.f4649y;
    }

    public final long getBinaryObjectsSize() {
        return this.f4650z;
    }

    public final long getCFunctionsCount() {
        return this.f4645u;
    }

    public final long getFastArraysCount() {
        return this.f4647w;
    }

    public final long getFastArraysElementsCount() {
        return this.f4648x;
    }

    public final long getJsFunctionsCodeSize() {
        return this.f4642r;
    }

    public final long getJsFunctionsCount() {
        return this.f4640p;
    }

    public final long getJsFunctionsLineNumberTablesCount() {
        return this.f4643s;
    }

    public final long getJsFunctionsLineNumberTablesSize() {
        return this.f4644t;
    }

    public final long getJsFunctionsSize() {
        return this.f4641q;
    }

    public final long getMemoryAllocatedCount() {
        return this.f4625a;
    }

    public final long getMemoryAllocatedLimit() {
        return this.f4627c;
    }

    public final long getMemoryAllocatedSize() {
        return this.f4626b;
    }

    public final long getMemoryUsedCount() {
        return this.f4628d;
    }

    public final long getMemoryUsedSize() {
        return this.f4629e;
    }

    public final long getObjectsCount() {
        return this.f4634j;
    }

    public final long getObjectsSize() {
        return this.f4635k;
    }

    public final long getPropertiesCount() {
        return this.f4636l;
    }

    public final long getPropertiesSize() {
        return this.f4637m;
    }

    public final long getShapeCount() {
        return this.f4638n;
    }

    public final long getShapeSize() {
        return this.f4639o;
    }

    public final long getStringsCount() {
        return this.f4632h;
    }

    public final long getStringsSize() {
        return this.f4633i;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((Long.hashCode(this.f4625a) * 31) + Long.hashCode(this.f4626b)) * 31) + Long.hashCode(this.f4627c)) * 31) + Long.hashCode(this.f4628d)) * 31) + Long.hashCode(this.f4629e)) * 31) + Long.hashCode(this.f4630f)) * 31) + Long.hashCode(this.f4631g)) * 31) + Long.hashCode(this.f4632h)) * 31) + Long.hashCode(this.f4633i)) * 31) + Long.hashCode(this.f4634j)) * 31) + Long.hashCode(this.f4635k)) * 31) + Long.hashCode(this.f4636l)) * 31) + Long.hashCode(this.f4637m)) * 31) + Long.hashCode(this.f4638n)) * 31) + Long.hashCode(this.f4639o)) * 31) + Long.hashCode(this.f4640p)) * 31) + Long.hashCode(this.f4641q)) * 31) + Long.hashCode(this.f4642r)) * 31) + Long.hashCode(this.f4643s)) * 31) + Long.hashCode(this.f4644t)) * 31) + Long.hashCode(this.f4645u)) * 31) + Long.hashCode(this.f4646v)) * 31) + Long.hashCode(this.f4647w)) * 31) + Long.hashCode(this.f4648x)) * 31) + Long.hashCode(this.f4649y)) * 31) + Long.hashCode(this.f4650z);
    }

    @NotNull
    public String toString() {
        return "MemoryUsage(memoryAllocatedCount=" + this.f4625a + ", memoryAllocatedSize=" + this.f4626b + ", memoryAllocatedLimit=" + this.f4627c + ", memoryUsedCount=" + this.f4628d + ", memoryUsedSize=" + this.f4629e + ", atomsCount=" + this.f4630f + ", atomsSize=" + this.f4631g + ", stringsCount=" + this.f4632h + ", stringsSize=" + this.f4633i + ", objectsCount=" + this.f4634j + ", objectsSize=" + this.f4635k + ", propertiesCount=" + this.f4636l + ", propertiesSize=" + this.f4637m + ", shapeCount=" + this.f4638n + ", shapeSize=" + this.f4639o + ", jsFunctionsCount=" + this.f4640p + ", jsFunctionsSize=" + this.f4641q + ", jsFunctionsCodeSize=" + this.f4642r + ", jsFunctionsLineNumberTablesCount=" + this.f4643s + ", jsFunctionsLineNumberTablesSize=" + this.f4644t + ", cFunctionsCount=" + this.f4645u + ", arraysCount=" + this.f4646v + ", fastArraysCount=" + this.f4647w + ", fastArraysElementsCount=" + this.f4648x + ", binaryObjectsCount=" + this.f4649y + ", binaryObjectsSize=" + this.f4650z + ")";
    }
}
