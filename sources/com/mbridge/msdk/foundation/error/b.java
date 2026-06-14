package com.mbridge.msdk.foundation.error;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.MBridgeIds;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f42395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f42396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f42397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Throwable f42398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CampaignEx f42399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MBridgeIds f42400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f42401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f42402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f42403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f42404j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f42405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private HashMap<Object, Object> f42406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f42407m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f42408n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f42409o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f42410p;

    public b(int i10) {
        this.f42395a = i10;
        this.f42396b = a.b(i10);
    }

    public void a(Throwable th) {
        this.f42398d = th;
    }

    public void b(String str) {
        this.f42402h = str;
    }

    public void c(String str) {
        this.f42397c = str;
    }

    public CampaignEx d() {
        return this.f42399e;
    }

    public int g() {
        return this.f42395a;
    }

    public int h() {
        return this.f42396b;
    }

    public String i() {
        return this.f42410p;
    }

    public MBridgeIds j() {
        if (this.f42400f == null) {
            this.f42400f = new MBridgeIds();
        }
        return this.f42400f;
    }

    public String k() {
        return this.f42402h;
    }

    public String l() {
        int i10;
        String strA = !TextUtils.isEmpty(this.f42397c) ? this.f42397c : "";
        if (TextUtils.isEmpty(strA) && (i10 = this.f42395a) != -1) {
            strA = a.a(i10);
        }
        Throwable th = this.f42398d;
        if (th == null) {
            return strA;
        }
        String message = th.getMessage();
        if (TextUtils.isEmpty(message)) {
            return strA;
        }
        return strA + " # " + message;
    }

    public String m() {
        return this.f42405k;
    }

    public int n() {
        return this.f42404j;
    }

    public String toString() {
        return "MBFailureReason{errorCode=" + this.f42395a + ", errorSubType=" + this.f42396b + ", message='" + this.f42397c + "', cause=" + this.f42398d + ", campaign=" + this.f42399e + ", ids=" + this.f42400f + ", requestId='" + this.f42401g + "', localRequestId='" + this.f42402h + "', isHeaderBidding=" + this.f42403i + ", typeD=" + this.f42404j + ", reasonD='" + this.f42405k + "', extraMap=" + this.f42406l + ", serverErrorCode=" + this.f42407m + ", errorUrl='" + this.f42408n + "', serverErrorResponse='" + this.f42409o + "'}";
    }

    public void a(CampaignEx campaignEx) {
        this.f42399e = campaignEx;
    }

    public void d(String str) {
        this.f42405k = str;
    }

    public void a(MBridgeIds mBridgeIds) {
        this.f42400f = mBridgeIds;
    }

    public void a(boolean z10) {
        this.f42403i = z10;
    }

    public b(int i10, String str) {
        this.f42395a = i10;
        if (!TextUtils.isEmpty(str)) {
            a("his_reason", str);
        }
        this.f42397c = str;
        this.f42396b = a.b(i10);
    }

    public void a(Object obj, Object obj2) {
        if (this.f42406l == null) {
            this.f42406l = new HashMap<>();
        }
        this.f42406l.put(obj, obj2);
    }

    public Object a(Object obj) {
        HashMap<Object, Object> map = this.f42406l;
        if (map != null && map.containsKey(obj)) {
            return this.f42406l.get(obj);
        }
        return null;
    }

    public void a(int i10) {
        this.f42404j = i10;
    }

    public void a(String str) {
        this.f42410p = str;
    }
}
