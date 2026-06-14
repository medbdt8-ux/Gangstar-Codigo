package io.bidmachine.media3.common;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.CheckResult;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class AdPlaybackState {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AdPlaybackState f57168g = new AdPlaybackState(null, new AdGroup[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AdGroup f57169h = new AdGroup(0).withAdCount(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f57170i = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f57171j = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f57172k = Util.intToStringMaxRadix(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f57173l = Util.intToStringMaxRadix(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f57174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f57176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f57177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AdGroup[] f57179f;

    public static final class AdGroup {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f57180l = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f57181m = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f57182n = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f57183o = Util.intToStringMaxRadix(3);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f57184p = Util.intToStringMaxRadix(4);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f57185q = Util.intToStringMaxRadix(5);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f57186r = Util.intToStringMaxRadix(6);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f57187s = Util.intToStringMaxRadix(7);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        static final String f57188t = Util.intToStringMaxRadix(8);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        static final String f57189u = Util.intToStringMaxRadix(9);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        static final String f57190v = Util.intToStringMaxRadix(10);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f57191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f57193c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uri[] f57194d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaItem[] f57195e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f57196f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long[] f57197g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String[] f57198h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f57199i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f57200j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f57201k;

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

        private ArrayList d() {
            ArrayList arrayList = new ArrayList();
            MediaItem[] mediaItemArr = this.f57195e;
            int length = mediaItemArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                MediaItem mediaItem = mediaItemArr[i10];
                arrayList.add(mediaItem == null ? null : mediaItem.toBundleIncludeLocalConfiguration());
            }
            return arrayList;
        }

        private static MediaItem[] e(ArrayList arrayList, ArrayList arrayList2) {
            int i10 = 0;
            if (arrayList != null) {
                MediaItem[] mediaItemArr = new MediaItem[arrayList.size()];
                while (i10 < arrayList.size()) {
                    Bundle bundle = (Bundle) arrayList.get(i10);
                    mediaItemArr[i10] = bundle == null ? null : MediaItem.fromBundle(bundle);
                    i10++;
                }
                return mediaItemArr;
            }
            if (arrayList2 == null) {
                return new MediaItem[0];
            }
            MediaItem[] mediaItemArr2 = new MediaItem[arrayList2.size()];
            while (i10 < arrayList2.size()) {
                Uri uri = (Uri) arrayList2.get(i10);
                mediaItemArr2[i10] = uri == null ? null : MediaItem.fromUri(uri);
                i10++;
            }
            return mediaItemArr2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public AdGroup f(boolean z10, boolean z11) {
            return new AdGroup(this.f57191a, this.f57192b, this.f57193c, this.f57196f, this.f57195e, this.f57197g, this.f57199i, z11, this.f57198h, z10);
        }

        public static AdGroup fromBundle(Bundle bundle) {
            long j10 = bundle.getLong(f57180l);
            int i10 = bundle.getInt(f57181m);
            int i11 = bundle.getInt(f57187s);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f57182n);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f57188t);
            int[] intArray = bundle.getIntArray(f57183o);
            long[] longArray = bundle.getLongArray(f57184p);
            long j11 = bundle.getLong(f57185q);
            boolean z10 = bundle.getBoolean(f57186r);
            ArrayList<String> stringArrayList = bundle.getStringArrayList(f57189u);
            boolean z11 = bundle.getBoolean(f57190v);
            if (intArray == null) {
                intArray = new int[0];
            }
            MediaItem[] mediaItemArrE = e(parcelableArrayList2, parcelableArrayList);
            long[] jArr = longArray == null ? new long[0] : longArray;
            String[] strArr = new String[0];
            if (stringArrayList != null) {
                strArr = (String[]) stringArrayList.toArray(strArr);
            }
            return new AdGroup(j10, i10, i11, intArray, mediaItemArrE, jArr, j11, z10, strArr, z11);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || AdGroup.class != obj.getClass()) {
                return false;
            }
            AdGroup adGroup = (AdGroup) obj;
            return this.f57191a == adGroup.f57191a && this.f57192b == adGroup.f57192b && this.f57193c == adGroup.f57193c && Arrays.equals(this.f57195e, adGroup.f57195e) && Arrays.equals(this.f57196f, adGroup.f57196f) && Arrays.equals(this.f57197g, adGroup.f57197g) && this.f57199i == adGroup.f57199i && this.f57200j == adGroup.f57200j && Arrays.equals(this.f57198h, adGroup.f57198h) && this.f57201k == adGroup.f57201k;
        }

        public int getFirstAdIndexToPlay() {
            return getNextAdIndexToPlay(-1);
        }

        public int getIndexOfAdId(String str) {
            int i10 = 0;
            while (true) {
                String[] strArr = this.f57198h;
                if (i10 >= strArr.length) {
                    return -1;
                }
                if (Objects.equals(strArr[i10], str)) {
                    return i10;
                }
                i10++;
            }
        }

        public int getNextAdIndexToPlay(@IntRange(from = -1) int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f57196f;
                if (i12 >= iArr.length || this.f57200j || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public boolean hasUnplayedAds() {
            if (this.f57192b == -1) {
                return true;
            }
            for (int i10 = 0; i10 < this.f57192b; i10++) {
                int i11 = this.f57196f[i10];
                if (i11 == 0 || i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = ((this.f57192b * 31) + this.f57193c) * 31;
            long j10 = this.f57191a;
            int iHashCode = (((((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.f57195e)) * 31) + Arrays.hashCode(this.f57196f)) * 31) + Arrays.hashCode(this.f57197g)) * 31;
            long j11 = this.f57199i;
            return ((((((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f57200j ? 1 : 0)) * 31) + Arrays.hashCode(this.f57198h)) * 31) + (this.f57201k ? 1 : 0);
        }

        public boolean isLivePostrollPlaceholder(boolean z10) {
            return this.f57200j == z10 && isLivePostrollPlaceholder();
        }

        public boolean shouldPlayAdGroup() {
            return this.f57192b == -1 || getFirstAdIndexToPlay() < this.f57192b;
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(f57180l, this.f57191a);
            bundle.putInt(f57181m, this.f57192b);
            bundle.putInt(f57187s, this.f57193c);
            bundle.putParcelableArrayList(f57182n, new ArrayList<>(Arrays.asList(this.f57194d)));
            bundle.putParcelableArrayList(f57188t, d());
            bundle.putIntArray(f57183o, this.f57196f);
            bundle.putLongArray(f57184p, this.f57197g);
            bundle.putLong(f57185q, this.f57199i);
            bundle.putBoolean(f57186r, this.f57200j);
            bundle.putStringArrayList(f57189u, new ArrayList<>(Arrays.asList(this.f57198h)));
            bundle.putBoolean(f57190v, this.f57201k);
            return bundle;
        }

        @CheckResult
        public AdGroup withAdCount(int i10) {
            int[] iArrC = c(this.f57196f, i10);
            long[] jArrB = b(this.f57197g, i10);
            return new AdGroup(this.f57191a, i10, this.f57193c, iArrC, (MediaItem[]) Arrays.copyOf(this.f57195e, i10), jArrB, this.f57199i, this.f57200j, (String[]) Arrays.copyOf(this.f57198h, i10), this.f57201k);
        }

        @CheckResult
        public AdGroup withAdDurationsUs(long[] jArr) {
            int length = jArr.length;
            MediaItem[] mediaItemArr = this.f57195e;
            if (length < mediaItemArr.length) {
                jArr = b(jArr, mediaItemArr.length);
            } else if (this.f57192b != -1 && jArr.length > mediaItemArr.length) {
                jArr = Arrays.copyOf(jArr, mediaItemArr.length);
            }
            return new AdGroup(this.f57191a, this.f57192b, this.f57193c, this.f57196f, this.f57195e, jArr, this.f57199i, this.f57200j, this.f57198h, this.f57201k);
        }

        @CheckResult
        public AdGroup withAdId(String str, @IntRange(from = 0) int i10) {
            int[] iArrC = c(this.f57196f, i10 + 1);
            long[] jArrB = this.f57197g;
            if (jArrB.length != iArrC.length) {
                jArrB = b(jArrB, iArrC.length);
            }
            long[] jArr = jArrB;
            MediaItem[] mediaItemArr = this.f57195e;
            if (mediaItemArr.length != iArrC.length) {
                mediaItemArr = (MediaItem[]) Arrays.copyOf(mediaItemArr, iArrC.length);
            }
            MediaItem[] mediaItemArr2 = mediaItemArr;
            String[] strArr = this.f57198h;
            if (strArr.length != iArrC.length) {
                strArr = (String[]) Arrays.copyOf(strArr, iArrC.length);
            }
            String[] strArr2 = strArr;
            strArr2[i10] = str;
            return new AdGroup(this.f57191a, this.f57192b, this.f57193c, iArrC, mediaItemArr2, jArr, this.f57199i, this.f57200j, strArr2, this.f57201k);
        }

        @CheckResult
        public AdGroup withAdMediaItem(MediaItem mediaItem, @IntRange(from = 0) int i10) {
            int[] iArrC = c(this.f57196f, i10 + 1);
            long[] jArrB = this.f57197g;
            if (jArrB.length != iArrC.length) {
                jArrB = b(jArrB, iArrC.length);
            }
            long[] jArr = jArrB;
            MediaItem[] mediaItemArr = (MediaItem[]) Arrays.copyOf(this.f57195e, iArrC.length);
            mediaItemArr[i10] = mediaItem;
            iArrC[i10] = 1;
            String[] strArr = this.f57198h;
            if (strArr.length != iArrC.length) {
                strArr = (String[]) Arrays.copyOf(strArr, iArrC.length);
            }
            return new AdGroup(this.f57191a, this.f57192b, this.f57193c, iArrC, mediaItemArr, jArr, this.f57199i, this.f57200j, strArr, this.f57201k);
        }

        @CheckResult
        public AdGroup withAdState(int i10, @IntRange(from = 0) int i11) {
            int i12 = this.f57192b;
            Assertions.checkArgument(i12 == -1 || i11 < i12);
            int[] iArrC = c(this.f57196f, i11 + 1);
            int i13 = iArrC[i11];
            Assertions.checkArgument(i13 == 0 || i13 == 1 || i13 == i10);
            long[] jArrB = this.f57197g;
            if (jArrB.length != iArrC.length) {
                jArrB = b(jArrB, iArrC.length);
            }
            long[] jArr = jArrB;
            MediaItem[] mediaItemArr = this.f57195e;
            if (mediaItemArr.length != iArrC.length) {
                mediaItemArr = (MediaItem[]) Arrays.copyOf(mediaItemArr, iArrC.length);
            }
            MediaItem[] mediaItemArr2 = mediaItemArr;
            String[] strArr = this.f57198h;
            if (strArr.length != iArrC.length) {
                strArr = (String[]) Arrays.copyOf(strArr, iArrC.length);
            }
            String[] strArr2 = strArr;
            iArrC[i11] = i10;
            return new AdGroup(this.f57191a, this.f57192b, this.f57193c, iArrC, mediaItemArr2, jArr, this.f57199i, this.f57200j, strArr2, this.f57201k);
        }

        @CheckResult
        @Deprecated
        public AdGroup withAdUri(Uri uri, @IntRange(from = 0) int i10) {
            return withAdMediaItem(MediaItem.fromUri(uri), i10);
        }

        @CheckResult
        public AdGroup withAllAdsReset() {
            if (this.f57192b == -1) {
                return this;
            }
            int[] iArr = this.f57196f;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArrCopyOf[i10];
                if (i11 == 3 || i11 == 2 || i11 == 4) {
                    iArrCopyOf[i10] = this.f57195e[i10] == null ? 0 : 1;
                }
            }
            return new AdGroup(this.f57191a, length, this.f57193c, iArrCopyOf, this.f57195e, this.f57197g, this.f57199i, this.f57200j, this.f57198h, this.f57201k);
        }

        @CheckResult
        public AdGroup withAllAdsSkipped() {
            if (this.f57192b == -1) {
                return new AdGroup(this.f57191a, 0, this.f57193c, new int[0], new MediaItem[0], new long[0], this.f57199i, this.f57200j, this.f57198h, this.f57201k);
            }
            int[] iArr = this.f57196f;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArrCopyOf[i10];
                if (i11 == 1 || i11 == 0) {
                    iArrCopyOf[i10] = 2;
                }
            }
            return new AdGroup(this.f57191a, length, this.f57193c, iArrCopyOf, this.f57195e, this.f57197g, this.f57199i, this.f57200j, this.f57198h, this.f57201k);
        }

        @CheckResult
        public AdGroup withContentResumeOffsetUs(long j10) {
            return new AdGroup(this.f57191a, this.f57192b, this.f57193c, this.f57196f, this.f57195e, this.f57197g, j10, this.f57200j, this.f57198h, this.f57201k);
        }

        @CheckResult
        public AdGroup withIsServerSideInserted(boolean z10) {
            return new AdGroup(this.f57191a, this.f57192b, this.f57193c, this.f57196f, this.f57195e, this.f57197g, this.f57199i, z10, this.f57198h, this.f57201k);
        }

        public AdGroup withLastAdRemoved() {
            int[] iArr = this.f57196f;
            int length = iArr.length - 1;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            MediaItem[] mediaItemArr = (MediaItem[]) Arrays.copyOf(this.f57195e, length);
            long[] jArrCopyOf = this.f57197g;
            if (jArrCopyOf.length > length) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, length);
            }
            long[] jArr = jArrCopyOf;
            return new AdGroup(this.f57191a, length, this.f57193c, iArrCopyOf, mediaItemArr, jArr, Util.sum(jArr), this.f57200j, (String[]) Arrays.copyOf(this.f57198h, length), this.f57201k);
        }

        public AdGroup withOriginalAdCount(int i10) {
            return new AdGroup(this.f57191a, this.f57192b, i10, this.f57196f, this.f57195e, this.f57197g, this.f57199i, this.f57200j, this.f57198h, this.f57201k);
        }

        @CheckResult
        public AdGroup withTimeUs(long j10) {
            return new AdGroup(j10, this.f57192b, this.f57193c, this.f57196f, this.f57195e, this.f57197g, this.f57199i, this.f57200j, this.f57198h, this.f57201k);
        }

        public AdGroup(long j10) {
            this(j10, -1, -1, new int[0], new MediaItem[0], new long[0], 0L, false, new String[0], false);
        }

        public boolean isLivePostrollPlaceholder() {
            return this.f57201k && this.f57191a == Long.MIN_VALUE && this.f57192b == -1;
        }

        private AdGroup(long j10, int i10, int i11, int[] iArr, MediaItem[] mediaItemArr, long[] jArr, long j11, boolean z10, String[] strArr, boolean z11) {
            int i12 = 0;
            Assertions.checkArgument(iArr.length == mediaItemArr.length);
            this.f57191a = j10;
            this.f57192b = i10;
            this.f57193c = i11;
            this.f57196f = iArr;
            this.f57195e = mediaItemArr;
            this.f57197g = jArr;
            this.f57199i = j11;
            this.f57200j = z10;
            this.f57194d = new Uri[mediaItemArr.length];
            while (true) {
                Uri[] uriArr = this.f57194d;
                if (i12 < uriArr.length) {
                    MediaItem mediaItem = mediaItemArr[i12];
                    uriArr[i12] = mediaItem == null ? null : ((MediaItem.LocalConfiguration) Assertions.checkNotNull(mediaItem.f57363b)).f57446a;
                    i12++;
                } else {
                    this.f57198h = strArr;
                    this.f57201k = z11;
                    return;
                }
            }
        }
    }

    public AdPlaybackState(Object obj, long... jArr) {
        this(obj, a(jArr), 0L, -9223372036854775807L, 0);
    }

    private static AdGroup[] a(long[] jArr) {
        int length = jArr.length;
        AdGroup[] adGroupArr = new AdGroup[length];
        for (int i10 = 0; i10 < length; i10++) {
            adGroupArr[i10] = new AdGroup(jArr[i10]);
        }
        return adGroupArr;
    }

    private boolean b(long j10, long j11, int i10) {
        if (j10 == Long.MIN_VALUE) {
            return false;
        }
        AdGroup adGroup = getAdGroup(i10);
        long j12 = adGroup.f57191a;
        return j12 == Long.MIN_VALUE ? j11 == -9223372036854775807L || adGroup.isLivePostrollPlaceholder() || j10 < j11 : j10 < j12;
    }

    public static AdPlaybackState fromAdPlaybackState(Object obj, AdPlaybackState adPlaybackState) {
        int i10 = adPlaybackState.f57175b - adPlaybackState.f57178e;
        AdGroup[] adGroupArr = new AdGroup[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            AdGroup adGroup = adPlaybackState.f57179f[i11];
            long j10 = adGroup.f57191a;
            int i12 = adGroup.f57192b;
            int i13 = adGroup.f57193c;
            int[] iArr = adGroup.f57196f;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            MediaItem[] mediaItemArr = adGroup.f57195e;
            MediaItem[] mediaItemArr2 = (MediaItem[]) Arrays.copyOf(mediaItemArr, mediaItemArr.length);
            long[] jArr = adGroup.f57197g;
            adGroupArr[i11] = new AdGroup(j10, i12, i13, iArrCopyOf, mediaItemArr2, Arrays.copyOf(jArr, jArr.length), adGroup.f57199i, adGroup.f57200j, adGroup.f57198h, adGroup.f57201k);
        }
        return new AdPlaybackState(obj, adGroupArr, adPlaybackState.f57176c, adPlaybackState.f57177d, adPlaybackState.f57178e);
    }

    public static AdPlaybackState fromBundle(Bundle bundle) {
        AdGroup[] adGroupArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f57170i);
        if (parcelableArrayList == null) {
            adGroupArr = new AdGroup[0];
        } else {
            AdGroup[] adGroupArr2 = new AdGroup[parcelableArrayList.size()];
            for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                adGroupArr2[i10] = AdGroup.fromBundle((Bundle) parcelableArrayList.get(i10));
            }
            adGroupArr = adGroupArr2;
        }
        String str = f57171j;
        AdPlaybackState adPlaybackState = f57168g;
        return new AdPlaybackState(null, adGroupArr, bundle.getLong(str, adPlaybackState.f57176c), bundle.getLong(f57172k, adPlaybackState.f57177d), bundle.getInt(f57173l, adPlaybackState.f57178e));
    }

    AdPlaybackState c(int i10, boolean z10, boolean z11) {
        int i11 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup adGroup = adGroupArr[i11];
        if (adGroup.f57201k == z10 && adGroup.f57200j == z11) {
            return this;
        }
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i11] = adGroupArr2[i11].f(z10, z11);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    public boolean endsWithLivePostrollPlaceHolder() {
        int i10 = this.f57175b - 1;
        return i10 >= 0 && isLivePostrollPlaceholder(i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AdPlaybackState.class != obj.getClass()) {
            return false;
        }
        AdPlaybackState adPlaybackState = (AdPlaybackState) obj;
        return Objects.equals(this.f57174a, adPlaybackState.f57174a) && this.f57175b == adPlaybackState.f57175b && this.f57176c == adPlaybackState.f57176c && this.f57177d == adPlaybackState.f57177d && this.f57178e == adPlaybackState.f57178e && Arrays.equals(this.f57179f, adPlaybackState.f57179f);
    }

    public AdGroup getAdGroup(@IntRange(from = 0) int i10) {
        int i11 = this.f57178e;
        return i10 < i11 ? f57169h : this.f57179f[i10 - i11];
    }

    public int getAdGroupIndexAfterPositionUs(long j10, long j11) {
        if (j10 == Long.MIN_VALUE) {
            return -1;
        }
        if (j11 != -9223372036854775807L && j10 >= j11) {
            return -1;
        }
        int i10 = this.f57178e;
        while (i10 < this.f57175b && ((getAdGroup(i10).f57191a != Long.MIN_VALUE && getAdGroup(i10).f57191a <= j10) || !getAdGroup(i10).shouldPlayAdGroup())) {
            i10++;
        }
        if (i10 < this.f57175b) {
            return i10;
        }
        return -1;
    }

    public int getAdGroupIndexForPositionUs(long j10, long j11) {
        int i10 = this.f57175b - 1;
        int i11 = i10 - (isLivePostrollPlaceholder(i10) ? 1 : 0);
        while (i11 >= 0 && b(j10, j11, i11)) {
            i11--;
        }
        if (i11 < 0 || !getAdGroup(i11).hasUnplayedAds()) {
            return -1;
        }
        return i11;
    }

    public int getAdIndexOfAdId(int i10, String str) {
        return getAdGroup(i10).getIndexOfAdId(str);
    }

    public int hashCode() {
        int i10 = this.f57175b * 31;
        Object obj = this.f57174a;
        return ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f57176c)) * 31) + ((int) this.f57177d)) * 31) + this.f57178e) * 31) + Arrays.hashCode(this.f57179f);
    }

    public boolean isAdInErrorState(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        AdGroup adGroup;
        int i12;
        return i10 < this.f57175b && (i12 = (adGroup = getAdGroup(i10)).f57192b) != -1 && i11 < i12 && adGroup.f57196f[i11] == 4;
    }

    public boolean isLivePostrollPlaceholder(int i10) {
        return i10 == this.f57175b - 1 && getAdGroup(i10).isLivePostrollPlaceholder();
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (AdGroup adGroup : this.f57179f) {
            arrayList.add(adGroup.toBundle());
        }
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArrayList(f57170i, arrayList);
        }
        long j10 = this.f57176c;
        AdPlaybackState adPlaybackState = f57168g;
        if (j10 != adPlaybackState.f57176c) {
            bundle.putLong(f57171j, j10);
        }
        long j11 = this.f57177d;
        if (j11 != adPlaybackState.f57177d) {
            bundle.putLong(f57172k, j11);
        }
        int i10 = this.f57178e;
        if (i10 != adPlaybackState.f57178e) {
            bundle.putInt(f57173l, i10);
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AdPlaybackState(adsId=");
        sb2.append(this.f57174a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f57176c);
        sb2.append(", adGroups=[");
        for (int i10 = 0; i10 < this.f57179f.length; i10++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.f57179f[i10].f57191a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < this.f57179f[i10].f57196f.length; i11++) {
                sb2.append("ad(state=");
                int i12 = this.f57179f[i10].f57196f[i11];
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
                sb2.append(this.f57179f[i10].f57197g[i11]);
                sb2.append(')');
                if (i11 < this.f57179f[i10].f57196f.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < this.f57179f.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }

    @CheckResult
    public AdPlaybackState withAdCount(@IntRange(from = 0) int i10, @IntRange(from = 1) int i11) {
        Assertions.checkArgument(i11 > 0);
        int i12 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        if (adGroupArr[i12].f57192b == i11) {
            return this;
        }
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i12] = this.f57179f[i12].withAdCount(i11);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withAdDurationsUs(long[][] jArr) {
        int i10 = 0;
        Assertions.checkArgument(jArr.length == this.f57175b);
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        while (true) {
            int i11 = this.f57175b;
            int i12 = this.f57178e;
            if (i10 >= i11 - i12) {
                return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, i12);
            }
            adGroupArr2[i10] = adGroupArr2[i10].withAdDurationsUs(jArr[i12 + i10]);
            i10++;
        }
    }

    @CheckResult
    public AdPlaybackState withAdGroupTimeUs(@IntRange(from = 0) int i10, long j10) {
        int i11 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i11] = this.f57179f[i11].withTimeUs(j10);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withAdId(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, String str) {
        int i12 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i12] = adGroupArr2[i12].withAdId(str, i11);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withAdLoadError(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        int i12 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i12] = adGroupArr2[i12].withAdState(4, i11);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withAdResumePositionUs(long j10) {
        return this.f57176c == j10 ? this : new AdPlaybackState(this.f57174a, this.f57179f, j10, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withAdsId(Object obj) {
        return new AdPlaybackState(obj, this.f57179f, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withAvailableAd(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        return withAvailableAdMediaItem(i10, i11, MediaItem.fromUri(Uri.EMPTY));
    }

    @CheckResult
    public AdPlaybackState withAvailableAdMediaItem(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, MediaItem mediaItem) {
        MediaItem.LocalConfiguration localConfiguration;
        int i12 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        Assertions.checkState(adGroupArr2[i12].f57200j || !((localConfiguration = mediaItem.f57363b) == null || localConfiguration.f57446a.equals(Uri.EMPTY)));
        adGroupArr2[i12] = adGroupArr2[i12].withAdMediaItem(mediaItem, i11);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    @Deprecated
    public AdPlaybackState withAvailableAdUri(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, Uri uri) {
        return withAvailableAdMediaItem(i10, i11, MediaItem.fromUri(uri));
    }

    @CheckResult
    public AdPlaybackState withContentDurationUs(long j10) {
        return this.f57177d == j10 ? this : new AdPlaybackState(this.f57174a, this.f57179f, this.f57176c, j10, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withContentResumeOffsetUs(@IntRange(from = 0) int i10, long j10) {
        int i11 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        if (adGroupArr[i11].f57199i == j10) {
            return this;
        }
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i11] = adGroupArr2[i11].withContentResumeOffsetUs(j10);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withIsServerSideInserted(@IntRange(from = 0) int i10, boolean z10) {
        int i11 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        if (adGroupArr[i11].f57200j == z10) {
            return this;
        }
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i11] = adGroupArr2[i11].withIsServerSideInserted(z10);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withLastAdRemoved(@IntRange(from = 0) int i10) {
        int i11 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i11] = adGroupArr2[i11].withLastAdRemoved();
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @Deprecated
    public AdPlaybackState withLivePostrollPlaceholderAppended() {
        return withLivePostrollPlaceholderAppended(true);
    }

    @CheckResult
    public AdPlaybackState withNewAdGroup(@IntRange(from = 0) int i10, long j10) {
        int i11 = i10 - this.f57178e;
        AdGroup adGroup = new AdGroup(j10);
        AdGroup[] adGroupArr = (AdGroup[]) Util.nullSafeArrayAppend(this.f57179f, adGroup);
        System.arraycopy(adGroupArr, i11, adGroupArr, i11 + 1, this.f57179f.length - i11);
        adGroupArr[i11] = adGroup;
        return new AdPlaybackState(this.f57174a, adGroupArr, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withOriginalAdCount(@IntRange(from = 0) int i10, int i11) {
        int i12 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        if (adGroupArr[i12].f57193c == i11) {
            return this;
        }
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i12] = adGroupArr2[i12].withOriginalAdCount(i11);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withPlayedAd(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        int i12 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i12] = adGroupArr2[i12].withAdState(3, i11);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withRemovedAdGroupCount(@IntRange(from = 0) int i10) {
        int i11 = this.f57178e;
        if (i11 == i10) {
            return this;
        }
        Assertions.checkArgument(i10 > i11);
        int i12 = this.f57175b - i10;
        AdGroup[] adGroupArr = new AdGroup[i12];
        System.arraycopy(this.f57179f, i10 - this.f57178e, adGroupArr, 0, i12);
        return new AdPlaybackState(this.f57174a, adGroupArr, this.f57176c, this.f57177d, i10);
    }

    @CheckResult
    public AdPlaybackState withResetAdGroup(@IntRange(from = 0) int i10) {
        int i11 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i11] = adGroupArr2[i11].withAllAdsReset();
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withSkippedAd(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        int i12 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i12] = adGroupArr2[i12].withAdState(2, i11);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    @CheckResult
    public AdPlaybackState withSkippedAdGroup(@IntRange(from = 0) int i10) {
        int i11 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i11] = adGroupArr2[i11].withAllAdsSkipped();
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }

    public boolean isLivePostrollPlaceholder(int i10, boolean z10) {
        return i10 == this.f57175b - 1 && getAdGroup(i10).isLivePostrollPlaceholder(z10);
    }

    public AdPlaybackState withLivePostrollPlaceholderAppended(boolean z10) {
        return withNewAdGroup(this.f57175b, Long.MIN_VALUE).c(this.f57175b, true, z10);
    }

    private AdPlaybackState(Object obj, AdGroup[] adGroupArr, long j10, long j11, int i10) {
        this.f57174a = obj;
        this.f57176c = j10;
        this.f57177d = j11;
        this.f57175b = adGroupArr.length + i10;
        this.f57179f = adGroupArr;
        this.f57178e = i10;
    }

    public boolean endsWithLivePostrollPlaceHolder(boolean z10) {
        int i10 = this.f57175b - 1;
        return i10 >= 0 && isLivePostrollPlaceholder(i10, z10);
    }

    @CheckResult
    public AdPlaybackState withAdDurationsUs(@IntRange(from = 0) int i10, long... jArr) {
        int i11 = i10 - this.f57178e;
        AdGroup[] adGroupArr = this.f57179f;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.nullSafeArrayCopy(adGroupArr, adGroupArr.length);
        adGroupArr2[i11] = adGroupArr2[i11].withAdDurationsUs(jArr);
        return new AdPlaybackState(this.f57174a, adGroupArr2, this.f57176c, this.f57177d, this.f57178e);
    }
}
