package com.mbridge.msdk.splash.signal;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f44763a = "SplashSignalUtils";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f44764b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f44765c = 1;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f44766a;

        a(CampaignEx campaignEx) {
            this.f44766a = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j jVarA = j.a(g.a(com.mbridge.msdk.foundation.controller.c.n().d()));
                if (jVarA != null) {
                    if (jVarA.a(this.f44766a.getId())) {
                        jVarA.b(this.f44766a.getId());
                    } else {
                        com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                        gVar.a(this.f44766a.getId());
                        gVar.b(this.f44766a.getFca());
                        gVar.c(this.f44766a.getFcb());
                        gVar.a(0);
                        gVar.d(1);
                        gVar.a(System.currentTimeMillis());
                        jVarA.b(gVar);
                    }
                }
                c.b(this.f44766a.getCampaignUnitId(), this.f44766a);
            } catch (Throwable th) {
                q0.b(c.f44763a, th.getMessage(), th);
            }
        }
    }

    public static void b(Object obj, JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectOptJSONObject);
            if (campaignWithBackData == null) {
                a(obj, "data camapign is empty");
            } else {
                a(campaignWithBackData);
                b(obj, "");
            }
        } catch (Throwable th) {
            a(obj, th.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, org.json.JSONObject] */
    public static void a(Object obj, JSONObject jSONObject) {
        ?? r22;
        JSONArray jSONArray;
        String str;
        String str2;
        JSONArray jSONArray2;
        int i10;
        boolean z10;
        String str3;
        File file;
        String str4;
        String str5 = "";
        ?? jSONObject2 = new JSONObject();
        String str6 = "message";
        int i11 = 1;
        if (jSONObject == null) {
            try {
                jSONObject2.put("code", 1);
                jSONObject2.put("message", "params is null");
                f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e10) {
                q0.a(f44763a, e10.getMessage());
                return;
            }
        }
        try {
            jSONObject2.put("code", 0);
            jSONObject2.put("message", "");
            jSONArray = jSONObject.getJSONArray("resource");
        } catch (Throwable th) {
            th = th;
            r22 = "message";
        }
        try {
            if (jSONArray != null) {
                try {
                    if (jSONArray.length() > 0) {
                        ?? jSONArray3 = new JSONArray();
                        int length = jSONArray.length();
                        int i12 = 0;
                        while (i12 < length) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i12);
                            String strOptString = jSONObject3.optString("ref", str5);
                            int i13 = jSONObject3.getInt("type");
                            ?? jSONObject4 = new JSONObject();
                            if (i13 == i11 && !TextUtils.isEmpty(strOptString)) {
                                JSONObject jSONObject5 = new JSONObject();
                                m mVarB = com.mbridge.msdk.foundation.db.m.a(g.a(com.mbridge.msdk.foundation.controller.c.n().d())).b(strOptString);
                                if (mVarB != null) {
                                    jSONArray2 = jSONArray;
                                    i10 = length;
                                    q0.a(f44763a, "VideoBean not null");
                                    jSONObject5.put("type", 1);
                                    jSONObject5.put("videoDataLength", mVarB.d());
                                    String strE = mVarB.e();
                                    str = str6;
                                    if (TextUtils.isEmpty(strE)) {
                                        q0.a(f44763a, "VideoPath null");
                                        jSONObject5.put("path", str5);
                                        jSONObject5.put("path4Web", str5);
                                        str2 = str5;
                                    } else {
                                        str2 = str5;
                                        q0.a(f44763a, "VideoPath not null");
                                        jSONObject5.put("path", strE);
                                        jSONObject5.put("path4Web", strE);
                                    }
                                    if (mVarB.b() == 5) {
                                        jSONObject5.put("downloaded", 1);
                                        z10 = false;
                                    } else {
                                        z10 = false;
                                        jSONObject5.put("downloaded", 0);
                                    }
                                    jSONObject4.put(strOptString, jSONObject5);
                                    jSONArray3.put(jSONObject4);
                                } else {
                                    str2 = str5;
                                    str = str6;
                                    jSONArray2 = jSONArray;
                                    i10 = length;
                                    z10 = false;
                                    q0.a(f44763a, "VideoBean null");
                                }
                            } else {
                                str2 = str5;
                                str = str6;
                                jSONArray2 = jSONArray;
                                i10 = length;
                                z10 = false;
                                if (i13 == 2 && !TextUtils.isEmpty(strOptString)) {
                                    JSONObject jSONObject6 = new JSONObject();
                                    jSONObject6.put("type", 2);
                                    jSONObject6.put("path", H5DownLoadManager.getInstance().getH5ResAddress(strOptString) == null ? str2 : H5DownLoadManager.getInstance().getH5ResAddress(strOptString));
                                    jSONObject4.put(strOptString, jSONObject6);
                                    jSONArray3.put(jSONObject4);
                                } else if (i13 == 3 && !TextUtils.isEmpty(strOptString)) {
                                    try {
                                        file = new File(strOptString);
                                    } catch (Throwable th2) {
                                        if (MBridgeConstans.DEBUG) {
                                            th2.printStackTrace();
                                        }
                                    }
                                    if (file.exists() && file.isFile() && file.canRead()) {
                                        q0.a(f44763a, "getFileInfo Mraid file " + strOptString);
                                        str3 = "file:////" + strOptString;
                                    } else {
                                        str3 = str2;
                                    }
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put("type", 3);
                                    jSONObject7.put("path", str3);
                                    jSONObject4.put(strOptString, jSONObject7);
                                    jSONArray3.put(jSONObject4);
                                } else if (i13 == 4 && !TextUtils.isEmpty(strOptString)) {
                                    JSONObject jSONObject8 = new JSONObject();
                                    jSONObject8.put("type", 4);
                                    jSONObject8.put("path", u0.a(strOptString) == null ? str2 : u0.a(strOptString));
                                    jSONObject4.put(strOptString, jSONObject8);
                                    jSONArray3.put(jSONObject4);
                                }
                            }
                            i12++;
                            jSONArray = jSONArray2;
                            length = i10;
                            str6 = str;
                            str5 = str2;
                            i11 = 1;
                        }
                        jSONObject2.put("resource", jSONArray3);
                        f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = str6;
                    r22 = str;
                    try {
                        jSONObject2.put("code", 1);
                        jSONObject2.put(r22, th.getLocalizedMessage());
                        f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    } catch (JSONException e11) {
                        q0.a(f44763a, e11.getMessage());
                        return;
                    }
                }
            }
            r22 = 1;
            try {
                try {
                    jSONObject2.put("code", 1);
                    str4 = "message";
                    try {
                        jSONObject2.put(str4, "resource is null");
                        f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                        r22 = str4;
                    } catch (JSONException e12) {
                        e = e12;
                        q0.a(f44763a, e.getMessage());
                        r22 = str4;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    jSONObject2.put("code", 1);
                    jSONObject2.put(r22, th.getLocalizedMessage());
                    f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                }
            } catch (JSONException e13) {
                e = e13;
                str4 = "message";
            }
        } catch (Throwable th5) {
            th = th5;
            r22 = str;
            jSONObject2.put("code", 1);
            jSONObject2.put(r22, th.getLocalizedMessage());
            f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        }
    }

    public static void b(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f44764b);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str);
            jSONObject.put("data", jSONObject2);
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e10) {
            a(obj, e10.getMessage());
            q0.a(f44763a, e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, CampaignEx campaignEx) {
        if (com.mbridge.msdk.foundation.same.buffer.b.f42496m == null || TextUtils.isEmpty(campaignEx.getId())) {
            return;
        }
        com.mbridge.msdk.foundation.same.buffer.b.a(str, campaignEx, "splash");
    }

    public static String a(int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i10);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                return Base64.encodeToString(string.getBytes(), 2);
            }
        } catch (Throwable unused) {
            q0.b(f44763a, "code to string is error");
        }
        return "";
    }

    public static void a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f44765c);
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e10) {
            q0.a(f44763a, e10.getMessage());
        }
    }

    public static void a(CampaignEx campaignEx) {
        new Thread(new a(campaignEx)).start();
    }

    public static void a(WebView webView, String str, String str2) {
        f.a().a(webView, str, str2);
    }

    public static void a(WebView webView) {
        q0.b(f44763a, "fireOnSignalCommunication");
        f.a().a(webView);
    }
}
