package com.gameloft.android.ANMP.GloftGGHM.installer.GlotImp;

import android.text.TextUtils;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.AndroidUtils;
import com.gameloft.android.ANMP.GloftGGHM.installer.GlotImp.HttpRequest;
import com.ironsource.D5;
import com.ironsource.N6;
import com.mbridge.msdk.foundation.download.Command;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f20126b = "MainActivityPrefs";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f20127c = "etsv2.gameloft.com";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f20128a;

    class a implements com.gameloft.android.ANMP.GloftGGHM.installer.GlotImp.a {
        a() {
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.installer.GlotImp.a
        public void onFinish(HttpRequest httpRequest, boolean z10) {
            if (z10) {
                try {
                    try {
                        httpRequest.getResponseCode();
                    } finally {
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            if (httpRequest != null) {
                httpRequest.close();
            }
        }
    }

    public b() {
        try {
            JSONObject jSONObject = new JSONObject();
            this.f20128a = jSONObject;
            jSONObject.put("ggid", Integer.parseInt("53102"));
            this.f20128a.put("proto_ver", "HTTP/956");
            this.f20128a.put(N6.H, "android");
            this.f20128a.put("client_id", "1622:53102:9.7.0f:android:googleplay");
            this.f20128a.put("glot_rev", "956");
            this.f20128a.put("ver", "9.7.0f");
            this.f20128a.put("hdidfv", "ab3329ac-18d4-4506-88da-f0c66bf580b4");
            this.f20128a.put("anon_id", "0");
            this.f20128a.put("fed_access_token", "N/A");
            this.f20128a.put("revision", "not versioned");
        } catch (JSONException unused) {
            this.f20128a = null;
        }
    }

    private void a(int i10, Map map) throws ExecutionException, InterruptedException {
        String str;
        char c10;
        String str2;
        int i11;
        Map map2 = map;
        String str3 = "uuid";
        try {
            JSONObject jSONObject = new JSONObject();
            HttpRequest.Parameters parametersCreate = HttpRequest.Parameters.create("Connection", "close", Command.HTTP_HEADER_USER_AGENT, "GLOTv3/Installer", "Accept-Charset", "UTF-8", "X-ETS-platform", "android", "X-ETS-ggi", "53102", "X-ETS-ver", "9.7.0f", "Host", f20127c);
            try {
                if (i10 != 259824) {
                    if (i10 == 266493) {
                        int iIntValue = ((Integer) map2.get("installer_error_type")).intValue();
                        switch (iIntValue) {
                            case 266538:
                            case 266539:
                                map2.remove(map2.get("installer_error_type").toString());
                                if (map.size() > 0) {
                                    for (Iterator it = map.keySet().iterator(); it.hasNext(); it = it) {
                                        String str4 = (String) it.next();
                                        jSONObject.put(str4, Integer.parseInt(map2.get(str4).toString()));
                                    }
                                }
                                break;
                        }
                        jSONObject.put("installer_error_type", iIntValue);
                        jSONObject.put("ver", "9.7.0f");
                        jSONObject.put("connectivity", AndroidUtils.DetectConnectionType());
                        jSONObject.put("gt", 0.0d);
                        jSONObject.put("ses_id", 1);
                        jSONObject.put("ses_t", 1.078d);
                    }
                    str2 = "uuid";
                    i11 = 1;
                } else {
                    int iIntValue2 = ((Integer) map2.get("installer_status")).intValue();
                    if (iIntValue2 == 0 || iIntValue2 == 1 || iIntValue2 == 2 || iIntValue2 == 3) {
                        map2.remove(map2.get("installer_status").toString());
                        if (map.size() > 0) {
                            Iterator it2 = map.keySet().iterator();
                            while (it2.hasNext()) {
                                String str5 = (String) it2.next();
                                Iterator it3 = it2;
                                try {
                                    str = str3;
                                    c10 = 2;
                                } catch (NumberFormatException unused) {
                                    str = str3;
                                    c10 = 2;
                                }
                                try {
                                    jSONObject.put(str5, new BigDecimal(map2.get(str5).toString()).setScale(2, RoundingMode.CEILING));
                                } catch (NumberFormatException unused2) {
                                    jSONObject.put(str5, BigDecimal.ZERO);
                                }
                                map2 = map;
                                it2 = it3;
                                str3 = str;
                            }
                        }
                    }
                    str2 = str3;
                    jSONObject.put("installer_status", iIntValue2);
                    jSONObject.put("ver", "9.7.0f");
                    jSONObject.put("connectivity", AndroidUtils.DetectConnectionType());
                    jSONObject.put("gt", 0.0d);
                    i11 = 1;
                    jSONObject.put("ses_id", 1);
                    jSONObject.put("ses_t", 1.078d);
                }
                int preferenceInt = SUtils.getPreferenceInt("TrackingToken", i11, f20126b);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", i10);
                jSONObject2.put("data", jSONObject);
                jSONObject2.put("token", "" + preferenceInt);
                jSONObject2.put("ts", GlotUtils.getTS());
                String str6 = str2;
                jSONObject2.put(str6, UUID.randomUUID().toString());
                SUtils.setPreference("TrackingToken", Integer.valueOf(preferenceInt + 1), f20126b);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject2);
                JSONObject jSONObject3 = this.f20128a;
                if (jSONObject3 != null) {
                    jSONObject3.put(str6, UUID.randomUUID().toString());
                    this.f20128a.put("ts", GlotUtils.getTS());
                    this.f20128a.put("ts_local", GlotUtils.getTSLocal());
                }
                JSONObject jSONObject4 = new JSONObject(this.f20128a.toString());
                jSONObject4.put("events", jSONArray);
                String str7 = "https://" + f20127c;
                parametersCreate.add("X-ETS-sha1", GlotUtils.getSHA1(jSONObject4.toString()));
                new HttpRequest(str7, jSONObject4.toString(), D5.L, parametersCreate).runAsynchronous(new a());
            } catch (JSONException unused3) {
            }
        } catch (JSONException | Exception unused4) {
        }
    }

    public void installerErrorEvent(int i10, int i11) {
        if (i11 != -1) {
            HashMap map = new HashMap();
            map.put("installer_error_type", Integer.valueOf(i10));
            map.put("installer_error_id", Integer.valueOf(i11));
            a(266493, map);
        }
    }

    public void installerStatusEvent(int i10) {
        installerStatusEvent(i10, null);
    }

    public void installerStatusEvent(int i10, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        map2.put("installer_status", Integer.valueOf(i10));
        if (map != null) {
            map2.putAll(map);
        }
        a(259824, map2);
    }

    public void installerErrorEvent(int i10, String str) {
        for (String str2 : str.split(" ")) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    installerErrorEvent(266539, Integer.parseInt(str2));
                } catch (Exception unused) {
                }
            }
        }
    }

    public void installerErrorEvent(int i10, Map<String, Object> map) throws ExecutionException, InterruptedException {
        HashMap map2 = new HashMap();
        map2.put("installer_error_type", Integer.valueOf(i10));
        if (map != null) {
            map2.putAll(map);
        }
        a(266493, map2);
    }
}
