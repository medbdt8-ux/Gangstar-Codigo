package com.google.android.exoplayer2.source;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.collect.ImmutableList;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g.a f23960g = new g.a() { // from class: com.google.android.exoplayer2.source.y0
        @Override // com.google.android.exoplayer2.g.a
        public final com.google.android.exoplayer2.g fromBundle(Bundle bundle) {
            return z0.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23963c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Format[] f23964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f23965f;

    public z0(Format... formatArr) {
        this("", formatArr);
    }

    private static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ z0 c(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(b(0));
        return new z0(bundle.getString(b(1), ""), (Format[]) (parcelableArrayList == null ? ImmutableList.of() : BundleableUtil.fromBundleList(Format.I, parcelableArrayList)).toArray(new Format[0]));
    }

    private static void d(String str, String str2, String str3, int i10) {
        Log.e("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i10 + ")"));
    }

    private static String e(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int f(int i10) {
        return i10 | 16384;
    }

    private void g() {
        String strE = e(this.f23964e[0].f21089c);
        int iF = f(this.f23964e[0].f21091f);
        int i10 = 1;
        while (true) {
            Format[] formatArr = this.f23964e;
            if (i10 >= formatArr.length) {
                return;
            }
            if (!strE.equals(e(formatArr[i10].f21089c))) {
                Format[] formatArr2 = this.f23964e;
                d("languages", formatArr2[0].f21089c, formatArr2[i10].f21089c, i10);
                return;
            } else {
                if (iF != f(this.f23964e[i10].f21091f)) {
                    d("role flags", Integer.toBinaryString(this.f23964e[0].f21091f), Integer.toBinaryString(this.f23964e[i10].f21091f), i10);
                    return;
                }
                i10++;
            }
        }
    }

    @CheckResult
    public z0 copyWithId(String str) {
        return new z0(str, this.f23964e);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z0.class != obj.getClass()) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.f23962b.equals(z0Var.f23962b) && Arrays.equals(this.f23964e, z0Var.f23964e);
    }

    public Format getFormat(int i10) {
        return this.f23964e[i10];
    }

    public int hashCode() {
        if (this.f23965f == 0) {
            this.f23965f = ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f23962b.hashCode()) * 31) + Arrays.hashCode(this.f23964e);
        }
        return this.f23965f;
    }

    public int indexOf(Format format) {
        int i10 = 0;
        while (true) {
            Format[] formatArr = this.f23964e;
            if (i10 >= formatArr.length) {
                return -1;
            }
            if (format == formatArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f23964e.length);
        for (Format format : this.f23964e) {
            arrayList.add(format.toBundle(true));
        }
        bundle.putParcelableArrayList(b(0), arrayList);
        bundle.putString(b(1), this.f23962b);
        return bundle;
    }

    public z0(String str, Format... formatArr) {
        Assertions.checkArgument(formatArr.length > 0);
        this.f23962b = str;
        this.f23964e = formatArr;
        this.f23961a = formatArr.length;
        int trackType = MimeTypes.getTrackType(formatArr[0].f21098m);
        this.f23963c = trackType == -1 ? MimeTypes.getTrackType(formatArr[0].f21097l) : trackType;
        g();
    }
}
