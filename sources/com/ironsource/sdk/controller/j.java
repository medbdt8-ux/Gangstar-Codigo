package com.ironsource.sdk.controller;

import com.ironsource.C3633o4;
import com.ironsource.C3639oa;
import com.ironsource.C3656pa;
import com.ironsource.C3687r8;
import com.ironsource.C3823z8;
import com.ironsource.Lc;
import com.ironsource.V5;
import com.ironsource.X5;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X5 f39177b;

    j(String str, X5 x52) {
        this.f39176a = str;
        this.f39177b = x52;
    }

    private C3823z8 b(JSONObject jSONObject, String str) throws Exception {
        if (!jSONObject.has(V5.c.f35907c) || !jSONObject.has(V5.c.f35906b)) {
            throw new Exception(V5.a.f35891a);
        }
        String string = jSONObject.getString(V5.c.f35907c);
        return new C3823z8(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, string), jSONObject.getString(V5.c.f35906b));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void a(org.json.JSONObject r10, com.ironsource.InterfaceC3622na r11) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.j.a(org.json.JSONObject, com.ironsource.na):void");
    }

    class a implements Lc {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3656pa f39178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3639oa f39179b;

        a(C3656pa c3656pa, C3639oa c3639oa) {
            this.f39178a = c3656pa;
            this.f39179b = c3639oa;
        }

        @Override // com.ironsource.Lc
        public void a(C3823z8 c3823z8) {
            try {
                C3656pa c3656pa = this.f39178a;
                C3639oa c3639oa = this.f39179b;
                c3656pa.b(c3639oa, j.this.a(c3639oa, c3823z8.a()));
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @Override // com.ironsource.Lc
        public void a(C3823z8 c3823z8, C3687r8 c3687r8) {
            try {
                C3656pa c3656pa = this.f39178a;
                C3639oa c3639oa = this.f39179b;
                c3656pa.a(c3639oa, j.this.a(c3639oa, c3687r8.b()));
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }
    }

    private Lc a(C3639oa c3639oa, C3656pa c3656pa) {
        return new a(c3656pa, c3639oa);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(C3639oa c3639oa, JSONObject jSONObject) {
        try {
            return c3639oa.e().put("result", jSONObject);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return new JSONObject();
        }
    }

    private JSONObject a(C3639oa c3639oa, long j10) {
        try {
            return c3639oa.e().put("result", j10);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(C3639oa c3639oa, String str) {
        try {
            return c3639oa.e().put("errMsg", str);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return new JSONObject();
        }
    }

    private C3823z8 a(JSONObject jSONObject, String str) throws Exception {
        if (jSONObject.has(V5.c.f35908d)) {
            return new C3823z8(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, jSONObject.getString(V5.c.f35908d)));
        }
        throw new Exception(V5.a.f35892b);
    }
}
