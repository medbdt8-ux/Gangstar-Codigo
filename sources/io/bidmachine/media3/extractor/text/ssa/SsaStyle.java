package io.bidmachine.media3.extractor.text.ssa;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
final class SsaStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f62291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f62292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f62293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f62294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f62295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f62296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f62297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f62298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f62299j;

    static final class Format {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f62302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f62303d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f62304e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f62305f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f62306g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f62307h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f62308i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f62309j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f62310k;

        private Format(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
            this.f62300a = i10;
            this.f62301b = i11;
            this.f62302c = i12;
            this.f62303d = i13;
            this.f62304e = i14;
            this.f62305f = i15;
            this.f62306g = i16;
            this.f62307h = i17;
            this.f62308i = i18;
            this.f62309j = i19;
            this.f62310k = i20;
        }

        @Nullable
        public static Format fromFormatLine(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            for (int i20 = 0; i20 < strArrSplit.length; i20++) {
                String lowerCase = Ascii.toLowerCase(strArrSplit[i20].trim());
                lowerCase.hashCode();
                switch (lowerCase) {
                    case "italic":
                        i16 = i20;
                        break;
                    case "underline":
                        i17 = i20;
                        break;
                    case "strikeout":
                        i18 = i20;
                        break;
                    case "primarycolour":
                        i12 = i20;
                        break;
                    case "bold":
                        i15 = i20;
                        break;
                    case "name":
                        i10 = i20;
                        break;
                    case "fontsize":
                        i14 = i20;
                        break;
                    case "borderstyle":
                        i19 = i20;
                        break;
                    case "alignment":
                        i11 = i20;
                        break;
                    case "outlinecolour":
                        i13 = i20;
                        break;
                }
            }
            if (i10 != -1) {
                return new Format(i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, strArrSplit.length);
            }
            return null;
        }
    }

    static final class Overrides {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f62311c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f62312d = Pattern.compile(Util.formatInvariant("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Pattern f62313e = Pattern.compile(Util.formatInvariant("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Pattern f62314f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final PointF f62316b;

        private Overrides(int i10, PointF pointF) {
            this.f62315a = i10;
            this.f62316b = pointF;
        }

        private static int a(String str) {
            Matcher matcher = f62314f.matcher(str);
            if (matcher.find()) {
                return SsaStyle.d((String) Assertions.checkNotNull(matcher.group(1)));
            }
            return -1;
        }

        private static PointF b(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f62312d.matcher(str);
            Matcher matcher2 = f62313e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    Log.i("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) Assertions.checkNotNull(strGroup)).trim()), Float.parseFloat(((String) Assertions.checkNotNull(strGroup2)).trim()));
        }

        public static Overrides parseFromDialogue(String str) {
            Matcher matcher = f62311c.matcher(str);
            PointF pointF = null;
            int i10 = -1;
            while (matcher.find()) {
                String str2 = (String) Assertions.checkNotNull(matcher.group(1));
                try {
                    PointF pointFB = b(str2);
                    if (pointFB != null) {
                        pointF = pointFB;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iA = a(str2);
                    if (iA != -1) {
                        i10 = iA;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new Overrides(i10, pointF);
        }

        public static String stripStyleOverrides(String str) {
            return f62311c.matcher(str).replaceAll("");
        }
    }

    private SsaStyle(String str, int i10, Integer num, Integer num2, float f10, boolean z10, boolean z11, boolean z12, boolean z13, int i11) {
        this.f62290a = str;
        this.f62291b = i10;
        this.f62292c = num;
        this.f62293d = num2;
        this.f62294e = f10;
        this.f62295f = z10;
        this.f62296g = z11;
        this.f62297h = z12;
        this.f62298i = z13;
        this.f62299j = i11;
    }

    private static boolean b(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static boolean c(int i10) {
        return i10 == 1 || i10 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (b(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        Log.w("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    private static boolean e(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e10) {
            Log.w("SsaStyle", "Failed to parse boolean value: '" + str + "'", e10);
            return false;
        }
    }

    private static int f(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (c(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        Log.w("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    @Nullable
    public static SsaStyle fromStyleLine(String str, Format format) {
        Assertions.checkArgument(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i10 = format.f62310k;
        if (length != i10) {
            Log.w("SsaStyle", Util.formatInvariant("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i10), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[format.f62300a].trim();
            int i11 = format.f62301b;
            int iD = i11 != -1 ? d(strArrSplit[i11].trim()) : -1;
            int i12 = format.f62302c;
            Integer color = i12 != -1 ? parseColor(strArrSplit[i12].trim()) : null;
            int i13 = format.f62303d;
            Integer color2 = i13 != -1 ? parseColor(strArrSplit[i13].trim()) : null;
            int i14 = format.f62304e;
            float fG = i14 != -1 ? g(strArrSplit[i14].trim()) : -3.4028235E38f;
            int i15 = format.f62305f;
            boolean z10 = i15 != -1 && e(strArrSplit[i15].trim());
            int i16 = format.f62306g;
            boolean z11 = i16 != -1 && e(strArrSplit[i16].trim());
            int i17 = format.f62307h;
            boolean z12 = i17 != -1 && e(strArrSplit[i17].trim());
            int i18 = format.f62308i;
            boolean z13 = i18 != -1 && e(strArrSplit[i18].trim());
            int i19 = format.f62309j;
            return new SsaStyle(strTrim, iD, color, color2, fG, z10, z11, z12, z13, i19 != -1 ? f(strArrSplit[i19].trim()) : -1);
        } catch (RuntimeException e10) {
            Log.w("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e10);
            return null;
        }
    }

    private static float g(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e10) {
            Log.w("SsaStyle", "Failed to parse font size: '" + str + "'", e10);
            return -3.4028235E38f;
        }
    }

    @Nullable
    @ColorInt
    public static Integer parseColor(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            Assertions.checkArgument(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(Ints.checkedCast(((j10 >> 24) & 255) ^ 255), Ints.checkedCast(j10 & 255), Ints.checkedCast((j10 >> 8) & 255), Ints.checkedCast((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            Log.w("SsaStyle", "Failed to parse color expression: '" + str + "'", e10);
            return null;
        }
    }
}
