package com.bytedance.sdk.openadsdk.core.fs.qdl.qdl;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.fs.lnr.qdl;
import com.bytedance.sdk.openadsdk.core.fs.qdl.ud;
import com.bytedance.sdk.openadsdk.core.fs.to;
import com.bytedance.sdk.openadsdk.core.fs.ud.lnr;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public class mzz extends com.bytedance.sdk.openadsdk.core.fs.qdl.ud {

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    public static final String f12849wd = null;

    public mzz(Context context, int i10, int i11) {
        super(context, i10, i11);
    }

    private void lnr(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.fs.ud.lnr.qdl(com.bytedance.sdk.openadsdk.core.fs.ud.lnr.qdl((ljh) null, (List<com.bytedance.sdk.openadsdk.core.fs.ud.lnr>) Collections.singletonList(new lnr.qdl(str).qdl()), this.qdl > 0 ? com.bytedance.sdk.openadsdk.core.fs.qdl.qdl.NO_ADS_VAST_RESPONSE : com.bytedance.sdk.openadsdk.core.fs.qdl.qdl.UNDEFINED_ERROR, -1L, (String) null, (String) null), (lnr.ud) null);
    }

    public static int ud(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return Integer.MIN_VALUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.fs.qdl.ud
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.openadsdk.core.fs.qdl qdl(java.lang.String r5, java.io.File r6, java.util.List<com.bytedance.sdk.openadsdk.core.fs.ud.lnr> r7) throws java.lang.Throwable {
        /*
            r4 = this;
            r0 = 0
            r4.mzz = r0
            android.content.Context r1 = r4.f12852ud
            r2 = 0
            if (r1 != 0) goto Lc
            r5 = -1
            r4.mzz = r5
            return r2
        Lc:
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 == 0) goto L18
            if (r6 != 0) goto L18
            r5 = -2
            r4.mzz = r5
            return r2
        L18:
            boolean r1 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            java.lang.String r3 = "UTF-8"
            if (r1 != 0) goto L2c
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            byte[] r5 = r5.getBytes(r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            goto L32
        L2a:
            r5 = move-exception
            goto L5c
        L2c:
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            r6 = r5
        L32:
            org.xmlpull.v1.XmlPullParser r5 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            java.lang.String r1 = "http://xmlpull.org/v1/doc/features.html#process-namespaces"
            r5.setFeature(r1, r0)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r5.setInput(r6, r3)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r5.nextTag()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            com.bytedance.sdk.openadsdk.core.fs.qdl r5 = r4.qdl(r5, r7)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r4.qdl(r5)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r6.close()     // Catch: java.io.IOException -> L4b
        L4b:
            return r5
        L4c:
            r5 = move-exception
            r2 = r6
            goto L5c
        L4f:
            r6 = r2
        L50:
            r5 = -3
            r4.mzz = r5     // Catch: java.lang.Throwable -> L4c
            r4.qdl(r2)     // Catch: java.lang.Throwable -> L4c
            if (r6 == 0) goto L5b
            r6.close()     // Catch: java.io.IOException -> L5b
        L5b:
            return r2
        L5c:
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.io.IOException -> L61
        L61:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.fs.qdl.qdl.mzz.qdl(java.lang.String, java.io.File, java.util.List):com.bytedance.sdk.openadsdk.core.fs.qdl");
    }

    static class qdl {
        qdl.ud lnr;
        String mml;
        String qdl;

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        qdl.EnumC0224qdl f12850ud;
        final List<com.bytedance.sdk.openadsdk.core.fs.ud.lnr> mzz = new ArrayList();
        final List<com.bytedance.sdk.openadsdk.core.fs.ud.lnr> mo = new ArrayList();

        /* JADX INFO: renamed from: wd, reason: collision with root package name */
        float f12851wd = Float.MIN_VALUE;

        public qdl() {
        }

        public void qdl(String str, qdl.EnumC0224qdl enumC0224qdl, qdl.ud udVar) {
            this.qdl = str;
            this.f12850ud = enumC0224qdl;
            this.lnr = udVar;
        }

        public void ud(String str) {
            this.mo.add(new lnr.qdl(str).qdl());
        }

        public void qdl(String str) {
            this.mzz.add(new lnr.qdl(str).qdl());
        }

        public qdl(String str, qdl.EnumC0224qdl enumC0224qdl, qdl.ud udVar) {
            qdl(str, enumC0224qdl, udVar);
        }
    }

    public static String ud(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strTrim;
        String str2 = f12849wd;
        xmlPullParser.require(2, str2, str);
        if (xmlPullParser.next() == 4) {
            strTrim = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        } else {
            strTrim = "";
        }
        xmlPullParser.require(3, str2, str);
        return strTrim;
    }

    private com.bytedance.sdk.openadsdk.core.fs.qdl ud(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.fs.ud.lnr> list) throws Throwable {
        File file;
        String name;
        File file2 = null;
        if (this.qdl >= 5) {
            qdl(xmlPullParser);
            return null;
        }
        com.bytedance.sdk.openadsdk.core.fs.mml mmlVar = new com.bytedance.sdk.openadsdk.core.fs.mml();
        String str = null;
        com.bytedance.sdk.openadsdk.core.fs.lnr lnrVarQdl = null;
        Set<to> setQdl = null;
        while (true) {
            if (xmlPullParser.getEventType() == 3 && "Wrapper".equals(xmlPullParser.getName())) {
                com.bytedance.sdk.openadsdk.core.fs.qdl qdlVarQdl = qdl(str, file2, list);
                if (qdlVarQdl != null) {
                    if (qdlVarQdl.lnr() == null) {
                        qdlVarQdl.qdl(lnrVarQdl);
                    }
                    qdlVarQdl.qdl().qdl(mmlVar);
                    if (setQdl != null) {
                        qdlVarQdl.qdl(setQdl);
                    }
                }
                return qdlVarQdl;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 2) {
                name = xmlPullParser.getName();
                name.hashCode();
                switch (name) {
                    case "VASTAdTagURI":
                        String strQdl = qdl(ud(xmlPullParser, "VASTAdTagURI"), list);
                        if (!TextUtils.isEmpty(strQdl)) {
                            file = null;
                            str = strQdl;
                            break;
                        } else {
                            qdl(xmlPullParser, "Wrapper", 3);
                            this.mzz = -2;
                            return null;
                        }
                        break;
                    case "Error":
                        list.add(new lnr.qdl(ud(xmlPullParser, "Error")).qdl());
                        file = null;
                        break;
                    case "Extensions":
                        while (true) {
                            if (xmlPullParser.getEventType() == 3 && "Extensions".equals(xmlPullParser.getName())) {
                                file = null;
                                break;
                            } else {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                    setQdl = mml.qdl(xmlPullParser);
                                }
                            }
                        }
                        break;
                    case "TrackingEvents":
                        lnr.qdl(xmlPullParser, mmlVar);
                        file = null;
                        break;
                    case "CompanionAds":
                        lnrVarQdl = com.bytedance.sdk.openadsdk.core.fs.qdl.qdl.qdl.qdl(this.f12852ud, xmlPullParser);
                        file2 = null;
                        break;
                    case "ClickTracking":
                        mmlVar.wd(qdl(xmlPullParser, "ClickTracking"));
                        file = null;
                        break;
                    case "Impression":
                        mmlVar.qdl(qdl(xmlPullParser, name));
                        file = null;
                        break;
                    default:
                        file = null;
                        break;
                }
            } else {
                file = file2;
            }
            file2 = file;
        }
    }

    private void qdl(com.bytedance.sdk.openadsdk.core.fs.qdl qdlVar) {
        if (this.mo == null) {
            this.mo = new ud.qdl();
        }
        ud.qdl qdlVar2 = this.mo;
        qdlVar2.qdl = this.mzz;
        qdlVar2.f12853ud = this.qdl;
        if (qdlVar != null) {
            qdlVar2.lnr = qdlVar.qdl().f12833ud.size() <= 0;
        }
    }

    private com.bytedance.sdk.openadsdk.core.fs.qdl qdl(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.fs.ud.lnr> list) throws Throwable {
        xmlPullParser.require(2, f12849wd, "VAST");
        boolean z10 = false;
        String strUd = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if ("Error".equals(name)) {
                    strUd = ud(xmlPullParser, name);
                } else if ("Ad".equals(name)) {
                    if (qdl(xmlPullParser.getAttributeValue(f12849wd, "sequence"))) {
                        while (true) {
                            if (xmlPullParser.next() == 3 && "Ad".equals(xmlPullParser.getName())) {
                                break;
                            }
                            if (xmlPullParser.getEventType() == 2) {
                                String name2 = xmlPullParser.getName();
                                if ("InLine".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.fs.qdl qdlVarQdl = ud.qdl(this.f12852ud, xmlPullParser, list, this.lnr, this.mml);
                                    if (qdlVarQdl != null) {
                                        if (!TextUtils.isEmpty(qdlVarQdl.wd())) {
                                            return qdlVarQdl;
                                        }
                                        this.mzz = -6;
                                        return null;
                                    }
                                } else if ("Wrapper".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.fs.qdl qdlVarUd = ud(xmlPullParser, list);
                                    if (qdlVarUd != null) {
                                        return qdlVarUd;
                                    }
                                } else {
                                    qdl(xmlPullParser);
                                }
                            }
                        }
                    } else {
                        qdl(xmlPullParser);
                    }
                    z10 = true;
                } else {
                    qdl(xmlPullParser);
                }
            }
        }
        if (!z10) {
            this.mzz = -4;
            lnr(strUd);
        }
        if (this.mzz == 0) {
            this.mzz = -5;
        }
        return null;
    }

    public static List<com.bytedance.sdk.openadsdk.core.fs.ud.lnr> qdl(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        return qdl(xmlPullParser, str, false);
    }

    public static List<com.bytedance.sdk.openadsdk.core.fs.ud.lnr> qdl(XmlPullParser xmlPullParser, String str, boolean z10) throws XmlPullParserException, IOException {
        return qdl(ud(xmlPullParser, str), z10);
    }

    public static void qdl(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i10 = 1;
        while (i10 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    public static void qdl(XmlPullParser xmlPullParser, String str, int i10) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (str.equals(xmlPullParser.getName()) && xmlPullParser.getEventType() == i10) {
                return;
            } else {
                xmlPullParser.next();
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.fs.ud.lnr> qdl(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Collections.singletonList(new lnr.qdl(str).qdl(z10).qdl());
    }
}
