package com.mbridge.msdk.video.signal.container;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.video.signal.b;
import com.mbridge.msdk.video.signal.d;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.factory.a;
import com.mbridge.msdk.video.signal.g;
import com.mbridge.msdk.video.signal.i;
import com.mbridge.msdk.video.signal.impl.k;
import com.mbridge.msdk.video.signal.j;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.setting.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractJSContainer extends FrameLayout implements IJSFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f46945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f46946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Activity f46947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f46948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f46949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected c f46950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f46951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected com.mbridge.msdk.videocommon.entity.c f46952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected String f46953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f46954j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f46955k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f46956l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f46957m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f46958n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f46959o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected boolean f46960p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected IJSFactory f46961q;

    public AbstractJSContainer(Context context) {
        super(context);
        this.f46945a = 0;
        this.f46946b = 1;
        this.f46954j = 2;
        this.f46955k = false;
        this.f46956l = false;
        this.f46960p = false;
        this.f46961q = new a();
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private boolean i(int i10) {
        try {
        } catch (Throwable th) {
            q0.b("AbstractJSContainer", th.getMessage(), th);
        }
        if (i10 != 1) {
            if (i10 == 2) {
                this.f46947c.setRequestedOrientation(11);
            }
            return false;
        }
        this.f46947c.setRequestedOrientation(12);
        return true;
    }

    protected void a(Object obj) {
        f.a().b(obj, h(this.f46945a));
    }

    protected void b(Object obj, String str) {
        f.a().b(obj, Base64.encodeToString(str.getBytes(), 2));
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public b getActivityProxy() {
        return this.f46961q.getActivityProxy();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public i getIJSRewardVideoV1() {
        return this.f46961q.getIJSRewardVideoV1();
    }

    protected String getInnerPlacementId() {
        c cVar;
        return (!TextUtils.isEmpty(this.f46949e) || (cVar = this.f46950f) == null || TextUtils.isEmpty(cVar.t())) ? this.f46949e : this.f46950f.t();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.c getJSBTModule() {
        return this.f46961q.getJSBTModule();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public d getJSCommon() {
        return this.f46961q.getJSCommon();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.f getJSContainerModule() {
        return this.f46961q.getJSContainerModule();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public g getJSNotifyProxy() {
        return this.f46961q.getJSNotifyProxy();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public j getJSVideoModule() {
        return this.f46961q.getJSVideoModule();
    }

    public String getPlacementId() {
        return this.f46949e;
    }

    public String getUnitId() {
        return this.f46948d;
    }

    protected String h(int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i10);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                return Base64.encodeToString(string.getBytes(), 2);
            }
        } catch (Throwable unused) {
            q0.b("AbstractJSContainer", "code to string is error");
        }
        return "";
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (getJSCommon().a()) {
            getActivityProxy().a(configuration);
        }
    }

    public void onDestroy() {
        if (getJSCommon().a()) {
            getActivityProxy().b();
        }
    }

    public void onPause() {
        if (getJSCommon().a()) {
            getActivityProxy().g();
        }
        getActivityProxy().a(1);
    }

    public void onRestart() {
        if (getJSCommon().a()) {
            getActivityProxy().f();
        }
        getActivityProxy().a(4);
    }

    public void onResume() {
        if (com.mbridge.msdk.foundation.feedback.b.f42413f) {
            return;
        }
        if (getJSCommon().a()) {
            getActivityProxy().d();
        }
        getActivityProxy().a(0);
    }

    public void onStart() {
        if (getJSCommon().a()) {
            getActivityProxy().h();
        }
        getActivityProxy().a(2);
    }

    public void onStop() {
        if (getJSCommon().a()) {
            getActivityProxy().c();
        }
        getActivityProxy().a(3);
    }

    public void registerJsFactory(IJSFactory iJSFactory) {
        this.f46961q = iJSFactory;
    }

    public void setActivity(Activity activity) {
        this.f46947c = activity;
    }

    public void setBidCampaign(boolean z10) {
        this.f46956l = z10;
    }

    public void setBigOffer(boolean z10) {
        this.f46960p = z10;
    }

    public void setIV(boolean z10) {
        this.f46955k = z10;
    }

    public void setIVRewardEnable(int i10, int i11, int i12) {
        this.f46957m = i10;
        this.f46958n = i11;
        this.f46959o = i12;
    }

    public void setMute(int i10) {
        this.f46954j = i10;
    }

    public void setPlacementId(String str) {
        this.f46949e = str;
    }

    public void setReward(com.mbridge.msdk.videocommon.entity.c cVar) {
        this.f46952h = cVar;
    }

    public void setRewardId(String str) {
        this.f46953i = str;
    }

    public void setRewardUnitSetting(c cVar) {
        this.f46950f = cVar;
    }

    public void setUnitId(String str) {
        this.f46948d = str;
    }

    public void setUserId(String str) {
        this.f46951g = str;
    }

    protected void a(Object obj, String str) {
        f.a().a(obj, Base64.encodeToString(str.getBytes(), 2));
    }

    protected void b(String str) {
        q0.b("AbstractJSContainer", str);
        Activity activity = this.f46947c;
        if (activity != null) {
            activity.finish();
        }
    }

    protected int a(CampaignEx campaignEx) {
        k kVarB = b(campaignEx);
        if (kVarB != null) {
            return kVarB.n();
        }
        return 0;
    }

    protected void a(c cVar, CampaignEx campaignEx) {
        CampaignEx.c rewardTemplateMode;
        if (a(campaignEx) == 1) {
            return;
        }
        if (((campaignEx == null || (rewardTemplateMode = campaignEx.getRewardTemplateMode()) == null) ? false : i(rewardTemplateMode.g())) || cVar == null) {
            return;
        }
        i(this.f46950f.y());
    }

    protected k b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        a.C0583a c0583aA = com.mbridge.msdk.videocommon.a.a(this.f46955k ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94, campaignEx);
        if (c0583aA != null && c0583aA.c()) {
            WindVaneWebView windVaneWebViewB = c0583aA.b();
            if (windVaneWebViewB.getObject() instanceof k) {
                return (k) windVaneWebViewB.getObject();
            }
        }
        return null;
    }

    public AbstractJSContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f46945a = 0;
        this.f46946b = 1;
        this.f46954j = 2;
        this.f46955k = false;
        this.f46956l = false;
        this.f46960p = false;
        this.f46961q = new com.mbridge.msdk.video.signal.factory.a();
    }
}
