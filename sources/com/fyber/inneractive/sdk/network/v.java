package com.fyber.inneractive.sdk.network;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.IAlog;
import com.ironsource.C3626ne;
import com.ironsource.D5;
import j$.util.DesugarTimeZone;
import java.util.Calendar;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f16336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f16337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f16338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f16339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f16340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f16341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f16342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f16343h;

    public v(w wVar, y yVar, String str, String str2, String str3, String str4, Integer num, String str5) {
        this.f16343h = wVar;
        this.f16336a = yVar;
        this.f16337b = str;
        this.f16338c = str2;
        this.f16339d = str3;
        this.f16340e = str4;
        this.f16341f = num;
        this.f16342g = str5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA;
        HashMap map;
        com.fyber.inneractive.sdk.response.e eVar;
        w wVar = this.f16343h;
        t tVar = wVar.f16349b;
        if (tVar != null) {
            this.f16336a.a(Integer.valueOf(tVar.val), NotificationCompat.CATEGORY_ERROR);
            this.f16343h.f16349b.getClass();
            strA = r1.ERROR_TABLE.a();
            IAlog.a("Event dispatcher - dispatching error: %s", this.f16343h.f16349b);
            int i10 = this.f16343h.f16349b.val;
        } else {
            u uVar = wVar.f16350c;
            if (uVar != null) {
                this.f16336a.a(Integer.valueOf(uVar.val), NotificationCompat.CATEGORY_EVENT);
                this.f16343h.f16350c.getClass();
                strA = r1.EVENT_TABLE.a();
                IAlog.a("Event dispatcher - dispatching event: %s", this.f16343h.f16350c);
                int i11 = this.f16343h.f16350c.val;
            } else {
                strA = null;
            }
        }
        y yVar = this.f16336a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strA);
        w wVar2 = this.f16343h;
        t tVar2 = wVar2.f16349b;
        sb2.append(tVar2 != null ? String.valueOf(tVar2.val) : String.valueOf(wVar2.f16350c.val));
        yVar.a(sb2.toString(), D5.Q);
        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
        this.f16336a.a(Long.valueOf(calendar.getTimeInMillis()), "date_created");
        if (!IAConfigManager.d()) {
            this.f16336a.a(this.f16337b, "contentid");
            this.f16336a.a(this.f16338c, "fairbidv");
            if (!TextUtils.isEmpty(this.f16339d)) {
                this.f16336a.a(this.f16339d, "placement_type");
            }
            if (!TextUtils.isEmpty(this.f16340e)) {
                this.f16336a.a(this.f16340e, "spot_id");
            }
            if (!InneractiveAdManager.isCurrentUserAChild()) {
                String strI = com.fyber.inneractive.sdk.util.k.i();
                if (!TextUtils.isEmpty(strI)) {
                    this.f16336a.a(strI, "ciso");
                }
            }
            this.f16336a.a(this.f16341f, "ad_type");
            if (this.f16343h.f16354g && !TextUtils.isEmpty(this.f16342g)) {
                this.f16336a.f16361c = this.f16342g;
            }
            this.f16336a.a(com.fyber.inneractive.sdk.util.z0.a().b(), "n");
            try {
                this.f16336a.a(w.f16347h.format(calendar.getTime()), "day");
            } catch (Throwable unused) {
            }
            this.f16336a.a(Integer.valueOf(calendar.get(11)), "hour");
            JSONArray jSONArray = this.f16343h.f16351d;
            if (jSONArray != null && jSONArray.length() > 0) {
                this.f16336a.a(this.f16343h.f16351d, C3626ne.f38499d);
            }
            com.fyber.inneractive.sdk.response.e eVar2 = this.f16343h.f16352e;
            if (eVar2 != null && eVar2.D) {
                this.f16336a.a("1", "sdk_bidding");
            }
            if (InneractiveAdManager.isCurrentUserAChild()) {
                this.f16336a.a("1", "child_mode");
            }
            IAConfigManager iAConfigManager = IAConfigManager.O;
            this.f16336a.a(iAConfigManager.E.n() && (eVar = this.f16343h.f16352e) != null && eVar.H != com.fyber.inneractive.sdk.ignite.m.NONE ? "1" : "0", "ignite");
            y yVar2 = this.f16336a;
            com.fyber.inneractive.sdk.ignite.l lVar = iAConfigManager.E.f16017p;
            yVar2.a(lVar != null ? lVar.f82585a.d() : null, "ignitep");
            y yVar3 = this.f16336a;
            com.fyber.inneractive.sdk.ignite.l lVar2 = iAConfigManager.E.f16017p;
            yVar3.a(lVar2 != null ? lVar2.f82585a.i() : null, "ignitev");
            JSONArray jSONArrayB = iAConfigManager.M.b();
            if (jSONArrayB != null && jSONArrayB.length() > 0) {
                this.f16336a.a(jSONArrayB, "s_experiments");
            }
            JSONArray jSONArray2 = this.f16343h.f16353f;
            if (jSONArray2 != null && jSONArray2.length() > 0) {
                int i12 = 0;
                while (true) {
                    if (i12 >= jSONArray2.length()) {
                        break;
                    }
                    if (jSONArray2.optJSONObject(i12).length() >= 1) {
                        this.f16336a.a(this.f16343h.f16353f, "extra");
                        break;
                    }
                    i12++;
                }
            }
            com.fyber.inneractive.sdk.response.e eVar3 = this.f16343h.f16352e;
            if (eVar3 != null && eVar3.L) {
                this.f16336a.a("1", "dynamic_controls");
            }
        }
        y yVar4 = this.f16336a;
        if (TextUtils.isEmpty(yVar4.f16359a) || (map = yVar4.f16360b) == null || map.size() == 0) {
            return;
        }
        f fVar = IAConfigManager.O.I;
        fVar.getClass();
        JSONObject jSONObject = new JSONObject();
        HashMap map2 = yVar4.f16360b;
        for (String str : map2.keySet()) {
            Object obj = map2.get(str);
            if (obj != null) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused2) {
                }
            }
        }
        String strSubstring = yVar4.f16361c;
        if (strSubstring != null) {
            int length = strSubstring.length();
            if (length > 51200) {
                int iIndexOf = strSubstring.indexOf("iawrapper");
                if (iIndexOf == -1) {
                    iIndexOf = 0;
                }
                strSubstring = strSubstring.substring(iIndexOf, 51199);
                IAlog.a("Sdk event dispatcher: message size %d is too long! trimming message to %d Characters", Integer.valueOf(length), 51200);
            }
            try {
                jSONObject.put("ad", strSubstring);
            } catch (JSONException e10) {
                IAlog.a("Failed inserting ad body to json", e10, new Object[0]);
            }
        }
        if (IAlog.f18772a == 1) {
            try {
                jSONObject.toString();
            } catch (Throwable unused3) {
            }
        }
        fVar.f16237a.offer(jSONObject);
        if (fVar.f16237a.size() > 30) {
            com.fyber.inneractive.sdk.util.d1 d1Var = fVar.f16240d;
            if (d1Var != null && d1Var.hasMessages(12312329)) {
                fVar.f16240d.removeMessages(12312329);
            }
            com.fyber.inneractive.sdk.util.d1 d1Var2 = fVar.f16240d;
            if (d1Var2 != null) {
                d1Var2.post(new c(fVar, 12312329, 0L));
            }
        }
    }
}
