package com.bytedance.adsdk.ud.mzz;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class jpc {
    static com.bytedance.adsdk.ud.lnr.ud.lnr qdl(JsonReader jsonReader, com.bytedance.adsdk.ud.wd wdVar) throws IOException {
        com.bytedance.adsdk.ud.lnr.ud.lnr lnrVarQdl;
        String strNextString;
        jsonReader.beginObject();
        int iNextInt = 2;
        while (true) {
            lnrVarQdl = null;
            if (!jsonReader.hasNext()) {
                strNextString = null;
                break;
            }
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("d")) {
                if (strNextName.equals("ty")) {
                    strNextString = jsonReader.nextString();
                    break;
                }
                jsonReader.skipValue();
            } else {
                iNextInt = jsonReader.nextInt();
            }
        }
        if (strNextString == null) {
            return null;
        }
        switch (strNextString) {
            case "el":
                lnrVarQdl = mo.qdl(jsonReader, wdVar, iNextInt);
                break;
            case "fl":
                lnrVarQdl = fco.qdl(jsonReader, wdVar);
                break;
            case "gf":
                lnrVarQdl = jtx.qdl(jsonReader, wdVar);
                break;
            case "gr":
                lnrVarQdl = mrf.qdl(jsonReader, wdVar);
                break;
            case "gs":
                lnrVarQdl = yt.qdl(jsonReader, wdVar);
                break;
            case "mm":
                lnrVarQdl = uw.qdl(jsonReader);
                wdVar.qdl("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case "rc":
                lnrVarQdl = rc.qdl(jsonReader, wdVar);
                break;
            case "rd":
                lnrVarQdl = ekw.qdl(jsonReader, wdVar);
                break;
            case "rp":
                lnrVarQdl = kdv.qdl(jsonReader, wdVar);
                break;
            case "sh":
                lnrVarQdl = gy.qdl(jsonReader, wdVar);
                break;
            case "sr":
                lnrVarQdl = vu.qdl(jsonReader, wdVar, iNextInt);
                break;
            case "st":
                lnrVarQdl = ax.qdl(jsonReader, wdVar);
                break;
            case "tm":
                lnrVarQdl = ag.qdl(jsonReader, wdVar);
                break;
            case "tr":
                lnrVarQdl = lnr.qdl(jsonReader, wdVar);
                break;
        }
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return lnrVarQdl;
    }
}
