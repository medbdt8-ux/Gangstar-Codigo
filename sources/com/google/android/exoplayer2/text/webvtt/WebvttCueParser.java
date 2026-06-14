package com.google.android.exoplayer2.text.webvtt;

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
import com.google.android.exoplayer2.text.span.SpanUtil;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import com.ironsource.C3411b4;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import z2.b;

/* JADX INFO: loaded from: classes5.dex */
public final class WebvttCueParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f24167a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f24168b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f24169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f24170d;

    private static final class StartTag {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f24171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f24173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set f24174d;

        private StartTag(String str, int i10, String str2, Set set) {
            this.f24172b = i10;
            this.f24171a = str;
            this.f24173c = str2;
            this.f24174d = set;
        }

        public static StartTag buildStartTag(String str, int i10) {
            String str2;
            String strTrim = str.trim();
            Assertions.checkArgument(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrSplit = Util.split(strTrim, "\\.");
            String str3 = strArrSplit[0];
            HashSet hashSet = new HashSet();
            for (int i11 = 1; i11 < strArrSplit.length; i11++) {
                hashSet.add(strArrSplit[i11]);
            }
            return new StartTag(str3, i10, str2, hashSet);
        }

        public static StartTag buildWholeCueVirtualTag() {
            return new StartTag("", 0, "", Collections.emptySet());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator f24175c = new Comparator() { // from class: com.google.android.exoplayer2.text.webvtt.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return WebvttCueParser.b.e((WebvttCueParser.b) obj, (WebvttCueParser.b) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final StartTag f24176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f24177b;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int e(b bVar, b bVar2) {
            return Integer.compare(bVar.f24176a.f24172b, bVar2.f24176a.f24172b);
        }

        private b(StartTag startTag, int i10) {
            this.f24176a = startTag;
            this.f24177b = i10;
        }
    }

    private static final class c implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.android.exoplayer2.text.webvtt.d f24179b;

        public c(int i10, com.google.android.exoplayer2.text.webvtt.d dVar) {
            this.f24178a = i10;
            this.f24179b = dVar;
        }

        @Override // java.lang.Comparable
        public int compareTo(c cVar) {
            return Integer.compare(this.f24178a, cVar.f24178a);
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f24182c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f24180a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f24181b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f24183d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f24184e = -3.4028235E38f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f24185f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f24186g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f24187h = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f24188i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f24189j = 1.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f24190k = Integer.MIN_VALUE;

        private static float a(float f10, int i10) {
            if (f10 == -3.4028235E38f || i10 != 0 || (f10 >= 0.0f && f10 <= 1.0f)) {
                return f10 != -3.4028235E38f ? f10 : i10 == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        private static Layout.Alignment b(int i10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            Log.w("WebvttCueParser", "Unknown textAlignment: " + i10);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float c(int i10, float f10) {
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

        private static float d(int i10) {
            if (i10 != 4) {
                return i10 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        private static int e(int i10) {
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

        public e build() {
            return new e(toCueBuilder().build(), this.f24180a, this.f24181b);
        }

        public b.C1140b toCueBuilder() {
            float fD = this.f24187h;
            if (fD == -3.4028235E38f) {
                fD = d(this.f24183d);
            }
            int iE = this.f24188i;
            if (iE == Integer.MIN_VALUE) {
                iE = e(this.f24183d);
            }
            b.C1140b verticalType = new b.C1140b().setTextAlignment(b(this.f24183d)).setLine(a(this.f24184e, this.f24185f), this.f24185f).setLineAnchor(this.f24186g).setPosition(fD).setPositionAnchor(iE).setSize(Math.min(this.f24189j, c(iE, fD))).setVerticalType(this.f24190k);
            CharSequence charSequence = this.f24182c;
            if (charSequence != null) {
                verticalType.setText(charSequence);
            }
            return verticalType;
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
        f24169c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f24170d = Collections.unmodifiableMap(map2);
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, Set set, int i10, int i11) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = f24169c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str)).intValue()), i10, i11, 33);
            } else {
                Map map2 = f24170d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str)).intValue()), i10, i11, 33);
                }
            }
        }
    }

    private static void b(String str, SpannableStringBuilder spannableStringBuilder) {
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
                Log.w("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    private static void c(SpannableStringBuilder spannableStringBuilder, String str, StartTag startTag, List list, List list2) {
        int i10 = i(list2, str, startTag);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f24175c);
        int i11 = startTag.f24172b;
        int length = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            if ("rt".equals(((b) arrayList.get(i12)).f24176a.f24171a)) {
                b bVar = (b) arrayList.get(i12);
                int iG = g(i(list2, str, bVar.f24176a), i10, 1);
                int i13 = bVar.f24176a.f24172b - length;
                int i14 = bVar.f24177b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i13, i14);
                spannableStringBuilder.delete(i13, i14);
                spannableStringBuilder.setSpan(new c3.c(charSequenceSubSequence.toString(), iG), i11, i13, 33);
                length += charSequenceSubSequence.length();
                i11 = i13;
            }
        }
    }

    private static void d(String str, StartTag startTag, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i10;
        int length;
        i10 = startTag.f24172b;
        length = spannableStringBuilder.length();
        String str2 = startTag.f24171a;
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
                a(spannableStringBuilder, startTag.f24174d, i10, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
                break;
            case "ruby":
                c(spannableStringBuilder, str, startTag, list, list2);
                break;
            default:
                return;
        }
        List listH = h(list2, str, startTag);
        for (int i11 = 0; i11 < listH.size(); i11++) {
            e(spannableStringBuilder, ((c) listH.get(i11)).f24179b, i10, length);
        }
    }

    private static void e(SpannableStringBuilder spannableStringBuilder, com.google.android.exoplayer2.text.webvtt.d dVar, int i10, int i11) {
        if (dVar == null) {
            return;
        }
        if (dVar.getStyle() != -1) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new StyleSpan(dVar.getStyle()), i10, i11, 33);
        }
        if (dVar.isLinethrough()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (dVar.isUnderline()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (dVar.hasFontColor()) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new ForegroundColorSpan(dVar.getFontColor()), i10, i11, 33);
        }
        if (dVar.hasBackgroundColor()) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new BackgroundColorSpan(dVar.getBackgroundColor()), i10, i11, 33);
        }
        if (dVar.getFontFamily() != null) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new TypefaceSpan(dVar.getFontFamily()), i10, i11, 33);
        }
        int fontSizeUnit = dVar.getFontSizeUnit();
        if (fontSizeUnit == 1) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new AbsoluteSizeSpan((int) dVar.getFontSize(), true), i10, i11, 33);
        } else if (fontSizeUnit == 2) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(dVar.getFontSize()), i10, i11, 33);
        } else if (fontSizeUnit == 3) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(dVar.getFontSize() / 100.0f), i10, i11, 33);
        }
        if (dVar.getCombineUpright()) {
            spannableStringBuilder.setSpan(new c3.a(), i10, i11, 33);
        }
    }

    private static int f(String str, int i10) {
        int iIndexOf = str.indexOf(62, i10);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    private static int g(int i10, int i11, int i12) {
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

    private static List h(List list, String str, StartTag startTag) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            com.google.android.exoplayer2.text.webvtt.d dVar = (com.google.android.exoplayer2.text.webvtt.d) list.get(i10);
            int specificityScore = dVar.getSpecificityScore(str, startTag.f24171a, startTag.f24174d, startTag.f24173c);
            if (specificityScore > 0) {
                arrayList.add(new c(specificityScore, dVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static int i(List list, String str, StartTag startTag) {
        List listH = h(list, str, startTag);
        for (int i10 = 0; i10 < listH.size(); i10++) {
            com.google.android.exoplayer2.text.webvtt.d dVar = ((c) listH.get(i10)).f24179b;
            if (dVar.getRubyPosition() != -1) {
                return dVar.getRubyPosition();
            }
        }
        return -1;
    }

    private static String j(String str) {
        String strTrim = str.trim();
        Assertions.checkArgument(!strTrim.isEmpty());
        return Util.splitAtFirst(strTrim, "[ \\.]")[0];
    }

    private static boolean k(String str) {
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

    static z2.b l(CharSequence charSequence) {
        d dVar = new d();
        dVar.f24182c = charSequence;
        return dVar.toCueBuilder().build();
    }

    private static e m(String str, Matcher matcher, q qVar, List list) {
        d dVar = new d();
        try {
            dVar.f24180a = WebvttParserUtil.parseTimestampUs((String) Assertions.checkNotNull(matcher.group(1)));
            dVar.f24181b = WebvttParserUtil.parseTimestampUs((String) Assertions.checkNotNull(matcher.group(2)));
            o((String) Assertions.checkNotNull(matcher.group(3)), dVar);
            StringBuilder sb2 = new StringBuilder();
            String line = qVar.readLine();
            while (!TextUtils.isEmpty(line)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(line.trim());
                line = qVar.readLine();
            }
            dVar.f24182c = p(str, sb2.toString(), list);
            return dVar.build();
        } catch (NumberFormatException unused) {
            Log.w("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    static b.C1140b n(String str) {
        d dVar = new d();
        o(str, dVar);
        return dVar.toCueBuilder();
    }

    private static void o(String str, d dVar) {
        Matcher matcher = f24168b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) Assertions.checkNotNull(matcher.group(1));
            String str3 = (String) Assertions.checkNotNull(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    r(str3, dVar);
                } else if ("align".equals(str2)) {
                    dVar.f24183d = u(str3);
                } else if (C3411b4.i.L.equals(str2)) {
                    t(str3, dVar);
                } else if (TJAdUnitConstants.String.SIZE.equals(str2)) {
                    dVar.f24189j = WebvttParserUtil.parsePercentage(str3);
                } else if ("vertical".equals(str2)) {
                    dVar.f24190k = v(str3);
                } else {
                    Log.w("WebvttCueParser", "Unknown cue setting " + str2 + CertificateUtil.DELIMITER + str3);
                }
            } catch (NumberFormatException unused) {
                Log.w("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    static SpannedString p(String str, String str2, List list) {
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
                    b(str2.substring(i10, iIndexOf), spannableStringBuilder);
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
                int iF = i10 + 1;
                if (iF < str2.length()) {
                    boolean z10 = str2.charAt(iF) == '/';
                    iF = f(str2, iF);
                    int i11 = iF - 2;
                    boolean z11 = str2.charAt(i11) == '/';
                    int i12 = i10 + (z10 ? 2 : 1);
                    if (!z11) {
                        i11 = iF - 1;
                    }
                    String strSubstring = str2.substring(i12, i11);
                    if (!strSubstring.trim().isEmpty()) {
                        String strJ = j(strSubstring);
                        if (k(strJ)) {
                            if (z10) {
                                while (!arrayDeque.isEmpty()) {
                                    StartTag startTag = (StartTag) arrayDeque.pop();
                                    d(str, startTag, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(startTag, spannableStringBuilder.length()));
                                    }
                                    if (startTag.f24171a.equals(strJ)) {
                                        break;
                                    }
                                }
                            } else if (!z11) {
                                arrayDeque.push(StartTag.buildStartTag(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i10 = iF;
            }
        }
        while (!arrayDeque.isEmpty()) {
            d(str, (StartTag) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        d(str, StartTag.buildWholeCueVirtualTag(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    @Nullable
    public static e parseCue(q qVar, List<com.google.android.exoplayer2.text.webvtt.d> list) {
        String line = qVar.readLine();
        if (line == null) {
            return null;
        }
        Pattern pattern = f24167a;
        Matcher matcher = pattern.matcher(line);
        if (matcher.matches()) {
            return m(null, matcher, qVar, list);
        }
        String line2 = qVar.readLine();
        if (line2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(line2);
        if (matcher2.matches()) {
            return m(line.trim(), matcher2, qVar, list);
        }
        return null;
    }

    private static int q(String str) {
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
                Log.w("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static void r(String str, d dVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            dVar.f24186g = q(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            dVar.f24184e = WebvttParserUtil.parsePercentage(str);
            dVar.f24185f = 0;
        } else {
            dVar.f24184e = Integer.parseInt(str);
            dVar.f24185f = 1;
        }
    }

    private static int s(String str) {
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
                Log.w("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static void t(String str, d dVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            dVar.f24188i = s(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        dVar.f24187h = WebvttParserUtil.parsePercentage(str);
    }

    private static int u(String str) {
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
                Log.w("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    private static int v(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        Log.w("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }
}
