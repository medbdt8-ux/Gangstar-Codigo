package com.bytedance.adsdk.ud.mzz;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class jyq {
    static <T> List<com.bytedance.adsdk.ud.wd.qdl<T>> qdl(JsonReader jsonReader, com.bytedance.adsdk.ud.wd wdVar, float f10, wc<T> wcVar, boolean z10) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            wdVar.qdl("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("k")) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(aaj.qdl(jsonReader, wdVar, f10, wcVar, false, z10));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(aaj.qdl(jsonReader, wdVar, f10, wcVar, true, z10));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(aaj.qdl(jsonReader, wdVar, f10, wcVar, false, z10));
            }
        }
        jsonReader.endObject();
        qdl(arrayList);
        return arrayList;
    }

    public static <T> void qdl(List<? extends com.bytedance.adsdk.ud.wd.qdl<T>> list) {
        int i10;
        T t10;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            com.bytedance.adsdk.ud.wd.qdl<T> qdlVar = list.get(i11);
            i11++;
            com.bytedance.adsdk.ud.wd.qdl<T> qdlVar2 = list.get(i11);
            qdlVar.f11804wd = Float.valueOf(qdlVar2.mo);
            if (qdlVar.f11803ud == null && (t10 = qdlVar2.qdl) != null) {
                qdlVar.f11803ud = t10;
                if (qdlVar instanceof com.bytedance.adsdk.ud.qdl.ud.tvp) {
                    ((com.bytedance.adsdk.ud.qdl.ud.tvp) qdlVar).qdl();
                }
            }
        }
        com.bytedance.adsdk.ud.wd.qdl<T> qdlVar3 = list.get(i10);
        if ((qdlVar3.qdl == null || qdlVar3.f11803ud == null) && list.size() > 1) {
            list.remove(qdlVar3);
        }
    }
}
