package io.odeeo.internal.m0;

import android.text.Layout;
import androidx.annotation.Nullable;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.h0;
import io.odeeo.internal.s0.p;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends io.odeeo.internal.f0.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f73340p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f73341q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f73342r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Pattern f73343s = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Pattern f73344t = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Pattern f73345u = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Pattern f73346v = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b f73347w = new b(30.0f, 1, 1);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f73348x = new a(32, 15);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final XmlPullParserFactory f73349o;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73351b;

        public a(int i10, int i11) {
            this.f73350a = i10;
            this.f73351b = i11;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f73352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f73354c;

        public b(float f10, int i10, int i11) {
            this.f73352a = f10;
            this.f73353b = i10;
            this.f73354c = i11;
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.m0.c$c, reason: collision with other inner class name */
    public static final class C0988c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73356b;

        public C0988c(int i10, int i11) {
            this.f73355a = i10;
            this.f73356b = i11;
        }
    }

    public c() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f73349o = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    @Nullable
    public static C0988c b(XmlPullParser xmlPullParser) {
        String attributeValue = h0.getAttributeValue(xmlPullParser, "extent");
        if (attributeValue == null) {
            return null;
        }
        Matcher matcher = f73345u.matcher(attributeValue);
        if (!matcher.matches()) {
            p.w("TtmlDecoder", "Ignoring non-pixel tts extent: " + attributeValue);
            return null;
        }
        try {
            return new C0988c(Integer.parseInt((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(1))), Integer.parseInt((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(2))));
        } catch (NumberFormatException unused) {
            p.w("TtmlDecoder", "Ignoring malformed tts extent: " + attributeValue);
            return null;
        }
    }

    public static float c(String str) {
        Matcher matcher = f73343s.matcher(str);
        if (!matcher.matches()) {
            p.w("TtmlDecoder", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(1)))));
        } catch (NumberFormatException e10) {
            p.w("TtmlDecoder", "Failed to parse shear: " + str, e10);
            return Float.MAX_VALUE;
        }
    }

    public static String[] d(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : g0.split(strTrim, "\\s+");
    }

    @Override // io.odeeo.internal.f0.e
    public io.odeeo.internal.f0.f a(byte[] bArr, int i10, boolean z10) throws io.odeeo.internal.f0.h {
        b bVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f73349o.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new e(""));
            C0988c c0988cB = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i10), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVarA = f73347w;
            a aVarA = f73348x;
            int i11 = 0;
            h hVar = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                d dVar = (d) arrayDeque.peek();
                if (i11 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            bVarA = a(xmlPullParserNewPullParser);
                            aVarA = a(xmlPullParserNewPullParser, f73348x);
                            c0988cB = b(xmlPullParserNewPullParser);
                        }
                        C0988c c0988c = c0988cB;
                        b bVar2 = bVarA;
                        a aVar = aVarA;
                        if (a(name)) {
                            if ("head".equals(name)) {
                                bVar = bVar2;
                                a(xmlPullParserNewPullParser, map, aVar, c0988c, map2, map3);
                            } else {
                                bVar = bVar2;
                                try {
                                    d dVarA = a(xmlPullParserNewPullParser, dVar, map2, bVar);
                                    arrayDeque.push(dVarA);
                                    if (dVar != null) {
                                        dVar.addChild(dVarA);
                                    }
                                } catch (io.odeeo.internal.f0.h e10) {
                                    p.w("TtmlDecoder", "Suppressing parser error", e10);
                                    bVarA = bVar;
                                    c0988cB = c0988c;
                                    aVarA = aVar;
                                    i11++;
                                }
                            }
                            bVarA = bVar;
                            c0988cB = c0988c;
                            aVarA = aVar;
                        } else {
                            p.i("TtmlDecoder", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            bVar = bVar2;
                        }
                        bVarA = bVar;
                        c0988cB = c0988c;
                        aVarA = aVar;
                        i11++;
                    } else if (eventType == 4) {
                        ((d) io.odeeo.internal.s0.a.checkNotNull(dVar)).addChild(d.buildTextNode(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            hVar = new h((d) io.odeeo.internal.s0.a.checkNotNull((d) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i11++;
                } else if (eventType == 3) {
                    i11--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (hVar != null) {
                return hVar;
            }
            throw new io.odeeo.internal.f0.h("No TTML subtitles found");
        } catch (IOException e11) {
            throw new IllegalStateException("Unexpected error when reading input.", e11);
        } catch (XmlPullParserException e12) {
            throw new io.odeeo.internal.f0.h("Unable to decode source", e12);
        }
    }

    @Nullable
    public static Layout.Alignment b(String str) {
        String lowerCase = io.odeeo.internal.v0.c.toLowerCase(str);
        lowerCase.hashCode();
        switch (lowerCase) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    public static b a(XmlPullParser xmlPullParser) throws io.odeeo.internal.f0.h {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            if (g0.split(attributeValue2, " ").length == 2) {
                f10 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
            } else {
                throw new io.odeeo.internal.f0.h("frameRateMultiplier doesn't have 2 parts");
            }
        } else {
            f10 = 1.0f;
        }
        b bVar = f73347w;
        int i11 = bVar.f73353b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i11 = Integer.parseInt(attributeValue3);
        }
        int i12 = bVar.f73354c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i12 = Integer.parseInt(attributeValue4);
        }
        return new b(i10 * f10, i11, i12);
    }

    public static a a(XmlPullParser xmlPullParser, a aVar) throws io.odeeo.internal.f0.h {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f73346v.matcher(attributeValue);
        if (!matcher.matches()) {
            p.w("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
        try {
            int i10 = Integer.parseInt((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(1)));
            int i11 = Integer.parseInt((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(2)));
            if (i10 != 0 && i11 != 0) {
                return new a(i10, i11);
            }
            throw new io.odeeo.internal.f0.h("Invalid cell resolution " + i10 + " " + i11);
        } catch (NumberFormatException unused) {
            p.w("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
    }

    public static Map<String, g> a(XmlPullParser xmlPullParser, Map<String, g> map, a aVar, @Nullable C0988c c0988c, Map<String, e> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (h0.isStartTag(xmlPullParser, "style")) {
                String attributeValue = h0.getAttributeValue(xmlPullParser, "style");
                g gVarA = a(xmlPullParser, new g());
                if (attributeValue != null) {
                    for (String str : d(attributeValue)) {
                        gVarA.chain(map.get(str));
                    }
                }
                String id2 = gVarA.getId();
                if (id2 != null) {
                    map.put(id2, gVarA);
                }
            } else if (h0.isStartTag(xmlPullParser, "region")) {
                e eVarA = a(xmlPullParser, aVar, c0988c);
                if (eVarA != null) {
                    map2.put(eVarA.f73370a, eVarA);
                }
            } else if (h0.isStartTag(xmlPullParser, "metadata")) {
                a(xmlPullParser, map3);
            }
        } while (!h0.isEndTag(xmlPullParser, "head"));
        return map;
    }

    public static void a(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String attributeValue;
        do {
            xmlPullParser.next();
            if (h0.isStartTag(xmlPullParser, "image") && (attributeValue = h0.getAttributeValue(xmlPullParser, "id")) != null) {
                map.put(attributeValue, xmlPullParser.nextText());
            }
        } while (!h0.isEndTag(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b9  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.odeeo.internal.m0.e a(org.xmlpull.v1.XmlPullParser r18, io.odeeo.internal.m0.c.a r19, @androidx.annotation.Nullable io.odeeo.internal.m0.c.C0988c r20) {
        /*
            Method dump skipped, instruction units count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.m0.c.a(org.xmlpull.v1.XmlPullParser, io.odeeo.internal.m0.c$a, io.odeeo.internal.m0.c$c):io.odeeo.internal.m0.e");
    }

    public static g a(XmlPullParser xmlPullParser, g gVar) {
        String attributeValue;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
            attributeName.hashCode();
            switch (attributeName) {
                case "fontStyle":
                    gVar = a(gVar).setItalic("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "fontFamily":
                    gVar = a(gVar).setFontFamily(attributeValue);
                    break;
                case "textAlign":
                    gVar = a(gVar).setTextAlign(b(attributeValue));
                    break;
                case "textDecoration":
                    String lowerCase = io.odeeo.internal.v0.c.toLowerCase(attributeValue);
                    lowerCase.hashCode();
                    switch (lowerCase) {
                        case "nounderline":
                            gVar = a(gVar).setUnderline(false);
                            break;
                        case "underline":
                            gVar = a(gVar).setUnderline(true);
                            break;
                        case "nolinethrough":
                            gVar = a(gVar).setLinethrough(false);
                            break;
                        case "linethrough":
                            gVar = a(gVar).setLinethrough(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    gVar = a(gVar).setBold("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        gVar = a(gVar).setId(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String lowerCase2 = io.odeeo.internal.v0.c.toLowerCase(attributeValue);
                    lowerCase2.hashCode();
                    switch (lowerCase2) {
                        case "baseContainer":
                        case "base":
                            gVar = a(gVar).setRubyType(2);
                            break;
                        case "container":
                            gVar = a(gVar).setRubyType(1);
                            break;
                        case "delimiter":
                            gVar = a(gVar).setRubyType(4);
                            break;
                        case "textContainer":
                        case "text":
                            gVar = a(gVar).setRubyType(3);
                            break;
                    }
                    break;
                case "color":
                    gVar = a(gVar);
                    try {
                        gVar.setFontColor(io.odeeo.internal.s0.f.parseTtmlColor(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        p.w("TtmlDecoder", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                    break;
                case "shear":
                    gVar = a(gVar).setShearPercentage(c(attributeValue));
                    break;
                case "textCombine":
                    String lowerCase3 = io.odeeo.internal.v0.c.toLowerCase(attributeValue);
                    lowerCase3.hashCode();
                    if (!lowerCase3.equals(TtmlNode.COMBINE_ALL)) {
                        if (lowerCase3.equals("none")) {
                            gVar = a(gVar).setTextCombine(false);
                        }
                        break;
                    } else {
                        gVar = a(gVar).setTextCombine(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        gVar = a(gVar);
                        a(attributeValue, gVar);
                        break;
                    } catch (io.odeeo.internal.f0.h unused2) {
                        p.w("TtmlDecoder", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                    break;
                case "textEmphasis":
                    gVar = a(gVar).setTextEmphasis(io.odeeo.internal.m0.b.parse(attributeValue));
                    break;
                case "rubyPosition":
                    String lowerCase4 = io.odeeo.internal.v0.c.toLowerCase(attributeValue);
                    lowerCase4.hashCode();
                    if (!lowerCase4.equals(TtmlNode.ANNOTATION_POSITION_BEFORE)) {
                        if (lowerCase4.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                            gVar = a(gVar).setRubyPosition(2);
                        }
                        break;
                    } else {
                        gVar = a(gVar).setRubyPosition(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    gVar = a(gVar);
                    try {
                        gVar.setBackgroundColor(io.odeeo.internal.s0.f.parseTtmlColor(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        p.w("TtmlDecoder", "Failed parsing background value: " + attributeValue);
                        break;
                    }
                    break;
                case "multiRowAlign":
                    gVar = a(gVar).setMultiRowAlign(b(attributeValue));
                    break;
            }
        }
        return gVar;
    }

    public static g a(@Nullable g gVar) {
        return gVar == null ? new g() : gVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.odeeo.internal.m0.d a(org.xmlpull.v1.XmlPullParser r20, @androidx.annotation.Nullable io.odeeo.internal.m0.d r21, java.util.Map<java.lang.String, io.odeeo.internal.m0.e> r22, io.odeeo.internal.m0.c.b r23) throws io.odeeo.internal.f0.h {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.m0.c.a(org.xmlpull.v1.XmlPullParser, io.odeeo.internal.m0.d, java.util.Map, io.odeeo.internal.m0.c$b):io.odeeo.internal.m0.d");
    }

    public static boolean a(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals(TtmlNode.TAG_INFORMATION);
    }

    public static void a(String str, g gVar) throws io.odeeo.internal.f0.h {
        Matcher matcher;
        String str2;
        String[] strArrSplit = g0.split(str, "\\s+");
        if (strArrSplit.length == 1) {
            matcher = f73342r.matcher(str);
        } else if (strArrSplit.length == 2) {
            matcher = f73342r.matcher(strArrSplit[1]);
            p.w("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new io.odeeo.internal.f0.h("Invalid number of entries for fontSize: " + strArrSplit.length + ".");
        }
        if (matcher.matches()) {
            str2 = (String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(3));
            str2.hashCode();
            switch (str2) {
                case "%":
                    gVar.setFontSizeUnit(3);
                    break;
                case "em":
                    gVar.setFontSizeUnit(2);
                    break;
                case "px":
                    gVar.setFontSizeUnit(1);
                    break;
                default:
                    throw new io.odeeo.internal.f0.h("Invalid unit for fontSize: '" + str2 + "'.");
            }
            gVar.setFontSize(Float.parseFloat((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(1))));
            return;
        }
        throw new io.odeeo.internal.f0.h("Invalid expression for fontSize: '" + str + "'.");
    }

    public static long a(String str, b bVar) throws io.odeeo.internal.f0.h {
        double d10;
        double d11;
        double d12;
        Matcher matcher = f73340p.matcher(str);
        if (matcher.matches()) {
            double d13 = (Long.parseLong((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(1))) * 3600) + (Long.parseLong((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(2))) * 60) + Long.parseLong((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(3)));
            String strGroup = matcher.group(4);
            return (long) ((d13 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / bVar.f73352a : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / ((double) bVar.f73353b)) / ((double) bVar.f73352a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f73341q.matcher(str);
        if (matcher2.matches()) {
            d10 = Double.parseDouble((String) io.odeeo.internal.s0.a.checkNotNull(matcher2.group(1)));
            String str2 = (String) io.odeeo.internal.s0.a.checkNotNull(matcher2.group(2));
            str2.hashCode();
            switch (str2) {
                case "f":
                    d11 = bVar.f73352a;
                    d10 /= d11;
                    return (long) (d10 * 1000000.0d);
                case "h":
                    d12 = 3600.0d;
                    break;
                case "m":
                    d12 = 60.0d;
                    break;
                case "t":
                    d11 = bVar.f73354c;
                    d10 /= d11;
                    return (long) (d10 * 1000000.0d);
                case "ms":
                    d11 = 1000.0d;
                    d10 /= d11;
                    return (long) (d10 * 1000000.0d);
                default:
                    return (long) (d10 * 1000000.0d);
            }
            d10 *= d12;
            return (long) (d10 * 1000000.0d);
        }
        throw new io.odeeo.internal.f0.h("Malformed time expression: " + str);
    }
}
