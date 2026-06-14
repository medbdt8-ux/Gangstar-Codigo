package com.ironsource.sdk.controller;

import com.ironsource.C3411b4;
import com.ironsource.C3633o4;
import com.ironsource.Ib;
import com.ironsource.InterfaceC3637o8;
import com.ironsource.Me;
import com.ironsource.O3;
import com.ironsource.P3;
import com.ironsource.Z6;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class FeaturesManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile FeaturesManager f38980d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f38981e = "debugMode";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, ?> f38982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<String> f38983b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC3637o8 f38984c = Ib.U().t();

    class a extends ArrayList<String> {
        a() {
            add(C3411b4.d.f36581f);
            add(C3411b4.d.f36580e);
            add(C3411b4.d.f36582g);
            add(C3411b4.d.f36583h);
            add(C3411b4.d.f36584i);
            add(C3411b4.d.f36585j);
            add(C3411b4.d.f36586k);
            add(C3411b4.d.f36587l);
            add(C3411b4.d.f36588m);
        }
    }

    private FeaturesManager() {
        if (f38980d != null) {
            throw new RuntimeException("Use getInstance() method to get the single instance of this class.");
        }
        this.f38982a = new HashMap();
    }

    public static FeaturesManager getInstance() {
        if (f38980d == null) {
            synchronized (FeaturesManager.class) {
                try {
                    if (f38980d == null) {
                        f38980d = new FeaturesManager();
                    }
                } finally {
                }
            }
        }
        return f38980d;
    }

    ArrayList<String> a() {
        return new ArrayList<>(this.f38983b);
    }

    public JSONObject getDataManagerConfig() {
        JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
        return networkConfiguration.has(C3411b4.a.f36527d) ? networkConfiguration.optJSONObject(C3411b4.a.f36527d) : new JSONObject();
    }

    public int getDebugMode() {
        Integer num = 0;
        try {
            if (this.f38982a.containsKey("debugMode")) {
                num = (Integer) this.f38982a.get("debugMode");
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public O3 getFeatureFlagCatchUrlError() {
        return new O3(SDKUtils.getNetworkConfiguration().optJSONObject(O3.a.f35512c));
    }

    public P3 getFeatureFlagClickCheck() {
        return new P3(SDKUtils.getNetworkConfiguration());
    }

    public Z6 getFeatureFlagHealthCheck() {
        JSONObject jSONObjectA = this.f38984c.a(C3411b4.a.f36541r);
        return jSONObjectA != null ? new Z6(jSONObjectA) : new Z6(null);
    }

    public int getInitRecoverTrials() {
        JSONObject jSONObjectOptJSONObject = SDKUtils.getNetworkConfiguration().optJSONObject(C3411b4.a.f36529f);
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optInt(C3411b4.a.f36528e, 0);
        }
        return 0;
    }

    public Me getSessionHistoryConfig() {
        JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
        return new Me(networkConfiguration.has(C3411b4.a.f36542s) ? networkConfiguration.optJSONObject(C3411b4.a.f36542s) : new JSONObject());
    }

    public boolean getStopUseOnResumeAndPause() {
        return Boolean.TRUE.equals(this.f38984c.c(C3411b4.a.f36544u));
    }

    public void updateDebugConfigurations(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.f38982a = map;
    }
}
