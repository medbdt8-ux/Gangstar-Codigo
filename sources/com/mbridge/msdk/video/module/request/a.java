package com.mbridge.msdk.video.module.request;

import android.content.Context;
import android.os.Build;
import com.ironsource.N6;
import com.mbridge.msdk.foundation.same.net.wrapper.c;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.out.MBConfiguration;

/* JADX INFO: loaded from: classes8.dex */
public class a extends c {
    public a(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.foundation.same.net.wrapper.c
    public void addExtraParams(String str, e eVar) {
        super.addExtraParams(str, eVar);
        eVar.a(N6.H, "1");
        eVar.a("os_version", Build.VERSION.RELEASE);
        eVar.a("package_name", m0.t(this.mContext));
        eVar.a("app_version_name", m0.B(this.mContext));
        eVar.a("app_version_code", m0.A(this.mContext) + "");
        eVar.a("orientation", m0.F(this.mContext) + "");
        eVar.a("model", m0.n());
        eVar.a("brand", m0.s());
        eVar.a("mnc", m0.r(this.mContext));
        eVar.a("mcc", m0.q(this.mContext));
        eVar.a(N6.V0, "");
        eVar.a("gaid2", g.c());
        int iS = m0.s(this.mContext);
        eVar.a("network_type", iS + "");
        eVar.a("network_str", m0.a(this.mContext, iS) + "");
        eVar.a("language", m0.p(this.mContext));
        eVar.a("timezone", m0.w());
        eVar.a("useragent", m0.i());
        eVar.a("sdk_version", MBConfiguration.SDK_VERSION);
        eVar.a("screen_size", m0.n(this.mContext) + "x" + m0.m(this.mContext));
    }
}
