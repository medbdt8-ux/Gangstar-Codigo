package io.bidmachine.media3.extractor.text.webvtt;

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
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.security.CertificateUtil;
import com.ironsource.C3411b4;
import com.tapjoy.TJAdUnitConstants;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.text.RubySpan;
import io.bidmachine.media3.common.text.SpanUtil;
import io.bidmachine.media3.common.text.VoiceSpan;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.text.webvtt.WebvttCueParser;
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

/* JADX INFO: loaded from: classes9.dex */
public final class WebvttCueParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f62400a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f62401b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f62402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f62403d;

    private static final class StartTag {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f62404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f62406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set f62407d;

        private StartTag(String str, int i10, String str2, Set set) {
            this.f62405b = i10;
            this.f62404a = str;
            this.f62406c = str2;
            this.f62407d = set;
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
        private static final Comparator f62408c = new Comparator() { // from class: io.bidmachine.media3.extractor.text.webvtt.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return WebvttCueParser.b.e((WebvttCueParser.b) obj, (WebvttCueParser.b) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final StartTag f62409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f62410b;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int e(b bVar, b bVar2) {
            return Integer.compare(bVar.f62409a.f62405b, bVar2.f62409a.f62405b);
        }

        private b(StartTag startTag, int i10) {
            this.f62409a = startTag;
            this.f62410b = i10;
        }
    }

    private static final class c implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.bidmachine.media3.extractor.text.webvtt.c f62412b;

        public c(int i10, io.bidmachine.media3.extractor.text.webvtt.c cVar) {
            this.f62411a = i10;
            this.f62412b = cVar;
        }

        @Override // java.lang.Comparable
        public int compareTo(c cVar) {
            return Integer.compare(this.f62411a, cVar.f62411a);
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f62415c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f62413a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f62414b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f62416d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f62417e = -3.4028235E38f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f62418f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f62419g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f62420h = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f62421i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f62422j = 1.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f62423k = Integer.MIN_VALUE;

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

        public io.bidmachine.media3.extractor.text.webvtt.d build() {
            return new io.bidmachine.media3.extractor.text.webvtt.d(toCueBuilder().build(), this.f62413a, this.f62414b);
        }

        public Cue.b toCueBuilder() {
            float fD = this.f62420h;
            if (fD == -3.4028235E38f) {
                fD = d(this.f62416d);
            }
            int iE = this.f62421i;
            if (iE == Integer.MIN_VALUE) {
                iE = e(this.f62416d);
            }
            Cue.b verticalType = new Cue.b().setTextAlignment(b(this.f62416d)).setLine(a(this.f62417e, this.f62418f), this.f62418f).setLineAnchor(this.f62419g).setPosition(fD).setPositionAnchor(iE).setSize(Math.min(this.f62422j, c(iE, fD))).setVerticalType(this.f62423k);
            CharSequence charSequence = this.f62415c;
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
        f62402c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f62403d = Collections.unmodifiableMap(map2);
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, Set set, int i10, int i11) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = f62402c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str)).intValue()), i10, i11, 33);
            } else {
                Map map2 = f62403d;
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
        int iJ = j(list2, str, startTag);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f62408c);
        int i10 = startTag.f62405b;
        int length = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if ("rt".equals(((b) arrayList.get(i11)).f62409a.f62404a)) {
                b bVar = (b) arrayList.get(i11);
                int iH = h(j(list2, str, bVar.f62409a), iJ, 1);
                int i12 = bVar.f62409a.f62405b - length;
                int i13 = bVar.f62410b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i12, i13);
                spannableStringBuilder.delete(i12, i13);
                spannableStringBuilder.setSpan(new RubySpan(charSequenceSubSequence.toString(), iH), i10, i12, 33);
                length += charSequenceSubSequence.length();
                i10 = i12;
            }
        }
    }

    private static void d(String str, StartTag startTag, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i10;
        int length;
        i10 = startTag.f62405b;
        length = spannableStringBuilder.length();
        String str2 = startTag.f62404a;
        str2.hashCode();
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i10, length, 33);
                break;
            case "c":
                a(spannableStringBuilder, startTag.f62407d, i10, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
                break;
            case "v":
                f(spannableStringBuilder, startTag.f62406c, i10, length);
                break;
            case "ruby":
                c(spannableStringBuilder, str, startTag, list, list2);
                break;
            default:
                return;
        }
        List listI = i(list2, str, startTag);
        for (int i11 = 0; i11 < listI.size(); i11++) {
            e(spannableStringBuilder, ((c) listI.get(i11)).f62412b, i10, length);
        }
    }

    private static void e(SpannableStringBuilder spannableStringBuilder, io.bidmachine.media3.extractor.text.webvtt.c cVar, int i10, int i11) {
        if (cVar == null) {
            return;
        }
        if (cVar.getStyle() != -1) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new StyleSpan(cVar.getStyle()), i10, i11, 33);
        }
        if (cVar.isLinethrough()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (cVar.isUnderline()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (cVar.hasFontColor()) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new ForegroundColorSpan(cVar.getFontColor()), i10, i11, 33);
        }
        if (cVar.hasBackgroundColor()) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new BackgroundColorSpan(cVar.getBackgroundColor()), i10, i11, 33);
        }
        if (cVar.getFontFamily() != null) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new TypefaceSpan(cVar.getFontFamily()), i10, i11, 33);
        }
        int fontSizeUnit = cVar.getFontSizeUnit();
        if (fontSizeUnit == 1) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new AbsoluteSizeSpan((int) cVar.getFontSize(), true), i10, i11, 33);
        } else if (fontSizeUnit == 2) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(cVar.getFontSize()), i10, i11, 33);
        } else if (fontSizeUnit == 3) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(cVar.getFontSize() / 100.0f), i10, i11, 33);
        }
        if (cVar.getCombineUpright()) {
            spannableStringBuilder.setSpan(new io.bidmachine.media3.common.text.c(), i10, i11, 33);
        }
    }

    private static void f(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        spannableStringBuilder.setSpan(new VoiceSpan(str), i10, i11, 33);
    }

    private static int g(String str, int i10) {
        int iIndexOf = str.indexOf(62, i10);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    private static int h(int i10, int i11, int i12) {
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

    private static List i(List list, String str, StartTag startTag) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            io.bidmachine.media3.extractor.text.webvtt.c cVar = (io.bidmachine.media3.extractor.text.webvtt.c) list.get(i10);
            int specificityScore = cVar.getSpecificityScore(str, startTag.f62404a, startTag.f62407d, startTag.f62406c);
            if (specificityScore > 0) {
                arrayList.add(new c(specificityScore, cVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static int j(List list, String str, StartTag startTag) {
        List listI = i(list, str, startTag);
        for (int i10 = 0; i10 < listI.size(); i10++) {
            io.bidmachine.media3.extractor.text.webvtt.c cVar = ((c) listI.get(i10)).f62412b;
            if (cVar.getRubyPosition() != -1) {
                return cVar.getRubyPosition();
            }
        }
        return -1;
    }

    private static String k(String str) {
        String strTrim = str.trim();
        Assertions.checkArgument(!strTrim.isEmpty());
        return Util.splitAtFirst(strTrim, "[ \\.]")[0];
    }

    private static boolean l(String str) {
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

    private static io.bidmachine.media3.extractor.text.webvtt.d m(String str, Matcher matcher, v vVar, List list) {
        d dVar = new d();
        try {
            dVar.f62413a = WebvttParserUtil.parseTimestampUs((String) Assertions.checkNotNull(matcher.group(1)));
            dVar.f62414b = WebvttParserUtil.parseTimestampUs((String) Assertions.checkNotNull(matcher.group(2)));
            o((String) Assertions.checkNotNull(matcher.group(3)), dVar);
            StringBuilder sb2 = new StringBuilder();
            String line = vVar.readLine();
            while (!TextUtils.isEmpty(line)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(line.trim());
                line = vVar.readLine();
            }
            dVar.f62415c = p(str, sb2.toString(), list);
            return dVar.build();
        } catch (IllegalArgumentException unused) {
            Log.w("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    static Cue.b n(String str) {
        d dVar = new d();
        o(str, dVar);
        return dVar.toCueBuilder();
    }

    @VisibleForTesting(otherwise = 3)
    public static Cue newCueForText(CharSequence charSequence) {
        d dVar = new d();
        dVar.f62415c = charSequence;
        return dVar.toCueBuilder().build();
    }

    private static void o(String str, d dVar) {
        Matcher matcher = f62401b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) Assertions.checkNotNull(matcher.group(1));
            String str3 = (String) Assertions.checkNotNull(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    r(str3, dVar);
                } else if ("align".equals(str2)) {
                    dVar.f62416d = u(str3);
                } else if (C3411b4.i.L.equals(str2)) {
                    t(str3, dVar);
                } else if (TJAdUnitConstants.String.SIZE.equals(str2)) {
                    dVar.f62422j = WebvttParserUtil.parsePercentage(str3);
                } else if ("vertical".equals(str2)) {
                    dVar.f62423k = v(str3);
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
                int iG = i10 + 1;
                if (iG < str2.length()) {
                    boolean z10 = str2.charAt(iG) == '/';
                    iG = g(str2, iG);
                    int i11 = iG - 2;
                    boolean z11 = str2.charAt(i11) == '/';
                    int i12 = i10 + (z10 ? 2 : 1);
                    if (!z11) {
                        i11 = iG - 1;
                    }
                    String strSubstring = str2.substring(i12, i11);
                    if (!strSubstring.trim().isEmpty()) {
                        String strK = k(strSubstring);
                        if (l(strK)) {
                            if (z10) {
                                while (!arrayDeque.isEmpty()) {
                                    StartTag startTag = (StartTag) arrayDeque.pop();
                                    d(str, startTag, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(startTag, spannableStringBuilder.length()));
                                    }
                                    if (startTag.f62404a.equals(strK)) {
                                        break;
                                    }
                                }
                            } else if (!z11) {
                                arrayDeque.push(StartTag.buildStartTag(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i10 = iG;
            }
        }
        while (!arrayDeque.isEmpty()) {
            d(str, (StartTag) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        d(str, StartTag.buildWholeCueVirtualTag(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    @Nullable
    public static io.bidmachine.media3.extractor.text.webvtt.d parseCue(v vVar, List<io.bidmachine.media3.extractor.text.webvtt.c> list) {
        String line = vVar.readLine();
        if (line == null) {
            return null;
        }
        Pattern pattern = f62400a;
        Matcher matcher = pattern.matcher(line);
        if (matcher.matches()) {
            return m(null, matcher, vVar, list);
        }
        String line2 = vVar.readLine();
        if (line2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(line2);
        if (matcher2.matches()) {
            return m(line.trim(), matcher2, vVar, list);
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
            dVar.f62419g = q(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            dVar.f62417e = WebvttParserUtil.parsePercentage(str);
            dVar.f62418f = 0;
        } else {
            dVar.f62417e = Integer.parseInt(str);
            dVar.f62418f = 1;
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
            dVar.f62421i = s(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        dVar.f62420h = WebvttParserUtil.parsePercentage(str);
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
