package d4;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.helpshift.log.HSLogger;
import com.helpshift.util.Utils;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e4.e f54252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f4.a f54253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.helpshift.user.s f54254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c4.d f54255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r4.b f54256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m4.d f54257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WeakReference f54258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f54259h = false;

    public p(com.helpshift.user.s sVar, e4.e eVar, f4.a aVar, c4.d dVar, r4.b bVar, m4.d dVar2) {
        this.f54252a = eVar;
        this.f54254c = sVar;
        this.f54253b = aVar;
        this.f54255d = dVar;
        this.f54256e = bVar;
        this.f54257f = dVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(String str) {
        z zVar = (z) this.f54258g.get();
        if (zVar != null) {
            zVar.onWebchatError(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(String str) {
        this.f54253b.saveUiConfigDataOfWebchat(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(String str) {
        this.f54256e.saveGenericSdkData(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(String str) {
        try {
            boolean zOptBoolean = new JSONObject(str).optBoolean("issueExists", false);
            this.f54254c.setShowChatIconInHelpcenter(zOptBoolean);
            if (zOptBoolean) {
                com.helpshift.user.s sVar = this.f54254c;
                sVar.removeUserFromErrorList(sVar.getHashForActiveUser());
            }
        } catch (Exception e10) {
            HSLogger.e("wbEvntHndlr", "error in getting the issue exist flag", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String string = jSONObject.getString(SDKConstants.PARAM_GAME_REQUESTS_ACTION_TYPE);
                HSLogger.d("wbEvntHndlr", "Received action type " + string);
                if ("authTokenUpdate".equalsIgnoreCase(string)) {
                    R(jSONObject);
                } else if ("refreshTokenExpired".equalsIgnoreCase(string)) {
                    this.f54254c.sessionExpiryLogoutWhenSDKIsOpen();
                }
            }
        } catch (Exception e10) {
            HSLogger.e("wbEvntHndlr", "Error in executing action updates from Webchat", e10);
        }
    }

    private void F() {
        this.f54252a.runOnUIThread(new Runnable() { // from class: d4.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f54233a.r();
            }
        });
    }

    private void G(final int i10) {
        Utils.executeWithDelay(new Runnable() { // from class: d4.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f54239a.s(i10);
            }
        }, 100L);
    }

    private void N(final String str) {
        this.f54252a.runSerial(new Runnable() { // from class: d4.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f54234a.B(str);
            }
        });
    }

    private void R(JSONObject jSONObject) throws JSONException {
        if (!(this.f54254c.getCurrentUser() instanceof com.helpshift.user.t)) {
            HSLogger.e("wbEvntHndlr", "Received tokens for non-identity user");
            return;
        }
        com.helpshift.user.t tVar = (com.helpshift.user.t) this.f54254c.getCurrentUser();
        String strOptString = jSONObject.optString(SDKConstants.PARAM_ACCESS_TOKEN, "");
        String strOptString2 = jSONObject.optString("refreshToken", "");
        long jOptLong = jSONObject.optLong("refreshTokenExpiry", 0L);
        tVar.setAccessToken(strOptString);
        tVar.setRefreshToken(strOptString2);
        tVar.setRefreshTokenExpiry(jOptLong);
        HSLogger.d("wbEvntHndlr", "Stored new tokens for user from WebChat: " + Utils.isEmpty(strOptString) + " " + Utils.isEmpty(strOptString2));
    }

    private void p() {
        this.f54252a.runSerial(new Runnable() { // from class: d4.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f54236a.q();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.f54255d.deleteAllCachedFiles();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        z zVar = (z) this.f54258g.get();
        if (zVar != null) {
            zVar.onWebchatLoaded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(int i10) {
        if (this.f54259h || i10 == 0) {
            F();
        } else {
            G(i10 - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() throws JSONException {
        this.f54254c.setPushTokenSynced(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        this.f54254c.removeAnonymousUser();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(String str) {
        this.f54253b.removeLocalStorageData(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(String str) {
        this.f54253b.setLocalStorageData(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(String str) {
        z zVar = (z) this.f54258g.get();
        if (zVar != null) {
            zVar.onUiConfigChange(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        z zVar = (z) this.f54258g.get();
        if (zVar != null) {
            zVar.onUserAuthenticationFailure();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        z zVar = (z) this.f54258g.get();
        if (zVar != null) {
            zVar.onWebchatClosed();
        }
    }

    void H(final String str) {
        N(str);
        this.f54252a.runOnUIThread(new Runnable() { // from class: d4.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f54244a.x(str);
            }
        });
    }

    void I() {
        p();
        this.f54252a.runOnUIThread(new Runnable() { // from class: d4.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f54251a.y();
            }
        });
    }

    void J() {
        this.f54252a.runOnUIThread(new Runnable() { // from class: d4.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f54228a.z();
            }
        });
    }

    void K(final String str) {
        p();
        this.f54252a.runOnUIThread(new Runnable() { // from class: d4.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f54248a.A(str);
            }
        });
    }

    void L() {
        HSLogger.d("wbEvntHndlr", "onWebchatLoaded received in EventsHandler. isPageCommitVisible: " + this.f54259h);
        if (this.f54259h) {
            F();
        } else {
            G(20);
        }
    }

    void M(String str) {
        z zVar = (z) this.f54258g.get();
        if (zVar != null) {
            zVar.requestConversationMetadata(str);
        }
    }

    void O(final String str) {
        this.f54252a.runSerial(new Runnable() { // from class: d4.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f54229a.C(str);
            }
        });
    }

    void P(final String str) {
        this.f54252a.runSerial(new Runnable() { // from class: d4.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f54246a.D(str);
            }
        });
    }

    void Q(String str) {
        try {
            this.f54254c.setShouldPollFlag(new JSONObject(str).optBoolean("shouldPoll", false));
        } catch (Exception e10) {
            HSLogger.e("wbEvntHndlr", "Error getting polling status", e10);
        }
    }

    void S(final String str) {
        this.f54252a.runSerial(new Runnable() { // from class: d4.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f54231a.E(str);
            }
        });
    }

    void T() {
        z zVar = (z) this.f54258g.get();
        if (zVar != null) {
            zVar.webchatJsFileLoaded();
        }
    }

    public void getHelpcenterData() {
        z zVar = (z) this.f54258g.get();
        if (zVar != null) {
            zVar.setHelpcenterData();
        }
    }

    public void onReceivePushTokenSyncRequestData(String str) {
        this.f54252a.runSerial(new Runnable() { // from class: d4.i
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.f54241a.t();
            }
        });
    }

    public void onRemoveAnonymousUser() {
        this.f54252a.runSerial(new Runnable() { // from class: d4.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f54250a.u();
            }
        });
    }

    public void onRemoveLocalStorage(final String str) {
        this.f54252a.runSerial(new Runnable() { // from class: d4.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f54237a.v(str);
            }
        });
    }

    public void onSetLocalStorage(final String str) {
        this.f54252a.runSerial(new Runnable() { // from class: d4.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f54242a.w(str);
            }
        });
    }

    public void onWCPageCommitVisible() {
        this.f54259h = true;
    }

    public void sdkxMigrationLogSynced(boolean z10) {
        this.f54257f.setErrorLogsSyncedWithWebchat(z10);
    }

    public void setUiEventsListener(z zVar) {
        this.f54258g = new WeakReference(zVar);
    }
}
