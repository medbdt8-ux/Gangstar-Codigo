package com.bytedance.sdk.openadsdk.core.fs.qdl.qdl;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.sdk.openadsdk.core.fs.lnr.qdl;
import com.bytedance.sdk.openadsdk.core.fs.qdl.qdl.mzz;
import java.io.IOException;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public class qdl {
    public static com.bytedance.sdk.openadsdk.core.fs.lnr qdl(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        int i10;
        int i11;
        int i12;
        XmlPullParser xmlPullParser2;
        Context context2;
        int i13;
        String str2;
        Context context3;
        String str3;
        mzz.qdl qdlVar;
        String str4;
        String str5;
        byte b10;
        int i14;
        int i15;
        Context context4 = context;
        XmlPullParser xmlPullParser3 = xmlPullParser;
        String str6 = "HTMLResource";
        String str7 = "IFrameResource";
        int i16 = 2;
        int i17 = 3;
        if (context4 == null) {
            mzz.qdl(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i18 = displayMetrics.widthPixels;
        int i19 = displayMetrics.heightPixels;
        float f10 = displayMetrics.density;
        int i20 = (int) (i18 / f10);
        int i21 = (int) (i19 / f10);
        float f11 = Float.MIN_VALUE;
        com.bytedance.sdk.openadsdk.core.fs.lnr lnrVar = null;
        while (true) {
            if (xmlPullParser.getEventType() == i17 && xmlPullParser.getName().equals("CompanionAds")) {
                return lnrVar;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == i16) {
                String str8 = "Companion";
                if (xmlPullParser.getName().equals("Companion")) {
                    String str9 = mzz.f12849wd;
                    int iUd = mzz.ud(xmlPullParser3.getAttributeValue(str9, "width"));
                    int iUd2 = mzz.ud(xmlPullParser3.getAttributeValue(str9, "height"));
                    if (iUd < 300 || iUd2 < 250) {
                        str = str6;
                        i11 = i21;
                        i12 = i20;
                        i10 = 2;
                        xmlPullParser2 = xmlPullParser3;
                        context2 = context4;
                        i13 = i17;
                        str2 = str7;
                        mzz.qdl(xmlPullParser);
                        i16 = i10;
                        str7 = str2;
                        str6 = str;
                        i20 = i12;
                        i17 = i13;
                        context4 = context2;
                        xmlPullParser3 = xmlPullParser2;
                        i21 = i11;
                    } else {
                        mzz.qdl qdlVar2 = new mzz.qdl();
                        while (true) {
                            if (xmlPullParser.getEventType() == i17 && xmlPullParser.getName().equals(str8)) {
                                if (TextUtils.isEmpty(qdlVar2.qdl) || qdlVar2.f12851wd < f11) {
                                    i14 = i21;
                                    i15 = i20;
                                } else {
                                    i14 = i21;
                                    i15 = i20;
                                    com.bytedance.sdk.openadsdk.core.fs.lnr lnrVar2 = new com.bytedance.sdk.openadsdk.core.fs.lnr(iUd, iUd2, qdlVar2.f12850ud, qdlVar2.lnr, qdlVar2.qdl, qdlVar2.mzz, qdlVar2.mo, qdlVar2.mml);
                                    f11 = qdlVar2.f12851wd;
                                    lnrVar = lnrVar2;
                                }
                                context4 = context;
                                xmlPullParser3 = xmlPullParser;
                                i21 = i14;
                                i20 = i15;
                                i16 = 2;
                                i17 = 3;
                            } else {
                                int i22 = i21;
                                int i23 = i20;
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2) {
                                    String name = xmlPullParser.getName();
                                    name.hashCode();
                                    byte b11 = -1;
                                    switch (name.hashCode()) {
                                        case -375340334:
                                            if (name.equals(str7)) {
                                                b10 = 0;
                                                b11 = b10;
                                            }
                                            break;
                                        case -348198615:
                                            if (name.equals("CompanionClickThrough")) {
                                                b10 = 1;
                                                b11 = b10;
                                            }
                                            break;
                                        case 611554000:
                                            if (name.equals("TrackingEvents")) {
                                                b11 = 2;
                                            }
                                            break;
                                        case 676623548:
                                            if (name.equals("StaticResource")) {
                                                b11 = 3;
                                            }
                                            break;
                                        case 1877773523:
                                            if (name.equals("CompanionClickTracking")) {
                                                b10 = 4;
                                                b11 = b10;
                                            }
                                            break;
                                        case 1928285401:
                                            if (name.equals(str6)) {
                                                b10 = 5;
                                                b11 = b10;
                                            }
                                            break;
                                    }
                                    switch (b11) {
                                        case 0:
                                            str5 = str6;
                                            String str10 = str7;
                                            mzz.qdl qdlVar3 = qdlVar2;
                                            str4 = str8;
                                            Point pointQdl = com.bytedance.sdk.openadsdk.core.fs.lnr.qdl.qdl(context, iUd, iUd2, qdl.ud.HTML_RESOURCE);
                                            int i24 = pointQdl.x;
                                            int i25 = pointQdl.y;
                                            qdl.ud udVar = qdl.ud.IFRAME_RESOURCE;
                                            qdl.EnumC0224qdl enumC0224qdl = qdl.EnumC0224qdl.NONE;
                                            float fQdl = com.bytedance.sdk.openadsdk.core.fs.lnr.qdl(i23, i22, i24, i25, udVar, enumC0224qdl);
                                            String strUd = mzz.ud(xmlPullParser, str10);
                                            if (!TextUtils.isEmpty(strUd) && fQdl > qdlVar3.f12851wd && fQdl > f11) {
                                                qdlVar3.f12851wd = fQdl;
                                                qdlVar3.qdl(strUd, enumC0224qdl, udVar);
                                                qdlVar2 = qdlVar3;
                                                str7 = str10;
                                                str8 = str4;
                                                str6 = str5;
                                            } else {
                                                mzz.qdl(xmlPullParser, str10, 3);
                                                qdlVar2 = qdlVar3;
                                                str7 = str10;
                                                str8 = str4;
                                                str6 = str5;
                                                i21 = i22;
                                                i20 = i23;
                                                i17 = 3;
                                            }
                                            break;
                                        case 1:
                                            str5 = str6;
                                            qdlVar2.mml = mzz.ud(xmlPullParser, "CompanionClickThrough");
                                            str7 = str7;
                                            str6 = str5;
                                            break;
                                        case 2:
                                            context3 = context;
                                            str5 = str6;
                                            str3 = str7;
                                            qdlVar = qdlVar2;
                                            str4 = str8;
                                            while (true) {
                                                if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                                    qdlVar2 = qdlVar;
                                                    str7 = str3;
                                                    str8 = str4;
                                                    str6 = str5;
                                                    break;
                                                } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                                    qdlVar.ud(mzz.ud(xmlPullParser, "Tracking"));
                                                }
                                            }
                                            break;
                                        case 3:
                                            context3 = context;
                                            str3 = str7;
                                            qdlVar = qdlVar2;
                                            str4 = str8;
                                            qdl.EnumC0224qdl enumC0224qdl2 = qdl.EnumC0224qdl.NONE;
                                            String lowerCase = xmlPullParser.getAttributeValue(mzz.f12849wd, "creativeType").toLowerCase();
                                            Set<String> set = com.bytedance.sdk.openadsdk.core.fs.lnr.qdl.qdl;
                                            qdl.EnumC0224qdl enumC0224qdl3 = set.contains(lowerCase) ? qdl.EnumC0224qdl.IMAGE : qdl.EnumC0224qdl.JAVASCRIPT;
                                            qdl.ud udVar2 = qdl.ud.STATIC_RESOURCE;
                                            Point pointQdl2 = com.bytedance.sdk.openadsdk.core.fs.lnr.qdl.qdl(context3, iUd, iUd2, udVar2);
                                            str5 = str6;
                                            float fQdl2 = com.bytedance.sdk.openadsdk.core.fs.lnr.qdl(i23, i22, pointQdl2.x, pointQdl2.y, udVar2, enumC0224qdl3);
                                            String strUd2 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.fs.lnr.qdl.f12828ud.contains(lowerCase)) ? mzz.ud(xmlPullParser, "StaticResource") : null;
                                            if (fQdl2 >= qdlVar.f12851wd && fQdl2 > f11 && !TextUtils.isEmpty(strUd2)) {
                                                qdlVar.f12851wd = fQdl2;
                                                qdlVar.qdl(strUd2, enumC0224qdl3, udVar2);
                                                qdlVar2 = qdlVar;
                                                str7 = str3;
                                                str8 = str4;
                                                str6 = str5;
                                            } else {
                                                mzz.qdl(xmlPullParser, "StaticResource", 3);
                                                i17 = 3;
                                                qdlVar2 = qdlVar;
                                                str7 = str3;
                                                str8 = str4;
                                                str6 = str5;
                                                i21 = i22;
                                                i20 = i23;
                                            }
                                            break;
                                        case 4:
                                            qdlVar2.qdl(mzz.ud(xmlPullParser, "CompanionClickTracking"));
                                            str7 = str7;
                                            break;
                                        case 5:
                                            qdl.ud udVar3 = qdl.ud.HTML_RESOURCE;
                                            Point pointQdl3 = com.bytedance.sdk.openadsdk.core.fs.lnr.qdl.qdl(context, iUd, iUd2, udVar3);
                                            int i26 = pointQdl3.x;
                                            int i27 = pointQdl3.y;
                                            qdl.EnumC0224qdl enumC0224qdl4 = qdl.EnumC0224qdl.NONE;
                                            String str11 = str7;
                                            mzz.qdl qdlVar4 = qdlVar2;
                                            String str12 = str8;
                                            float fQdl3 = com.bytedance.sdk.openadsdk.core.fs.lnr.qdl(i23, i22, i26, i27, udVar3, enumC0224qdl4);
                                            String strUd3 = mzz.ud(xmlPullParser, str6);
                                            if (!TextUtils.isEmpty(strUd3) && fQdl3 > qdlVar4.f12851wd && fQdl3 > f11) {
                                                qdlVar4.f12851wd = fQdl3;
                                                qdlVar4.qdl(strUd3, enumC0224qdl4, udVar3);
                                                qdlVar2 = qdlVar4;
                                                str7 = str11;
                                                str8 = str12;
                                            } else {
                                                mzz.qdl(xmlPullParser, str6, 3);
                                                i17 = 3;
                                                qdlVar2 = qdlVar4;
                                                str7 = str11;
                                                str8 = str12;
                                                i21 = i22;
                                                i20 = i23;
                                            }
                                            break;
                                        default:
                                            mzz.qdl(xmlPullParser);
                                            context3 = context;
                                            str5 = str6;
                                            str3 = str7;
                                            qdlVar = qdlVar2;
                                            str4 = str8;
                                            qdlVar2 = qdlVar;
                                            str7 = str3;
                                            str8 = str4;
                                            str6 = str5;
                                            break;
                                    }
                                }
                                i21 = i22;
                                i20 = i23;
                                i17 = 3;
                            }
                        }
                    }
                }
            }
            str = str6;
            i10 = i16;
            i11 = i21;
            i12 = i20;
            xmlPullParser2 = xmlPullParser3;
            context2 = context4;
            i13 = i17;
            str2 = str7;
            i16 = i10;
            str7 = str2;
            str6 = str;
            i20 = i12;
            i17 = i13;
            context4 = context2;
            xmlPullParser3 = xmlPullParser2;
            i21 = i11;
        }
    }
}
