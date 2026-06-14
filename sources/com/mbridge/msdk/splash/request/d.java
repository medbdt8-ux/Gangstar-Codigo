package com.mbridge.msdk.splash.request;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d extends com.mbridge.msdk.foundation.same.net.c<JSONObject> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f44716c = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f44717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f44718b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f44719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f44720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f44721c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f44722d;

        /* JADX INFO: renamed from: com.mbridge.msdk.splash.request.d$a$a, reason: collision with other inner class name */
        class RunnableC0555a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f44724a;

            RunnableC0555a(CampaignUnit campaignUnit) {
                this.f44724a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() {
                CampaignUnit campaignUnit = this.f44724a;
                if (campaignUnit != null && campaignUnit.getAds() != null && this.f44724a.getAds().size() > 0) {
                    a aVar = a.this;
                    d.this.a(aVar.f44721c, this.f44724a);
                    d.this.saveRequestTime(this.f44724a.getAds().size());
                } else {
                    CampaignUnit campaignUnit2 = this.f44724a;
                    String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                    if (TextUtils.isEmpty(msg)) {
                        msg = a.this.f44720b.optString("msg");
                    }
                    a aVar2 = a.this;
                    d.this.a(aVar2.f44722d, msg);
                }
            }
        }

        a(String str, JSONObject jSONObject, List list, int i10) {
            this.f44719a = str;
            this.f44720b = jSONObject;
            this.f44721c = list;
            this.f44722d = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new RunnableC0555a("v5".equals(this.f44719a) ? com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(this.f44720b.optJSONObject("data"), d.this.f44718b) : com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(this.f44720b.optJSONObject("data"), d.this.f44718b)));
        }
    }

    private void b(List<g> list, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("status");
        if (1 != iOptInt) {
            a(iOptInt, jSONObject.optString("msg"));
            return;
        }
        calcRequestTime(System.currentTimeMillis());
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(jSONObject.optString("version"), jSONObject, list, iOptInt));
    }

    public abstract void a(int i10, String str);

    public abstract void a(List<Frame> list);

    public abstract void a(List<g> list, CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        q0.b(f44716c, "errorCode = " + aVar.f42553a);
        a(aVar.f42553a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onSuccess(com.mbridge.msdk.foundation.same.net.e<JSONObject> eVar) {
        com.mbridge.msdk.foundation.same.net.toolbox.a aVar;
        super.onSuccess(eVar);
        if (eVar == null || (aVar = eVar.f42551b) == null) {
            return;
        }
        int i10 = this.f44717a;
        if (i10 == 0) {
            b(aVar.f42574b, eVar.f42552c);
        } else if (i10 == 1) {
            a(aVar.f42574b, eVar.f42552c);
        }
    }

    public void a(String str) {
        this.f44718b = str;
    }

    private void a(List<g> list, JSONObject jSONObject) {
        CampaignUnit campaignUnit;
        int iOptInt = jSONObject.optInt("status");
        if (1 == iOptInt) {
            calcRequestTime(System.currentTimeMillis());
            if ("v5".equals(jSONObject.optString("version"))) {
                campaignUnit = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), this.f44718b);
            } else {
                campaignUnit = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(jSONObject.optJSONObject("data"), this.f44718b);
            }
            if (campaignUnit != null && campaignUnit.getListFrames() != null && campaignUnit.getListFrames().size() > 0) {
                List<Frame> listFrames = campaignUnit.getListFrames();
                a(listFrames);
                saveRequestTime(listFrames.size());
                return;
            } else {
                String msg = campaignUnit != null ? campaignUnit.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = jSONObject.optString("msg");
                }
                a(iOptInt, msg);
                return;
            }
        }
        a(iOptInt, jSONObject.optString("msg"));
    }
}
