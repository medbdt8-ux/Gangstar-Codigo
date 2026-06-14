package com.ironsource;

import com.ironsource.mediationsdk.e;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3511h2 extends e.a {
    public C3511h2(R1 r12, URL url, JSONObject jSONObject, boolean z10, C3631o2 c3631o2) {
        super(r12, url, jSONObject, z10, c3631o2);
    }

    @Override // com.ironsource.mediationsdk.e.a
    protected void a(boolean z10, R1 r12, long j10) {
        try {
            if (z10) {
                ((InterfaceC3391a2) r12).a(this.f38040b, this.f38044f + 1, j10, this.f38048j, this.f38047i);
            } else {
                r12.a(this.f38041c, this.f38042d, this.f38044f + 1, this.f38045g, j10);
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            r12.a(1009, e10.getMessage(), this.f38044f + 1, this.f38045g, j10);
        }
    }
}
