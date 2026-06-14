package io.bidmachine;

import android.content.Context;
import android.text.TextUtils;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.AdNetwork;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
abstract class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f63534a = {"network", "format", "ad_units"};

    static NetworkConfig f(Context context, AdNetwork adNetwork) {
        NetworkConfig networkConfigG;
        if (context == null) {
            return null;
        }
        final String name = adNetwork.getName();
        if (TextUtils.isEmpty(name) || (networkConfigG = g(context, name, adNetwork.getCustomParamsMap())) == null) {
            return null;
        }
        for (AdNetwork.AdUnit adUnit : adNetwork.getAdUnitsList()) {
            AdFormat adFormatByRemoteName = AdFormat.byRemoteName(adUnit.getAdFormat());
            if (adFormatByRemoteName != null) {
                networkConfigG.withMediationConfig(adFormatByRemoteName, adUnit.getCustomParamsMap());
            } else {
                Logger.d(new ga.b() { // from class: io.bidmachine.m4
                    @Override // ga.b
                    public final Object get() {
                        return r4.j(name);
                    }
                });
            }
        }
        return networkConfigG;
    }

    private static NetworkConfig g(Context context, final String str, Map map) {
        k4 k4VarD = j4.d(context, str);
        if (k4VarD == null) {
            return null;
        }
        try {
            return (NetworkConfig) Class.forName(k4VarD.getClasspath()).getConstructor(Map.class).newInstance(i(map));
        } catch (Throwable th) {
            Logger.d(new ga.b() { // from class: io.bidmachine.q4
                @Override // ga.b
                public final Object get() {
                    return r4.n(str);
                }
            });
            Logger.w(th);
            return null;
        }
    }

    static NetworkConfig h(Context context, JSONObject jSONObject) {
        final String string;
        if (context == null) {
            return null;
        }
        try {
            string = jSONObject.getString("network");
        } catch (Throwable th) {
            th = th;
            string = null;
        }
        try {
            final NetworkConfig networkConfigG = g(context, string, Utils.toMap(jSONObject));
            if (networkConfigG == null) {
                return null;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("ad_units");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                AdFormat adFormatByRemoteName = AdFormat.byRemoteName(jSONObject2.getString("format"));
                if (adFormatByRemoteName != null) {
                    networkConfigG.withMediationConfig(adFormatByRemoteName, i(Utils.toMap(jSONObject2)));
                } else {
                    Logger.d(new ga.b() { // from class: io.bidmachine.n4
                        @Override // ga.b
                        public final Object get() {
                            return r4.k(string);
                        }
                    });
                }
            }
            Logger.d(new ga.b() { // from class: io.bidmachine.o4
                @Override // ga.b
                public final Object get() {
                    return r4.l(networkConfigG);
                }
            });
            return networkConfigG;
        } catch (Throwable th2) {
            th = th2;
            Logger.d(new ga.b() { // from class: io.bidmachine.p4
                @Override // ga.b
                public final Object get() {
                    return r4.m(string);
                }
            });
            Logger.w(th);
            return null;
        }
    }

    private static Map i(Map map) {
        if (map != null) {
            try {
                for (String str : f63534a) {
                    map.remove(str);
                }
            } catch (Exception unused) {
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String j(String str) {
        return String.format("Network (%s) adUnit register fail: %s not provided", str, "format");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String k(String str) {
        return String.format("Network (%s) adUnit register fail: %s not provided", str, "format");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String l(NetworkConfig networkConfig) {
        return String.format("Load network from json config completed successfully: %s", networkConfig.getNetworkKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String m(String str) {
        return String.format("Network (%s) load fail!", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String n(String str) {
        return String.format("Network (%s) load fail!", str);
    }
}
