package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C3411b4;
import com.ironsource.D5;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAppInfo;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJCurrencyParametersKt;
import com.tapjoy.TJStore;
import com.tapjoy.TJUser;
import com.tapjoy.TapjoyAppSettings;
import com.tapjoy.TapjoyCache;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyConnectFlag;
import com.tapjoy.TapjoyConstants;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import com.tapjoy.internal.w0;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class w0 extends t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f53463i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d2 f53464j = new d2();

    public w0() {
        this.f53463i = null;
        TJUser tJUser = TJUser.INSTANCE;
        tJUser.checkIfMaxLevelRequired();
        this.f53463i = tJUser.getMaxLevelParam();
    }

    public static final void b(TJConnectListener tJConnectListener) {
        tJConnectListener.onConnectFailure(0, "Connect Failure");
    }

    public final void a(Context context, final TJConnectListener connectListener) {
        String str;
        String strOptString;
        String strOptString2;
        Long lValueOf;
        String strOptString3;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(connectListener, "connectListener");
        String connectFlagValue = TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.USER_ID);
        JSONObject jSONObject = null;
        if (connectFlagValue != null && connectFlagValue.length() != 0) {
            if (connectFlagValue.length() < 200) {
                this.f53425g.f53365a = connectFlagValue;
            } else {
                this.f53425g.f53365a = null;
            }
        }
        d2 d2Var = this.f53464j;
        String str2 = this.f53426h + "api/connect/v4";
        HashMap map = new HashMap();
        map.put("accept", D5.L);
        map.put("Content-Type", D5.L);
        String string = a().toString();
        d2Var.getClass();
        e2 e2VarA = d2.a(str2, map, string);
        if (e2VarA.f53289a != 200 || (str = e2VarA.f53290b) == null || str.length() == 0) {
            TapjoyConnectCore.getInstance().setConnected(false);
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: r5.i
                @Override // java.lang.Runnable
                public final void run() {
                    w0.b(connectListener);
                }
            });
            p.f53394b.notifyObservers(Boolean.FALSE);
            return;
        }
        String str3 = e2VarA.f53290b;
        if (str3 == null) {
            str3 = JsonUtils.EMPTY_JSON;
        }
        JSONObject json = new JSONObject(str3);
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString4 = json.optString("managed_device_id");
        JSONObject jSONObjectOptJSONObject = json.optJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        ArrayList arrayList = new ArrayList();
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("group_id");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("currencies");
            int length = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0;
            int i10 = 0;
            while (i10 < length) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.optJSONObject(i10) : jSONObject;
                if (jSONObjectOptJSONObject2 != null) {
                    arrayList.add(new o0(jSONObjectOptJSONObject2));
                }
                i10++;
                jSONObject = null;
            }
        } else {
            strOptString = null;
        }
        JSONObject jSONObjectOptJSONObject3 = json.optJSONObject("sdk");
        ArrayList arrayList2 = new ArrayList();
        if (jSONObjectOptJSONObject3 != null) {
            strOptString2 = jSONObjectOptJSONObject3.optString(C3411b4.i.U);
            lValueOf = Long.valueOf(jSONObjectOptJSONObject3.optLong("placement_request_content_retry_timeout"));
            strOptString3 = jSONObjectOptJSONObject3.optString("logging_level");
            jSONObjectOptJSONObject3.optBoolean("error_enabled");
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray("assets");
            int length2 = jSONArrayOptJSONArray3 != null ? jSONArrayOptJSONArray3.length() : 0;
            int i11 = 0;
            while (i11 < length2) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray3 != null ? jSONArrayOptJSONArray3.optJSONObject(i11) : null;
                JSONArray jSONArray = jSONArrayOptJSONArray3;
                if (jSONObjectOptJSONObject4 != null) {
                    arrayList2.add(new r0(jSONObjectOptJSONObject4));
                }
                i11++;
                jSONArrayOptJSONArray3 = jSONArray;
            }
        } else {
            strOptString2 = null;
            lValueOf = null;
            strOptString3 = null;
        }
        TJAppInfo tJAppInfo = TJAppInfo.INSTANCE;
        tJAppInfo.setAppGroupId(strOptString);
        tJAppInfo.setManagedDeviceID(strOptString4);
        TJStore.INSTANCE.setStore(strOptString2);
        TapjoyAppSettings.INSTANCE.saveLoggingLevel(strOptString3);
        TapjoyCache tapjoyCache = context != null ? new TapjoyCache(context) : null;
        int size = arrayList2.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList2.get(i12);
            i12++;
            r0 r0Var = (r0) obj;
            if (tapjoyCache != null) {
                String str4 = r0Var.f53410a;
                Long l10 = r0Var.f53411b;
                tapjoyCache.cacheUrl(str4, null, l10 != null ? l10.longValue() : 0L, new oc.l() { // from class: r5.g
                    @Override // oc.l
                    public final Object invoke(Object obj2) {
                        return w0.a(((Boolean) obj2).booleanValue());
                    }
                });
            }
        }
        if (lValueOf != null) {
            u1.f53435c.a(Long.valueOf(lValueOf.longValue()));
        }
        o0 o0Var = (o0) kotlin.collections.b0.getOrNull(arrayList, 0);
        if (context != null && (sharedPreferences = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0)) != null && (editorEdit = sharedPreferences.edit()) != null) {
            SharedPreferences.Editor editorPutBoolean = editorEdit.putBoolean(TapjoyConstants.PREF_CURRENCY_SELF_MANAGED, kotlin.text.j.equals(o0Var != null ? o0Var.f53391a : null, TapjoyConstants.PREF_CURRENCY_SELF_MANAGED, true));
            if (editorPutBoolean != null) {
                SharedPreferences.Editor editorPutString = editorPutBoolean.putString(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_IDS, (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("currencies")) == null) ? null : jSONArrayOptJSONArray.toString());
                if (editorPutString != null) {
                    editorPutString.apply();
                }
            }
        }
        if (connectFlagValue == null || connectFlagValue.length() == 0) {
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: r5.h
                @Override // java.lang.Runnable
                public final void run() {
                    w0.a(connectListener);
                }
            });
        } else {
            TJUser.INSTANCE.setUserIdRequest(connectFlagValue, new v0(connectListener));
        }
        TapjoyConnectCore.getInstance().setConnected(true);
        p.f53393a.notifyObservers();
        p.f53394b.notifyObservers(Boolean.TRUE);
    }

    public static final kotlin.m a(boolean z10) {
        TapjoyLog.d("Connect onCachingComplete: " + z10);
        return kotlin.m.f77947a;
    }

    public static final void a(TJConnectListener tJConnectListener) {
        tJConnectListener.onConnectSuccess();
    }

    @Override // com.tapjoy.internal.t0
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        try {
            JSONObject jSONObject = jSONObjectA.getJSONObject("user");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            q.a(jSONObject, "max_level", this.f53463i);
            return jSONObjectA;
        } catch (JSONException unused) {
            TapjoyLog.d("Failed to load JSON object from connect request.");
            return jSONObjectA;
        }
    }
}
