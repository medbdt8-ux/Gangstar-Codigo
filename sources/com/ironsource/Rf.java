package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class Rf {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NetworkSettings f35697b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<String> f35696a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f35698c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35699d = true;

    Rf() {
    }

    public void a(NetworkSettings networkSettings) {
        this.f35697b = networkSettings;
    }

    public JSONObject b() {
        return this.f35698c;
    }

    @Nullable
    public NetworkSettings c() {
        return this.f35697b;
    }

    public ArrayList<String> d() {
        return this.f35696a;
    }

    public boolean e() {
        return this.f35699d;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f35696a.add(str);
    }

    public void a(JSONObject jSONObject) {
        this.f35698c = jSONObject;
    }

    public void a(boolean z10) {
        this.f35699d = z10;
    }

    public static Rf a() {
        return new Rf();
    }
}
