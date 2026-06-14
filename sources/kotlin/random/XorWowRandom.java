package kotlin.random;

import java.io.Serializable;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes10.dex */
public final class XorWowRandom extends Random implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f77964c = new a(null);
    private static final long serialVersionUID = 0;
    private int addend;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f77965v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f77966w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f77967x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f77968y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f77969z;

    private static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public XorWowRandom(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f77967x = i10;
        this.f77968y = i11;
        this.f77969z = i12;
        this.f77966w = i13;
        this.f77965v = i14;
        this.addend = i15;
        if ((i10 | i11 | i12 | i13 | i14) == 0) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.");
        }
        for (int i16 = 0; i16 < 64; i16++) {
            nextInt();
        }
    }

    @Override // kotlin.random.Random
    public int nextBits(int i10) {
        return RandomKt.takeUpperBits(nextInt(), i10);
    }

    @Override // kotlin.random.Random
    public int nextInt() {
        int i10 = this.f77967x;
        int i11 = i10 ^ (i10 >>> 2);
        this.f77967x = this.f77968y;
        this.f77968y = this.f77969z;
        this.f77969z = this.f77966w;
        int i12 = this.f77965v;
        this.f77966w = i12;
        int i13 = ((i11 ^ (i11 << 1)) ^ i12) ^ (i12 << 4);
        this.f77965v = i13;
        int i14 = this.addend + 362437;
        this.addend = i14;
        return i13 + i14;
    }

    public XorWowRandom(int i10, int i11) {
        this(i10, i11, 0, 0, ~i10, (i10 << 10) ^ (i11 >>> 4));
    }
}
