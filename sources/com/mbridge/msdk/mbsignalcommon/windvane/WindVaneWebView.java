package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import com.unity3d.ads.adplayer.AndroidWebViewClient;

/* JADX INFO: loaded from: classes7.dex */
public class WindVaneWebView extends BaseWebView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected j f43656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected b f43657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f43658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f43659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f43660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f43661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f43662j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f43663k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f43664l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CampaignEx f43665m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f43666n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f43667o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f43668p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f43669q;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WindVaneWebView.this.f43667o = true;
            WindVaneWebView.this.destroy();
        }
    }

    public WindVaneWebView(Context context) {
        super(context);
        this.f43667o = false;
        this.f43668p = 0.0f;
        this.f43669q = 0.0f;
    }

    public void clearWebView() {
        if (this.f43667o) {
            return;
        }
        loadUrl(AndroidWebViewClient.BLANK_PAGE);
    }

    public CampaignEx getCampaignEx() {
        return this.f43665m;
    }

    public String getCampaignId() {
        return this.f43661i;
    }

    public Object getJsObject(String str) {
        e eVar = this.f43658f;
        if (eVar == null) {
            return null;
        }
        return eVar.a(str);
    }

    public String getLocalRequestId() {
        return this.f43664l;
    }

    public Object getMraidObject() {
        return this.f43660h;
    }

    public Object getObject() {
        return this.f43659g;
    }

    public String getRid() {
        return this.f43663k;
    }

    public b getSignalCommunication() {
        return this.f43657e;
    }

    public c getWebViewListener() {
        return this.f43662j;
    }

    public boolean isDestoryed() {
        return this.f43667o;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.mbridge.msdk.mbsignalcommon.base.b bVar = this.mWebViewClient;
        if (bVar != null && (bVar.a() instanceof IntentFilter)) {
            String url = getUrl();
            if (!TextUtils.isEmpty(url) && url.contains("https://play.google.com")) {
                if (motionEvent.getAction() == 0) {
                    this.f43668p = motionEvent.getRawX();
                    this.f43669q = motionEvent.getRawY();
                } else {
                    float rawX = motionEvent.getRawX() - this.f43668p;
                    float y10 = motionEvent.getY() - this.f43669q;
                    if ((rawX >= 0.0f || rawX * (-1.0f) <= 48) && ((rawX <= 0.0f || rawX <= 48) && ((y10 >= 0.0f || (-1.0f) * y10 <= 48) && (y10 <= 0.0f || y10 <= 48)))) {
                        setClickable(false);
                        return true;
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void registerWindVanePlugin(Class cls) {
        e eVar = this.f43658f;
        if (eVar == null) {
            return;
        }
        eVar.a(cls.getSimpleName(), cls);
    }

    public void release() {
        try {
            if (!this.f43667o) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", Integer.valueOf(this.f43666n));
                if (this.f43665m != null) {
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000135", this.f43665m, eVar);
                }
            }
        } catch (Exception unused) {
        }
        try {
            setVisibility(8);
            removeAllViews();
            setDownloadListener(null);
            this.f43659g = null;
            if (v0.b(getContext()) == 0) {
                this.f43667o = true;
                destroy();
            } else {
                new Handler().postDelayed(new a(), r0 * 1000);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setApiManagerContext(Context context) {
        e eVar = this.f43658f;
        if (eVar != null) {
            eVar.a(context);
        }
    }

    public void setApiManagerJSFactory(Object obj) {
        e eVar = this.f43658f;
        if (eVar != null) {
            eVar.a(obj);
        }
    }

    public void setCampaignEx(CampaignEx campaignEx) {
        this.f43665m = campaignEx;
    }

    public void setCampaignId(String str) {
        this.f43661i = str;
    }

    public void setLocalRequestId(String str) {
        this.f43664l = str;
    }

    public void setMraidObject(Object obj) {
        this.f43660h = obj;
    }

    public void setObject(Object obj) {
        this.f43659g = obj;
    }

    public void setRid(String str) {
        this.f43663k = str;
    }

    public void setSignalCommunication(b bVar) {
        this.f43657e = bVar;
        bVar.a(this);
    }

    public void setTempTypeForMetrics(int i10) {
        this.f43666n = i10;
    }

    public void setWebViewChromeClient(j jVar) {
        this.f43656d = jVar;
        setWebChromeClient(jVar);
    }

    public void setWebViewListener(c cVar) {
        this.f43662j = cVar;
        j jVar = this.f43656d;
        if (jVar != null) {
            jVar.a(cVar);
        }
        com.mbridge.msdk.mbsignalcommon.base.b bVar = this.mWebViewClient;
        if (bVar != null) {
            bVar.a(cVar);
        }
    }

    public void setWebViewTransparent() {
        super.setTransparent();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.base.BaseWebView
    protected void a() {
        super.a();
        getSettings().setSavePassword(false);
        getSettings().setUserAgentString(getSettings().getUserAgentString() + " WindVane/3.0.2");
        if (this.f43656d == null) {
            this.f43656d = new j(this);
        }
        setWebViewChromeClient(this.f43656d);
        k kVar = new k();
        this.mWebViewClient = kVar;
        setWebViewClient(kVar);
        if (this.f43657e == null) {
            b hVar = new h(this.f43556a);
            this.f43657e = hVar;
            setSignalCommunication(hVar);
        }
        this.f43658f = new e(this.f43556a, this);
    }

    public WindVaneWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f43667o = false;
        this.f43668p = 0.0f;
        this.f43669q = 0.0f;
    }

    public WindVaneWebView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43667o = false;
        this.f43668p = 0.0f;
        this.f43669q = 0.0f;
    }
}
