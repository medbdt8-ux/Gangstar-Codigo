package com.bytedance.adsdk.ud.mzz;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.bytedance.adsdk.ud.lnr.lnr.mzz;
import com.mbridge.msdk.foundation.entity.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class oth {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ud.mzz.oth$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] qdl;

        static {
            int[] iArr = new int[mzz.ud.values().length];
            qdl = iArr;
            try {
                iArr[mzz.ud.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                qdl[mzz.ud.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static com.bytedance.adsdk.ud.lnr.lnr.mzz qdl(com.bytedance.adsdk.ud.wd wdVar) {
        Rect rectMml = wdVar.mml();
        return new com.bytedance.adsdk.ud.lnr.lnr.mzz(Collections.emptyList(), wdVar, "__container", -1L, mzz.qdl.PRE_COMP, -1L, null, Collections.emptyList(), new com.bytedance.adsdk.ud.lnr.qdl.fs(), 0, 0, 0, 0.0f, 0.0f, rectMml.width(), rectMml.height(), null, null, Collections.emptyList(), mzz.ud.NONE, null, false, null, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r38v10 */
    /* JADX WARN: Type inference failed for: r38v11 */
    /* JADX WARN: Type inference failed for: r38v12 */
    /* JADX WARN: Type inference failed for: r38v13 */
    /* JADX WARN: Type inference failed for: r38v14 */
    /* JADX WARN: Type inference failed for: r38v15 */
    /* JADX WARN: Type inference failed for: r38v16 */
    /* JADX WARN: Type inference failed for: r38v17 */
    /* JADX WARN: Type inference failed for: r38v18 */
    /* JADX WARN: Type inference failed for: r38v19 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v20 */
    /* JADX WARN: Type inference failed for: r38v21 */
    /* JADX WARN: Type inference failed for: r38v22 */
    /* JADX WARN: Type inference failed for: r38v23 */
    /* JADX WARN: Type inference failed for: r38v24 */
    /* JADX WARN: Type inference failed for: r38v25 */
    /* JADX WARN: Type inference failed for: r38v26 */
    /* JADX WARN: Type inference failed for: r38v27 */
    /* JADX WARN: Type inference failed for: r38v28 */
    /* JADX WARN: Type inference failed for: r38v29 */
    /* JADX WARN: Type inference failed for: r38v30 */
    /* JADX WARN: Type inference failed for: r38v31 */
    /* JADX WARN: Type inference failed for: r38v32 */
    /* JADX WARN: Type inference failed for: r38v33 */
    /* JADX WARN: Type inference failed for: r38v34 */
    /* JADX WARN: Type inference failed for: r38v35 */
    /* JADX WARN: Type inference failed for: r38v36 */
    /* JADX WARN: Type inference failed for: r38v37 */
    /* JADX WARN: Type inference failed for: r38v38 */
    /* JADX WARN: Type inference failed for: r38v39 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v40 */
    /* JADX WARN: Type inference failed for: r38v41 */
    /* JADX WARN: Type inference failed for: r38v42 */
    /* JADX WARN: Type inference failed for: r38v43 */
    /* JADX WARN: Type inference failed for: r38v44 */
    /* JADX WARN: Type inference failed for: r38v45 */
    /* JADX WARN: Type inference failed for: r38v46 */
    /* JADX WARN: Type inference failed for: r38v47 */
    /* JADX WARN: Type inference failed for: r38v48 */
    /* JADX WARN: Type inference failed for: r38v49 */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v8 */
    /* JADX WARN: Type inference failed for: r38v9 */
    public static com.bytedance.adsdk.ud.lnr.lnr.mzz qdl(JsonReader jsonReader, com.bytedance.adsdk.ud.wd wdVar) throws IOException {
        ArrayList arrayList;
        String str;
        int i10 = 2;
        int i11 = 1;
        mzz.ud udVar = mzz.ud.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.beginObject();
        long jNextInt = 0;
        boolean z10 = false;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        mzz.ud udVar2 = udVar;
        com.bytedance.adsdk.ud.lnr.qdl.fs fsVarQdl = null;
        com.bytedance.adsdk.ud.lnr.qdl.to toVarMo = null;
        com.bytedance.adsdk.ud.lnr.qdl.rq rqVarQdl = null;
        com.bytedance.adsdk.ud.lnr.qdl.ud udVarQdl = null;
        com.bytedance.adsdk.ud.lnr.ud.qdl qdlVarQdl = null;
        to toVarQdl = null;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        boolean zNextBoolean = false;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fWd = 0.0f;
        long jNextInt2 = -1;
        float fNextDouble4 = 1.0f;
        mzz.qdl qdlVar = null;
        String strNextString = null;
        float fNextDouble5 = 0.0f;
        String strNextString2 = "UNSET";
        String strNextString3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            ?? r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            switch (strNextName.hashCode()) {
                case -995424086:
                    if (strNextName.equals("parent")) {
                        r38 = z10;
                    }
                    break;
                case -903568142:
                    if (strNextName.equals("shapes")) {
                        r38 = i11;
                    }
                    break;
                case 104:
                    if (strNextName.equals("h")) {
                        r38 = i10;
                    }
                    break;
                case 116:
                    if (strNextName.equals("t")) {
                        r38 = 3;
                    }
                    break;
                case JSON_ENCODE_ERROR_VALUE:
                    if (strNextName.equals("w")) {
                        r38 = 4;
                    }
                    break;
                case 3177:
                    if (strNextName.equals("cl")) {
                        r38 = 5;
                    }
                    break;
                case 3233:
                    if (strNextName.equals("ef")) {
                        r38 = 6;
                    }
                    break;
                case 3324:
                    if (strNextName.equals("hd")) {
                        r38 = 7;
                    }
                    break;
                case 3367:
                    if (strNextName.equals("ip")) {
                        r38 = 8;
                    }
                    break;
                case 3432:
                    if (strNextName.equals("ks")) {
                        r38 = 9;
                    }
                    break;
                case 3519:
                    if (strNextName.equals("nm")) {
                        r38 = 10;
                    }
                    break;
                case 3553:
                    if (strNextName.equals("op")) {
                        r38 = 11;
                    }
                    break;
                case 3664:
                    if (strNextName.equals("sc")) {
                        r38 = 12;
                    }
                    break;
                case 3669:
                    if (strNextName.equals(b.JSON_KEY_SH)) {
                        r38 = 13;
                    }
                    break;
                case 3679:
                    if (strNextName.equals("sr")) {
                        r38 = 14;
                    }
                    break;
                case 3681:
                    if (strNextName.equals("st")) {
                        r38 = 15;
                    }
                    break;
                case 3684:
                    if (strNextName.equals("sw")) {
                        r38 = 16;
                    }
                    break;
                case 3705:
                    if (strNextName.equals("tm")) {
                        r38 = 17;
                    }
                    break;
                case 3712:
                    if (strNextName.equals("tt")) {
                        r38 = 18;
                    }
                    break;
                case 3717:
                    if (strNextName.equals("ty")) {
                        r38 = 19;
                    }
                    break;
                case 104415:
                    if (strNextName.equals("ind")) {
                        r38 = 20;
                    }
                    break;
                case 108390670:
                    if (strNextName.equals("refId")) {
                        r38 = 21;
                    }
                    break;
                case 1441620890:
                    if (strNextName.equals("masksProperties")) {
                        r38 = 22;
                    }
                    break;
            }
            switch (r38) {
                case 0:
                    jNextInt2 = jsonReader.nextInt();
                    i10 = 2;
                    i11 = 1;
                    z10 = false;
                    break;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.ud.lnr.ud.lnr lnrVarQdl = jpc.qdl(jsonReader, wdVar);
                        if (lnrVarQdl != null) {
                            arrayList3.add(lnrVarQdl);
                        }
                    }
                    jsonReader.endArray();
                    i10 = 2;
                    i11 = 1;
                    z10 = false;
                    break;
                case 2:
                    fNextDouble3 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.ud.mo.mo.qdl()));
                    i10 = 2;
                    i11 = 1;
                    z10 = false;
                    break;
                case 3:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                rqVarQdl = ud.qdl(jsonReader, wdVar);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (!strNextName2.equals("d")) {
                            jsonReader.skipValue();
                        } else {
                            toVarMo = mml.mo(jsonReader, wdVar);
                        }
                    }
                    jsonReader.endObject();
                    i10 = 2;
                    i11 = 1;
                    z10 = false;
                    break;
                case 4:
                    fNextDouble2 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.ud.mo.mo.qdl()));
                    i10 = 2;
                    i11 = 1;
                    z10 = false;
                    break;
                case 5:
                    strNextString3 = jsonReader.nextString();
                    i10 = 2;
                    i11 = 1;
                    break;
                case 6:
                    jsonReader.beginArray();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (!strNextName3.equals("nm")) {
                                if (!strNextName3.equals("ty")) {
                                    jsonReader.skipValue();
                                } else {
                                    int iNextInt3 = jsonReader.nextInt();
                                    if (iNextInt3 == 29) {
                                        qdlVarQdl = mzz.qdl(jsonReader, wdVar);
                                    } else if (iNextInt3 == 25) {
                                        toVarQdl = new rq().qdl(jsonReader, wdVar);
                                    }
                                }
                            } else {
                                arrayList4.add(jsonReader.nextString());
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    wdVar.qdl("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList4)));
                    i10 = 2;
                    i11 = 1;
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    i10 = 2;
                    i11 = 1;
                    break;
                case 8:
                    fNextDouble5 = (float) jsonReader.nextDouble();
                    i10 = 2;
                    i11 = 1;
                    break;
                case 9:
                    fsVarQdl = lnr.qdl(jsonReader, wdVar);
                    i10 = 2;
                    i11 = 1;
                    break;
                case 10:
                    strNextString2 = jsonReader.nextString();
                    i10 = 2;
                    i11 = 1;
                    break;
                case 11:
                    fWd = (float) jsonReader.nextDouble();
                    i10 = 2;
                    i11 = 1;
                    break;
                case 12:
                    color = Color.parseColor(jsonReader.nextString());
                    i10 = 2;
                    i11 = 1;
                    break;
                case 13:
                    iNextInt2 = (int) (jsonReader.nextInt() * com.bytedance.adsdk.ud.mo.mo.qdl());
                    i10 = 2;
                    i11 = 1;
                    break;
                case 14:
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    i10 = 2;
                    i11 = 1;
                    break;
                case 15:
                    fNextDouble = (float) jsonReader.nextDouble();
                    i10 = 2;
                    i11 = 1;
                    break;
                case 16:
                    iNextInt = (int) (jsonReader.nextInt() * com.bytedance.adsdk.ud.mo.mo.qdl());
                    break;
                case 17:
                    udVarQdl = mml.qdl(jsonReader, wdVar, z10);
                    break;
                case 18:
                    int iNextInt4 = jsonReader.nextInt();
                    if (iNextInt4 >= mzz.ud.values().length) {
                        wdVar.qdl("Unsupported matte type: ".concat(String.valueOf(iNextInt4)));
                        i10 = 2;
                        i11 = 1;
                        z10 = false;
                    } else {
                        udVar2 = mzz.ud.values()[iNextInt4];
                        int i12 = AnonymousClass1.qdl[udVar2.ordinal()];
                        if (i12 == i11) {
                            wdVar.qdl("Unsupported matte type: Luma");
                        } else if (i12 == i10) {
                            wdVar.qdl("Unsupported matte type: Luma Inverted");
                        }
                        wdVar.qdl(i11);
                    }
                    break;
                case 19:
                    int iNextInt5 = jsonReader.nextInt();
                    qdlVar = mzz.qdl.UNKNOWN;
                    if (iNextInt5 < qdlVar.ordinal()) {
                        qdlVar = mzz.qdl.values()[iNextInt5];
                    }
                    break;
                case 20:
                    jNextInt = jsonReader.nextInt();
                    break;
                case 21:
                    strNextString = jsonReader.nextString();
                    break;
                case 22:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList2.add(bch.qdl(jsonReader, wdVar));
                    }
                    wdVar.qdl(arrayList2.size());
                    jsonReader.endArray();
                    i10 = 2;
                    i11 = 1;
                    z10 = false;
                    break;
                default:
                    jsonReader.skipValue();
                    i10 = 2;
                    i11 = 1;
                    z10 = false;
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList5 = new ArrayList();
        if (fNextDouble5 > 0.0f) {
            arrayList = arrayList2;
            str = strNextString3;
            arrayList5.add(new com.bytedance.adsdk.ud.wd.qdl(wdVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fNextDouble5)));
        } else {
            arrayList = arrayList2;
            str = strNextString3;
        }
        if (fWd <= 0.0f) {
            fWd = wdVar.wd();
        }
        arrayList5.add(new com.bytedance.adsdk.ud.wd.qdl(wdVar, fValueOf2, fValueOf2, null, fNextDouble5, Float.valueOf(fWd)));
        arrayList5.add(new com.bytedance.adsdk.ud.wd.qdl(wdVar, fValueOf, fValueOf, null, fWd, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString2.endsWith(".ai") || "ai".equals(str)) {
            wdVar.qdl("Convert your Illustrator layers to shape layers.");
        }
        return new com.bytedance.adsdk.ud.lnr.lnr.mzz(arrayList3, wdVar, strNextString2, jNextInt, qdlVar, jNextInt2, strNextString, arrayList, fsVarQdl, iNextInt, iNextInt2, color, fNextDouble4, fNextDouble, fNextDouble2, fNextDouble3, toVarMo, rqVarQdl, arrayList5, udVar2, udVarQdl, zNextBoolean, qdlVarQdl, toVarQdl);
    }
}
