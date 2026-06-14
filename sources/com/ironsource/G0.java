package com.ironsource;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class G0 implements Ze<JSONObject>, Xe<E0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Map<String, C3675qc> f34947a = new LinkedHashMap();

    @Override // com.ironsource.InterfaceC3465e7
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject a(@NotNull Ye mode) throws JSONException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, C3675qc> entry : this.f34947a.entrySet()) {
            String key = entry.getKey();
            JSONObject jSONObjectA = entry.getValue().a(mode);
            if (jSONObjectA.length() > 0) {
                jSONObject.put(kotlin.text.j.substringAfterLast$default(key, "_", (String) null, 2, (Object) null), jSONObjectA);
            }
        }
        return jSONObject;
    }

    @Override // com.ironsource.Xe
    public void a(@NotNull E0 record) {
        Intrinsics.checkNotNullParameter(record, "record");
        String strD = record.d();
        Map<String, C3675qc> map = this.f34947a;
        C3675qc c3675qc = map.get(strD);
        if (c3675qc == null) {
            c3675qc = new C3675qc();
            map.put(strD, c3675qc);
        }
        c3675qc.a(record.a(new F0()));
    }
}
