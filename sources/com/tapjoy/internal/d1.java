package com.tapjoy.internal;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.D5;
import com.tapjoy.TJError;
import com.tapjoy.TJOfferwallDiscoverRequestListener;
import com.tapjoy.TJPlacementData;
import com.tapjoy.TJPlacementManager;
import com.tapjoy.TJPlacementRequestListener;
import com.tapjoy.TJTaskHandler;
import com.tapjoy.TapjoyCache;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.TapjoyException;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import com.tapjoy.internal.d1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class d1 extends t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f53283i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c1 f53284j;

    public d1() {
        List currencyList = kotlin.collections.b0.emptyList();
        c1 placement = new c1();
        Intrinsics.checkNotNullParameter(currencyList, "currencyList");
        Intrinsics.checkNotNullParameter(placement, "placement");
        this.f53283i = currencyList;
        this.f53284j = placement;
    }

    public static final void a(e2 e2Var, TJOfferwallDiscoverRequestListener tJOfferwallDiscoverRequestListener) {
        int i10 = e2Var.f53289a;
        if (i10 == 200) {
            tJOfferwallDiscoverRequestListener.onContentRequestSuccess(e2Var);
        } else {
            tJOfferwallDiscoverRequestListener.onContentRequestFailure(new TJError(i10, "Unknown Error"));
        }
    }

    public final HashMap b() {
        HashMap map = new HashMap();
        map.put("Content-Type", D5.L);
        return map;
    }

    public final String c() {
        return TapjoyConnectCore.getInstance().getPlacementURL() + "v2/content?";
    }

    public final void a(String placementKey, String placementName, boolean z10, String str, HashMap currencyMap, final com.tapjoy.a0 callback) {
        Intrinsics.checkNotNullParameter(placementKey, "placementKey");
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(currencyMap, "currencyMap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        c1 c1Var = this.f53284j;
        c1Var.f53274a = placementName;
        c1Var.f53277d = z10;
        c1Var.f53276c = str;
        List list = kotlin.collections.o0.toList(currencyMap);
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            Integer num = null;
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            String str2 = (String) pair.getFirst();
            Integer num2 = (Integer) ((Pair) pair.getSecond()).getFirst();
            if (num2 == null || num2.intValue() != -9999) {
                num = (Integer) ((Pair) pair.getSecond()).getFirst();
            }
            arrayList.add(new x0(str2, num, (Integer) ((Pair) pair.getSecond()).getSecond()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            x0 x0Var = (x0) obj;
            if (x0Var.f53467b != null || x0Var.f53468c != null) {
                arrayList2.add(obj);
            }
        }
        this.f53283i = arrayList2;
        e2 e2VarA = d2.a(c(), b(), a().toString());
        TJPlacementData tJPlacementData = new TJPlacementData(c(), placementKey, placementName, e2VarA.f53290b, UUID.randomUUID().toString());
        if (!Intrinsics.areEqual(e2VarA.a("x-tapjoy-prerender"), "0")) {
            tJPlacementData.setPrerenderingRequested(true);
        }
        TapjoyLog.d("Tapjoy-Server-Debug: " + e2VarA.a("X-Tapjoy-Debug"));
        if (!Intrinsics.areEqual(e2VarA.a("x-tapjoy-handle-dismiss-on-pause"), "0")) {
            tJPlacementData.setHandleDismissOnPause(true);
        }
        long j10 = e2VarA.f53293e;
        if (j10 > 0) {
            long jElapsedRealtime = e2VarA.f53292d;
            if (jElapsedRealtime <= 0) {
                int i11 = g2.f53322d;
                jElapsedRealtime = SystemClock.elapsedRealtime() + g2.f53321c;
            }
            long j11 = j10 - jElapsedRealtime;
            if (j11 > 0) {
                tJPlacementData.setRequestExpiration(Long.valueOf(SystemClock.elapsedRealtime() + j11));
            }
        } else {
            tJPlacementData.setRequestExpiration(0L);
        }
        int i12 = e2VarA.f53289a;
        if (i12 == 0) {
            String str3 = e2VarA.f53290b;
            if (str3 == null) {
                str3 = TapjoyErrorMessage.NETWORK_ERROR;
            }
            callback.f53200b.a(callback.f53199a, new TJError(i12, str3));
            return;
        }
        if (i12 != 200) {
            callback.f53200b.a(callback.f53199a);
            return;
        }
        String strA = e2VarA.a("Content-Type");
        if (!TextUtils.isEmpty(strA) && kotlin.text.j.contains$default((CharSequence) strA, (CharSequence) "json", false, 2, (Object) null)) {
            if (Intrinsics.areEqual(e2VarA.a("X-Tapjoy-Disable-Preload"), "1")) {
                try {
                    if (e2VarA.f53290b != null) {
                        try {
                            TapjoyLog.d("Disable preload flag is set for placement " + tJPlacementData.getPlacementName());
                            String str4 = e2VarA.f53290b;
                            if (str4 == null) {
                                str4 = JsonUtils.EMPTY_JSON;
                            }
                            tJPlacementData.setRedirectURL(new JSONObject(str4).getString("redirect_url"));
                            tJPlacementData.setPreloadDisabled(true);
                            tJPlacementData.setHasProgressSpinner(true);
                            TapjoyLog.d("redirect_url:" + tJPlacementData.getRedirectURL());
                            callback.onContentRequestSuccess(tJPlacementData);
                            callback.f53200b.a();
                            return;
                        } catch (JSONException unused) {
                            throw new TapjoyException("PlacementRequest request failed, malformed server response");
                        }
                    }
                    throw new TapjoyException("PlacementRequest request failed due to null response");
                } catch (TapjoyException e10) {
                    callback.f53200b.a(callback.f53199a, new TJError(e2VarA.f53289a, e10.getMessage() + " for placement " + tJPlacementData.getPlacementName()));
                    return;
                }
            }
            return;
        }
        callback.onContentRequestSuccess(tJPlacementData);
        String strA2 = e2VarA.a("x-tapjoy-cacheable-assets");
        try {
            if (!TJPlacementManager.canCachePlacement()) {
                TapjoyLog.i("Placement caching limit reached. No content will be cached for placement " + tJPlacementData.getPlacementName());
                callback.onCachingCompleted();
                kotlin.m mVar = kotlin.m.f77947a;
                return;
            }
            JSONArray jSONArray = new JSONArray(strA2);
            if (jSONArray.length() > 0) {
                TapjoyLog.i("Begin caching content for placement " + tJPlacementData.getPlacementName());
                TJPlacementManager.incrementPlacementCacheCount();
                tJPlacementData.setDidIncrementCache(true);
                Context context = TapjoyConnectCore.getInstance().getContext();
                if (context != null) {
                    new TapjoyCache(context).cacheUrlGroup(jSONArray, new TJTaskHandler() { // from class: r5.e
                        @Override // com.tapjoy.TJTaskHandler
                        public final void onComplete(Object obj2) {
                            d1.a(callback, (Boolean) obj2);
                        }
                    });
                    kotlin.m mVar2 = kotlin.m.f77947a;
                    return;
                }
                return;
            }
            callback.onCachingCompleted();
            kotlin.m mVar3 = kotlin.m.f77947a;
        } catch (Exception e11) {
            callback.onCachingCompleted();
            TapjoyLog.d("Error while handling placement cache: " + e11.getMessage());
            kotlin.m mVar4 = kotlin.m.f77947a;
        }
    }

    public static final void a(TJPlacementRequestListener tJPlacementRequestListener, Boolean bool) {
        tJPlacementRequestListener.onCachingCompleted();
    }

    public final void a(String placementName, final com.tapjoy.b0 callback) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        c1 c1Var = this.f53284j;
        c1Var.f53274a = placementName;
        c1Var.f53275b = true;
        final e2 e2VarA = d2.a(c(), b(), a().toString());
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: r5.d
            @Override // java.lang.Runnable
            public final void run() {
                d1.a(e2VarA, callback);
            }
        });
    }

    @Override // com.tapjoy.internal.t0
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        c1 c1Var = this.f53284j;
        c1Var.getClass();
        JSONObject jSONObject = new JSONObject();
        q.a(jSONObject, "name", c1Var.f53274a);
        q.a(jSONObject, "entry_point", c1Var.f53276c);
        q.a(jSONObject, "system_placement", Boolean.valueOf(c1Var.f53277d));
        q.a(jSONObject, "offerwall_discover", Boolean.valueOf(c1Var.f53275b));
        q.a(jSONObjectA, "placement", jSONObject);
        JSONArray jSONArray = new JSONArray();
        for (x0 x0Var : this.f53283i) {
            x0Var.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", x0Var.f53466a);
            Integer num = x0Var.f53467b;
            if (num != null) {
                q.a(jSONObject2, "balance", Integer.valueOf(num.intValue()));
            }
            Integer num2 = x0Var.f53468c;
            if (num2 != null) {
                q.a(jSONObject2, "amount_required", Integer.valueOf(num2.intValue()));
            }
            jSONArray.put(jSONObject2);
        }
        kotlin.m mVar = kotlin.m.f77947a;
        q.a(jSONObjectA, "currencies", jSONArray);
        q.a(jSONObjectA, "retry", null);
        return jSONObjectA;
    }
}
