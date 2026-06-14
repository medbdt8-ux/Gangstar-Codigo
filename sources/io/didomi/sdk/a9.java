package io.didomi.sdk;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class a9 {
    @NotNull
    public static final JSONObject[] a(@NotNull JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        IntRange intRangeUntil = kotlin.ranges.m.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArray.getJSONObject(((kotlin.collections.k0) it).nextInt()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (((JSONObject) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return (JSONObject[]) arrayList2.toArray(new JSONObject[0]);
    }
}
