package d4;

import android.webkit.JavascriptInterface;
import com.helpshift.log.HSLogger;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import com.tapjoy.TJAdUnitConstants;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f54282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f54284c;

    public u(y yVar, p pVar) {
        this.f54282a = yVar;
        this.f54284c = pVar;
    }

    @JavascriptInterface
    public void getHelpcenterData() {
        HSLogger.d("ChatNativeBridge", "Received event to get Aditional info of HC  from WC from webview.");
        this.f54284c.getHelpcenterData();
    }

    @JavascriptInterface
    public void onRemoveAnonymousUser() {
        this.f54284c.onRemoveAnonymousUser();
    }

    @JavascriptInterface
    public void onUIConfigChange(String str) {
        this.f54284c.H(str);
    }

    @JavascriptInterface
    public void onWebSdkConfigLoad() {
        HSLogger.d("ChatNativeBridge", "Received event when web sdk config loaded");
        if (this.f54283b) {
            return;
        }
        this.f54283b = true;
        this.f54284c.L();
    }

    @JavascriptInterface
    public void onWebchatError(String str) {
        HSLogger.e("ChatNativeBridge", "Received error from webchat, error data: " + str);
        try {
            this.f54284c.K(new JSONObject(str).optString("errorMessage", ""));
        } catch (JSONException e10) {
            HSLogger.e("ChatNativeBridge", "Failed to parse error data", e10);
            this.f54284c.K("");
        }
    }

    @JavascriptInterface
    public void removeLocalStorage(String str) {
        HSLogger.d("ChatNativeBridge", "Received event to remove data from local store from webview.");
        this.f54284c.onRemoveLocalStorage(str);
    }

    @JavascriptInterface
    public void requestConversationMetadata(String str) {
        this.f54284c.M(str);
    }

    @JavascriptInterface
    public void sdkxMigrationLogSynced(boolean z10) {
        this.f54284c.sdkxMigrationLogSynced(z10);
    }

    @JavascriptInterface
    public void sendEvent(String str) {
        HSLogger.d("ChatNativeBridge", "Received event from webview.");
        if (this.f54282a == null || Utils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.f54282a.sendEvent(next, JsonUtils.jsonStringToMap(jSONObject.optString(next, "")));
            }
        } catch (Exception e10) {
            HSLogger.e("ChatNativeBridge", "Error in sending public event", e10);
        }
    }

    @JavascriptInterface
    public void sendPushTokenSyncRequestData(String str) {
        this.f54284c.onReceivePushTokenSyncRequestData(str);
    }

    @JavascriptInterface
    public void sendUserAuthFailureEvent(String str) {
        if (this.f54282a == null || Utils.isEmpty(str)) {
            return;
        }
        String str2 = "Authentication Failure";
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("message")) {
                String string = jSONObject.getString("message");
                if (!Utils.isEmpty(string.trim())) {
                    str2 = string;
                }
            }
        } catch (Exception unused) {
            HSLogger.e("ChatNativeBridge", "Error in reading auth failure event ");
        }
        this.f54284c.I();
        this.f54282a.sendAuthFailureEvent(str2);
    }

    @JavascriptInterface
    public void setGenericSdkData(String str) {
        this.f54284c.O(str);
    }

    @JavascriptInterface
    public void setIssueExistsFlag(String str) {
        HSLogger.d("ChatNativeBridge", "Received event to set the issue exist as -" + str);
        this.f54284c.P(str);
    }

    @JavascriptInterface
    public void setLocalStorage(String str) {
        HSLogger.d("ChatNativeBridge", "Received event to set data in local store from webview.");
        this.f54284c.onSetLocalStorage(str);
    }

    @JavascriptInterface
    public void setPollingStatus(String str) {
        this.f54284c.Q(str);
    }

    @JavascriptInterface
    public void wcActionSync(String str) {
        this.f54284c.S(str);
    }

    @JavascriptInterface
    public void webchatJsFileLoaded() {
        this.f54284c.T();
    }

    @JavascriptInterface
    public void widgetToggle(String str) {
        HSLogger.d("ChatNativeBridge", "webchat widget toggle: " + str);
        if (Utils.isEmpty(str) || !this.f54283b) {
            return;
        }
        try {
            if (new JSONObject(str).optBoolean(TJAdUnitConstants.String.VISIBLE, false)) {
                this.f54284c.L();
            } else {
                this.f54284c.J();
            }
        } catch (Exception e10) {
            HSLogger.e("ChatNativeBridge", "Error in closing the webchat", e10);
        }
    }
}
