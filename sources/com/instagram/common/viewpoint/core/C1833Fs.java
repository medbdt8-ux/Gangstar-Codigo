package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1833Fs extends AbstractC2707fo {
    public final /* synthetic */ VA A00;
    public final /* synthetic */ Y2 A01;
    public final /* synthetic */ C2601e5 A02;
    public final /* synthetic */ C1831Fq A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public C1833Fs(C1831Fq c1831Fq, String str, C2601e5 c2601e5, VA va2, Map map, Y2 y22) {
        this.A03 = c1831Fq;
        this.A04 = str;
        this.A02 = c2601e5;
        this.A00 = va2;
        this.A05 = map;
        this.A01 = y22;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2707fo
    public final void A03() {
        if (!this.A03.A02.A0Z() && !TextUtils.isEmpty(this.A04) && !this.A03.A05.get(this.A02.A02())) {
            this.A00.ABJ(this.A04, new C2420b9(this.A05).A03(this.A03.A03).A02(this.A01).A05());
            C2027Ng.A07(this.A03.A00, this.A03.A06);
            this.A03.A05.put(this.A02.A02(), true);
        }
    }
}
