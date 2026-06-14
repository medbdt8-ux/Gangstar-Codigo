package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C3411b4;
import com.ironsource.C3671q8;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3451da {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f36953b = "da";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f36954c = "supersonic_shared_preferen";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f36955d = "version";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f36956e = "back_button_state";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f36957f = "search_keys";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f36958g = "^\\d+_\\d+$";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static C3451da f36959h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f36960a;

    private C3451da(Context context) {
        this.f36960a = context.getSharedPreferences("supersonic_shared_preferen", 0);
    }

    public static synchronized C3451da a(Context context) {
        try {
            if (f36959h == null) {
                f36959h = new C3451da(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f36959h;
    }

    public static synchronized C3451da e() {
        return f36959h;
    }

    public C3671q8.a b() {
        int i10 = Integer.parseInt(this.f36960a.getString(f36956e, "2"));
        return i10 == 0 ? C3671q8.a.None : i10 == 1 ? C3671q8.a.Device : i10 == 2 ? C3671q8.a.Controller : C3671q8.a.Controller;
    }

    public void c(String str) {
        SharedPreferences.Editor editorEdit = this.f36960a.edit();
        editorEdit.putString(f36956e, str);
        editorEdit.apply();
    }

    public List<String> d() {
        String string = this.f36960a.getString(f36957f, null);
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            Yd yd = new Yd(string);
            if (yd.a(C3411b4.i.R)) {
                try {
                    arrayList.addAll(yd.a((JSONArray) yd.b(C3411b4.i.R)));
                } catch (JSONException e10) {
                    C3633o4.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                }
            }
        }
        return arrayList;
    }

    public void e(String str) {
        SharedPreferences.Editor editorEdit = this.f36960a.edit();
        editorEdit.putString(f36957f, str);
        editorEdit.apply();
    }

    public void a(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f36960a.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public String c() {
        return this.f36960a.getString("version", "-1");
    }

    public String a(String str) {
        String string = this.f36960a.getString(str, null);
        return string != null ? string : JsonUtils.EMPTY_JSON;
    }

    private boolean b(String str) {
        return str.matches(f36958g);
    }

    public boolean a(String str, String str2, String str3) {
        String string = this.f36960a.getString("ssaUserData", null);
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.isNull(str2)) {
                return false;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
            if (jSONObject2.isNull(str3)) {
                return false;
            }
            jSONObject2.getJSONObject(str3).put("timestamp", str);
            SharedPreferences.Editor editorEdit = this.f36960a.edit();
            editorEdit.putString("ssaUserData", jSONObject.toString());
            editorEdit.apply();
            return true;
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return false;
        }
    }

    public void d(String str) {
        if (c().equalsIgnoreCase(str)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f36960a.edit();
        editorEdit.putString("version", str);
        editorEdit.apply();
    }

    public ArrayList<String> a() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArr = (String[]) this.f36960a.getAll().keySet().toArray(new String[0]);
        SharedPreferences.Editor editorEdit = this.f36960a.edit();
        for (String str : strArr) {
            if (b(str)) {
                arrayList.add(str);
                editorEdit.remove(str);
            }
        }
        editorEdit.apply();
        return arrayList;
    }
}
