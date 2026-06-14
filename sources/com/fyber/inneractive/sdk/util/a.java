package com.fyber.inneractive.sdk.util;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InneractiveAdSpot f18775a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18777c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18776b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18778d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f18779e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18780f = 0;

    public final void a(boolean z10) {
        this.f18777c = z10;
        if (this.f18776b) {
            IAlog.a("%s%s timer could not start. Timer is in action!", "AdExperienceLatency: ", z10 ? "skip" : "close");
            return;
        }
        IAlog.a("%s%s timer started", "AdExperienceLatency: ", z10 ? "skip" : "close");
        this.f18778d = System.currentTimeMillis();
        this.f18776b = true;
    }

    public final void a(String str) {
        com.fyber.inneractive.sdk.config.global.r rVar;
        if (this.f18776b) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.f18778d) - this.f18780f;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long seconds = timeUnit.toSeconds(jCurrentTimeMillis);
            long millis = timeUnit.toMillis(jCurrentTimeMillis - TimeUnit.SECONDS.toMillis(seconds));
            Locale locale = Locale.US;
            String str2 = seconds + "." + millis;
            InneractiveAdSpot inneractiveAdSpot = this.f18775a;
            com.fyber.inneractive.sdk.flow.x adContent = inneractiveAdSpot != null ? inneractiveAdSpot.getAdContent() : null;
            com.fyber.inneractive.sdk.network.u uVar = this.f18777c ? com.fyber.inneractive.sdk.network.u.USER_SKIP_ACTION_LATENCY : com.fyber.inneractive.sdk.network.u.USER_CLOSE_ACTION_LATENCY;
            InneractiveAdRequest inneractiveAdRequest = adContent != null ? adContent.f15968a : null;
            com.fyber.inneractive.sdk.response.e eVarB = adContent != null ? adContent.b() : null;
            JSONArray jSONArrayB = (adContent == null || (rVar = adContent.f15970c) == null) ? null : rVar.b();
            com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVarB);
            wVar.f16350c = uVar;
            wVar.f16348a = inneractiveAdRequest;
            wVar.f16351d = jSONArrayB;
            JSONObject jSONObject = new JSONObject();
            String str3 = this.f18777c ? "skip_action_latency" : "close_action_latency";
            try {
                jSONObject.put(str3, str2);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", str3, str2);
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    jSONObject.put("origin", str);
                } catch (Exception unused2) {
                    IAlog.f("Got exception adding param to json object: %s, %s", "origin", str);
                }
            }
            wVar.f16353f.put(jSONObject);
            wVar.a((String) null);
            this.f18778d = 0L;
            this.f18779e = 0L;
            this.f18780f = 0L;
            this.f18776b = false;
        }
    }
}
