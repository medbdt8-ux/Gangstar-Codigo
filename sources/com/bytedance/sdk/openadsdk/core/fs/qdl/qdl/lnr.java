package com.bytedance.sdk.openadsdk.core.fs.qdl.qdl;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.facebook.internal.security.CertificateUtil;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public class lnr {
    private static List<com.bytedance.sdk.openadsdk.core.fs.ud.lnr> lnr(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return qdl(xmlPullParser, false);
    }

    public static void qdl(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.fs.qdl qdlVar, int i10, double d10) throws XmlPullParserException, IOException {
        boolean z10 = false;
        while (true) {
            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals("Linear")) {
                if (xmlPullParser.getEventType() == 2) {
                    if (z10 && TextUtils.isEmpty(qdlVar.wd())) {
                        mzz.qdl(xmlPullParser);
                    }
                    String name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "VideoClicks":
                            qdl(xmlPullParser, qdlVar);
                            break;
                        case "Duration":
                            qdlVar.qdl(ud(xmlPullParser));
                            break;
                        case "MediaFiles":
                            qdl(xmlPullParser, i10, d10, qdlVar);
                            z10 = true;
                            break;
                        case "Icons":
                            com.bytedance.sdk.openadsdk.core.fs.ud udVarQdl = qdl(xmlPullParser);
                            if (udVarQdl != null && qdlVar.ud() == null) {
                                qdlVar.qdl(udVarQdl);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "TrackingEvents":
                            qdl(xmlPullParser, qdlVar.qdl());
                            break;
                        default:
                            mzz.qdl(xmlPullParser);
                            break;
                    }
                }
            } else {
                return;
            }
        }
    }

    public static double ud(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (mzz.ud(xmlPullParser, "Duration").split(CertificateUtil.DELIMITER).length != 3) {
            return 0.0d;
        }
        try {
            return (Integer.parseInt(r2[0].trim()) * 3600) + (Integer.parseInt(r2[1].trim()) * 60) + Float.parseFloat(r2[2].trim());
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    private static String qdl(XmlPullParser xmlPullParser, int i10, double d10, com.bytedance.sdk.openadsdk.core.fs.qdl qdlVar) throws XmlPullParserException, IOException {
        double d11 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            }
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String str2 = mzz.f12849wd;
                String attributeValue = xmlPullParser.getAttributeValue(str2, "type");
                int iUd = mzz.ud(xmlPullParser.getAttributeValue(str2, "width"));
                int iUd2 = mzz.ud(xmlPullParser.getAttributeValue(str2, "height"));
                int iUd3 = mzz.ud(xmlPullParser.getAttributeValue(str2, "bitrate"));
                String strUd = mzz.ud(xmlPullParser, "MediaFile");
                if (iUd > 0 && iUd2 > 0 && com.bytedance.sdk.openadsdk.core.fs.lnr.mml.qdl.contains(attributeValue) && !TextUtils.isEmpty(strUd)) {
                    double dQdl = com.bytedance.sdk.openadsdk.core.fs.lnr.mml.qdl(i10, d10, iUd, iUd2, iUd3, attributeValue);
                    if (dQdl > d11) {
                        str = strUd;
                        d11 = dQdl;
                        i11 = iUd;
                        i12 = iUd2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            qdlVar.mml(str);
            qdlVar.qdl(i11);
            qdlVar.ud(i12);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff A[PHI: r3 r4 r7 r8 r18
      0x00ff: PHI (r3v13 java.lang.String) = (r3v7 java.lang.String), (r3v8 java.lang.String), (r3v9 java.lang.String), (r3v14 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r4v18 java.lang.String) = (r4v11 java.lang.String), (r4v12 java.lang.String), (r4v13 java.lang.String), (r4v19 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r7v19 java.lang.String) = (r7v11 java.lang.String), (r7v12 java.lang.String), (r7v13 java.lang.String), (r7v20 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r8v19 java.lang.String) = (r8v10 java.lang.String), (r8v12 java.lang.String), (r8v13 java.lang.String), (r8v20 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r18v11 int) = (r18v2 int), (r18v4 int), (r18v5 int), (r18v12 int) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.sdk.openadsdk.core.fs.ud qdl(org.xmlpull.v1.XmlPullParser r31) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.fs.qdl.qdl.lnr.qdl(org.xmlpull.v1.XmlPullParser):com.bytedance.sdk.openadsdk.core.fs.ud");
    }

    public static void qdl(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.fs.mml mmlVar) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(mzz.f12849wd, NotificationCompat.CATEGORY_EVENT);
                    if (TextUtils.isEmpty(attributeValue)) {
                        mzz.qdl(xmlPullParser, "Tracking", 3);
                    } else {
                        attributeValue.hashCode();
                        switch (attributeValue) {
                            case "midpoint":
                                mmlVar.qdl(mzz.ud(xmlPullParser, "Tracking"), 0.5f);
                                break;
                            case "thirdQuartile":
                                mmlVar.qdl(mzz.ud(xmlPullParser, "Tracking"), 0.75f);
                                break;
                            case "resume":
                                mmlVar.lnr(qdl(xmlPullParser, true));
                                break;
                            case "unmute":
                                mmlVar.fs(qdl(xmlPullParser, true));
                                break;
                            case "complete":
                                mmlVar.mml(lnr(xmlPullParser));
                                break;
                            case "mute":
                                mmlVar.rq(qdl(xmlPullParser, true));
                                break;
                            case "skip":
                                mmlVar.mo(lnr(xmlPullParser));
                                break;
                            case "close":
                                mmlVar.mzz(lnr(xmlPullParser));
                                break;
                            case "pause":
                                mmlVar.ud(qdl(xmlPullParser, true));
                                break;
                            case "start":
                            case "creativeView":
                                mmlVar.qdl(mzz.ud(xmlPullParser, "Tracking"), 0L);
                                break;
                            case "firstQuartile":
                                mmlVar.qdl(mzz.ud(xmlPullParser, "Tracking"), 0.25f);
                                break;
                        }
                    }
                } else if (xmlPullParser.getEventType() == 4) {
                    xmlPullParser.nextTag();
                } else {
                    mzz.qdl(xmlPullParser);
                }
            }
        }
    }

    private static void qdl(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.fs.qdl qdlVar) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (!name.equals("ClickThrough")) {
                    if (name.equals("ClickTracking")) {
                        qdlVar.qdl().wd(mzz.qdl(xmlPullParser, "ClickTracking"));
                    } else {
                        mzz.qdl(xmlPullParser);
                    }
                } else {
                    qdlVar.lnr(mzz.ud(xmlPullParser, "ClickThrough"));
                }
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.fs.ud.lnr> qdl(XmlPullParser xmlPullParser, boolean z10) throws XmlPullParserException, IOException {
        return mzz.qdl(xmlPullParser, "Tracking", z10);
    }
}
