package com.ironsource;

import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3743ud {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Map<String, C3759vc> f39587a;

    /* JADX INFO: renamed from: com.ironsource.ud$a */
    static final class a extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f39588a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(JSONObject jSONObject) {
            super(1);
            this.f39588a = jSONObject;
        }

        @Override // oc.l
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Pair<String, C3759vc> invoke(String networkName) throws JSONException {
            Intrinsics.checkNotNullExpressionValue(networkName, "networkName");
            JSONObject jSONObject = this.f39588a.getJSONObject(networkName);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "providerSettings.getJSONObject(networkName)");
            return TuplesKt.to(networkName, new C3759vc(networkName, jSONObject));
        }
    }

    public C3743ud(@NotNull JSONObject providerSettings) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        Iterator<String> itKeys = providerSettings.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "providerSettings\n          .keys()");
        Map<String, C3759vc> map = kotlin.collections.o0.toMap(kotlin.sequences.i.map(kotlin.sequences.i.asSequence(itKeys), new a(providerSettings)));
        this.f39587a = map;
        for (Map.Entry<String, C3759vc> entry : map.entrySet()) {
            entry.getKey();
            C3759vc value = entry.getValue();
            if (b(value)) {
                value.b(a(value));
            }
        }
    }

    private final boolean b(C3759vc c3759vc) {
        return c3759vc.o() && c3759vc.l().length() > 0;
    }

    @NotNull
    public final Map<String, C3759vc> a() {
        return this.f39587a;
    }

    private final C3759vc a(C3759vc c3759vc) {
        return this.f39587a.get(c3759vc.h());
    }
}
