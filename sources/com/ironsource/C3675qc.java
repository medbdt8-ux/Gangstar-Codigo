package com.ironsource;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.qc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3675qc implements Ze<JSONObject>, Xe<C3641oc> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Map<String, C3493g1> f38749a = new LinkedHashMap();

    @Override // com.ironsource.InterfaceC3465e7
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject a(@NotNull Ye mode) throws JSONException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, C3493g1> entry : this.f38749a.entrySet()) {
            String key = entry.getKey();
            JSONArray jSONArrayA = entry.getValue().a(mode);
            if (jSONArrayA.length() > 0) {
                jSONObject.put(key, jSONArrayA);
            }
        }
        return jSONObject;
    }

    @Override // com.ironsource.Xe
    public void a(@NotNull C3641oc record) {
        Intrinsics.checkNotNullParameter(record, "record");
        String strC = record.c();
        Map<String, C3493g1> map = this.f38749a;
        C3493g1 c3493g1 = map.get(strC);
        if (c3493g1 == null) {
            c3493g1 = new C3493g1();
            map.put(strC, c3493g1);
        }
        c3493g1.a(record.a(new C3658pc()));
    }
}
