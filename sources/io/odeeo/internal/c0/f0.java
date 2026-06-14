package io.odeeo.internal.c0;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes10.dex */
public interface f0 {

    public static class a implements f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Random f70531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f70532b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f70533c;

        public a(int i10) {
            this(i10, new Random());
        }

        public static int[] a(int i10, Random random) {
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                int iNextInt = random.nextInt(i12);
                iArr[i11] = iArr[iNextInt];
                iArr[iNextInt] = i11;
                i11 = i12;
            }
            return iArr;
        }

        @Override // io.odeeo.internal.c0.f0
        public f0 cloneAndClear() {
            return new a(0, new Random(this.f70531a.nextLong()));
        }

        @Override // io.odeeo.internal.c0.f0
        public f0 cloneAndInsert(int i10, int i11) {
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int i12 = 0;
            int i13 = 0;
            while (i13 < i11) {
                iArr[i13] = this.f70531a.nextInt(this.f70532b.length + 1);
                int i14 = i13 + 1;
                int iNextInt = this.f70531a.nextInt(i14);
                iArr2[i13] = iArr2[iNextInt];
                iArr2[iNextInt] = i13 + i10;
                i13 = i14;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f70532b.length + i11];
            int i15 = 0;
            int i16 = 0;
            while (true) {
                int[] iArr4 = this.f70532b;
                if (i12 >= iArr4.length + i11) {
                    return new a(iArr3, new Random(this.f70531a.nextLong()));
                }
                if (i15 >= i11 || i16 != iArr[i15]) {
                    int i17 = i16 + 1;
                    int i18 = iArr4[i16];
                    iArr3[i12] = i18;
                    if (i18 >= i10) {
                        iArr3[i12] = i18 + i11;
                    }
                    i16 = i17;
                } else {
                    iArr3[i12] = iArr2[i15];
                    i15++;
                }
                i12++;
            }
        }

        @Override // io.odeeo.internal.c0.f0
        public f0 cloneAndRemove(int i10, int i11) {
            int i12 = i11 - i10;
            int[] iArr = new int[this.f70532b.length - i12];
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int[] iArr2 = this.f70532b;
                if (i13 >= iArr2.length) {
                    return new a(iArr, new Random(this.f70531a.nextLong()));
                }
                int i15 = iArr2[i13];
                if (i15 < i10 || i15 >= i11) {
                    int i16 = i13 - i14;
                    if (i15 >= i10) {
                        i15 -= i12;
                    }
                    iArr[i16] = i15;
                } else {
                    i14++;
                }
                i13++;
            }
        }

        @Override // io.odeeo.internal.c0.f0
        public int getFirstIndex() {
            int[] iArr = this.f70532b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // io.odeeo.internal.c0.f0
        public int getLastIndex() {
            int[] iArr = this.f70532b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // io.odeeo.internal.c0.f0
        public int getLength() {
            return this.f70532b.length;
        }

        @Override // io.odeeo.internal.c0.f0
        public int getNextIndex(int i10) {
            int i11 = this.f70533c[i10] + 1;
            int[] iArr = this.f70532b;
            if (i11 < iArr.length) {
                return iArr[i11];
            }
            return -1;
        }

        @Override // io.odeeo.internal.c0.f0
        public int getPreviousIndex(int i10) {
            int i11 = this.f70533c[i10] - 1;
            if (i11 >= 0) {
                return this.f70532b[i11];
            }
            return -1;
        }

        public a(int i10, long j10) {
            this(i10, new Random(j10));
        }

        public a(int[] iArr, long j10) {
            this(Arrays.copyOf(iArr, iArr.length), new Random(j10));
        }

        public a(int i10, Random random) {
            this(a(i10, random), random);
        }

        public a(int[] iArr, Random random) {
            this.f70532b = iArr;
            this.f70531a = random;
            this.f70533c = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f70533c[iArr[i10]] = i10;
            }
        }
    }

    f0 cloneAndClear();

    f0 cloneAndInsert(int i10, int i11);

    f0 cloneAndRemove(int i10, int i11);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int i10);

    int getPreviousIndex(int i10);
}
