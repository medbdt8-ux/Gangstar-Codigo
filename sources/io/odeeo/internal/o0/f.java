package io.odeeo.internal.o0;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import com.ironsource.C3411b4;
import com.tapjoy.TJAdUnitConstants;
import io.odeeo.internal.f0.a;
import io.odeeo.internal.o0.f;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.x;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f73559a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f73560b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<String, Integer> f73561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<String, Integer> f73562d;

    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Comparator<b> f73563c = new Comparator() { // from class: rb.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((f.b) obj).f73564a.f73567b, ((f.b) obj2).f73564a.f73567b);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f73564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73565b;

        public b(c cVar, int i10) {
            this.f73564a = cVar;
            this.f73565b = i10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f73566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f73568c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set<String> f73569d;

        public c(String str, int i10, String str2, Set<String> set) {
            this.f73567b = i10;
            this.f73566a = str;
            this.f73568c = str2;
            this.f73569d = set;
        }

        public static c buildStartTag(String str, int i10) {
            String str2;
            String strTrim = str.trim();
            io.odeeo.internal.s0.a.checkArgument(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrSplit = g0.split(strTrim, "\\.");
            String str3 = strArrSplit[0];
            HashSet hashSet = new HashSet();
            for (int i11 = 1; i11 < strArrSplit.length; i11++) {
                hashSet.add(strArrSplit[i11]);
            }
            return new c(str3, i10, str2, hashSet);
        }

        public static c buildWholeCueVirtualTag() {
            return new c("", 0, "", Collections.emptySet());
        }
    }

    public static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.o0.d f73571b;

        public d(int i10, io.odeeo.internal.o0.d dVar) {
            this.f73570a = i10;
            this.f73571b = dVar;
        }

        @Override // java.lang.Comparable
        public int compareTo(d dVar) {
            return Integer.compare(this.f73570a, dVar.f73570a);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f73574c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f73572a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f73573b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f73575d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f73576e = -3.4028235E38f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f73577f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f73578g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f73579h = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f73580i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f73581j = 1.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f73582k = Integer.MIN_VALUE;

        public static float a(float f10, int i10) {
            if (f10 == -3.4028235E38f || i10 != 0 || (f10 >= 0.0f && f10 <= 1.0f)) {
                return f10 != -3.4028235E38f ? f10 : i10 == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        public static float b(int i10) {
            if (i10 != 4) {
                return i10 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        public static int c(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 3) {
                return 2;
            }
            if (i10 != 4) {
                return i10 != 5 ? 1 : 2;
            }
            return 0;
        }

        public io.odeeo.internal.o0.e build() {
            return new io.odeeo.internal.o0.e(toCueBuilder().build(), this.f73572a, this.f73573b);
        }

        public a.b toCueBuilder() {
            float fB = this.f73579h;
            if (fB == -3.4028235E38f) {
                fB = b(this.f73575d);
            }
            int iC = this.f73580i;
            if (iC == Integer.MIN_VALUE) {
                iC = c(this.f73575d);
            }
            a.b verticalType = new a.b().setTextAlignment(a(this.f73575d)).setLine(a(this.f73576e, this.f73577f), this.f73577f).setLineAnchor(this.f73578g).setPosition(fB).setPositionAnchor(iC).setSize(Math.min(this.f73581j, a(iC, fB))).setVerticalType(this.f73582k);
            CharSequence charSequence = this.f73574c;
            if (charSequence != null) {
                verticalType.setText(charSequence);
            }
            return verticalType;
        }

        @Nullable
        public static Layout.Alignment a(int i10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            p.w("WebvttCueParser", "Unknown textAlignment: " + i10);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        public static float a(int i10, float f10) {
            if (i10 == 0) {
                return 1.0f - f10;
            }
            if (i10 == 1) {
                return f10 <= 0.5f ? f10 * 2.0f : (1.0f - f10) * 2.0f;
            }
            if (i10 == 2) {
                return f10;
            }
            throw new IllegalStateException(String.valueOf(i10));
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f73561c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f73562d = Collections.unmodifiableMap(map2);
    }

    public static io.odeeo.internal.f0.a a(CharSequence charSequence) {
        e eVar = new e();
        eVar.f73574c = charSequence;
        return eVar.toCueBuilder().build();
    }

    public static void b(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f73578g = d(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            eVar.f73576e = h.parsePercentage(str);
            eVar.f73577f = 0;
        } else {
            eVar.f73576e = Integer.parseInt(str);
            eVar.f73577f = 1;
        }
    }

    public static a.b c(String str) {
        e eVar = new e();
        a(str, eVar);
        return eVar.toCueBuilder();
    }

    public static int d(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                p.w("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    public static int e(String str) {
        str.hashCode();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                p.w("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    public static int f(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                p.w("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    public static int g(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        p.w("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }

    @Nullable
    public static io.odeeo.internal.o0.e parseCue(x xVar, List<io.odeeo.internal.o0.d> list) {
        String line = xVar.readLine();
        if (line == null) {
            return null;
        }
        Pattern pattern = f73559a;
        Matcher matcher = pattern.matcher(line);
        if (matcher.matches()) {
            return a((String) null, matcher, xVar, list);
        }
        String line2 = xVar.readLine();
        if (line2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(line2);
        if (matcher2.matches()) {
            return a(line.trim(), matcher2, xVar, list);
        }
        return null;
    }

    public static SpannedString a(@Nullable String str, String str2, List<io.odeeo.internal.o0.d> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < str2.length()) {
            char cCharAt = str2.charAt(i10);
            if (cCharAt == '&') {
                i10++;
                int iIndexOf = str2.indexOf(59, i10);
                int iIndexOf2 = str2.indexOf(32, i10);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    a(str2.substring(i10, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i10 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i10++;
            } else {
                int iA = i10 + 1;
                if (iA < str2.length()) {
                    boolean z10 = str2.charAt(iA) == '/';
                    iA = a(str2, iA);
                    int i11 = iA - 2;
                    boolean z11 = str2.charAt(i11) == '/';
                    int i12 = i10 + (z10 ? 2 : 1);
                    if (!z11) {
                        i11 = iA - 1;
                    }
                    String strSubstring = str2.substring(i12, i11);
                    if (!strSubstring.trim().isEmpty()) {
                        String strA = a(strSubstring);
                        if (b(strA)) {
                            if (z10) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    a(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (!arrayDeque.isEmpty()) {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    } else {
                                        arrayList.clear();
                                    }
                                    if (cVar.f73566a.equals(strA)) {
                                        break;
                                    }
                                }
                            } else if (!z11) {
                                arrayDeque.push(c.buildStartTag(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i10 = iA;
            }
        }
        while (!arrayDeque.isEmpty()) {
            a(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        a(str, c.buildWholeCueVirtualTag(), (List<b>) Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    public static void c(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f73580i = e(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        eVar.f73579h = h.parsePercentage(str);
    }

    public static boolean b(String str) {
        str.hashCode();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    public static int b(List<io.odeeo.internal.o0.d> list, @Nullable String str, c cVar) {
        List<d> listA = a(list, str, cVar);
        for (int i10 = 0; i10 < listA.size(); i10++) {
            io.odeeo.internal.o0.d dVar = listA.get(i10).f73571b;
            if (dVar.getRubyPosition() != -1) {
                return dVar.getRubyPosition();
            }
        }
        return -1;
    }

    @Nullable
    public static io.odeeo.internal.o0.e a(@Nullable String str, Matcher matcher, x xVar, List<io.odeeo.internal.o0.d> list) {
        e eVar = new e();
        try {
            eVar.f73572a = h.parseTimestampUs((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(1)));
            eVar.f73573b = h.parseTimestampUs((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(2)));
            a((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(3)), eVar);
            StringBuilder sb2 = new StringBuilder();
            String line = xVar.readLine();
            while (!TextUtils.isEmpty(line)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(line.trim());
                line = xVar.readLine();
            }
            eVar.f73574c = a(str, sb2.toString(), list);
            return eVar.build();
        } catch (NumberFormatException unused) {
            p.w("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    public static void a(String str, e eVar) {
        Matcher matcher = f73560b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(1));
            String str3 = (String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    b(str3, eVar);
                } else if ("align".equals(str2)) {
                    eVar.f73575d = f(str3);
                } else if (C3411b4.i.L.equals(str2)) {
                    c(str3, eVar);
                } else if (TJAdUnitConstants.String.SIZE.equals(str2)) {
                    eVar.f73581j = h.parsePercentage(str3);
                } else if ("vertical".equals(str2)) {
                    eVar.f73582k = g(str3);
                } else {
                    p.w("WebvttCueParser", "Unknown cue setting " + str2 + CertificateUtil.DELIMITER + str3);
                }
            } catch (NumberFormatException unused) {
                p.w("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    public static int a(String str, int i10) {
        int iIndexOf = str.indexOf(62, i10);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    public static void a(String str, SpannableStringBuilder spannableStringBuilder) {
        str.hashCode();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                p.w("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    public static void a(@Nullable String str, c cVar, List<b> list, SpannableStringBuilder spannableStringBuilder, List<io.odeeo.internal.o0.d> list2) {
        int i10;
        int length;
        i10 = cVar.f73567b;
        length = spannableStringBuilder.length();
        String str2 = cVar.f73566a;
        str2.hashCode();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i10, length, 33);
                break;
            case "c":
                a(spannableStringBuilder, cVar.f73569d, i10, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
                break;
            case "ruby":
                a(spannableStringBuilder, str, cVar, list, list2);
                break;
            default:
                return;
        }
        List<d> listA = a(list2, str, cVar);
        for (int i11 = 0; i11 < listA.size(); i11++) {
            a(spannableStringBuilder, listA.get(i11).f73571b, i10, length);
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, @Nullable String str, c cVar, List<b> list, List<io.odeeo.internal.o0.d> list2) {
        int iB = b(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f73563c);
        int i10 = cVar.f73567b;
        int length = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if ("rt".equals(((b) arrayList.get(i11)).f73564a.f73566a)) {
                b bVar = (b) arrayList.get(i11);
                int iA = a(b(list2, str, bVar.f73564a), iB, 1);
                int i12 = bVar.f73564a.f73567b - length;
                int i13 = bVar.f73565b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i12, i13);
                spannableStringBuilder.delete(i12, i13);
                spannableStringBuilder.setSpan(new io.odeeo.internal.j0.b(charSequenceSubSequence.toString(), iA), i10, i12, 33);
                length += charSequenceSubSequence.length();
                i10 = i12;
            }
        }
    }

    public static int a(int i10, int i11, int i12) {
        if (i10 != -1) {
            return i10;
        }
        if (i11 != -1) {
            return i11;
        }
        if (i12 != -1) {
            return i12;
        }
        throw new IllegalArgumentException();
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i10, int i11) {
        for (String str : set) {
            Map<String, Integer> map = f73561c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str).intValue()), i10, i11, 33);
            } else {
                Map<String, Integer> map2 = f73562d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), i10, i11, 33);
                }
            }
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, io.odeeo.internal.o0.d dVar, int i10, int i11) {
        if (dVar == null) {
            return;
        }
        if (dVar.getStyle() != -1) {
            io.odeeo.internal.j0.c.addOrReplaceSpan(spannableStringBuilder, new StyleSpan(dVar.getStyle()), i10, i11, 33);
        }
        if (dVar.isLinethrough()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (dVar.isUnderline()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (dVar.hasFontColor()) {
            io.odeeo.internal.j0.c.addOrReplaceSpan(spannableStringBuilder, new ForegroundColorSpan(dVar.getFontColor()), i10, i11, 33);
        }
        if (dVar.hasBackgroundColor()) {
            io.odeeo.internal.j0.c.addOrReplaceSpan(spannableStringBuilder, new BackgroundColorSpan(dVar.getBackgroundColor()), i10, i11, 33);
        }
        if (dVar.getFontFamily() != null) {
            io.odeeo.internal.j0.c.addOrReplaceSpan(spannableStringBuilder, new TypefaceSpan(dVar.getFontFamily()), i10, i11, 33);
        }
        int fontSizeUnit = dVar.getFontSizeUnit();
        if (fontSizeUnit == 1) {
            io.odeeo.internal.j0.c.addOrReplaceSpan(spannableStringBuilder, new AbsoluteSizeSpan((int) dVar.getFontSize(), true), i10, i11, 33);
        } else if (fontSizeUnit == 2) {
            io.odeeo.internal.j0.c.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(dVar.getFontSize()), i10, i11, 33);
        } else if (fontSizeUnit == 3) {
            io.odeeo.internal.j0.c.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(dVar.getFontSize() / 100.0f), i10, i11, 33);
        }
        if (dVar.getCombineUpright()) {
            spannableStringBuilder.setSpan(new io.odeeo.internal.j0.a(), i10, i11, 33);
        }
    }

    public static String a(String str) {
        String strTrim = str.trim();
        io.odeeo.internal.s0.a.checkArgument(!strTrim.isEmpty());
        return g0.splitAtFirst(strTrim, "[ \\.]")[0];
    }

    public static List<d> a(List<io.odeeo.internal.o0.d> list, @Nullable String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            io.odeeo.internal.o0.d dVar = list.get(i10);
            int specificityScore = dVar.getSpecificityScore(str, cVar.f73566a, cVar.f73569d, cVar.f73568c);
            if (specificityScore > 0) {
                arrayList.add(new d(specificityScore, dVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }
}
