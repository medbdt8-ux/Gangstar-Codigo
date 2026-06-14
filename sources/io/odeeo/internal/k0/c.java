package io.odeeo.internal.k0;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f72758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    @ColorInt
    public final Integer f72759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f72760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f72761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f72762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f72763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f72764h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f72766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f72767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f72768d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f72769e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f72770f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f72771g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f72772h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f72773i;

        public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f72765a = i10;
            this.f72766b = i11;
            this.f72767c = i12;
            this.f72768d = i13;
            this.f72769e = i14;
            this.f72770f = i15;
            this.f72771g = i16;
            this.f72772h = i17;
            this.f72773i = i18;
        }

        @Nullable
        public static a fromFormatLine(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            for (int i18 = 0; i18 < strArrSplit.length; i18++) {
                String lowerCase = io.odeeo.internal.v0.c.toLowerCase(strArrSplit[i18].trim());
                lowerCase.hashCode();
                switch (lowerCase) {
                    case "italic":
                        i15 = i18;
                        break;
                    case "underline":
                        i16 = i18;
                        break;
                    case "strikeout":
                        i17 = i18;
                        break;
                    case "primarycolour":
                        i12 = i18;
                        break;
                    case "bold":
                        i14 = i18;
                        break;
                    case "name":
                        i10 = i18;
                        break;
                    case "fontsize":
                        i13 = i18;
                        break;
                    case "alignment":
                        i11 = i18;
                        break;
                }
            }
            if (i10 != -1) {
                return new a(i10, i11, i12, i13, i14, i15, i16, i17, strArrSplit.length);
            }
            return null;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Pattern f72774c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Pattern f72775d = Pattern.compile(g0.formatInvariant("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Pattern f72776e = Pattern.compile(g0.formatInvariant("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Pattern f72777f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final PointF f72779b;

        public b(int i10, @Nullable PointF pointF) {
            this.f72778a = i10;
            this.f72779b = pointF;
        }

        public static int a(String str) {
            Matcher matcher = f72777f.matcher(str);
            if (matcher.find()) {
                return c.b((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(1)));
            }
            return -1;
        }

        @Nullable
        public static PointF b(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f72775d.matcher(str);
            Matcher matcher2 = f72776e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    p.i("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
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
            return new PointF(Float.parseFloat(((String) io.odeeo.internal.s0.a.checkNotNull(strGroup)).trim()), Float.parseFloat(((String) io.odeeo.internal.s0.a.checkNotNull(strGroup2)).trim()));
        }

        public static b parseFromDialogue(String str) {
            Matcher matcher = f72774c.matcher(str);
            PointF pointF = null;
            int i10 = -1;
            while (matcher.find()) {
                String str2 = (String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(1));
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
            return new b(i10, pointF);
        }

        public static String stripStyleOverrides(String str) {
            return f72774c.matcher(str).replaceAll("");
        }
    }

    public c(String str, int i10, @Nullable @ColorInt Integer num, float f10, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f72757a = str;
        this.f72758b = i10;
        this.f72759c = num;
        this.f72760d = f10;
        this.f72761e = z10;
        this.f72762f = z11;
        this.f72763g = z12;
        this.f72764h = z13;
    }

    public static boolean a(int i10) {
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

    public static int b(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (a(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        p.w("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    public static boolean c(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e10) {
            p.w("SsaStyle", "Failed to parse boolean value: '" + str + "'", e10);
            return false;
        }
    }

    public static float d(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e10) {
            p.w("SsaStyle", "Failed to parse font size: '" + str + "'", e10);
            return -3.4028235E38f;
        }
    }

    @Nullable
    public static c fromStyleLine(String str, a aVar) {
        io.odeeo.internal.s0.a.checkArgument(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i10 = aVar.f72773i;
        if (length != i10) {
            p.w("SsaStyle", g0.formatInvariant("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i10), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f72765a].trim();
            int i11 = aVar.f72766b;
            int iB = i11 != -1 ? b(strArrSplit[i11].trim()) : -1;
            int i12 = aVar.f72767c;
            Integer color = i12 != -1 ? parseColor(strArrSplit[i12].trim()) : null;
            int i13 = aVar.f72768d;
            float fD = i13 != -1 ? d(strArrSplit[i13].trim()) : -3.4028235E38f;
            int i14 = aVar.f72769e;
            boolean z10 = i14 != -1 && c(strArrSplit[i14].trim());
            int i15 = aVar.f72770f;
            boolean z11 = i15 != -1 && c(strArrSplit[i15].trim());
            int i16 = aVar.f72771g;
            boolean z12 = i16 != -1 && c(strArrSplit[i16].trim());
            int i17 = aVar.f72772h;
            return new c(strTrim, iB, color, fD, z10, z11, z12, i17 != -1 && c(strArrSplit[i17].trim()));
        } catch (RuntimeException e10) {
            p.w("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e10);
            return null;
        }
    }

    @Nullable
    @ColorInt
    public static Integer parseColor(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            io.odeeo.internal.s0.a.checkArgument(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(io.odeeo.internal.y0.d.checkedCast(((j10 >> 24) & 255) ^ 255), io.odeeo.internal.y0.d.checkedCast(j10 & 255), io.odeeo.internal.y0.d.checkedCast((j10 >> 8) & 255), io.odeeo.internal.y0.d.checkedCast((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            p.w("SsaStyle", "Failed to parse color expression: '" + str + "'", e10);
            return null;
        }
    }
}
