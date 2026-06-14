package io.bidmachine.media3.extractor.text.ttml;

import android.text.Layout;
import com.google.common.base.Ascii;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.ColorParser;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.XmlPullParserUtil;
import io.bidmachine.media3.common.util.h;
import io.bidmachine.media3.extractor.text.LegacySubtitleUtil;
import io.bidmachine.media3.extractor.text.SubtitleDecoderException;
import io.bidmachine.media3.extractor.text.SubtitleParser;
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

/* JADX INFO: loaded from: classes9.dex */
public final class b implements SubtitleParser {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f62350b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f62351c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f62352d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Pattern f62353e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Pattern f62354f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f62355g = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f62356h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f62357i = new a(30.0f, 1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f62358a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f62359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f62360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f62361c;

        a(float f10, int i10, int i11) {
            this.f62359a = f10;
            this.f62360b = i10;
            this.f62361c = i11;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.media3.extractor.text.ttml.b$b, reason: collision with other inner class name */
    private static final class C0859b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f62362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f62363b;

        C0859b(int i10, int i11) {
            this.f62362a = i10;
            this.f62363b = i11;
        }
    }

    public b() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f62358a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    private static d a(d dVar) {
        return dVar == null ? new d() : dVar;
    }

    private static boolean b(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals(androidx.media3.extractor.text.ttml.TtmlNode.TAG_INFORMATION);
    }

    private static Layout.Alignment c(String str) {
        String lowerCase = Ascii.toLowerCase(str);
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

    private static int d(XmlPullParser xmlPullParser, int i10) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i10;
        }
        Matcher matcher = f62356h.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i10;
        }
        boolean z10 = true;
        try {
            int i11 = Integer.parseInt((String) Assertions.checkNotNull(matcher.group(1)));
            int i12 = Integer.parseInt((String) Assertions.checkNotNull(matcher.group(2)));
            if (i11 == 0 || i12 == 0) {
                z10 = false;
            }
            Assertions.checkArgument(z10, "Invalid cell resolution " + i11 + " " + i12);
            return i12;
        } catch (NumberFormatException unused) {
            Log.w("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i10;
        }
    }

