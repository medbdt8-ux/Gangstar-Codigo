package io.bidmachine.media3.common;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class ColorInfo {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ColorInfo f57227h = new b().setColorSpace(1).setColorRange(2).setColorTransfer(3).build();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ColorInfo f57228i = new b().setColorSpace(1).setColorRange(1).setColorTransfer(2).build();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f57229j = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f57230k = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f57231l = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f57232m = Util.intToStringMaxRadix(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f57233n = Util.intToStringMaxRadix(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f57234o = Util.intToStringMaxRadix(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f57238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f57240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f57241g;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f57242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f57243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f57244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f57245d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f57246e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f57247f;

        public ColorInfo build() {
            return new ColorInfo(this.f57242a, this.f57243b, this.f57244c, this.f57245d, this.f57246e, this.f57247f);
        }

        public b setChromaBitdepth(int i10) {
            this.f57247f = i10;
            return this;
        }

        public b setColorRange(int i10) {
            this.f57243b = i10;
            return this;
        }

        public b setColorSpace(int i10) {
            this.f57242a = i10;
            return this;
        }

        public b setColorTransfer(int i10) {
            this.f57244c = i10;
            return this;
        }

        public b setHdrStaticInfo(@Nullable byte[] bArr) {
            this.f57245d = bArr;
            return this;
        }

        public b setLumaBitdepth(int i10) {
            this.f57246e = i10;
            return this;
        }

        public b() {
            this.f57242a = -1;
            this.f57243b = -1;
            this.f57244c = -1;
            this.f57246e = -1;
            this.f57247f = -1;
        }

        private b(ColorInfo colorInfo) {
            this.f57242a = colorInfo.f57235a;
            this.f57243b = colorInfo.f57236b;
            this.f57244c = colorInfo.f57237c;
            this.f57245d = colorInfo.f57238d;
            this.f57246e = colorInfo.f57239e;
            this.f57247f = colorInfo.f57240f;
        }
    }

    private static String a(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Chroma";
    }

    private static String b(int i10) {
        if (i10 == -1) {
            return "Unset color range";
        }
        if (i10 == 1) {
            return "Full range";
        }
        if (i10 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i10;
    }

    private static String c(int i10) {
        if (i10 == -1) {
            return "Unset color space";
        }
        if (i10 == 6) {
            return "BT2020";
        }
        if (i10 == 1) {
            return "BT709";
        }
        if (i10 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i10;
    }

    public static int colorSpaceToIsoColorPrimaries(int i10) {
        if (i10 != 2) {
            return i10 != 6 ? 1 : 9;
        }
        return 5;
    }

    public static int colorSpaceToIsoMatrixCoefficients(int i10) {
        if (i10 != 2) {
            return i10 != 6 ? 1 : 9;
        }
        return 6;
    }

    public static int colorTransferToIsoTransferCharacteristics(int i10) {
        if (i10 == 1) {
            return 8;
        }
        if (i10 == 2) {
            return 13;
        }
        if (i10 == 6) {
            return 16;
        }
        if (i10 != 7) {
            return i10 != 10 ? 1 : 4;
        }
        return 18;
    }

    private static String d(int i10) {
        if (i10 == -1) {
            return "Unset color transfer";
        }
        if (i10 == 10) {
            return "Gamma 2.2";
        }
        if (i10 == 1) {
            return "Linear";
        }
        if (i10 == 2) {
            return "sRGB";
        }
        if (i10 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i10 == 6) {
            return "ST2084 PQ";
        }
        if (i10 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i10;
    }

    private static String e(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Luma";
    }

    public static ColorInfo fromBundle(Bundle bundle) {
        return new ColorInfo(bundle.getInt(f57229j, -1), bundle.getInt(f57230k, -1), bundle.getInt(f57231l, -1), bundle.getByteArray(f57232m), bundle.getInt(f57233n, -1), bundle.getInt(f57234o, -1));
    }

    public static boolean isEquivalentToAssumedSdrDefault(@Nullable ColorInfo colorInfo) {
        int i10;
        int i11;
        int i12;
        int i13;
        if (colorInfo == null) {
            return true;
        }
        int i14 = colorInfo.f57235a;
        return (i14 == -1 || i14 == 1 || i14 == 2) && ((i10 = colorInfo.f57236b) == -1 || i10 == 2) && (((i11 = colorInfo.f57237c) == -1 || i11 == 3) && colorInfo.f57238d == null && (((i12 = colorInfo.f57240f) == -1 || i12 == 8) && ((i13 = colorInfo.f57239e) == -1 || i13 == 8)));
    }

    public static boolean isTransferHdr(@Nullable ColorInfo colorInfo) {
        int i10;
        return colorInfo != null && ((i10 = colorInfo.f57237c) == 7 || i10 == 6);
    }

    public static int isoColorPrimariesToColorSpace(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int isoTransferCharacteristicsToColorTransfer(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 4) {
            return 10;
        }
        if (i10 == 13) {
            return 2;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    public b buildUpon() {
        return new b();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ColorInfo.class != obj.getClass()) {
            return false;
        }
        ColorInfo colorInfo = (ColorInfo) obj;
        return this.f57235a == colorInfo.f57235a && this.f57236b == colorInfo.f57236b && this.f57237c == colorInfo.f57237c && Arrays.equals(this.f57238d, colorInfo.f57238d) && this.f57239e == colorInfo.f57239e && this.f57240f == colorInfo.f57240f;
    }

    public int hashCode() {
        if (this.f57241g == 0) {
            this.f57241g = ((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f57235a) * 31) + this.f57236b) * 31) + this.f57237c) * 31) + Arrays.hashCode(this.f57238d)) * 31) + this.f57239e) * 31) + this.f57240f;
        }
        return this.f57241g;
    }

    public boolean isBitdepthValid() {
        return (this.f57239e == -1 || this.f57240f == -1) ? false : true;
    }

    public boolean isDataSpaceValid() {
        return (this.f57235a == -1 || this.f57236b == -1 || this.f57237c == -1) ? false : true;
    }

    public boolean isValid() {
        return isBitdepthValid() || isDataSpaceValid();
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f57229j, this.f57235a);
        bundle.putInt(f57230k, this.f57236b);
        bundle.putInt(f57231l, this.f57237c);
        bundle.putByteArray(f57232m, this.f57238d);
        bundle.putInt(f57233n, this.f57239e);
        bundle.putInt(f57234o, this.f57240f);
        return bundle;
    }

    public String toLogString() {
        String str;
        String invariant = isDataSpaceValid() ? Util.formatInvariant("%s/%s/%s", c(this.f57235a), b(this.f57236b), d(this.f57237c)) : "NA/NA/NA";
        if (isBitdepthValid()) {
            str = this.f57239e + "/" + this.f57240f;
        } else {
            str = "NA/NA";
        }
        return invariant + "/" + str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ColorInfo(");
        sb2.append(c(this.f57235a));
        sb2.append(", ");
        sb2.append(b(this.f57236b));
        sb2.append(", ");
        sb2.append(d(this.f57237c));
        sb2.append(", ");
        sb2.append(this.f57238d != null);
        sb2.append(", ");
        sb2.append(e(this.f57239e));
        sb2.append(", ");
        sb2.append(a(this.f57240f));
        sb2.append(")");
        return sb2.toString();
    }

    private ColorInfo(int i10, int i11, int i12, byte[] bArr, int i13, int i14) {
        this.f57235a = i10;
        this.f57236b = i11;
        this.f57237c = i12;
        this.f57238d = bArr;
        this.f57239e = i13;
        this.f57240f = i14;
    }
}
