package i4;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.helpshift.log.HSLogger;
import com.helpshift.user.s;
import com.helpshift.user.t;
import com.helpshift.util.Utils;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference f55262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f4.a f55263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e4.e f55264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c4.d f55265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f55266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f55267f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f55268g = "";

    public l(s sVar, f4.a aVar, e4.e eVar, c4.d dVar) {
        this.f55263b = aVar;
        this.f55264c = eVar;
        this.f55265d = dVar;
        this.f55266e = sVar;
    }

    private void l() {
        this.f55264c.runSerial(new Runnable() { // from class: i4.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f55247a.n();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        p pVar = (p) this.f55262a.get();
        if (pVar != null) {
            pVar.closeHelpcenter();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.f55265d.deleteAllCachedFiles();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        p pVar = (p) this.f55262a.get();
        if (pVar != null) {
            pVar.getWebchatData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String string = jSONObject.getString(SDKConstants.PARAM_GAME_REQUESTS_ACTION_TYPE);
                HSLogger.d("HSHelpcenterEventsHandler", "Received action type " + string);
                if ("clearUserTrail".equalsIgnoreCase(string)) {
                    this.f55263b.clearUserTrail();
                } else if ("authTokenUpdate".equalsIgnoreCase(string)) {
                    z(jSONObject);
                } else if ("refreshTokenExpired".equalsIgnoreCase(string)) {
                    this.f55266e.sessionExpiryLogoutWhenSDKIsOpen();
                }
            }
        } catch (Exception e10) {
            HSLogger.e("HSHelpcenterEventsHandler", "Error in executing action updates from Helpcenter.", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(int i10) {
        if (this.f55267f || i10 == 0) {
            y(this.f55268g);
        } else {
            x(i10 - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(String str) {
        p pVar = (p) this.f55262a.get();
        if (pVar != null) {
            pVar.onHelpcenterLoaded();
            pVar.setNativeUiColors(str);
            pVar.showNotificationBadgeOnHCLoad();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(String str) {
        this.f55263b.saveUiConfigDataOfHelpcenter(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        p pVar = (p) this.f55262a.get();
        if (pVar != null) {
            pVar.onHelpcenterError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(String str) {
        this.f55263b.removeAdditionalHelpcenterData(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(String str) {
        this.f55263b.setAdditionalHelpcenterData(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        p pVar = (p) this.f55262a.get();
        if (pVar != null) {
            pVar.openWebchat();
        }
    }

    private void x(final int i10) {
        Utils.executeWithDelay(new Runnable() { // from class: i4.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f55256a.q(i10);
            }
        }, 100L);
    }

    private void y(final String str) {
        this.f55264c.runOnUIThread(new Runnable() { // from class: i4.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f55250a.r(str);
            }
        });
        this.f55264c.runSerial(new Runnable() { // from class: i4.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f55252a.s(str);
            }
        });
    }

    private void z(JSONObject jSONObject) throws JSONException {
        if (!(this.f55266e.getCurrentUser() instanceof t)) {
            HSLogger.e("HSHelpcenterEventsHandler", "Received tokens for non-identity user");
            return;
        }
        t tVar = (t) this.f55266e.getCurrentUser();
        String strOptString = jSONObject.optString(SDKConstants.PARAM_ACCESS_TOKEN, "");
        String strOptString2 = jSONObject.optString("refreshToken", "");
        long jOptLong = jSONObject.optLong("refreshTokenExpiry", 0L);
        tVar.setAccessToken(strOptString);
        tVar.setRefreshToken(strOptString2);
        tVar.setRefreshTokenExpiry(jOptLong);
        HSLogger.d("HSHelpcenterEventsHandler", "Stored new tokens for user from HC: " + Utils.isEmpty(strOptString) + Utils.isEmpty(strOptString2));
    }

    public void closeHelpcenter() {
        this.f55264c.runOnUIThread(new Runnable() { // from class: i4.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f55248a.m();
            }
        });
    }

    public void getWebchatData() {
        this.f55264c.runSerial(new Runnable() { // from class: i4.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f55261a.o();
            }
        });
    }

    public void hcActionSync(final String str) {
        this.f55264c.runSerial(new Runnable() { // from class: i4.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f55254a.p(str);
            }
        });
    }

    public void onHCPageCommitVisible() {
        this.f55267f = true;
    }

    public void onHelpcenterError() {
        l();
        this.f55264c.runOnUIThread(new Runnable() { // from class: i4.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f55258a.t();
            }
        });
    }

    public void onHelpcenterLoaded(String str) {
        HSLogger.d("HSHelpcenterEventsHandler", "onHelpcenterLoaded received in EventsHandler. isPageCommitVisible: " + this.f55267f);
        this.f55268g = str;
        if (this.f55267f) {
            y(str);
        } else {
            x(20);
        }
    }

    public void onRemoveAdditionalHelpcenterData(final String str) {
        this.f55264c.runSerial(new Runnable() { // from class: i4.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f55245a.u(str);
            }
        });
    }

    public void onSetAdditionalHelpcenterData(final String str) {
        this.f55264c.runSerial(new Runnable() { // from class: i4.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f55259a.v(str);
            }
        });
    }

    public void openWebchat() {
        this.f55264c.runOnUIThread(new Runnable() { // from class: i4.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f55249a.w();
            }
        });
    }

    public void setHelpcenterUiCallback(p pVar) {
        this.f55262a = new WeakReference(pVar);
    }
}
