package com.mbridge.msdk.mbbanner.common.response;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends c<JSONObject> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f43273b = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f43274a = "";

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.response.a$a, reason: collision with other inner class name */
    class RunnableC0513a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f43276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f43277c;

        /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.response.a$a$a, reason: collision with other inner class name */
        class RunnableC0514a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f43279a;

            RunnableC0514a(CampaignUnit campaignUnit) {
                this.f43279a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() {
                CampaignUnit campaignUnit = this.f43279a;
                if (campaignUnit != null && campaignUnit.getAds() != null && this.f43279a.getAds().size() > 0) {
                    a.this.a(this.f43279a);
                    if (!TextUtils.isEmpty(a.this.f43274a)) {
                        a.this.saveHbState(1);
                    }
                    a.this.saveRequestTime(this.f43279a.getAds().size());
                    return;
                }
                CampaignUnit campaignUnit2 = this.f43279a;
                String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = RunnableC0513a.this.f43276b.optString("msg");
                }
                RunnableC0513a runnableC0513a = RunnableC0513a.this;
                a.this.a(runnableC0513a.f43277c, msg);
            }
        }

        RunnableC0513a(String str, JSONObject jSONObject, int i10) {
            this.f43275a = str;
            this.f43276b = jSONObject;
            this.f43277c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new RunnableC0514a("v5".equals(this.f43275a) ? b.parseV5CampaignUnit(this.f43276b.optJSONObject("data"), a.this.f43274a) : b.parseCampaignUnit(this.f43276b.optJSONObject("data"), a.this.f43274a)));
        }
    }

    public abstract void a(int i10, String str);

    public abstract void a(CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        q0.c(f43273b, "onFailed errorCode = " + aVar.f42553a);
        a(aVar.f42553a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onSuccess(e<JSONObject> eVar) {
        super.onSuccess(eVar);
        a(eVar.f42551b.f42574b, eVar.f42552c);
    }

    public void a(String str) {
        this.f43274a = str;
    }

    private void a(List<g> list, JSONObject jSONObject) {
        q0.c(f43273b, "parseLoad content = " + jSONObject);
        int iOptInt = jSONObject.optInt("status");
        if (1 == iOptInt) {
            calcRequestTime(System.currentTimeMillis());
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new RunnableC0513a(jSONObject.optString("version"), jSONObject, iOptInt));
            return;
        }
        a(iOptInt, jSONObject.optString("msg"));
    }
}
