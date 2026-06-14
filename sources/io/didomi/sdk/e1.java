package io.didomi.sdk;

import com.google.gson.Gson;
import com.ironsource.X1;
import io.didomi.sdk.consent.model.ConsentToken;
import io.didomi.sdk.consent.model.DidomiConsentToken;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class e1 {
    @NotNull
    public static final JSONObject a(@NotNull ConsentToken consentToken) throws JSONException {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        JSONObject jSONObject = new JSONObject();
        SimpleDateFormat simpleDateFormatC = d2.f65521a.c();
        jSONObject.put("created", simpleDateFormatC.format(consentToken.getCreated()));
        jSONObject.put("updated", simpleDateFormatC.format(consentToken.getUpdated()));
        Date lastSyncDate = consentToken.getLastSyncDate();
        if (lastSyncDate != null) {
            jSONObject.put("sync", simpleDateFormatC.format(lastSyncDate));
        }
        String lastSyncedUserId = consentToken.getLastSyncedUserId();
        if (lastSyncedUserId != null) {
            jSONObject.put("sync_user_id", lastSyncedUserId);
        }
        String lastSignedDcsUserId = consentToken.getLastSignedDcsUserId();
        if (lastSignedDcsUserId != null) {
            jSONObject.put("signed_dcs_user_id", lastSignedDcsUserId);
        }
        if (consentToken.getLastSignedDcsUserAuth() != null) {
            jSONObject.put("last_signed_dcs_user_auth", new JSONObject(new Gson().toJson(consentToken.getLastSignedDcsUserAuth())));
        }
        if (consentToken.getLastUserAuth() != null) {
            jSONObject.put("last_user_auth", new JSONObject(new Gson().toJson(consentToken.getLastUserAuth())));
        }
        jSONObject.put("tcf_version", consentToken.getTcfVersion());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("enabled", new JSONArray((Collection) f1.o(consentToken)));
        jSONObject2.put(X1.f36027e, new JSONArray((Collection) f1.g(consentToken)));
        kotlin.m mVar = kotlin.m.f77947a;
        jSONObject.put("purposes", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("enabled", new JSONArray((Collection) f1.q(consentToken)));
        jSONObject3.put(X1.f36027e, new JSONArray((Collection) f1.i(consentToken)));
        jSONObject.put(Didomi.VIEW_VENDORS, jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("enabled", new JSONArray((Collection) f1.k(consentToken)));
        jSONObject4.put(X1.f36027e, new JSONArray((Collection) f1.c(consentToken)));
        jSONObject.put("purposes_li", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("enabled", new JSONArray((Collection) f1.m(consentToken)));
        jSONObject5.put(X1.f36027e, new JSONArray((Collection) f1.e(consentToken)));
        jSONObject.put("vendors_li", jSONObject5);
        return jSONObject;
    }

    @NotNull
    public static final DidomiConsentToken a(@NotNull ConsentToken consentToken, @NotNull String userId) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        Intrinsics.checkNotNullParameter(userId, "userId");
        d2 d2Var = d2.f65521a;
        String str = d2Var.c().format(consentToken.getCreated());
        String str2 = d2Var.c().format(consentToken.getUpdated());
        DidomiConsentToken.a aVar = new DidomiConsentToken.a(new DidomiConsentToken.a.C0896a(a(f1.p(consentToken)), a(f1.h(consentToken))), new DidomiConsentToken.a.C0896a(a(f1.l(consentToken)), a(f1.d(consentToken))));
        DidomiConsentToken.a aVar2 = new DidomiConsentToken.a(new DidomiConsentToken.a.C0896a(a(f1.r(consentToken)), a(f1.j(consentToken))), new DidomiConsentToken.a.C0896a(a(f1.n(consentToken)), a(f1.f(consentToken))));
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        return new DidomiConsentToken(userId, str, str2, null, aVar2, aVar, 0, 72, null);
    }

    private static final Set<Integer> a(Set<? extends aa> set) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            ha namespaces = ((aa) it.next()).getNamespaces();
            Integer num = namespaces != null ? namespaces.getNum() : null;
            if (num != null) {
                arrayList.add(num);
            }
        }
        return kotlin.collections.b0.toSet(arrayList);
    }
}
