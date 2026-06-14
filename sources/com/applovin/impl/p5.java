package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.c5;
import com.applovin.impl.d6;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class p5 extends i5 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static JSONObject f8628j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f8629k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Map f8630l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a3 f8631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f8632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f8633i;

    public interface b {
        void a(JSONArray jSONArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c implements c5.a, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f8634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f8635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8636c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicBoolean f8637d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Collection f8638e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f8639f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final com.applovin.impl.sdk.o f8640g;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8637d.compareAndSet(false, true)) {
                a();
            }
        }

        private c(int i10, b bVar, com.applovin.impl.sdk.k kVar) {
            this.f8636c = i10;
            this.f8634a = bVar;
            this.f8639f = kVar;
            this.f8640g = kVar.O();
            this.f8635b = new Object();
            this.f8638e = new ArrayList(i10);
            this.f8637d = new AtomicBoolean();
        }

        @Override // com.applovin.impl.c5.a
        public void a(c5 c5Var) {
            boolean z10;
            synchronized (this.f8635b) {
                this.f8638e.add(c5Var);
                int i10 = this.f8636c - 1;
                this.f8636c = i10;
                z10 = i10 < 1;
            }
            if (z10 && this.f8637d.compareAndSet(false, true)) {
                if (n7.i() && ((Boolean) this.f8639f.a(x4.P)).booleanValue()) {
                    this.f8639f.q0().a((i5) new r6(this.f8639f, "handleSignalCollectionCompleted", new Runnable() { // from class: com.applovin.impl.rd
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f8896a.a();
                        }
                    }), d6.b.MEDIATION);
                } else {
                    a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            ArrayList<c5> arrayList;
            synchronized (this.f8635b) {
                arrayList = new ArrayList(this.f8638e);
            }
            JSONArray jSONArray = new JSONArray();
            for (c5 c5Var : arrayList) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    d5 d5VarF = c5Var.f();
                    jSONObject.put("name", d5VarF.c());
                    jSONObject.put("class", d5VarF.b());
                    jSONObject.put("adapter_version", c5Var.a());
                    jSONObject.put("sdk_version", c5Var.d());
                    JSONObject jSONObject2 = new JSONObject();
                    MaxError maxErrorC = c5Var.c();
                    if (maxErrorC != null) {
                        jSONObject2.put("error_message", maxErrorC.getMessage());
                    } else {
                        jSONObject2.put("signal", c5Var.e());
                    }
                    jSONObject2.put("signal_collection_time_ms", c5Var.b());
                    jSONObject2.put("is_cached", c5Var.g());
                    jSONObject.put("data", jSONObject2);
                    jSONArray.put(jSONObject);
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f8640g.a("TaskCollectSignals", "Collected signal from " + d5VarF);
                    }
                } catch (JSONException e10) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f8640g.a("TaskCollectSignals", "Failed to create signal data", e10);
                    }
                    this.f8639f.D().a("TaskCollectSignals", "createSignalsData", e10);
                }
            }
            a(jSONArray);
        }

        private void a(JSONArray jSONArray) {
            b bVar = this.f8634a;
            if (bVar != null) {
                bVar.a(jSONArray);
            }
        }
    }

    public p5(a3 a3Var, Context context, com.applovin.impl.sdk.k kVar, b bVar) {
        super("TaskCollectSignals", kVar);
        this.f8631g = a3Var;
        this.f8632h = context;
        this.f8633i = bVar;
    }

    private void a(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        c cVar = new c(jSONArray.length(), this.f8633i, this.f7608a);
        this.f7608a.q0().a(new r6(this.f7608a, "timeoutCollectSignal", cVar), d6.b.TIMEOUT, ((Long) this.f7608a.a(r3.f8869w7)).longValue());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            a(new d5(this.f8631g, jSONArray.getJSONObject(i10), jSONObject, this.f7608a), cVar);
        }
    }

    private void b(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        Set set = (Set) f8630l.get(this.f8631g.b());
        if (set == null || set.isEmpty()) {
            a("No signal providers found for ad unit: " + this.f8631g.b(), (Throwable) null);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            if (set.contains(JsonUtils.getString(jSONObject2, "name", null))) {
                jSONArray2.put(jSONObject2);
            }
        }
        a(jSONArray2, jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        try {
            synchronized (f8629k) {
                jSONArray = JsonUtils.getJSONArray(f8628j, "signal_providers", null);
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                if (f8630l.size() > 0) {
                    b(jSONArray, f8628j);
                    return;
                } else {
                    a(jSONArray, f8628j);
                    return;
                }
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.k(this.f7609b, "Unable to find cached signal providers, fetching signal providers from SharedPreferences.");
            }
            JSONObject jSONObject = new JSONObject((String) this.f7608a.a(z4.F, JsonUtils.EMPTY_JSON));
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            if (jSONArray2 != null && jSONArray2.length() != 0) {
                if (f8630l.size() > 0) {
                    b(jSONArray2, jSONObject);
                    return;
                } else {
                    a(jSONArray2, jSONObject);
                    return;
                }
            }
            a("No signal providers found", (Throwable) null);
        } catch (InterruptedException e10) {
            a("Failed to wait for signals", e10);
            this.f7608a.D().a("TaskCollectSignals", "waitForSignals", e10);
        } catch (JSONException e11) {
            a("Failed to parse signals JSON", e11);
            this.f7608a.D().a("TaskCollectSignals", "parseSignalsJSON", e11);
        } catch (Throwable th) {
            a("Failed to collect signals", th);
            this.f7608a.D().a("TaskCollectSignals", "collectSignals", th);
        }
    }

    private void a(final d5 d5Var, final c5.a aVar) {
        if (d5Var.r()) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.qd
                @Override // java.lang.Runnable
                public final void run() {
                    this.f8786a.b(d5Var, aVar);
                }
            });
        } else {
            this.f7608a.X().collectSignal(d5Var, this.f8632h, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(d5 d5Var, c5.a aVar) {
        this.f7608a.X().collectSignal(d5Var, this.f8632h, aVar);
    }

    private void a(String str, Throwable th) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "No signals collected: " + str, th);
        }
        b bVar = this.f8633i;
        if (bVar != null) {
            bVar.a(new JSONArray());
        }
    }

    public static void a(JSONObject jSONObject) {
        synchronized (f8629k) {
            f8628j = jSONObject;
        }
    }

    public static void a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        try {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
            if (jSONObject2 != null) {
                for (String str : JsonUtils.toList(jSONObject2.names())) {
                    f8630l.put(str, new HashSet(JsonUtils.getList(jSONObject2, str, null)));
                }
            }
        } catch (JSONException e10) {
            com.applovin.impl.sdk.o.c("TaskCollectSignals", "Failed to parse ad unit signal providers for JSON object: " + jSONObject, e10);
            kVar.D().a("TaskCollectSignals", "parseAdUnitSignalProvidersJSON", e10);
        }
    }
}
