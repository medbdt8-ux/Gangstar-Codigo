package com.mbridge.msdk.splash.view;

import android.content.Context;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;

/* JADX INFO: loaded from: classes8.dex */
public class MBSplashWebview extends WindVaneWebView {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f44862r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AdSession f44863s;

    public MBSplashWebview(Context context) {
        super(context);
        setBackgroundColor(0);
    }

    public void finishAdSession() {
        try {
            AdSession adSession = this.f44863s;
            if (adSession != null) {
                adSession.finish();
                this.f44863s = null;
                q0.a("OMSDK", "finish adSession");
            }
        } catch (Exception e10) {
            q0.a("OMSDK", e10.getMessage());
        }
    }

    public AdSession getAdSession() {
        return this.f44863s;
    }

    public String getRequestId() {
        return this.f44862r;
    }

    public void setAdSession(AdSession adSession) {
        this.f44863s = adSession;
    }

    public void setRequestId(String str) {
        this.f44862r = str;
    }
}
