package io.odeeo.internal.d0;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.CheckResult;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.g;
import io.odeeo.internal.d0.a;
import io.odeeo.internal.s0.g0;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f71482g = new a(null, new C0949a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0949a f71483h = new C0949a(0).withAdCount(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g.a<a> f71484i = new g.a() { // from class: ab.a
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d0.a.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Object f71485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f71486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f71487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f71488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f71489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0949a[] f71490f;

    /* JADX INFO: renamed from: io.odeeo.internal.d0.a$a, reason: collision with other inner class name */
    public static final class C0949a implements g {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final g.a<C0949a> f71491h = new g.a() { // from class: ab.b
            @Override // io.odeeo.internal.d.g.a
            public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                return a.C0949a.a(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f71492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f71493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri[] f71494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f71495d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long[] f71496e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f71497f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f71498g;

        public C0949a(long j10) {
            this(j10, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }

        @CheckResult
        public static int[] a(int[] iArr, int i10) {
            int length = iArr.length;
            int iMax = Math.max(i10, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0949a.class != obj.getClass()) {
                return false;
            }
            C0949a c0949a = (C0949a) obj;
            return this.f71492a == c0949a.f71492a && this.f71493b == c0949a.f71493b && Arrays.equals(this.f71494c, c0949a.f71494c) && Arrays.equals(this.f71495d, c0949a.f71495d) && Arrays.equals(this.f71496e, c0949a.f71496e) && this.f71497f == c0949a.f71497f && this.f71498g == c0949a.f71498g;
        }

        public int getFirstAdIndexToPlay() {
            return getNextAdIndexToPlay(-1);
        }

        public int getNextAdIndexToPlay(@IntRange(from = -1) int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f71495d;
                if (i12 >= iArr.length || this.f71498g || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public boolean hasUnplayedAds() {
            if (this.f71493b == -1) {
                return true;
            }
            for (int i10 = 0; i10 < this.f71493b; i10++) {
                int i11 = this.f71495d[i10];
                if (i11 == 0 || i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f71493b * 31;
            long j10 = this.f71492a;
            int iHashCode = (((((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.f71494c)) * 31) + Arrays.hashCode(this.f71495d)) * 31) + Arrays.hashCode(this.f71496e)) * 31;
            long j11 = this.f71497f;
            return ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f71498g ? 1 : 0);
        }

        public boolean shouldPlayAdGroup() {
            return this.f71493b == -1 || getFirstAdIndexToPlay() < this.f71493b;
        }

        @Override // io.odeeo.internal.d.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(a(0), this.f71492a);
            bundle.putInt(a(1), this.f71493b);
            bundle.putParcelableArrayList(a(2), new ArrayList<>(Arrays.asList(this.f71494c)));
            bundle.putIntArray(a(3), this.f71495d);
            bundle.putLongArray(a(4), this.f71496e);
            bundle.putLong(a(5), this.f71497f);
            bundle.putBoolean(a(6), this.f71498g);
            return bundle;
        }

        @CheckResult
        public C0949a withAdCount(int i10) {
            int[] iArrA = a(this.f71495d, i10);
            long[] jArrA = a(this.f71496e, i10);
            return new C0949a(this.f71492a, i10, iArrA, (Uri[]) Arrays.copyOf(this.f71494c, i10), jArrA, this.f71497f, this.f71498g);
        }

        @CheckResult
        public C0949a withAdDurationsUs(long[] jArr) {
            int length = jArr.length;
            Uri[] uriArr = this.f71494c;
            if (length < uriArr.length) {
                jArr = a(jArr, uriArr.length);
            } else if (this.f71493b != -1 && jArr.length > uriArr.length) {
                jArr = Arrays.copyOf(jArr, uriArr.length);
            }
            return new C0949a(this.f71492a, this.f71493b, this.f71495d, this.f71494c, jArr, this.f71497f, this.f71498g);
        }

        @CheckResult
        public C0949a withAdState(int i10, @IntRange(from = 0) int i11) {
            int i12 = this.f71493b;
            io.odeeo.internal.s0.a.checkArgument(i12 == -1 || i11 < i12);
            int[] iArrA = a(this.f71495d, i11 + 1);
            int i13 = iArrA[i11];
            io.odeeo.internal.s0.a.checkArgument(i13 == 0 || i13 == 1 || i13 == i10);
            long[] jArrA = this.f71496e;
            if (jArrA.length != iArrA.length) {
                jArrA = a(jArrA, iArrA.length);
            }
            long[] jArr = jArrA;
            Uri[] uriArr = this.f71494c;
            if (uriArr.length != iArrA.length) {
                uriArr = (Uri[]) Arrays.copyOf(uriArr, iArrA.length);
            }
            Uri[] uriArr2 = uriArr;
            iArrA[i11] = i10;
            return new C0949a(this.f71492a, this.f71493b, iArrA, uriArr2, jArr, this.f71497f, this.f71498g);
        }

        @CheckResult
        public C0949a withAdUri(Uri uri, @IntRange(from = 0) int i10) {
            int[] iArrA = a(this.f71495d, i10 + 1);
            long[] jArrA = this.f71496e;
            if (jArrA.length != iArrA.length) {
                jArrA = a(jArrA, iArrA.length);
            }
            long[] jArr = jArrA;
            Uri[] uriArr = (Uri[]) Arrays.copyOf(this.f71494c, iArrA.length);
            uriArr[i10] = uri;
            iArrA[i10] = 1;
            return new C0949a(this.f71492a, this.f71493b, iArrA, uriArr, jArr, this.f71497f, this.f71498g);
        }

        @CheckResult
        public C0949a withAllAdsSkipped() {
            if (this.f71493b == -1) {
                return new C0949a(this.f71492a, 0, new int[0], new Uri[0], new long[0], this.f71497f, this.f71498g);
            }
            int[] iArr = this.f71495d;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArrCopyOf[i10];
                if (i11 == 1 || i11 == 0) {
                    iArrCopyOf[i10] = 2;
                }
            }
            return new C0949a(this.f71492a, length, iArrCopyOf, this.f71494c, this.f71496e, this.f71497f, this.f71498g);
        }

        @CheckResult
        public C0949a withContentResumeOffsetUs(long j10) {
            return new C0949a(this.f71492a, this.f71493b, this.f71495d, this.f71494c, this.f71496e, j10, this.f71498g);
        }

        @CheckResult
        public C0949a withIsServerSideInserted(boolean z10) {
            return new C0949a(this.f71492a, this.f71493b, this.f71495d, this.f71494c, this.f71496e, this.f71497f, z10);
        }

        @CheckResult
        public C0949a withTimeUs(long j10) {
            return new C0949a(j10, this.f71493b, this.f71495d, this.f71494c, this.f71496e, this.f71497f, this.f71498g);
        }

        public C0949a(long j10, int i10, int[] iArr, Uri[] uriArr, long[] jArr, long j11, boolean z10) {
            io.odeeo.internal.s0.a.checkArgument(iArr.length == uriArr.length);
            this.f71492a = j10;
            this.f71493b = i10;
            this.f71495d = iArr;
            this.f71494c = uriArr;
            this.f71496e = jArr;
            this.f71497f = j11;
            this.f71498g = z10;
        }

        @CheckResult
        public static long[] a(long[] jArr, int i10) {
            int length = jArr.length;
            int iMax = Math.max(i10, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        public static C0949a a(Bundle bundle) {
            long j10 = bundle.getLong(a(0));
            int i10 = bundle.getInt(a(1), -1);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(a(2));
            int[] intArray = bundle.getIntArray(a(3));
            long[] longArray = bundle.getLongArray(a(4));
            long j11 = bundle.getLong(a(5));
            boolean z10 = bundle.getBoolean(a(6));
            if (intArray == null) {
                intArray = new int[0];
            }
            return new C0949a(j10, i10, intArray, parcelableArrayList == null ? new Uri[0] : (Uri[]) parcelableArrayList.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, j11, z10);
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }
    }

    public a(Object obj, long... jArr) {
        this(obj, a(jArr), 0L, -9223372036854775807L, 0);
    }

    public final boolean a(long j10, long j11, int i10) {
        if (j10 == Long.MIN_VALUE) {
            return false;
        }
        long j12 = getAdGroup(i10).f71492a;
        return j12 == Long.MIN_VALUE ? j11 == -9223372036854775807L || j10 < j11 : j10 < j12;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return g0.areEqual(this.f71485a, aVar.f71485a) && this.f71486b == aVar.f71486b && this.f71487c == aVar.f71487c && this.f71488d == aVar.f71488d && this.f71489e == aVar.f71489e && Arrays.equals(this.f71490f, aVar.f71490f);
    }

    public C0949a getAdGroup(@IntRange(from = 0) int i10) {
        int i11 = this.f71489e;
        return i10 < i11 ? f71483h : this.f71490f[i10 - i11];
    }

    public int getAdGroupIndexAfterPositionUs(long j10, long j11) {
        if (j10 == Long.MIN_VALUE) {
            return -1;
        }
        if (j11 != -9223372036854775807L && j10 >= j11) {
            return -1;
        }
        int i10 = this.f71489e;
        while (i10 < this.f71486b && ((getAdGroup(i10).f71492a != Long.MIN_VALUE && getAdGroup(i10).f71492a <= j10) || !getAdGroup(i10).shouldPlayAdGroup())) {
            i10++;
        }
        if (i10 < this.f71486b) {
            return i10;
        }
        return -1;
    }

    public int getAdGroupIndexForPositionUs(long j10, long j11) {
        int i10 = this.f71486b - 1;
        while (i10 >= 0 && a(j10, j11, i10)) {
            i10--;
        }
        if (i10 < 0 || !getAdGroup(i10).hasUnplayedAds()) {
            return -1;
        }
        return i10;
    }

    public int hashCode() {
        int i10 = this.f71486b * 31;
        Object obj = this.f71485a;
        return ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f71487c)) * 31) + ((int) this.f71488d)) * 31) + this.f71489e) * 31) + Arrays.hashCode(this.f71490f);
    }

    public boolean isAdInErrorState(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        C0949a adGroup;
        int i12;
        return i10 < this.f71486b && (i12 = (adGroup = getAdGroup(i10)).f71493b) != -1 && i11 < i12 && adGroup.f71495d[i11] == 4;
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (C0949a c0949a : this.f71490f) {
            arrayList.add(c0949a.toBundle());
        }
        bundle.putParcelableArrayList(a(1), arrayList);
        bundle.putLong(a(2), this.f71487c);
        bundle.putLong(a(3), this.f71488d);
        bundle.putInt(a(4), this.f71489e);
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AdPlaybackState(adsId=");
        sb2.append(this.f71485a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f71487c);
        sb2.append(", adGroups=[");
        for (int i10 = 0; i10 < this.f71490f.length; i10++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.f71490f[i10].f71492a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < this.f71490f[i10].f71495d.length; i11++) {
                sb2.append("ad(state=");
                int i12 = this.f71490f[i10].f71495d[i11];
                if (i12 == 0) {
                    sb2.append('_');
                } else if (i12 == 1) {
                    sb2.append('R');
                } else if (i12 == 2) {
                    sb2.append('S');
                } else if (i12 == 3) {
                    sb2.append('P');
                } else if (i12 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(this.f71490f[i10].f71496e[i11]);
                sb2.append(')');
                if (i11 < this.f71490f[i10].f71495d.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < this.f71490f.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }

    @CheckResult
    public a withAdCount(@IntRange(from = 0) int i10, @IntRange(from = 1) int i11) {
        io.odeeo.internal.s0.a.checkArgument(i11 > 0);
        int i12 = i10 - this.f71489e;
        C0949a[] c0949aArr = this.f71490f;
        if (c0949aArr[i12].f71493b == i11) {
            return this;
        }
        C0949a[] c0949aArr2 = (C0949a[]) g0.nullSafeArrayCopy(c0949aArr, c0949aArr.length);
        c0949aArr2[i12] = this.f71490f[i12].withAdCount(i11);
        return new a(this.f71485a, c0949aArr2, this.f71487c, this.f71488d, this.f71489e);
    }

    @CheckResult
    public a withAdDurationsUs(long[][] jArr) {
        io.odeeo.internal.s0.a.checkState(this.f71489e == 0);
        C0949a[] c0949aArr = this.f71490f;
        C0949a[] c0949aArr2 = (C0949a[]) g0.nullSafeArrayCopy(c0949aArr, c0949aArr.length);
        for (int i10 = 0; i10 < this.f71486b; i10++) {
            c0949aArr2[i10] = c0949aArr2[i10].withAdDurationsUs(jArr[i10]);
        }
        return new a(this.f71485a, c0949aArr2, this.f71487c, this.f71488d, this.f71489e);
    }

    @CheckResult
    public a withAdGroupTimeUs(@IntRange(from = 0) int i10, long j10) {
        int i11 = i10 - this.f71489e;
        C0949a[] c0949aArr = this.f71490f;
        C0949a[] c0949aArr2 = (C0949a[]) g0.nullSafeArrayCopy(c0949aArr, c0949aArr.length);
        c0949aArr2[i11] = this.f71490f[i11].withTimeUs(j10);
        return new a(this.f71485a, c0949aArr2, this.f71487c, this.f71488d, this.f71489e);
    }

    @CheckResult
    public a withAdLoadError(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        int i12 = i10 - this.f71489e;
        C0949a[] c0949aArr = this.f71490f;
        C0949a[] c0949aArr2 = (C0949a[]) g0.nullSafeArrayCopy(c0949aArr, c0949aArr.length);
        c0949aArr2[i12] = c0949aArr2[i12].withAdState(4, i11);
        return new a(this.f71485a, c0949aArr2, this.f71487c, this.f71488d, this.f71489e);
    }

    @CheckResult
    public a withAdResumePositionUs(long j10) {
        return this.f71487c == j10 ? this : new a(this.f71485a, this.f71490f, j10, this.f71488d, this.f71489e);
    }

    @CheckResult
    public a withAdUri(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, Uri uri) {
        int i12 = i10 - this.f71489e;
        C0949a[] c0949aArr = this.f71490f;
        C0949a[] c0949aArr2 = (C0949a[]) g0.nullSafeArrayCopy(c0949aArr, c0949aArr.length);
        c0949aArr2[i12] = c0949aArr2[i12].withAdUri(uri, i11);
        return new a(this.f71485a, c0949aArr2, this.f71487c, this.f71488d, this.f71489e);
    }

    @CheckResult
    public a withContentDurationUs(long j10) {
        return this.f71488d == j10 ? this : new a(this.f71485a, this.f71490f, this.f71487c, j10, this.f71489e);
    }

    @CheckResult
    public a withContentResumeOffsetUs(@IntRange(from = 0) int i10, long j10) {
        int i11 = i10 - this.f71489e;
        C0949a[] c0949aArr = this.f71490f;
        if (c0949aArr[i11].f71497f == j10) {
            return this;
        }
        C0949a[] c0949aArr2 = (C0949a[]) g0.nullSafeArrayCopy(c0949aArr, c0949aArr.length);
        c0949aArr2[i11] = c0949aArr2[i11].withContentResumeOffsetUs(j10);
        return new a(this.f71485a, c0949aArr2, this.f71487c, this.f71488d, this.f71489e);
    }

    @CheckResult
    public a withIsServerSideInserted(@IntRange(from = 0) int i10, boolean z10) {
        int i11 = i10 - this.f71489e;
        C0949a[] c0949aArr = this.f71490f;
        if (c0949aArr[i11].f71498g == z10) {
            return this;
        }
        C0949a[] c0949aArr2 = (C0949a[]) g0.nullSafeArrayCopy(c0949aArr, c0949aArr.length);
        c0949aArr2[i11] = c0949aArr2[i11].withIsServerSideInserted(z10);
        return new a(this.f71485a, c0949aArr2, this.f71487c, this.f71488d, this.f71489e);
    }

    @CheckResult
    public a withNewAdGroup(@IntRange(from = 0) int i10, long j10) {
        int i11 = i10 - this.f71489e;
        C0949a c0949a = new C0949a(j10);
        C0949a[] c0949aArr = (C0949a[]) g0.nullSafeArrayAppend(this.f71490f, c0949a);
        System.arraycopy(c0949aArr, i11, c0949aArr, i11 + 1, this.f71490f.length - i11);
        c0949aArr[i11] = c0949a;
        return new a(this.f71485a, c0949aArr, this.f71487c, this.f71488d, this.f71489e);
    }

    @CheckResult
    public a withPlayedAd(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        int i12 = i10 - this.f71489e;
        C0949a[] c0949aArr = this.f71490f;
        C0949a[] c0949aArr2 = (C0949a[]) g0.nullSafeArrayCopy(c0949aArr, c0949aArr.length);
        c0949aArr2[i12] = c0949aArr2[i12].withAdState(3, i11);
        return new a(this.f71485a, c0949aArr2, this.f71487c, this.f71488d, this.f71489e);
    }

    @CheckResult
    public a withRemovedAdGroupCount(@IntRange(from = 0) int i10) {
        int i11 = this.f71489e;
        if (i11 == i10) {
            return this;
        }
        io.odeeo.internal.s0.a.checkArgument(i10 > i11);
        int i12 = this.f71486b - i10;
        C0949a[] c0949aArr = new C0949a[i12];
        System.arraycopy(this.f71490f, i10 - this.f71489e, c0949aArr, 0, i12);
        return new a(this.f71485a, c0949aArr, this.f71487c, this.f71488d, i10);
    }

    @CheckResult
    public a withSkippedAd(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        int i12 = i10 - this.f71489e;
        C0949a[] c0949aArr = this.f71490f;
        C0949a[] c0949aArr2 = (C0949a[]) g0.nullSafeArrayCopy(c0949aArr, c0949aArr.length);
        c0949aArr2[i12] = c0949aArr2[i12].withAdState(2, i11);
        return new a(this.f71485a, c0949aArr2, this.f71487c, this.f71488d, this.f71489e);
    }

    @CheckResult
    public a withSkippedAdGroup(@IntRange(from = 0) int i10) {
        int i11 = i10 - this.f71489e;
        C0949a[] c0949aArr = this.f71490f;
        C0949a[] c0949aArr2 = (C0949a[]) g0.nullSafeArrayCopy(c0949aArr, c0949aArr.length);
        c0949aArr2[i11] = c0949aArr2[i11].withAllAdsSkipped();
        return new a(this.f71485a, c0949aArr2, this.f71487c, this.f71488d, this.f71489e);
    }

    public static a a(Bundle bundle) {
        C0949a[] c0949aArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(a(1));
        if (parcelableArrayList == null) {
            c0949aArr = new C0949a[0];
        } else {
            C0949a[] c0949aArr2 = new C0949a[parcelableArrayList.size()];
            for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                c0949aArr2[i10] = (C0949a) C0949a.f71491h.fromBundle((Bundle) parcelableArrayList.get(i10));
            }
            c0949aArr = c0949aArr2;
        }
        return new a(null, c0949aArr, bundle.getLong(a(2), 0L), bundle.getLong(a(3), -9223372036854775807L), bundle.getInt(a(4)));
    }

    public a(@Nullable Object obj, C0949a[] c0949aArr, long j10, long j11, int i10) {
        this.f71485a = obj;
        this.f71487c = j10;
        this.f71488d = j11;
        this.f71486b = c0949aArr.length + i10;
        this.f71490f = c0949aArr;
        this.f71489e = i10;
    }

    @CheckResult
    public a withAdDurationsUs(@IntRange(from = 0) int i10, long... jArr) {
        int i11 = i10 - this.f71489e;
        C0949a[] c0949aArr = this.f71490f;
        C0949a[] c0949aArr2 = (C0949a[]) g0.nullSafeArrayCopy(c0949aArr, c0949aArr.length);
        c0949aArr2[i11] = c0949aArr2[i11].withAdDurationsUs(jArr);
        return new a(this.f71485a, c0949aArr2, this.f71487c, this.f71488d, this.f71489e);
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public static C0949a[] a(long[] jArr) {
        int length = jArr.length;
        C0949a[] c0949aArr = new C0949a[length];
        for (int i10 = 0; i10 < length; i10++) {
            c0949aArr[i10] = new C0949a(jArr[i10]);
        }
        return c0949aArr;
    }
}
