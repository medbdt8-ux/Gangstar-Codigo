package com.fyber.inneractive.sdk.response;

import com.fyber.inneractive.sdk.config.r0;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.fyber.inneractive.sdk.response.nativead.j f18682e;

    @Override // com.fyber.inneractive.sdk.response.b
    public final void a(String str, r0 r0Var) throws Exception {
        com.fyber.inneractive.sdk.response.nativead.j jVar;
        if (this.f18642a == null || (jVar = this.f18682e) == null) {
            throw new Exception("Missing response ".concat(this.f18642a == null ? "data" : "data native"));
        }
        if (r0Var == null) {
            jVar.f18661i = "ErrorConfigurationMismatch";
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.isNull("native")) {
            this.f18682e.f18661i = "ErrorInvalidJsonResponse";
            throw new com.fyber.inneractive.sdk.response.nativead.a("Missing native ad object", "ErrorInvalidJsonResponse");
        }
        try {
            com.fyber.inneractive.sdk.response.nativead.i iVarA = a(jSONObject.optJSONObject("native"));
            com.fyber.inneractive.sdk.response.nativead.k kVar = this.f18682e.T;
            kVar.N = iVarA;
            if (kVar.d()) {
                a(this.f18682e, r0Var);
            }
        } catch (com.fyber.inneractive.sdk.flow.vast.h e10) {
            if (e10.getCause() != null) {
                this.f18682e.f18661i = e10.getCause().getMessage();
            }
            this.f18682e.f18662j = e10.getMessage();
            throw e10;
        } catch (com.fyber.inneractive.sdk.response.nativead.a e11) {
            if (e11.getCause() != null) {
                this.f18682e.f18661i = e11.getCause().getMessage();
            }
            this.f18682e.f18662j = e11.getMessage();
            IAlog.f("%s: parsing native ad response: error: %s", "NativeAdResponseParser", e11.getMessage());
            throw e11;
        } catch (Exception e12) {
            this.f18682e.f18662j = e12.getMessage();
            com.fyber.inneractive.sdk.response.nativead.j jVar2 = this.f18682e;
            jVar2.f18661i = "ErrorInvalidNativeOrtbObject";
            jVar2.f18678z = e12;
            IAlog.f("%s: parsing native ad response: error: %s", "NativeAdResponseParser", e12.getMessage());
            if (IAlog.f18772a == 2) {
                e12.printStackTrace();
            }
            throw e12;
        }
    }

    @Override // com.fyber.inneractive.sdk.response.b
    public final boolean b() {
        return false;
    }

    public final void a(com.fyber.inneractive.sdk.response.nativead.j jVar, r0 r0Var) {
        com.fyber.inneractive.sdk.response.nativead.e eVarC = jVar.T.c();
        String str = eVarC != null ? eVarC.f18686a : null;
        if (str != null && !str.isEmpty()) {
            d dVar = new d(false);
            dVar.f18642a = new g();
            dVar.f18646e = this.f18682e;
            dVar.a(str, r0Var);
            return;
        }
        throw new com.fyber.inneractive.sdk.flow.vast.h("Missing vast content", "VastErrorInvalidFile");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.fyber.inneractive.sdk.response.nativead.i a(org.json.JSONObject r15) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.response.l.a(org.json.JSONObject):com.fyber.inneractive.sdk.response.nativead.i");
    }

    @Override // com.fyber.inneractive.sdk.response.b
    public final e a() {
        com.fyber.inneractive.sdk.response.nativead.j jVar = new com.fyber.inneractive.sdk.response.nativead.j();
        this.f18642a = jVar;
        this.f18682e = jVar;
        return jVar;
    }
}
