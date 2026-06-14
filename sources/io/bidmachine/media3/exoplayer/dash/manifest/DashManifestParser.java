package io.bidmachine.media3.exoplayer.dash.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Xml;
import androidx.annotation.Nullable;
import androidx.compose.material.TextFieldImplKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.MimeTypes;
import com.google.common.base.Ascii;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.ironsource.N6;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import io.bidmachine.media3.common.C;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.Label;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.UriUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.XmlPullParserUtil;
import io.bidmachine.media3.exoplayer.dash.manifest.a;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import s7.c;
import s7.d;
import s7.e;
import s7.f;
import s7.g;
import s7.h;
import s7.i;
import s7.j;

/* JADX INFO: loaded from: classes9.dex */
public class DashManifestParser extends DefaultHandler implements ParsingLoadable.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f59134b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f59135c = Pattern.compile("CC([1-4])=.*");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f59136d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f59137e = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f59138f = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f59139a;

    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Format f59140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ImmutableList f59141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.bidmachine.media3.exoplayer.dash.manifest.a f59142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f59143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f59144e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList f59145f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f59146g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List f59147h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final List f59148i;

        public a(Format format, List<s7.b> list, io.bidmachine.media3.exoplayer.dash.manifest.a aVar, @Nullable String str, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<d> arrayList2, List<d> list2, List<d> list3, long j10) {
            this.f59140a = format;
            this.f59141b = ImmutableList.copyOf((Collection) list);
            this.f59142c = aVar;
            this.f59143d = str;
            this.f59144e = arrayList;
            this.f59145f = arrayList2;
            this.f59147h = list2;
            this.f59148i = list3;
            this.f59146g = j10;
        }
    }

    public DashManifestParser() {
        try {
            this.f59139a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    protected static int A(List list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = (d) list.get(i10);
            if ("urn:scte:dash:cc:cea-608:2015".equals(dVar.f82466a) && (str = dVar.f82467b) != null) {
                Matcher matcher = f59135c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.w("MpdParser", "Unable to parse CEA-608 channel number from: " + dVar.f82467b);
            }
        }
        return -1;
    }

    protected static int B(List list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = (d) list.get(i10);
            if ("urn:scte:dash:cc:cea-708:2015".equals(dVar.f82466a) && (str = dVar.f82467b) != null) {
                Matcher matcher = f59136d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.w("MpdParser", "Unable to parse CEA-708 service block number from: " + dVar.f82467b);
            }
        }
        return -1;
    }

    protected static long E(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : Util.parseXsDateTime(attributeValue);
    }

    protected static d F(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strR0 = r0(xmlPullParser, "schemeIdUri", "");
        String strR02 = r0(xmlPullParser, "value", null);
        String strR03 = r0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, str));
        return new d(strR0, strR02, strR03);
    }

    protected static int G(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || attributeValue.length() != 6) {
            return -1;
        }
        int i10 = Integer.parseInt(attributeValue, 16);
        return (8388608 & i10) != 0 ? I(str) : H(i10);
    }

    private static int H(int i10) {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = f59137e;
            if (i11 >= iArr.length) {
                break;
            }
            i12 += ((i10 >> i11) & 1) * iArr[i11];
            i11++;
        }
        if (i12 == 0) {
            return -1;
        }
        return i12;
    }

    private static int I(String str) {
        String[] strArrSplitCodecs = Util.splitCodecs(str);
        if (strArrSplitCodecs.length == 0) {
            return -1;
        }
        List<String> listSplitToList = Splitter.on('.').splitToList(Ascii.toLowerCase(strArrSplitCodecs[0].trim()));
        if (listSplitToList.size() != 4 || !listSplitToList.get(0).equals("ac-4")) {
            return -1;
        }
        String str2 = listSplitToList.get(3);
        str2.hashCode();
        if (str2.equals("03")) {
            return 18;
        }
        return !str2.equals("04") ? -1 : 21;
    }

    protected static int J(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null) {
            return -1;
        }
        String lowerCase = Ascii.toLowerCase(attributeValue);
        lowerCase.hashCode();
        switch (lowerCase) {
        }
        return -1;
    }

    protected static int K(XmlPullParser xmlPullParser) {
        int iU = U(xmlPullParser, "value", -1);
        if (iU <= 0 || iU >= 33) {
            return -1;
        }
        return iU;
    }

    protected static int L(XmlPullParser xmlPullParser) {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) == 0) {
            return -1;
        }
        return iBitCount;
    }

    protected static long M(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : Util.parseXsDuration(attributeValue);
    }

    protected static String N(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = (d) list.get(i10);
            String str = dVar.f82466a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(dVar.f82467b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && MimeTypes.CODEC_E_AC3_JOC.equals(dVar.f82467b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    protected static float R(XmlPullParser xmlPullParser, String str, float f10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f10 : Float.parseFloat(attributeValue);
    }

    protected static float S(XmlPullParser xmlPullParser, float f10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f10;
        }
        Matcher matcher = f59134b.matcher(attributeValue);
        if (!matcher.matches()) {
            return f10;
        }
        int i10 = Integer.parseInt(matcher.group(1));
        return !TextUtils.isEmpty(matcher.group(2)) ? i10 / Integer.parseInt(r2) : i10;
    }

    protected static int U(XmlPullParser xmlPullParser, String str, int i10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i10 : Integer.parseInt(attributeValue);
    }

    protected static long W(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = (d) list.get(i10);
            if (Ascii.equalsIgnoreCase("http://dashif.org/guidelines/last-segment-number", dVar.f82466a)) {
                return Long.parseLong(dVar.f82467b);
            }
        }
        return -1L;
    }

    protected static long X(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : Long.parseLong(attributeValue);
    }

    protected static int Z(XmlPullParser xmlPullParser) {
        int iU = U(xmlPullParser, "value", -1);
        if (iU < 0) {
            return -1;
        }
        int[] iArr = f59138f;
        if (iU < iArr.length) {
            return iArr[iU];
        }
        return -1;
    }

    private long a(List list, long j10, long j11, int i10, long j12) {
        int iCeilDivide = i10 >= 0 ? i10 + 1 : (int) Util.ceilDivide(j12 - j10, j11);
        for (int i11 = 0; i11 < iCeilDivide; i11++) {
            list.add(l(j10, j11));
            j10 += j11;
        }
        return j10;
    }

    public static void maybeSkipTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (XmlPullParserUtil.isStartTag(xmlPullParser)) {
            int i10 = 1;
            while (i10 != 0) {
                xmlPullParser.next();
                if (XmlPullParserUtil.isStartTag(xmlPullParser)) {
                    i10++;
                } else if (XmlPullParserUtil.isEndTag(xmlPullParser)) {
                    i10--;
                }
            }
        }
    }

    private static int o(int i10, int i11) {
        if (i10 == -1) {
            return i11;
        }
        if (i11 == -1) {
            return i10;
        }
        Assertions.checkState(i10 == i11);
        return i10;
    }

    private static String p(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        Assertions.checkState(str.equals(str2));
        return str;
    }

    private static void q(ArrayList arrayList) {
        String str;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                str = null;
                break;
            }
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(i10);
            if (C.f57224c.equals(schemeData.f57266b) && (str = schemeData.f57267c) != null) {
                arrayList.remove(i10);
                break;
            }
            i10++;
        }
        if (str == null) {
            return;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) arrayList.get(i11);
            if (C.f57223b.equals(schemeData2.f57266b) && schemeData2.f57267c == null) {
                arrayList.set(i11, new DrmInitData.SchemeData(C.f57224c, str, schemeData2.f57268e, schemeData2.f57269f));
            }
        }
    }

    private static void r(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(size);
            if (!schemeData.hasData()) {
                int i10 = 0;
                while (true) {
                    if (i10 >= arrayList.size()) {
                        break;
                    }
                    if (((DrmInitData.SchemeData) arrayList.get(i10)).canReplace(schemeData)) {
                        arrayList.remove(size);
                        break;
                    }
                    i10++;
                }
            }
        }
    }

    protected static String r0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    private static long s(long j10, long j11) {
        if (j11 != -9223372036854775807L) {
            j10 = j11;
        }
        if (j10 == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j10;
    }

    protected static String s0(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                maybeSkipTag(xmlPullParser);
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, str));
        return text;
    }

    private static String t(String str, String str2) {
        if (io.bidmachine.media3.common.MimeTypes.isAudio(str)) {
            return io.bidmachine.media3.common.MimeTypes.getAudioMediaMimeType(str2);
        }
        if (io.bidmachine.media3.common.MimeTypes.isVideo(str)) {
            return io.bidmachine.media3.common.MimeTypes.getVideoMediaMimeType(str2);
        }
        if (io.bidmachine.media3.common.MimeTypes.isText(str) || io.bidmachine.media3.common.MimeTypes.isImage(str)) {
            return str;
        }
        if (!"application/mp4".equals(str)) {
            return null;
        }
        String mediaMimeType = io.bidmachine.media3.common.MimeTypes.getMediaMimeType(str2);
        return "text/vtt".equals(mediaMimeType) ? "application/x-mp4-vtt" : mediaMimeType;
    }

    private boolean u(String[] strArr) {
        for (String str : strArr) {
            if (str.startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0119  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected android.util.Pair C(org.xmlpull.v1.XmlPullParser r12) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.dash.manifest.DashManifestParser.C(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    protected int D(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    protected Pair O(XmlPullParser xmlPullParser, String str, String str2, long j10, long j11, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        long jX = X(xmlPullParser, "id", 0L);
        long jX2 = X(xmlPullParser, "duration", -9223372036854775807L);
        long jX3 = X(xmlPullParser, "presentationTime", 0L);
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(jX2, 1000L, j10);
        long jScaleLargeTimestamp2 = Util.scaleLargeTimestamp(jX3 - j11, 1000000L, j10);
        String strR0 = r0(xmlPullParser, "messageData", null);
        byte[] bArrP = P(xmlPullParser, byteArrayOutputStream);
        Long lValueOf = Long.valueOf(jScaleLargeTimestamp2);
        if (strR0 != null) {
            bArrP = Util.getUtf8Bytes(strR0);
        }
        return Pair.create(lValueOf, c(str, str2, jX, jScaleLargeTimestamp, bArrP));
    }

    protected byte[] P(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, StandardCharsets.UTF_8.name());
        xmlPullParser.nextToken();
        while (!XmlPullParserUtil.isEndTag(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    xmlSerializerNewSerializer.endDocument();
                    break;
                case 2:
                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i10 = 0; i10 < xmlPullParser.getAttributeCount(); i10++) {
                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i10), xmlPullParser.getAttributeName(i10), xmlPullParser.getAttributeValue(i10));
                    }
                    break;
                case 3:
                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                    break;
                case 10:
                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
            xmlPullParser.nextToken();
        }
        xmlSerializerNewSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    protected e Q(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        long j10;
        ArrayList arrayList;
        String strR0 = r0(xmlPullParser, "schemeIdUri", "");
        String strR02 = r0(xmlPullParser, "value", "");
        long jX = X(xmlPullParser, "timescale", 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", 0L);
        ArrayList arrayList2 = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(512);
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "Event")) {
                byteArrayOutputStream = byteArrayOutputStream2;
                long j11 = jX2;
                j10 = jX2;
                arrayList = arrayList2;
                arrayList.add(O(xmlPullParser, strR0, strR02, jX, j11, byteArrayOutputStream));
            } else {
                byteArrayOutputStream = byteArrayOutputStream2;
                j10 = jX2;
                arrayList = arrayList2;
                maybeSkipTag(xmlPullParser);
            }
            if (XmlPullParserUtil.isEndTag(xmlPullParser, "EventStream")) {
                break;
            }
            arrayList2 = arrayList;
            byteArrayOutputStream2 = byteArrayOutputStream;
            jX2 = j10;
        }
        long[] jArr = new long[arrayList.size()];
        n8.a[] aVarArr = new n8.a[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Pair pair = (Pair) arrayList.get(i10);
            jArr[i10] = ((Long) pair.first).longValue();
            aVarArr[i10] = (n8.a) pair.second;
        }
        return d(strR0, strR02, jX, jArr, aVarArr);
    }

    protected h T(XmlPullParser xmlPullParser) {
        return d0(xmlPullParser, "sourceURL", "range");
    }

    protected Label V(XmlPullParser xmlPullParser) {
        return new Label(xmlPullParser.getAttributeValue(null, N6.f35427q), s0(xmlPullParser, TextFieldImplKt.LabelId));
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01e6 A[LOOP:0: B:24:0x00a2->B:81:0x01e6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected s7.c Y(org.xmlpull.v1.XmlPullParser r47, android.net.Uri r48) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.dash.manifest.DashManifestParser.Y(org.xmlpull.v1.XmlPullParser, android.net.Uri):s7.c");
    }

    protected Pair a0(XmlPullParser xmlPullParser, List list, long j10, long j11, long j12, long j13, boolean z10) throws XmlPullParserException, IOException {
        long j14;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object obj;
        long j15;
        io.bidmachine.media3.exoplayer.dash.manifest.a aVarL0;
        DashManifestParser dashManifestParser = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        Object obj2 = null;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        long jM = M(xmlPullParser2, "start", j10);
        long j16 = -9223372036854775807L;
        long j17 = j12 != -9223372036854775807L ? j12 + jM : -9223372036854775807L;
        long jM2 = M(xmlPullParser2, "duration", -9223372036854775807L);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        long jY = j11;
        boolean z11 = false;
        long j18 = -9223372036854775807L;
        io.bidmachine.media3.exoplayer.dash.manifest.a aVarJ0 = null;
        d dVarF = null;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser2, "BaseURL")) {
                if (!z11) {
                    jY = dashManifestParser.y(xmlPullParser2, jY);
                    z11 = true;
                }
                arrayList6.addAll(dashManifestParser.z(xmlPullParser2, list, z10));
                arrayList3 = arrayList5;
                arrayList = arrayList6;
                j15 = j16;
                obj = obj2;
                arrayList2 = arrayList4;
            } else {
                if (XmlPullParserUtil.isStartTag(xmlPullParser2, "AdaptationSet")) {
                    j14 = jY;
                    arrayList = arrayList6;
                    arrayList2 = arrayList4;
                    arrayList2.add(v(xmlPullParser, !arrayList6.isEmpty() ? arrayList6 : list, aVarJ0, jM2, jY, j18, j17, j13, z10));
                    xmlPullParser2 = xmlPullParser;
                    arrayList3 = arrayList5;
                } else {
                    j14 = jY;
                    ArrayList arrayList7 = arrayList5;
                    arrayList = arrayList6;
                    arrayList2 = arrayList4;
                    xmlPullParser2 = xmlPullParser;
                    if (XmlPullParserUtil.isStartTag(xmlPullParser2, "EventStream")) {
                        arrayList7.add(Q(xmlPullParser));
                        arrayList3 = arrayList7;
                    } else if (XmlPullParserUtil.isStartTag(xmlPullParser2, "SegmentBase")) {
                        arrayList3 = arrayList7;
                        aVarJ0 = j0(xmlPullParser2, null);
                        obj = null;
                        jY = j14;
                        j15 = -9223372036854775807L;
                    } else {
                        arrayList3 = arrayList7;
                        if (XmlPullParserUtil.isStartTag(xmlPullParser2, "SegmentList")) {
                            long jY2 = y(xmlPullParser2, -9223372036854775807L);
                            obj = null;
                            aVarL0 = k0(xmlPullParser, null, j17, jM2, j14, jY2, j13);
                            j18 = jY2;
                            jY = j14;
                            j15 = -9223372036854775807L;
                        } else {
                            obj = null;
                            if (XmlPullParserUtil.isStartTag(xmlPullParser2, "SegmentTemplate")) {
                                long jY3 = y(xmlPullParser2, -9223372036854775807L);
                                j15 = -9223372036854775807L;
                                aVarL0 = l0(xmlPullParser, null, ImmutableList.of(), j17, jM2, j14, jY3, j13);
                                j18 = jY3;
                                jY = j14;
                            } else {
                                j15 = -9223372036854775807L;
                                if (XmlPullParserUtil.isStartTag(xmlPullParser2, "AssetIdentifier")) {
                                    dVarF = F(xmlPullParser2, "AssetIdentifier");
                                } else {
                                    maybeSkipTag(xmlPullParser);
                                }
                                jY = j14;
                            }
                        }
                        aVarJ0 = aVarL0;
                    }
                }
                obj = null;
                j15 = -9223372036854775807L;
                jY = j14;
            }
            if (XmlPullParserUtil.isEndTag(xmlPullParser2, "Period")) {
                return Pair.create(g(attributeValue, jM, arrayList2, arrayList3, dVarF), Long.valueOf(jM2));
            }
            arrayList4 = arrayList2;
            arrayList6 = arrayList;
            obj2 = obj;
            arrayList5 = arrayList3;
            j16 = j15;
            dashManifestParser = this;
        }
    }

    protected s7.a b(long j10, int i10, List list, List list2, List list3, List list4) {
        return new s7.a(j10, i10, list, list2, list3, list4);
    }

    protected String[] b0(XmlPullParser xmlPullParser, String str, String[] strArr) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? strArr : attributeValue.split(",");
    }

    protected n8.a c(String str, String str2, long j10, long j11, byte[] bArr) {
        return new n8.a(str, str2, j11, j10, bArr);
    }

    protected g c0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strNextText = null;
        String strR0 = r0(xmlPullParser, "moreInformationURL", null);
        String strR02 = r0(xmlPullParser, N6.f35427q, null);
        String strNextText2 = null;
        String strNextText3 = null;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "Title")) {
                strNextText = xmlPullParser.nextText();
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "Source")) {
                strNextText2 = xmlPullParser.nextText();
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, ExifInterface.TAG_COPYRIGHT)) {
                strNextText3 = xmlPullParser.nextText();
            } else {
                maybeSkipTag(xmlPullParser);
            }
            String str = strNextText3;
            if (XmlPullParserUtil.isEndTag(xmlPullParser, "ProgramInformation")) {
                return new g(strNextText, strNextText2, str, strR0, strR02);
            }
            strNextText3 = str;
        }
    }

    protected e d(String str, String str2, long j10, long[] jArr, n8.a[] aVarArr) {
        return new e(str, str2, j10, jArr, aVarArr);
    }

    protected h d0(XmlPullParser xmlPullParser, String str, String str2) {
        long j10;
        long j11;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j10 = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j11 = (Long.parseLong(strArrSplit[1]) - j10) + 1;
            }
            return h(attributeValue, j10, j11);
        }
        j10 = 0;
        j11 = -1;
        return h(attributeValue, j10, j11);
    }

    protected Format e(String str, String str2, int i10, int i11, float f10, int i12, int i13, int i14, String str3, List list, List list2, String str4, String str5, String str6, List list3, List list4) {
        String str7 = str5;
        String str8 = str4;
        String strT = t(str2, str8);
        if ("audio/eac3".equals(strT)) {
            strT = N(list4);
            if ("audio/eac3-joc".equals(strT)) {
                str8 = MimeTypes.CODEC_E_AC3_JOC;
            }
        }
        if (io.bidmachine.media3.common.MimeTypes.isDolbyVisionCodec(str8, str7)) {
            if (str7 == null) {
                str7 = str8;
            }
            strT = MimeTypes.VIDEO_DOLBY_VISION;
            str8 = str7;
        }
        int iP0 = p0(list);
        int iI0 = i0(list) | f0(list2) | h0(list3) | h0(list4);
        Pair pairT0 = t0(list3);
        Format.b language = new Format.b().setId(str).setContainerMimeType(str2).setSampleMimeType(strT).setCodecs(str8).setPeakBitrate(i14).setSelectionFlags(iP0).setRoleFlags(iI0).setLanguage(str3);
        int iB = -1;
        Format.b tileCountVertical = language.setTileCountHorizontal(pairT0 != null ? ((Integer) pairT0.first).intValue() : -1).setTileCountVertical(pairT0 != null ? ((Integer) pairT0.second).intValue() : -1);
        if (io.bidmachine.media3.common.MimeTypes.isVideo(strT)) {
            tileCountVertical.setWidth(i10).setHeight(i11).setFrameRate(f10);
        } else if (io.bidmachine.media3.common.MimeTypes.isAudio(strT)) {
            tileCountVertical.setChannelCount(i12).setSampleRate(i13);
        } else if (io.bidmachine.media3.common.MimeTypes.isText(strT)) {
            if ("application/cea-608".equals(strT)) {
                iB = A(list2);
            } else if ("application/cea-708".equals(strT)) {
                iB = B(list2);
            }
            tileCountVertical.setAccessibilityChannel(iB);
        } else if (io.bidmachine.media3.common.MimeTypes.isImage(strT)) {
            tileCountVertical.setWidth(i10).setHeight(i11);
        }
        return tileCountVertical.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x021c A[LOOP:0: B:3:0x007a->B:59:0x021c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c0 A[EDGE_INSN: B:60:0x01c0->B:49:0x01c0 BREAK  A[LOOP:0: B:3:0x007a->B:59:0x021c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected io.bidmachine.media3.exoplayer.dash.manifest.DashManifestParser.a e0(org.xmlpull.v1.XmlPullParser r39, java.util.List r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, int r45, int r46, float r47, int r48, int r49, java.lang.String r50, java.util.List r51, java.util.List r52, java.util.List r53, java.util.List r54, io.bidmachine.media3.exoplayer.dash.manifest.a r55, long r56, long r58, long r60, long r62, long r64, boolean r66) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.dash.manifest.DashManifestParser.e0(org.xmlpull.v1.XmlPullParser, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, float, int, int, java.lang.String, java.util.List, java.util.List, java.util.List, java.util.List, io.bidmachine.media3.exoplayer.dash.manifest.a, long, long, long, long, long, boolean):io.bidmachine.media3.exoplayer.dash.manifest.DashManifestParser$a");
    }

    protected c f(long j10, long j11, long j12, boolean z10, long j13, long j14, long j15, long j16, g gVar, j jVar, i iVar, Uri uri, List list) {
        return new c(j10, j11, j12, z10, j13, j14, j15, j16, gVar, jVar, iVar, uri, list);
    }

    protected int f0(List list) {
        int iU0;
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            d dVar = (d) list.get(i11);
            if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", dVar.f82466a)) {
                iU0 = g0(dVar.f82467b);
            } else if (Ascii.equalsIgnoreCase("urn:tva:metadata:cs:AudioPurposeCS:2007", dVar.f82466a)) {
                iU0 = u0(dVar.f82467b);
            }
            i10 |= iU0;
        }
        return i10;
    }

    protected f g(String str, long j10, List list, List list2, d dVar) {
        return new f(str, j10, list, list2, dVar);
    }

    protected int g0(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    protected h h(String str, long j10, long j11) {
        return new h(str, j10, j11);
    }

    protected int h0(List list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (Ascii.equalsIgnoreCase("http://dashif.org/guidelines/trickmode", ((d) list.get(i11)).f82466a)) {
                i10 = 16384;
            }
        }
        return i10;
    }

    protected Representation i(a aVar, String str, List list, String str2, ArrayList arrayList, ArrayList arrayList2) {
        Format.b bVarBuildUpon = aVar.f59140a.buildUpon();
        if (str == null || !list.isEmpty()) {
            bVarBuildUpon.setLabels(list);
        } else {
            bVarBuildUpon.setLabel(str);
        }
        String str3 = aVar.f59143d;
        if (str3 == null) {
            str3 = str2;
        }
        ArrayList arrayList3 = aVar.f59144e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            q(arrayList3);
            r(arrayList3);
            bVarBuildUpon.setDrmInitData(new DrmInitData(str3, arrayList3));
        }
        ArrayList arrayList4 = aVar.f59145f;
        arrayList4.addAll(arrayList2);
        return Representation.newInstance(aVar.f59146g, bVarBuildUpon.build(), aVar.f59141b, aVar.f59142c, arrayList4, aVar.f59147h, aVar.f59148i, null);
    }

    protected int i0(List list) {
        int iG0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = (d) list.get(i10);
            if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", dVar.f82466a)) {
                iG0 |= g0(dVar.f82467b);
            }
        }
        return iG0;
    }

    protected a.b j(h hVar, long j10, long j11, long j12, long j13, List list, long j14, List list2, long j15, long j16) {
        return new a.b(hVar, j10, j11, j12, j13, list, j14, list2, Util.msToUs(j15), Util.msToUs(j16));
    }

    protected a.e j0(XmlPullParser xmlPullParser, a.e eVar) throws XmlPullParserException, IOException {
        long j10;
        long j11;
        long jX = X(xmlPullParser, "timescale", eVar != null ? eVar.f59167b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f59168c : 0L);
        long j12 = eVar != null ? eVar.f59181d : 0L;
        long j13 = eVar != null ? eVar.f59182e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split("-");
            j11 = Long.parseLong(strArrSplit[0]);
            j10 = (Long.parseLong(strArrSplit[1]) - j11) + 1;
        } else {
            j10 = j13;
            j11 = j12;
        }
        h hVarT = eVar != null ? eVar.f59166a : null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "Initialization")) {
                hVarT = T(xmlPullParser);
            } else {
                maybeSkipTag(xmlPullParser);
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "SegmentBase"));
        return m(hVarT, jX, jX2, j11, j10);
    }

    protected a.c k(h hVar, long j10, long j11, long j12, long j13, long j14, List list, long j15, UrlTemplate urlTemplate, UrlTemplate urlTemplate2, long j16, long j17) {
        return new a.c(hVar, j10, j11, j12, j13, j14, list, j15, urlTemplate, urlTemplate2, Util.msToUs(j16), Util.msToUs(j17));
    }

    protected a.b k0(XmlPullParser xmlPullParser, a.b bVar, long j10, long j11, long j12, long j13, long j14) throws XmlPullParserException, IOException {
        long jX = X(xmlPullParser, "timescale", bVar != null ? bVar.f59167b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f59168c : 0L);
        long jX3 = X(xmlPullParser, "duration", bVar != null ? bVar.f59170e : -9223372036854775807L);
        long jX4 = X(xmlPullParser, "startNumber", bVar != null ? bVar.f59169d : 1L);
        long jS = s(j12, j13);
        List listM0 = null;
        List arrayList = null;
        h hVarT = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "Initialization")) {
                hVarT = T(xmlPullParser);
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "SegmentTimeline")) {
                listM0 = m0(xmlPullParser, jX, j11);
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(n0(xmlPullParser));
            } else {
                maybeSkipTag(xmlPullParser);
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (hVarT == null) {
                hVarT = bVar.f59166a;
            }
            if (listM0 == null) {
                listM0 = bVar.f59171f;
            }
            if (arrayList == null) {
                arrayList = bVar.f59175j;
            }
        }
        return j(hVarT, jX, jX2, jX4, jX3, listM0, jS, arrayList, j14, j10);
    }

    protected a.d l(long j10, long j11) {
        return new a.d(j10, j11);
    }

    protected a.c l0(XmlPullParser xmlPullParser, a.c cVar, List list, long j10, long j11, long j12, long j13, long j14) throws XmlPullParserException, IOException {
        long jX = X(xmlPullParser, "timescale", cVar != null ? cVar.f59167b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f59168c : 0L);
        long jX3 = X(xmlPullParser, "duration", cVar != null ? cVar.f59170e : -9223372036854775807L);
        long jX4 = X(xmlPullParser, "startNumber", cVar != null ? cVar.f59169d : 1L);
        long jW = W(list);
        long jS = s(j12, j13);
        List listM0 = null;
        UrlTemplate urlTemplateV0 = v0(xmlPullParser, "media", cVar != null ? cVar.f59177k : null);
        UrlTemplate urlTemplateV02 = v0(xmlPullParser, GatewayException.GATEWAY_RESPONSE_DEPTH_INITIALIZATION, cVar != null ? cVar.f59176j : null);
        h hVarT = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "Initialization")) {
                hVarT = T(xmlPullParser);
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "SegmentTimeline")) {
                listM0 = m0(xmlPullParser, jX, j11);
            } else {
                maybeSkipTag(xmlPullParser);
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (hVarT == null) {
                hVarT = cVar.f59166a;
            }
            if (listM0 == null) {
                listM0 = cVar.f59171f;
            }
        }
        return k(hVarT, jX, jX2, jX4, jW, jX3, listM0, jS, urlTemplateV02, urlTemplateV0, j14, j10);
    }

    protected a.e m(h hVar, long j10, long j11, long j12, long j13) {
        return new a.e(hVar, j10, j11, j12, j13);
    }

    protected List m0(XmlPullParser xmlPullParser, long j10, long j11) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long jA = 0;
        long jX = -9223372036854775807L;
        boolean z10 = false;
        int iU = 0;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, ExifInterface.LATITUDE_SOUTH)) {
                long jX2 = X(xmlPullParser, "t", -9223372036854775807L);
                if (z10) {
                    jA = a(arrayList, jA, jX, iU, jX2);
                }
                if (jX2 == -9223372036854775807L) {
                    jX2 = jA;
                }
                jX = X(xmlPullParser, "d", -9223372036854775807L);
                iU = U(xmlPullParser, "r", 0);
                z10 = true;
                jA = jX2;
            } else {
                maybeSkipTag(xmlPullParser);
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "SegmentTimeline"));
        if (z10) {
            a(arrayList, jA, jX, iU, Util.scaleLargeTimestamp(j11, j10, 1000L));
        }
        return arrayList;
    }

    protected j n(String str, String str2) {
        return new j(str, str2);
    }

    protected h n0(XmlPullParser xmlPullParser) {
        return d0(xmlPullParser, "media", "mediaRange");
    }

    protected int o0(String str) {
        if (str == null) {
            return 0;
        }
        return (str.equals("forced_subtitle") || str.equals("forced-subtitle")) ? 2 : 0;
    }

    protected int p0(List list) {
        int iO0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = (d) list.get(i10);
            if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", dVar.f82466a)) {
                iO0 |= o0(dVar.f82467b);
            }
        }
        return iO0;
    }

    protected i q0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long jX = -9223372036854775807L;
        long jX2 = -9223372036854775807L;
        long jX3 = -9223372036854775807L;
        float fR = -3.4028235E38f;
        float fR2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "Latency")) {
                jX = X(xmlPullParser, TypedValues.AttributesType.S_TARGET, -9223372036854775807L);
                jX2 = X(xmlPullParser, "min", -9223372036854775807L);
                jX3 = X(xmlPullParser, "max", -9223372036854775807L);
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "PlaybackRate")) {
                fR = R(xmlPullParser, "min", -3.4028235E38f);
                fR2 = R(xmlPullParser, "max", -3.4028235E38f);
            }
            long j10 = jX;
            long j11 = jX2;
            long j12 = jX3;
            float f10 = fR;
            float f11 = fR2;
            if (XmlPullParserUtil.isEndTag(xmlPullParser, "ServiceDescription")) {
                return new i(j10, j11, j12, f10, f11);
            }
            jX = j10;
            jX2 = j11;
            jX3 = j12;
            fR = f10;
            fR2 = f11;
        }
    }

    protected Pair t0(List list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = (d) list.get(i10);
            if ((Ascii.equalsIgnoreCase("http://dashif.org/thumbnail_tile", dVar.f82466a) || Ascii.equalsIgnoreCase("http://dashif.org/guidelines/thumbnail_tile", dVar.f82466a)) && (str = dVar.f82467b) != null) {
                String[] strArrSplit = Util.split(str, "x");
                if (strArrSplit.length != 2) {
                    continue;
                } else {
                    try {
                        return Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[0])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    protected int u0(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0361 A[LOOP:0: B:3:0x008c->B:76:0x0361, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031f A[EDGE_INSN: B:77:0x031f->B:70:0x031f BREAK  A[LOOP:0: B:3:0x008c->B:76:0x0361], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected s7.a v(org.xmlpull.v1.XmlPullParser r61, java.util.List r62, io.bidmachine.media3.exoplayer.dash.manifest.a r63, long r64, long r66, long r68, long r70, long r72, boolean r74) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 891
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.dash.manifest.DashManifestParser.v(org.xmlpull.v1.XmlPullParser, java.util.List, io.bidmachine.media3.exoplayer.dash.manifest.a, long, long, long, long, long, boolean):s7.a");
    }

    protected UrlTemplate v0(XmlPullParser xmlPullParser, String str, UrlTemplate urlTemplate) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? UrlTemplate.compile(attributeValue) : urlTemplate;
    }

    protected void w(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        maybeSkipTag(xmlPullParser);
    }

    protected j w0(XmlPullParser xmlPullParser) {
        return n(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    protected int x(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        int iK;
        String strR0 = r0(xmlPullParser, "schemeIdUri", null);
        strR0.hashCode();
        iK = -1;
        switch (strR0) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                iK = K(xmlPullParser);
                break;
            case "tag:dolby.com,2015:dash:audio_channel_configuration:2015":
                iK = G(xmlPullParser, str);
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                iK = U(xmlPullParser, "value", -1);
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                iK = J(xmlPullParser);
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                iK = Z(xmlPullParser);
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                iK = L(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "AudioChannelConfiguration"));
        return iK;
    }

    protected long y(XmlPullParser xmlPullParser, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j10;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    protected List z(XmlPullParser xmlPullParser, List list, boolean z10) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : z10 ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i11 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String strS0 = s0(xmlPullParser, "BaseURL");
        if (UriUtil.isAbsolute(strS0)) {
            if (attributeValue3 == null) {
                attributeValue3 = strS0;
            }
            return Lists.newArrayList(new s7.b(strS0, attributeValue3, i10, i11));
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < list.size(); i12++) {
            s7.b bVar = (s7.b) list.get(i12);
            String strResolve = UriUtil.resolve(bVar.f82449a, strS0);
            String str = attributeValue3 == null ? strResolve : attributeValue3;
            if (z10) {
                i10 = bVar.f82451c;
                i11 = bVar.f82452d;
                str = bVar.f82450b;
            }
            arrayList.add(new s7.b(strResolve, str, i10, i11));
        }
        return arrayList;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.ParsingLoadable.a
    public c parse(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f59139a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return Y(xmlPullParserNewPullParser, uri);
            }
            throw ParserException.createForMalformedManifest("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e10) {
            throw ParserException.createForMalformedManifest(null, e10);
        }
    }
}
