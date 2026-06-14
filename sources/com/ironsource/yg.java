package com.ironsource;

import android.content.Context;
import com.ironsource.C3411b4;
import com.ironsource.C3671q8;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class yg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f39915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C3462e4 f39916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private W4 f39917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C3497g5 f39919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f39920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f39921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f39922i = yg.class.getSimpleName();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f39923j;

    protected enum a {
        NOT_RECOVERED,
        RECOVERED,
        IN_RECOVERING,
        NOT_ALLOWED
    }

    public yg(Context context, C3462e4 c3462e4, W4 w42, int i10, C3497g5 c3497g5, String str) {
        a aVarH = h();
        this.f39923j = aVarH;
        if (aVarH != a.NOT_ALLOWED) {
            this.f39915b = context;
            this.f39916c = c3462e4;
            this.f39917d = w42;
            this.f39918e = i10;
            this.f39919f = c3497g5;
            this.f39920g = 0;
        }
        this.f39914a = str;
    }

    private a h() {
        this.f39921h = FeaturesManager.getInstance().getInitRecoverTrials();
        Logger.i(this.f39922i, "getInitialState mMaxAllowedTrials: " + this.f39921h);
        if (this.f39921h > 0) {
            return a.NOT_RECOVERED;
        }
        Logger.i(this.f39922i, "recovery is not allowed by config");
        return a.NOT_ALLOWED;
    }

    private void j() {
        if (this.f39920g != this.f39921h) {
            this.f39923j = a.NOT_RECOVERED;
            return;
        }
        Logger.i(this.f39922i, "handleRecoveringEndedFailed | Reached max trials");
        this.f39923j = a.NOT_ALLOWED;
        a();
    }

    private void k() {
        a();
        this.f39923j = a.RECOVERED;
    }

    public boolean a(C3671q8.c cVar, C3671q8.b bVar) {
        Logger.i(this.f39922i, "shouldRecoverWebController: ");
        a aVar = this.f39923j;
        if (aVar == a.NOT_ALLOWED) {
            Logger.i(this.f39922i, "shouldRecoverWebController: false | recover is not allowed");
            return false;
        }
        if (cVar != C3671q8.c.Native) {
            Logger.i(this.f39922i, "shouldRecoverWebController: false | current controller type is: " + cVar);
            return false;
        }
        if (bVar == C3671q8.b.Loading || bVar == C3671q8.b.None) {
            Logger.i(this.f39922i, "shouldRecoverWebController: false | a Controller is currently loading");
            return false;
        }
        if (aVar == a.RECOVERED) {
            Logger.i(this.f39922i, "shouldRecoverWebController: false | already recovered");
            return false;
        }
        if (aVar == a.IN_RECOVERING) {
            Logger.i(this.f39922i, "shouldRecoverWebController: false | currently in recovering");
            return false;
        }
        if (this.f39915b == null || this.f39916c == null || this.f39917d == null) {
            Logger.i(this.f39922i, "shouldRecoverWebController: false | missing mandatory param");
            return false;
        }
        Logger.i(this.f39922i, "shouldRecoverWebController: true | allow recovering ");
        return true;
    }

    public Context b() {
        return this.f39915b;
    }

    public String c() {
        return this.f39914a;
    }

    public C3462e4 d() {
        return this.f39916c;
    }

    public int e() {
        return this.f39918e;
    }

    public W4 f() {
        return this.f39917d;
    }

    public C3497g5 g() {
        return this.f39919f;
    }

    public JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C3411b4.i.A0, m());
            jSONObject.put(C3411b4.i.B0, this.f39920g);
            jSONObject.put(C3411b4.i.C0, this.f39921h);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject;
    }

    public boolean l() {
        return this.f39923j == a.IN_RECOVERING;
    }

    public boolean m() {
        return this.f39923j == a.RECOVERED;
    }

    public void n() {
        a aVar = this.f39923j;
        a aVar2 = a.IN_RECOVERING;
        if (aVar != aVar2) {
            this.f39920g++;
            Logger.i(this.f39922i, "recoveringStarted - trial number " + this.f39920g);
            this.f39923j = aVar2;
        }
    }

    public void a() {
        this.f39915b = null;
        this.f39916c = null;
        this.f39917d = null;
        this.f39919f = null;
    }

    public void a(boolean z10) {
        if (this.f39923j != a.IN_RECOVERING) {
            return;
        }
        if (z10) {
            k();
        } else {
            j();
        }
    }
}
