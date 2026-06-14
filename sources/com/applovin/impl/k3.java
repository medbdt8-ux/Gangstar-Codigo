package com.applovin.impl;

import android.os.Bundle;
import androidx.arch.core.util.Function;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.singular.sdk.internal.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.k f7701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f7702b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f7704d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f7706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h5 f7707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final h5 f7708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f7709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f7710j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f7703c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Object f7705e = new Object();

    public k3(Map map, JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (jSONObject2 == null) {
            throw new IllegalArgumentException("No full response specified");
        }
        if (jSONObject == null) {
            throw new IllegalArgumentException("No ad object specified");
        }
        this.f7701a = kVar;
        if (((Boolean) kVar.a(x4.C6)).booleanValue()) {
            this.f7707g = new h5(jSONObject2);
            this.f7708h = new h5(jSONObject);
            this.f7702b = null;
            this.f7704d = null;
        } else {
            this.f7702b = jSONObject2;
            this.f7704d = jSONObject;
            this.f7707g = null;
            this.f7708h = null;
        }
        this.f7706f = map;
    }

    private int j() {
        return a("mute_state", b("mute_state", ((Integer) this.f7701a.a(r3.f8838b8)).intValue()));
    }

    protected JSONObject a() {
        JSONObject jSONObject;
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            return h5Var.a();
        }
        synchronized (this.f7705e) {
            jSONObject = this.f7704d;
        }
        return jSONObject;
    }

    protected Boolean b(String str, Boolean bool) {
        Boolean bool2;
        h5 h5Var = this.f7707g;
        if (h5Var != null) {
            return h5Var.a(str, bool);
        }
        synchronized (this.f7703c) {
            bool2 = JsonUtils.getBoolean(this.f7702b, str, bool);
        }
        return bool2;
    }

    protected boolean c(String str) {
        boolean zHas;
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            return h5Var.a(str);
        }
        synchronized (this.f7705e) {
            zHas = this.f7704d.has(str);
        }
        return zHas;
    }

    protected boolean d(String str) {
        boolean zHas;
        h5 h5Var = this.f7707g;
        if (h5Var != null) {
            return h5Var.a(str);
        }
        synchronized (this.f7703c) {
            zHas = this.f7702b.has(str);
        }
        return zHas;
    }

    protected Object e(String str) {
        Object objOpt;
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            return h5Var.b(str);
        }
        synchronized (this.f7705e) {
            objOpt = this.f7704d.opt(str);
        }
        return objOpt;
    }

    public Bundle f() {
        return BundleUtils.getBundle("custom_parameters", new Bundle(), l());
    }

    public JSONObject g() {
        JSONObject jSONObject;
        h5 h5Var = this.f7707g;
        if (h5Var != null) {
            return h5Var.a();
        }
        synchronized (this.f7703c) {
            jSONObject = this.f7702b;
        }
        return jSONObject;
    }

    public String getAdUnitId() {
        return b(Constants.ADMON_AD_UNIT_ID, "");
    }

    public String getPlacement() {
        return this.f7709i;
    }

    public Map i() {
        return this.f7706f;
    }

    public String k() {
        return c().split("_")[0];
    }

    public Bundle l() {
        Bundle bundle;
        if (e("server_parameters") instanceof JSONObject) {
            h5 h5Var = this.f7708h;
            bundle = h5Var != null ? (Bundle) h5Var.a(new Function() { // from class: com.applovin.impl.kb
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return k3.a((h5) obj);
                }
            }) : JsonUtils.toBundle(a("server_parameters", (JSONObject) null));
        } else {
            bundle = new Bundle();
        }
        int iJ = j();
        if (iJ != -1) {
            if (iJ == 2) {
                bundle.putBoolean("is_muted", this.f7701a.n0().isMuted());
            } else {
                bundle.putBoolean("is_muted", iJ == 0);
            }
        }
        if (!bundle.containsKey("amount")) {
            bundle.putLong("amount", b("amount", 0L));
        }
        if (!bundle.containsKey("currency")) {
            bundle.putString("currency", b("currency", ""));
        }
        return bundle;
    }

    public long m() {
        return a("adapter_timeout_ms", ((Long) this.f7701a.a(r3.f8871x7)).longValue());
    }

    public Boolean n() {
        String str = this.f7701a.n0().getExtraParameters().get("huc");
        return StringUtils.isValidString(str) ? Boolean.valueOf(str) : c("huc") ? a("huc", Boolean.FALSE) : b("huc", (Boolean) null);
    }

    public Boolean o() {
        String str = this.f7701a.n0().getExtraParameters().get("dns");
        return StringUtils.isValidString(str) ? Boolean.valueOf(str) : c("dns") ? a("dns", Boolean.FALSE) : b("dns", (Boolean) null);
    }

    public boolean p() {
        return a("is_testing", Boolean.FALSE).booleanValue();
    }

    public boolean q() {
        return a("reinitialize_if_init_fails", Boolean.FALSE).booleanValue();
    }

    public boolean r() {
        return a("run_on_ui_thread", Boolean.TRUE).booleanValue();
    }

    public boolean s() {
        return a("eagerly_initialize", Boolean.TRUE).booleanValue();
    }

    public String toString() {
        return "MediationAdapterSpec{adapterClass='" + b() + "', adapterName='" + c() + "', isTesting=" + p() + '}';
    }

    public void f(String str) {
        this.f7710j = str;
    }

    public long h() {
        return a("init_completion_delay_ms", -1L);
    }

    protected Boolean a(String str, Boolean bool) {
        Boolean bool2;
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            return h5Var.a(str, bool);
        }
        synchronized (this.f7705e) {
            bool2 = JsonUtils.getBoolean(this.f7704d, str, bool);
        }
        return bool2;
    }

    protected int b(String str, int i10) {
        int i11;
        h5 h5Var = this.f7707g;
        if (h5Var != null) {
            return h5Var.a(str, i10);
        }
        synchronized (this.f7703c) {
            i11 = JsonUtils.getInt(this.f7702b, str, i10);
        }
        return i11;
    }

    protected void c(String str, int i10) {
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            h5Var.b(str, i10);
            return;
        }
        synchronized (this.f7705e) {
            JsonUtils.putInt(this.f7704d, str, i10);
        }
    }

    public String d() {
        if (c("consent_string")) {
            return a("consent_string", (String) null);
        }
        if (d("consent_string")) {
            return b("consent_string", (String) null);
        }
        return this.f7701a.r0().j();
    }

    public String e() {
        return this.f7710j;
    }

    public void g(String str) {
        this.f7709i = str;
    }

    protected float a(String str, float f10) {
        float f11;
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            return h5Var.a(str, f10);
        }
        synchronized (this.f7705e) {
            f11 = JsonUtils.getFloat(this.f7704d, str, f10);
        }
        return f11;
    }

    protected JSONArray b(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        h5 h5Var = this.f7707g;
        if (h5Var != null) {
            return h5Var.a(str, jSONArray);
        }
        synchronized (this.f7703c) {
            jSONArray2 = JsonUtils.getJSONArray(this.f7702b, str, jSONArray);
        }
        return jSONArray2;
    }

    protected void c(String str, long j10) {
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            h5Var.b(str, j10);
            return;
        }
        synchronized (this.f7705e) {
            JsonUtils.putLong(this.f7704d, str, j10);
        }
    }

    protected int a(String str, int i10) {
        int i11;
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            return h5Var.a(str, i10);
        }
        synchronized (this.f7705e) {
            i11 = JsonUtils.getInt(this.f7704d, str, i10);
        }
        return i11;
    }

    protected long b(String str, long j10) {
        long j11;
        h5 h5Var = this.f7707g;
        if (h5Var != null) {
            return h5Var.a(str, j10);
        }
        synchronized (this.f7703c) {
            j11 = JsonUtils.getLong(this.f7702b, str, j10);
        }
        return j11;
    }

    protected void c(String str, String str2) {
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            h5Var.b(str, str2);
            return;
        }
        synchronized (this.f7705e) {
            JsonUtils.putString(this.f7704d, str, str2);
        }
    }

    protected JSONArray a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            return h5Var.a(str, jSONArray);
        }
        synchronized (this.f7705e) {
            jSONArray2 = JsonUtils.getJSONArray(this.f7704d, str, jSONArray);
        }
        return jSONArray2;
    }

    protected String b(String str, String str2) {
        String string;
        h5 h5Var = this.f7707g;
        if (h5Var != null) {
            return h5Var.a(str, str2);
        }
        synchronized (this.f7703c) {
            string = JsonUtils.getString(this.f7702b, str, str2);
        }
        return string;
    }

    public String c() {
        return a("name", (String) null);
    }

    protected JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            return h5Var.a(str, jSONObject);
        }
        synchronized (this.f7705e) {
            jSONObject2 = JsonUtils.getJSONObject(this.f7704d, str, jSONObject);
        }
        return jSONObject2;
    }

    public String b() {
        return a("class", (String) null);
    }

    public List b(String str) {
        List listOptList;
        List listOptList2;
        if (str != null) {
            h5 h5Var = this.f7707g;
            if (h5Var != null) {
                listOptList = h5Var.b(str, Collections.emptyList());
            } else {
                listOptList = JsonUtils.optList(b(str, new JSONArray()), Collections.emptyList());
            }
            h5 h5Var2 = this.f7708h;
            if (h5Var2 != null) {
                listOptList2 = h5Var2.b(str, Collections.emptyList());
            } else {
                listOptList2 = JsonUtils.optList(a(str, new JSONArray()), Collections.emptyList());
            }
            ArrayList arrayList = new ArrayList(listOptList.size() + listOptList2.size());
            arrayList.addAll(listOptList);
            arrayList.addAll(listOptList2);
            return arrayList;
        }
        throw new IllegalArgumentException("No key specified");
    }

    protected long a(String str, long j10) {
        long j11;
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            return h5Var.a(str, j10);
        }
        synchronized (this.f7705e) {
            j11 = JsonUtils.getLong(this.f7704d, str, j10);
        }
        return j11;
    }

    protected String a(String str, String str2) {
        String string;
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            return h5Var.a(str, str2);
        }
        synchronized (this.f7705e) {
            string = JsonUtils.getString(this.f7704d, str, str2);
        }
        return string;
    }

    protected void a(String str, Object obj) {
        h5 h5Var = this.f7708h;
        if (h5Var != null) {
            h5Var.a(str, obj);
            return;
        }
        synchronized (this.f7705e) {
            JsonUtils.putObject(this.f7704d, str, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle a(h5 h5Var) {
        return JsonUtils.toBundle(h5Var.a("server_parameters", (JSONObject) null));
    }

    public String a(String str) {
        String strA = a(str, "");
        return StringUtils.isValidString(strA) ? strA : b(str, "");
    }
}
