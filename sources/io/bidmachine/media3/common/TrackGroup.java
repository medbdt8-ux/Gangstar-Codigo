package io.bidmachine.media3.common;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.BundleCollectionUtil;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class TrackGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f57685f = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f57686g = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f57688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Format[] f57690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f57691e;

    public TrackGroup(Format... formatArr) {
        this("", formatArr);
    }

    private static void a(String str, String str2, String str3, int i10) {
        Log.e("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i10 + ")"));
    }

    private static String b(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int c(int i10) {
        return i10 | 16384;
    }

    private void d() {
        String strB = b(this.f57690d[0].f57298d);
        int iC = c(this.f57690d[0].f57300f);
        int i10 = 1;
        while (true) {
            Format[] formatArr = this.f57690d;
            if (i10 >= formatArr.length) {
                return;
            }
            if (!strB.equals(b(formatArr[i10].f57298d))) {
                Format[] formatArr2 = this.f57690d;
                a("languages", formatArr2[0].f57298d, formatArr2[i10].f57298d, i10);
                return;
            } else {
                if (iC != c(this.f57690d[i10].f57300f)) {
                    a("role flags", Integer.toBinaryString(this.f57690d[0].f57300f), Integer.toBinaryString(this.f57690d[i10].f57300f), i10);
                    return;
                }
                i10++;
            }
        }
    }

    public static TrackGroup fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f57685f);
        return new TrackGroup(bundle.getString(f57686g, ""), (Format[]) (parcelableArrayList == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new com.google.common.base.d() { // from class: io.bidmachine.media3.common.y
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return Format.fromBundle((Bundle) obj);
            }
        }, parcelableArrayList)).toArray(new Format[0]));
    }

    @CheckResult
    public TrackGroup copyWithId(String str) {
        return new TrackGroup(str, this.f57690d);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackGroup.class != obj.getClass()) {
            return false;
        }
        TrackGroup trackGroup = (TrackGroup) obj;
        return this.f57688b.equals(trackGroup.f57688b) && Arrays.equals(this.f57690d, trackGroup.f57690d);
    }

    public Format getFormat(int i10) {
        return this.f57690d[i10];
    }

    public int hashCode() {
        if (this.f57691e == 0) {
            this.f57691e = ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f57688b.hashCode()) * 31) + Arrays.hashCode(this.f57690d);
        }
        return this.f57691e;
    }

    public int indexOf(Format format) {
        int i10 = 0;
        while (true) {
            Format[] formatArr = this.f57690d;
            if (i10 >= formatArr.length) {
                return -1;
            }
            if (format == formatArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f57690d.length);
        for (Format format : this.f57690d) {
            arrayList.add(format.toBundle());
        }
        bundle.putParcelableArrayList(f57685f, arrayList);
        bundle.putString(f57686g, this.f57688b);
        return bundle;
    }

    public String toString() {
        return this.f57688b + ": " + Arrays.toString(this.f57690d);
    }

    public TrackGroup(String str, Format... formatArr) {
        Assertions.checkArgument(formatArr.length > 0);
        this.f57688b = str;
        this.f57690d = formatArr;
        this.f57687a = formatArr.length;
        int trackType = MimeTypes.getTrackType(formatArr[0].f57309o);
        this.f57689c = trackType == -1 ? MimeTypes.getTrackType(formatArr[0].f57308n) : trackType;
        d();
    }
}
