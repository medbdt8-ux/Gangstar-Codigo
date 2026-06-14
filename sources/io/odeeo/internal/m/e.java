package io.odeeo.internal.m;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.m.b;
import io.odeeo.internal.s0.h0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.w0.h1;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f73329a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f73330b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f73331c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    @Nullable
    public static b a(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!h0.isStartTag(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw g0.createForMalformedContainer("Couldn't find xmp metadata", null);
        }
        h1<b.a> h1VarOf = h1.of();
        long jC = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (h0.isStartTag(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!b(xmlPullParserNewPullParser)) {
                    return null;
                }
                jC = c(xmlPullParserNewPullParser);
                h1VarOf = a(xmlPullParserNewPullParser);
            } else if (h0.isStartTag(xmlPullParserNewPullParser, "Container:Directory")) {
                h1VarOf = a(xmlPullParserNewPullParser, "Container", "Item");
            } else if (h0.isStartTag(xmlPullParserNewPullParser, "GContainer:Directory")) {
                h1VarOf = a(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!h0.isEndTag(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (h1VarOf.isEmpty()) {
            return null;
        }
        return new b(jC, h1VarOf);
    }

    public static boolean b(XmlPullParser xmlPullParser) {
        for (String str : f73329a) {
            String attributeValue = h0.getAttributeValue(xmlPullParser, str);
            if (attributeValue != null) {
                return Integer.parseInt(attributeValue) == 1;
            }
        }
        return false;
    }

    public static long c(XmlPullParser xmlPullParser) {
        for (String str : f73330b) {
            String attributeValue = h0.getAttributeValue(xmlPullParser, str);
            if (attributeValue != null) {
                long j10 = Long.parseLong(attributeValue);
                if (j10 == -1) {
                    return -9223372036854775807L;
                }
                return j10;
            }
        }
        return -9223372036854775807L;
    }

    @Nullable
    public static b parse(String str) throws IOException {
        try {
            return a(str);
        } catch (g0 | NumberFormatException | XmlPullParserException unused) {
            p.w("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    public static h1<b.a> a(XmlPullParser xmlPullParser) {
        for (String str : f73331c) {
            String attributeValue = h0.getAttributeValue(xmlPullParser, str);
            if (attributeValue != null) {
                return h1.of(new b.a(MimeTypes.IMAGE_JPEG, "Primary", 0L, 0L), new b.a("video/mp4", "MotionPhoto", Long.parseLong(attributeValue), 0L));
            }
        }
        return h1.of();
    }

    public static h1<b.a> a(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        h1.a aVarBuilder = h1.builder();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (h0.isStartTag(xmlPullParser, str3)) {
                String attributeValue = h0.getAttributeValue(xmlPullParser, str2 + ":Mime");
                String attributeValue2 = h0.getAttributeValue(xmlPullParser, str2 + ":Semantic");
                String attributeValue3 = h0.getAttributeValue(xmlPullParser, str2 + ":Length");
                String attributeValue4 = h0.getAttributeValue(xmlPullParser, str2 + ":Padding");
                if (attributeValue != null && attributeValue2 != null) {
                    aVarBuilder.add(new b.a(attributeValue, attributeValue2, attributeValue3 != null ? Long.parseLong(attributeValue3) : 0L, attributeValue4 != null ? Long.parseLong(attributeValue4) : 0L));
                } else {
                    return h1.of();
                }
            }
        } while (!h0.isEndTag(xmlPullParser, str4));
        return aVarBuilder.build();
    }
}
