package com.fyber.inneractive.sdk.network;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;
import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SimpleDateFormat f16347h = new SimpleDateFormat("yyyy-MM-dd", Locale.US);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InneractiveAdRequest f16348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f16349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f16350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONArray f16351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.response.e f16352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final JSONArray f16353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16354g;

    public w(t tVar) {
        this((com.fyber.inneractive.sdk.response.e) null);
        this.f16349b = tVar;
        this.f16348a = null;
        this.f16351d = null;
    }

    public final w a(Object... objArr) {
        if (objArr.length > 0) {
            JSONObject jSONObject = new JSONObject();
            for (int i10 = 0; i10 < objArr.length - 1; i10 += 2) {
                String string = objArr[i10].toString();
                Object obj = objArr[i10 + 1];
                try {
                    jSONObject.put(string, obj);
                } catch (Exception unused) {
                    IAlog.f("Got exception adding param to json object: %s, %s", string, obj);
                }
            }
            this.f16353f.put(jSONObject);
        }
        return this;
    }

    public w(t tVar, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar) {
        this(eVar);
        this.f16349b = tVar;
        this.f16348a = inneractiveAdRequest;
        this.f16351d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.network.w.a(java.lang.String):void");
    }

    public w(u uVar) {
        this((com.fyber.inneractive.sdk.response.e) null);
        this.f16350c = uVar;
        this.f16348a = null;
        this.f16351d = null;
    }

    public w(u uVar, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar) {
        this(eVar);
        this.f16350c = uVar;
        this.f16348a = inneractiveAdRequest;
        this.f16351d = null;
    }

    public w(com.fyber.inneractive.sdk.response.e eVar) {
        this.f16354g = false;
        this.f16352e = eVar;
        this.f16353f = new JSONArray();
    }
}
