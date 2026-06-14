package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.CheckResult;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class AdPlaybackState implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AdPlaybackState f23671h = new AdPlaybackState(null, new b[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final b f23672i = new b(0).withAdCount(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g.a f23673j = new g.a() { // from class: x2.a
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return AdPlaybackState.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23676c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b[] f23679g;

    public static final class b implements g {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final g.a f23680j = new g.a() { // from class: x2.b
            @Override // com.google.android.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                return AdPlaybackState.b.d(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f23681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23683c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Uri[] f23684e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f23685f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long[] f23686g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f23687h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f23688i;

        private static long[] b(long[] jArr, int i10) {
            int length = jArr.length;
            int iMax = Math.max(i10, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        private static int[] c(int[] iArr, int i10) {
            int length = iArr.length;
            int iMax = Math.max(i10, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b d(Bundle bundle) {
            long j10 = bundle.getLong(e(0));
            int i10 = bundle.getInt(e(1), -1);
            int i11 = bundle.getInt(e(7), -1);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(e(2));
            int[] intArray = bundle.getIntArray(e(3));
            long[] longArray = bundle.getLongArray(e(4));
            long j11 = bundle.getLong(e(5));
            boolean z10 = bundle.getBoolean(e(6));
            if (intArray == null) {
                intArray = new int[0];
            }
            return new b(j10, i10, i11, intArray, parcelableArrayList == null ? new Uri[0] : (Uri[]) parcelableArrayList.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, j11, z10);
        }

        private static String e(int i10) {
            return Integer.toString(i10, 36);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f23681a == bVar.f23681a && this.f23682b == bVar.f23682b && this.f23683c == bVar.f23683c && Arrays.equals(this.f23684e, bVar.f23684e) && Arrays.equals(this.f23685f, bVar.f23685f) && Arrays.equals(this.f23686g, bVar.f23686g) && this.f23687h == bVar.f23687h && this.f23688i == bVar.f23688i;
        }

        public int getFirstAdIndexToPlay() {
            return getNextAdIndexToPlay(-1);
        }

        public int getNextAdIndexToPlay(@IntRange(from = -1) int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f23685f;
                if (i12 >= iArr.length || this.f23688i || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public boolean hasUnplayedAds() {
            if (this.f23682b == -1) {
                return true;
            }
            for (int i10 = 0; i10 < this.f23682b; i10++) {
                int i11 = this.f23685f[i10];
                if (i11 == 0 || i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = ((this.f23682b * 31) + this.f23683c) * 31;
            long j10 = this.f23681a;
            int iHashCode = (((((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.f23684e)) * 31) + Arrays.hashCode(this.f23685f)) * 31) + Arrays.hashCode(this.f23686g)) * 31;
            long j11 = this.f23687h;
            return ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f23688i ? 1 : 0);
        }

        public boolean shouldPlayAdGroup() {
            return this.f23682b == -1 || getFirstAdIndexToPlay() < this.f23682b;
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(e(0), this.f23681a);
            bundle.putInt(e(1), this.f23682b);
            bundle.putInt(e(7), this.f23683c);
            bundle.putParcelableArrayList(e(2), new ArrayList<>(Arrays.asList(this.f23684e)));
            bundle.putIntArray(e(3), this.f23685f);
            bundle.putLongArray(e(4), this.f23686g);
            bundle.putLong(e(5), this.f23687h);
            bundle.putBoolean(e(6), this.f23688i);
            return bundle;
        }

        @CheckResult
        public b withAdCount(int i10) {
            int[] iArrC = c(this.f23685f, i10);
            long[] jArrB = b(this.f23686g, i10);
            return new b(this.f23681a, i10, this.f23683c, iArrC, (Uri[]) Arrays.copyOf(this.f23684e, i10), jArrB, this.f23687h, this.f23688i);
        }

        @CheckResult
        public b withAdDurationsUs(long[] jArr) {
            int length = jArr.length;
            Uri[] uriArr = this.f23684e;
            if (length < uriArr.length) {
                jArr = b(jArr, uriArr.length);
            } else if (this.f23682b != -1 && jArr.length > uriArr.length) {
                jArr = Arrays.copyOf(jArr, uriArr.length);
            }
            return new b(this.f23681a, this.f23682b, this.f23683c, this.f23685f, this.f23684e, jArr, this.f23687h, this.f23688i);
        }

        @CheckResult
        public b withAdState(int i10, @IntRange(from = 0) int i11) {
            int i12 = this.f23682b;
            Assertions.checkArgument(i12 == -1 || i11 < i12);
            int[] iArrC = c(this.f23685f, i11 + 1);
            int i13 = iArrC[i11];
            Assertions.checkArgument(i13 == 0 || i13 == 1 || i13 == i10);
            long[] jArrB = this.f23686g;
            if (jArrB.length != iArrC.length) {
                jArrB = b(jArrB, iArrC.length);
            }
            long[] jArr = jArrB;
            Uri[] uriArr = this.f23684e;
            if (uriArr.length != iArrC.length) {
                uriArr = (Uri[]) Arrays.copyOf(uriArr, iArrC.length);
            }
            Uri[] uriArr2 = uriArr;
            iArrC[i11] = i10;
            return new b(this.f23681a, this.f23682b, this.f23683c, iArrC, uriArr2, jArr, this.f23687h, this.f23688i);
        }

        @CheckResult
        public b withAdUri(Uri uri, @IntRange(from = 0) int i10) {
            int[] iArrC = c(this.f23685f, i10 + 1);
            long[] jArrB = this.f23686g;
            if (jArrB.length != iArrC.length) {
                jArrB = b(jArrB, iArrC.length);
            }
            long[] jArr = jArrB;
            Uri[] uriArr = (Uri[]) Arrays.copyOf(this.f23684e, iArrC.length);
            uriArr[i10] = uri;
            iArrC[i10] = 1;
            return new b(this.f23681a, this.f23682b, this.f23683c, iArrC, uriArr, jArr, this.f23687h, this.f23688i);
        }

        @CheckResult
        public b withAllAdsReset() {
            if (this.f23682b == -1) {
                return this;
            }
            int[] iArr = this.f23685f;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArrCopyOf[i10];
                if (i11 == 3 || i11 == 2 || i11 == 4) {
                    iArrCopyOf[i10] = this.f23684e[i10] == null ? 0 : 1;
                }
            }
            return new b(this.f23681a, length, this.f23683c, iArrCopyOf, this.f23684e, this.f23686g, this.f23687h, this.f23688i);
        }

        @CheckResult
        public b withAllAdsSkipped() {
            if (this.f23682b == -1) {
                return new b(this.f23681a, 0, this.f23683c, new int[0], new Uri[0], new long[0], this.f23687h, this.f23688i);
            }
            int[] iArr = this.f23685f;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArrCopyOf[i10];
                if (i11 == 1 || i11 == 0) {
                    iArrCopyOf[i10] = 2;
                }
            }
            return new b(this.f23681a, length, this.f23683c, iArrCopyOf, this.f23684e, this.f23686g, this.f23687h, this.f23688i);
        }

        @CheckResult
        public b withContentResumeOffsetUs(long j10) {
            return new b(this.f23681a, this.f23682b, this.f23683c, this.f23685f, this.f23684e, this.f23686g, j10, this.f23688i);
        }

        @CheckResult
        public b withIsServerSideInserted(boolean z10) {
            return new b(this.f23681a, this.f23682b, this.f23683c, this.f23685f, this.f23684e, this.f23686g, this.f23687h, z10);
        }

        public b withLastAdRemoved() {
            int[] iArr = this.f23685f;
            int length = iArr.length - 1;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            Uri[] uriArr = (Uri[]) Arrays.copyOf(this.f23684e, length);
            long[] jArrCopyOf = this.f23686g;
            if (jArrCopyOf.length > length) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, length);
            }
            long[] jArr = jArrCopyOf;
            return new b(this.f23681a, length, this.f23683c, iArrCopyOf, uriArr, jArr, Util.sum(jArr), this.f23688i);
        }

        public b withOriginalAdCount(int i10) {
            return new b(this.f23681a, this.f23682b, i10, this.f23685f, this.f23684e, this.f23686g, this.f23687h, this.f23688i);
        }

        @CheckResult
        public b withTimeUs(long j10) {
            return new b(j10, this.f23682b, this.f23683c, this.f23685f, this.f23684e, this.f23686g, this.f23687h, this.f23688i);
        }

        public b(long j10) {
            this(j10, -1, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }

        private b(long j10, int i10, int i11, int[] iArr, Uri[] uriArr, long[] jArr, long j11, boolean z10) {
            Assertions.checkArgument(iArr.length == uriArr.length);
            this.f23681a = j10;
            this.f23682b = i10;
            this.f23683c = i11;
            this.f23685f = iArr;
            this.f23684e = uriArr;
            this.f23686g = jArr;
            this.f23687h = j11;
            this.f23688i = z10;
        }
    }

    public AdPlaybackState(Object obj, long... jArr) {
        this(obj, b(jArr), 0L, -9223372036854775807L, 0);
    }

    private static b[] b(long[] jArr) {
        int length = jArr.length;
        b[] bVarArr = new b[length];
        for (int i10 = 0; i10 < length; i10++) {
            bVarArr[i10] = new b(jArr[i10]);
        }
        return bVarArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AdPlaybackState c(Bundle bundle) {
        b[] bVarArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(e(1));
        if (parcelableArrayList == null) {
            bVarArr = new b[0];
        } else {
            b[] bVarArr2 = new b[parcelableArrayList.size()];
            for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                bVarArr2[i10] = (b) b.f23680j.fromBundle((Bundle) parcelableArrayList.get(i10));
            }
            bVarArr = bVarArr2;
        }
        return new AdPlaybackState(null, bVarArr, bundle.getLong(e(2), 0L), bundle.getLong(e(3), -9223372036854775807L), bundle.getInt(e(4)));
    }

    private boolean d(long j10, long j11, int i10) {
        if (j10 == Long.MIN_VALUE) {
            return false;
        }
        long j12 = getAdGroup(i10).f23681a;
        return j12 == Long.MIN_VALUE ? j11 == -9223372036854775807L || j10 < j11 : j10 < j12;
    }

    private static String e(int i10) {
        return Integer.toString(i10, 36);
    }

    public static AdPlaybackState fromAdPlaybackState(Object obj, AdPlaybackState adPlaybackState) {
        int i10 = adPlaybackState.f23675b - adPlaybackState.f23678f;
        b[] bVarArr = new b[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            b bVar = adPlaybackState.f23679g[i11];
            long j10 = bVar.f23681a;
            int i12 = bVar.f23682b;
            int i13 = bVar.f23683c;
            int[] iArr = bVar.f23685f;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            Uri[] uriArr = bVar.f23684e;
            Uri[] uriArr2 = (Uri[]) Arrays.copyOf(uriArr, uriArr.length);
            long[] jArr = bVar.f23686g;
            bVarArr[i11] = new b(j10, i12, i13, iArrCopyOf, uriArr2, Arrays.copyOf(jArr, jArr.length), bVar.f23687h, bVar.f23688i);
        }
        return new AdPlaybackState(obj, bVarArr, adPlaybackState.f23676c, adPlaybackState.f23677e, adPlaybackState.f23678f);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AdPlaybackState.class != obj.getClass()) {
            return false;
        }
        AdPlaybackState adPlaybackState = (AdPlaybackState) obj;
        return Util.areEqual(this.f23674a, adPlaybackState.f23674a) && this.f23675b == adPlaybackState.f23675b && this.f23676c == adPlaybackState.f23676c && this.f23677e == adPlaybackState.f23677e && this.f23678f == adPlaybackState.f23678f && Arrays.equals(this.f23679g, adPlaybackState.f23679g);
    }

    public b getAdGroup(@IntRange(from = 0) int i10) {
        int i11 = this.f23678f;
        return i10 < i11 ? f23672i : this.f23679g[i10 - i11];
    }

    public int getAdGroupIndexAfterPositionUs(long j10, long j11) {
        if (j10 == Long.MIN_VALUE) {
            return -1;
        }
        if (j11 != -9223372036854775807L && j10 >= j11) {
            return -1;
        }
        int i10 = this.f23678f;
        while (i10 < this.f23675b && ((getAdGroup(i10).f23681a != Long.MIN_VALUE && getAdGroup(i10).f23681a <= j10) || !getAdGroup(i10).shouldPlayAdGroup())) {
            i10++;
        }
        if (i10 < this.f23675b) {
            return i10;
        }
        return -1;
    }

    public int getAdGroupIndexForPositionUs(long j10, long j11) {
        int i10 = this.f23675b - 1;
        while (i10 >= 0 && d(j10, j11, i10)) {
            i10--;
        }
        if (i10 < 0 || !getAdGroup(i10).hasUnplayedAds()) {
            return -1;
        }
        return i10;
    }

    public int hashCode() {
        int i10 = this.f23675b * 31;
        Object obj = this.f23674a;
        return ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f23676c)) * 31) + ((int) this.f23677e)) * 31) + this.f23678f) * 31) + Arrays.hashCode(this.f23679g);
    }

    public boolean isAdInErrorState(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        b adGroup;
        int i12;
        return i10 < this.f23675b && (i12 = (adGroup = getAdGroup(i10)).f23682b) != -1 && i11 < i12 && adGroup.f23685f[i11] == 4;
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (b bVar : this.f23679g) {
            arrayList.add(bVar.toBundle());
        }
        bundle.putParcelableArrayList(e(1), arrayList);
        bundle.putLong(e(2), this.f23676c);
        bundle.putLong(e(3), this.f23677e);
        bundle.putInt(e(4), this.f23678f);
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AdPlaybackState(adsId=");
        sb2.append(this.f23674a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f23676c);
        sb2.append(", adGroups=[");
        for (int i10 = 0; i10 < this.f23679g.length; i10++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.f23679g[i10].f23681a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < this.f23679g[i10].f23685f.length; i11++) {
                sb2.append("ad(state=");
                int i12 = this.f23679g[i10].f23685f[i11];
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
                sb2.append(this.f23679g[i10].f23686g[i11]);
                sb2.append(')');
                if (i11 < this.f23679g[i10].f23685f.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < this.f23679g.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }

    @CheckResult
    public AdPlaybackState withAdCount(@IntRange(from = 0) int i10, @IntRange(from = 1) int i11) {
        Assertions.checkArgument(i11 > 0);
        int i12 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        if (bVarArr[i12].f23682b == i11) {
            return this;
        }
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i12] = this.f23679g[i12].withAdCount(i11);
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withAdDurationsUs(long[][] jArr) {
        Assertions.checkState(this.f23678f == 0);
        b[] bVarArr = this.f23679g;
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        for (int i10 = 0; i10 < this.f23675b; i10++) {
            bVarArr2[i10] = bVarArr2[i10].withAdDurationsUs(jArr[i10]);
        }
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withAdGroupTimeUs(@IntRange(from = 0) int i10, long j10) {
        int i11 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i11] = this.f23679g[i11].withTimeUs(j10);
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withAdLoadError(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        int i12 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i12] = bVarArr2[i12].withAdState(4, i11);
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withAdResumePositionUs(long j10) {
        return this.f23676c == j10 ? this : new AdPlaybackState(this.f23674a, this.f23679g, j10, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withAvailableAd(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        return withAvailableAdUri(i10, i11, Uri.EMPTY);
    }

    @CheckResult
    public AdPlaybackState withAvailableAdUri(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, Uri uri) {
        int i12 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        Assertions.checkState(!Uri.EMPTY.equals(uri) || bVarArr2[i12].f23688i);
        bVarArr2[i12] = bVarArr2[i12].withAdUri(uri, i11);
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withContentDurationUs(long j10) {
        return this.f23677e == j10 ? this : new AdPlaybackState(this.f23674a, this.f23679g, this.f23676c, j10, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withContentResumeOffsetUs(@IntRange(from = 0) int i10, long j10) {
        int i11 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        if (bVarArr[i11].f23687h == j10) {
            return this;
        }
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i11] = bVarArr2[i11].withContentResumeOffsetUs(j10);
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withIsServerSideInserted(@IntRange(from = 0) int i10, boolean z10) {
        int i11 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        if (bVarArr[i11].f23688i == z10) {
            return this;
        }
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i11] = bVarArr2[i11].withIsServerSideInserted(z10);
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withLastAdRemoved(@IntRange(from = 0) int i10) {
        int i11 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i11] = bVarArr2[i11].withLastAdRemoved();
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withNewAdGroup(@IntRange(from = 0) int i10, long j10) {
        int i11 = i10 - this.f23678f;
        b bVar = new b(j10);
        b[] bVarArr = (b[]) Util.nullSafeArrayAppend(this.f23679g, bVar);
        System.arraycopy(bVarArr, i11, bVarArr, i11 + 1, this.f23679g.length - i11);
        bVarArr[i11] = bVar;
        return new AdPlaybackState(this.f23674a, bVarArr, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withOriginalAdCount(@IntRange(from = 0) int i10, int i11) {
        int i12 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        if (bVarArr[i12].f23683c == i11) {
            return this;
        }
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i12] = bVarArr2[i12].withOriginalAdCount(i11);
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withPlayedAd(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        int i12 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i12] = bVarArr2[i12].withAdState(3, i11);
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withRemovedAdGroupCount(@IntRange(from = 0) int i10) {
        int i11 = this.f23678f;
        if (i11 == i10) {
            return this;
        }
        Assertions.checkArgument(i10 > i11);
        int i12 = this.f23675b - i10;
        b[] bVarArr = new b[i12];
        System.arraycopy(this.f23679g, i10 - this.f23678f, bVarArr, 0, i12);
        return new AdPlaybackState(this.f23674a, bVarArr, this.f23676c, this.f23677e, i10);
    }

    @CheckResult
    public AdPlaybackState withResetAdGroup(@IntRange(from = 0) int i10) {
        int i11 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i11] = bVarArr2[i11].withAllAdsReset();
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withSkippedAd(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        int i12 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i12] = bVarArr2[i12].withAdState(2, i11);
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    @CheckResult
    public AdPlaybackState withSkippedAdGroup(@IntRange(from = 0) int i10) {
        int i11 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i11] = bVarArr2[i11].withAllAdsSkipped();
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }

    private AdPlaybackState(Object obj, b[] bVarArr, long j10, long j11, int i10) {
        this.f23674a = obj;
        this.f23676c = j10;
        this.f23677e = j11;
        this.f23675b = bVarArr.length + i10;
        this.f23679g = bVarArr;
        this.f23678f = i10;
    }

    @CheckResult
    public AdPlaybackState withAdDurationsUs(@IntRange(from = 0) int i10, long... jArr) {
        int i11 = i10 - this.f23678f;
        b[] bVarArr = this.f23679g;
        b[] bVarArr2 = (b[]) Util.nullSafeArrayCopy(bVarArr, bVarArr.length);
        bVarArr2[i11] = bVarArr2[i11].withAdDurationsUs(jArr);
        return new AdPlaybackState(this.f23674a, bVarArr2, this.f23676c, this.f23677e, this.f23678f);
    }
}