    private static void e(String str, d dVar) throws SubtitleDecoderException {
        Matcher matcher;
        String str2;
        String[] strArrSplit = Util.split(str, "\\s+");
        if (strArrSplit.length == 1) {
            matcher = f62352d.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + strArrSplit.length + ".");
            }
            matcher = f62352d.matcher(strArrSplit[1]);
            Log.w("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
        }
        str2 = (String) Assertions.checkNotNull(matcher.group(3));
        str2.hashCode();
        switch (str2) {
            case "%":
                dVar.setFontSizeUnit(3);
                break;
            case "em":
                dVar.setFontSizeUnit(2);
                break;
            case "px":
                dVar.setFontSizeUnit(1);
                break;
            default:
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + str2 + "'.");
        }
        dVar.setFontSize(Float.parseFloat((String) Assertions.checkNotNull(matcher.group(1))));
    }

    private static a f(XmlPullParser xmlPullParser) {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            Assertions.checkArgument(Util.split(attributeValue2, " ").length == 2, "frameRateMultiplier doesn't have 2 parts");
            f10 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f10 = 1.0f;
        }
        a aVar = f62357i;
        int i11 = aVar.f62360b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i11 = Integer.parseInt(attributeValue3);
        }
        int i12 = aVar.f62361c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i12 = Integer.parseInt(attributeValue4);
        }
        return new a(i10 * f10, i11, i12);
    }

    private static Map g(XmlPullParser xmlPullParser, Map map, int i10, C0859b c0859b, Map map2, Map map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "style")) {
                String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, "style");
                d dVarL = l(xmlPullParser, new d());
                if (attributeValue != null) {
                    for (String str : m(attributeValue)) {
                        dVarL.chain((d) map.get(str));
                    }
                }
                String id2 = dVarL.getId();
                if (id2 != null) {
                    map.put(id2, dVarL);
                }
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "region")) {
                c cVarJ = j(xmlPullParser, i10, c0859b, map);
                if (cVarJ != null) {
                    map2.put(cVarJ.f62364a, cVarJ);
                }
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "metadata")) {
                h(xmlPullParser, map3);
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "head"));
        return map;
    }

    private static void h(XmlPullParser xmlPullParser, Map map) throws XmlPullParserException, IOException {
        String attributeValue;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "image") && (attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, "id")) != null) {
                map.put(attributeValue, xmlPullParser.nextText());
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static io.bidmachine.media3.extractor.text.ttml.TtmlNode i(org.xmlpull.v1.XmlPullParser r20, io.bidmachine.media3.extractor.text.ttml.TtmlNode r21, java.util.Map r22, io.bidmachine.media3.extractor.text.ttml.b.a r23) throws io.bidmachine.media3.extractor.text.SubtitleDecoderException {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.text.ttml.b.i(org.xmlpull.v1.XmlPullParser, io.bidmachine.media3.extractor.text.ttml.TtmlNode, java.util.Map, io.bidmachine.media3.extractor.text.ttml.b$a):io.bidmachine.media3.extractor.text.ttml.TtmlNode");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static io.bidmachine.media3.extractor.text.ttml.c j(org.xmlpull.v1.XmlPullParser r18, int r19, io.bidmachine.media3.extractor.text.ttml.b.C0859b r20, java.util.Map r21) {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.text.ttml.b.j(org.xmlpull.v1.XmlPullParser, int, io.bidmachine.media3.extractor.text.ttml.b$b, java.util.Map):io.bidmachine.media3.extractor.text.ttml.c");
    }

    private static float k(String str) {
        Matcher matcher = f62353e.matcher(str);
        if (!matcher.matches()) {
            Log.w("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) Assertions.checkNotNull(matcher.group(1)))));
        } catch (NumberFormatException e10) {
            Log.w("TtmlParser", "Failed to parse shear: " + str, e10);
            return Float.MAX_VALUE;
        }
    }

    private static d l(XmlPullParser xmlPullParser, d dVar) {
        String attributeValue;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
            attributeName.hashCode();
            switch (attributeName) {
                case "fontStyle":
                    dVar = a(dVar).setItalic("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "extent":
                    dVar = a(dVar).setExtent(attributeValue);
                    break;
                case "fontFamily":
                    dVar = a(dVar).setFontFamily(attributeValue);
                    break;
                case "textAlign":
                    dVar = a(dVar).setTextAlign(c(attributeValue));
                    break;
                case "origin":
                    dVar = a(dVar).setOrigin(attributeValue);
                    break;
                case "textDecoration":
                    String lowerCase = Ascii.toLowerCase(attributeValue);
                    lowerCase.hashCode();
                    switch (lowerCase) {
                        case "nounderline":
                            dVar = a(dVar).setUnderline(false);
                            break;
                        case "underline":
                            dVar = a(dVar).setUnderline(true);
                            break;
                        case "nolinethrough":
                            dVar = a(dVar).setLinethrough(false);
                            break;
                        case "linethrough":
                            dVar = a(dVar).setLinethrough(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    dVar = a(dVar).setBold("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        dVar = a(dVar).setId(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String lowerCase2 = Ascii.toLowerCase(attributeValue);
                    lowerCase2.hashCode();
                    switch (lowerCase2) {
                        case "baseContainer":
                        case "base":
                            dVar = a(dVar).setRubyType(2);
                            break;
                        case "container":
                            dVar = a(dVar).setRubyType(1);
                            break;
                        case "delimiter":
                            dVar = a(dVar).setRubyType(4);
                            break;
                        case "textContainer":
                        case "text":
                            dVar = a(dVar).setRubyType(3);
                            break;
                    }
                    break;
                case "color":
                    dVar = a(dVar);
                    try {
                        dVar.setFontColor(ColorParser.parseTtmlColor(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        Log.w("TtmlParser", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                    break;
                case "shear":
                    dVar = a(dVar).setShearPercentage(k(attributeValue));
                    break;
                case "textCombine":
                    String lowerCase3 = Ascii.toLowerCase(attributeValue);
                    lowerCase3.hashCode();
                    if (!lowerCase3.equals(androidx.media3.extractor.text.ttml.TtmlNode.COMBINE_ALL)) {
                        if (lowerCase3.equals("none")) {
                            dVar = a(dVar).setTextCombine(false);
                        }
                        break;
                    } else {
                        dVar = a(dVar).setTextCombine(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        dVar = a(dVar);
                        e(attributeValue, dVar);
                        break;
                    } catch (SubtitleDecoderException unused2) {
                        Log.w("TtmlParser", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                    break;
                case "textEmphasis":
                    dVar = a(dVar).setTextEmphasis(TextEmphasis.parse(attributeValue));
                    break;
                case "rubyPosition":
                    String lowerCase4 = Ascii.toLowerCase(attributeValue);
                    lowerCase4.hashCode();
                    if (!lowerCase4.equals(androidx.media3.extractor.text.ttml.TtmlNode.ANNOTATION_POSITION_BEFORE)) {
                        if (lowerCase4.equals(androidx.media3.extractor.text.ttml.TtmlNode.ANNOTATION_POSITION_AFTER)) {
                            dVar = a(dVar).setRubyPosition(2);
                        }
                        break;
                    } else {
                        dVar = a(dVar).setRubyPosition(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    dVar = a(dVar);
                    try {
                        dVar.setBackgroundColor(ColorParser.parseTtmlColor(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        Log.w("TtmlParser", "Failed parsing background value: " + attributeValue);
                        break;
                    }
                    break;
                case "multiRowAlign":
                    dVar = a(dVar).setMultiRowAlign(c(attributeValue));
                    break;
            }
        }
        return dVar;
    }

    private static String[] m(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : Util.split(strTrim, "\\s+");
    }

    private static long n(String str, a aVar) throws SubtitleDecoderException {
        double d10;
        double d11;
        double d12;
        Matcher matcher = f62350b.matcher(str);
        if (matcher.matches()) {
            double d13 = (Long.parseLong((String) Assertions.checkNotNull(matcher.group(1))) * 3600) + (Long.parseLong((String) Assertions.checkNotNull(matcher.group(2))) * 60) + Long.parseLong((String) Assertions.checkNotNull(matcher.group(3)));
            String strGroup = matcher.group(4);
            return (long) ((d13 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / aVar.f62359a : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / ((double) aVar.f62360b)) / ((double) aVar.f62359a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f62351c.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException("Malformed time expression: " + str);
        }
        d10 = Double.parseDouble((String) Assertions.checkNotNull(matcher2.group(1)));
        String str2 = (String) Assertions.checkNotNull(matcher2.group(2));
        str2.hashCode();
        switch (str2) {
            case "f":
                d11 = aVar.f62359a;
                d10 /= d11;
                return (long) (d10 * 1000000.0d);
            case "h":
                d12 = 3600.0d;
                break;
            case "m":
                d12 = 60.0d;
                break;
            case "t":
                d11 = aVar.f62361c;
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

    private static C0859b o(XmlPullParser xmlPullParser) {
        String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, "extent");
        if (attributeValue == null) {
            return null;
        }
        Matcher matcher = f62355g.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w("TtmlParser", "Ignoring non-pixel tts extent: " + attributeValue);
            return null;
        }
        try {
            return new C0859b(Integer.parseInt((String) Assertions.checkNotNull(matcher.group(1))), Integer.parseInt((String) Assertions.checkNotNull(matcher.group(2))));
        } catch (NumberFormatException unused) {
            Log.w("TtmlParser", "Ignoring malformed tts extent: " + attributeValue);
            return null;
        }
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 1;
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ void parse(byte[] bArr, SubtitleParser.OutputOptions outputOptions, h hVar) {
        super.parse(bArr, outputOptions, hVar);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public v8.h parseToLegacySubtitle(byte[] bArr, int i10, int i11) {
        char c10;
        a aVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f62358a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new c(""));
            C0859b c0859bO = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i10, i11), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            a aVarF = f62357i;
            e eVar = null;
            int i12 = 0;
            int iD = 15;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                TtmlNode ttmlNode = (TtmlNode) arrayDeque.peek();
                if (i12 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aVarF = f(xmlPullParserNewPullParser);
                            c10 = 15;
                            iD = d(xmlPullParserNewPullParser, 15);
                            c0859bO = o(xmlPullParserNewPullParser);
                        } else {
                            c10 = 15;
                        }
                        C0859b c0859b = c0859bO;
                        a aVar2 = aVarF;
                        int i13 = iD;
                        if (b(name)) {
                            if ("head".equals(name)) {
                                aVar = aVar2;
                                g(xmlPullParserNewPullParser, map, i13, c0859b, map2, map3);
                            } else {
                                aVar = aVar2;
                                try {
                                    TtmlNode ttmlNodeI = i(xmlPullParserNewPullParser, ttmlNode, map2, aVar);
                                    arrayDeque.push(ttmlNodeI);
                                    if (ttmlNode != null) {
                                        ttmlNode.addChild(ttmlNodeI);
                                    }
                                } catch (SubtitleDecoderException e10) {
                                    Log.w("TtmlParser", "Suppressing parser error", e10);
                                    i12++;
                                }
                            }
                            aVarF = aVar;
                            c0859bO = c0859b;
                            iD = i13;
                        } else {
                            Log.i("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            i12++;
                            aVarF = aVar2;
                            c0859bO = c0859b;
                            iD = i13;
                        }
                    } else if (eventType == 4) {
                        ((TtmlNode) Assertions.checkNotNull(ttmlNode)).addChild(TtmlNode.buildTextNode(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            eVar = new e((TtmlNode) Assertions.checkNotNull((TtmlNode) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i12++;
                } else if (eventType == 3) {
                    i12--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (v8.h) Assertions.checkNotNull(eVar);
        } catch (IOException e11) {
            throw new IllegalStateException("Unexpected error when reading input.", e11);
        } catch (XmlPullParserException e12) {
            throw new IllegalStateException("Unable to decode source", e12);
        }
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public void parse(byte[] bArr, int i10, int i11, SubtitleParser.OutputOptions outputOptions, h hVar) {
        LegacySubtitleUtil.toCuesWithTiming(parseToLegacySubtitle(bArr, i10, i11), outputOptions, hVar);
    }
}
