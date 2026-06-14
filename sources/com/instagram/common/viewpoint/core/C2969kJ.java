package com.instagram.common.viewpoint.core;

import java.util.Collection;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2969kJ implements InterfaceC2018Mw {
    public final /* synthetic */ C2763gi A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public C2969kJ(JSONObject jSONObject, C2763gi c2763gi, String str) {
        this.A02 = jSONObject;
        this.A00 = c2763gi;
        this.A01 = str;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2018Mw
    public final String A7O() {
        return this.A01;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2018Mw
    public final Collection<String> A7p() {
        return AbstractC2019Mx.A03(this.A00, this.A02);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2018Mw
    public final EnumC2017Mv A8K() {
        return AbstractC2019Mx.A00(this.A02);
    }
}
