package d4;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.helpshift.R$id;
import com.helpshift.R$layout;
import com.helpshift.core.HSContext;
import com.helpshift.log.HSLogger;
import com.helpshift.util.ApplicationUtil;
import com.helpshift.util.HSTimer;
import com.helpshift.util.SdkURLs;
import com.helpshift.util.Utils;
import com.helpshift.util.ViewUtil;
import com.helpshift.views.HSWebView;
import com.ironsource.D5;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class t extends Fragment implements z, s4.a, View.OnClickListener, u4.d, b4.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ValueCallback f54265l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private HSWebView f54267n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b4.a f54268o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LinearLayout f54269p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f54270q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f54271r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f54272s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private p f54273t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private z3.a f54274u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f54275v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f54277x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f54278y;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f54266m = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f54276w = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f54279z = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: d4.q
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            this.f54260a.u();
        }
    };

    class a extends t4.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f54280c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e4.e eVar, String str) {
            super(eVar);
            this.f54280c = str;
        }

        @Override // t4.c
        public void consume(Boolean bool) {
            t.this.r(this.f54280c);
        }
    }

    private void f(final String str, final ValueCallback valueCallback) {
        HSContext.getInstance().getHsThreadingService().runOnUIThread(new Runnable() { // from class: d4.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f54261a.s(str, valueCallback);
            }
        });
    }

    private void n() {
        Context context = getContext();
        if (context != null) {
            ApplicationUtil.cancelNotification(context);
        }
    }

    private String o(Long l10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("source", this.f54277x);
            jSONObject.put("time", l10.toString());
            return jSONObject.toString();
        } catch (Exception e10) {
            HSLogger.e("HSChatFragment", "Failed to calculate webchat.js loading time", e10);
            return "";
        }
    }

    private void p() {
        View view = getView();
        Context context = getContext();
        if (view == null || context == null) {
            return;
        }
        ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    private void q(View view) {
        this.f54270q = view.findViewById(R$id.f30906h);
        this.f54271r = view.findViewById(R$id.f30909k);
        this.f54272s = (TextView) view.findViewById(R$id.f30903e);
        this.f54269p = (LinearLayout) view.findViewById(R$id.f30912n);
        this.f54267n = (HSWebView) view.findViewById(R$id.f30911m);
        view.findViewById(R$id.f30910l).setOnClickListener(this);
        view.findViewById(R$id.f30907i).setOnClickListener(this);
        view.findViewById(R$id.f30908j).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(String str) {
        HSLogger.d("HSChatFragment", "Webview is launched");
        HSContext hSContext = HSContext.getInstance();
        p pVar = new p(hSContext.getUserManager(), hSContext.getHsThreadingService(), hSContext.getConfigManager(), hSContext.getChatResourceCacheManager(), hSContext.getGenericDataManager(), hSContext.getNativeToSdkxMigrator());
        this.f54273t = pVar;
        pVar.setUiEventsListener(this);
        b4.d dVar = new b4.d(this, hSContext.getHsThreadingService());
        b4.a aVar = new b4.a("chatWVClient", dVar);
        this.f54268o = aVar;
        aVar.setFilePathCallback(this.f54265l);
        this.f54267n.setWebChromeClient(this.f54268o);
        this.f54267n.setWebViewClient(new v(hSContext.getChatResourceCacheManager(), dVar, this.f54273t));
        this.f54267n.addJavascriptInterface(new u(hSContext.getHsEventProxy(), this.f54273t), "HSInterface");
        this.f54267n.loadDataWithBaseURL("https://localhost/", str, "text/html", D5.N, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(String str, ValueCallback valueCallback) {
        if (this.f54267n == null) {
            HSLogger.d("HSChatFragment", "error callWebchatApi, webview is null");
            return;
        }
        HSLogger.d("HSChatFragment", "Executing command: " + str);
        ViewUtil.callJavascriptCode(this.f54267n, str, valueCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(String str) {
        HSLogger.d("HSChatFragment", "Back press handle from webchat" + str);
        z3.a aVar = this.f54274u;
        if (aVar != null) {
            aVar.handleBackPress(Boolean.parseBoolean(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        if (this.f54267n == null) {
            return;
        }
        Rect rect = new Rect();
        this.f54267n.getWindowVisibleDisplayFrame(rect);
        int height = this.f54267n.getRootView().getHeight();
        boolean z10 = ((double) (height - rect.bottom)) > ((double) height) * 0.15d;
        if (z10 != this.f54276w) {
            sendKeyboardToggleEvent(z10);
        }
        this.f54276w = z10;
    }

    private void v(String str) {
        this.f54272s.setText(str);
        ViewUtil.setVisibility(this.f54272s, !str.trim().isEmpty());
    }

    private void w(String str) {
        v(str);
        p();
        ViewUtil.setVisibility(this.f54271r, true);
        ViewUtil.setVisibility(this.f54270q, false);
    }

    private void x() {
        ViewUtil.setVisibility(this.f54270q, true);
        ViewUtil.setVisibility(this.f54271r, false);
    }

    private void y() {
        ViewUtil.setVisibility(this.f54270q, false);
        ViewUtil.setVisibility(this.f54271r, false);
        ViewUtil.setVisibility(this.f54272s, false);
    }

    private void z() {
        HSContext hSContext = HSContext.getInstance();
        String webchatEmbeddedCodeString = hSContext.getJsGenerator().getWebchatEmbeddedCodeString(SdkURLs.f31279a, hSContext.getAssetStore().getAssetContent("helpshift/Webchat.js"), this.f54277x, hSContext.isIsWebchatOpenedFromHelpcenter());
        if (Utils.isEmpty(webchatEmbeddedCodeString)) {
            HSLogger.e("HSChatFragment", "Error in reading the source code from assets folder");
            onWebchatError("");
        } else {
            x();
            hSContext.getUserManager().delayForDataSync(new WeakReference<>(new a(hSContext.getHsThreadingService(), webchatEmbeddedCodeString)));
        }
    }

    @Override // b4.b
    public void addWebviewToCurrentUI(WebView webView) {
        this.f54269p.addView(webView);
    }

    public void handleBackPress() {
        f("Helpshift('backBtnPress');", new ValueCallback() { // from class: d4.s
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                this.f54264a.t((String) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.f54266m = true;
        HSLogger.d("HSChatFragment", "onActivityResult, request code: " + i10 + " , resultCode: " + i11);
        if (i10 == 0) {
            this.f54265l.onReceiveValue(null);
            return;
        }
        if (i10 != 1001) {
            super.onActivityResult(i10, i11, intent);
            return;
        }
        if (this.f54265l == null) {
            HSLogger.d("HSChatFragment", "filePathCallback is null, return");
            return;
        }
        if (intent == null) {
            HSLogger.d("HSChatFragment", "intent is null");
        }
        this.f54265l.onReceiveValue(ViewUtil.parseResultForFileFromWebView(intent, i11));
        this.f54265l = null;
        this.f54268o.setFilePathCallback(null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R$id.f30907i || id2 == R$id.f30910l) {
            onWebchatClosed();
        } else if (id2 == R$id.f30908j) {
            z();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        sendOrientationChangeEventToWebchat(configuration.orientation);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        HSLogger.d("HSChatFragment", "onCreateView() - " + hashCode());
        View viewInflate = layoutInflater.inflate(R$layout.f30918d, viewGroup, false);
        if (getArguments() != null) {
            this.f54277x = getArguments().getString("source");
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        super.onDestroy();
        HSLogger.d("HSChatFragment", "onDestroy() -" + hashCode());
        HSContext hSContext = HSContext.getInstance();
        hSContext.getUserManager().removeUserLifeCycleListener("HSChatFragment");
        p pVar = this.f54273t;
        if (pVar != null) {
            pVar.setUiEventsListener(null);
        }
        this.f54269p.removeView(this.f54267n);
        this.f54267n.destroyCustomWebview();
        this.f54267n = null;
        hSContext.getPersistentStorage().setLastRequestUnreadCountApiAccess(0L);
        hSContext.getUserManager().markAllPushMessagesAsRead();
    }

    @Override // u4.d
    public void onNetworkAvailable() {
        sendNetworkConfigurationChangeEvent(CustomTabsCallback.ONLINE_EXTRAS_KEY);
    }

    @Override // u4.d
    public void onNetworkUnavailable() {
        sendNetworkConfigurationChangeEvent("offline");
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        HSLogger.d("HSChatFragment", "onPause() -" + hashCode());
        FragmentActivity activity = getActivity();
        HSContext hSContext = HSContext.getInstance();
        if (activity != null && !activity.isChangingConfigurations()) {
            HSContext.getInstance().getConversationPoller().startPoller();
        }
        hSContext.getHsConnectivityManager().unregisterNetworkConnectivityListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        HSContext hSContext = HSContext.getInstance();
        HSLogger.d("HSChatFragment", "onResume() -" + hashCode());
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isChangingConfigurations()) {
            hSContext.getConversationPoller().stopPoller();
        }
        hSContext.getHsConnectivityManager().registerNetworkConnectivityListener(getContext(), this);
        if (hSContext.isWebchatUIOpen() && this.f54278y) {
            HSLogger.d("HSChatFragment", "Updating config with latest config in same webchat session");
            try {
                f("window.helpshiftConfig = JSON.parse(JSON.stringify(" + hSContext.getConfigManager().getWebchatConfigJs(hSContext.isIsWebchatOpenedFromHelpcenter(), this.f54277x) + "));Helpshift('updateClientConfigWithoutReload');", null);
            } catch (Exception e10) {
                HSLogger.e("HSChatFragment", "Failed to update webchat config with latest config ", e10);
            }
        }
        n();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        HSLogger.d("HSChatFragment", "onStart() -" + hashCode());
        sendLifecycleEventToWebchat(true);
        HSContext.getInstance().setWebchatUIIsOpen(true);
        this.f54267n.getViewTreeObserver().addOnGlobalLayoutListener(this.f54279z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        HSLogger.d("HSChatFragment", "onStop() - " + hashCode());
        if (this.f54266m) {
            sendLifecycleEventToWebchat(false);
        }
        HSContext.getInstance().setWebchatUIIsOpen(false);
        this.f54267n.getViewTreeObserver().removeOnGlobalLayoutListener(this.f54279z);
    }

    @Override // d4.z
    public void onUiConfigChange(String str) {
        z3.a aVar = this.f54274u;
        if (aVar != null) {
            aVar.changeStatusBarColor(str);
        }
    }

    @Override // d4.z
    public void onUserAuthenticationFailure() {
        HSLogger.e("HSChatFragment", "Received onUserAuthenticationFailure event");
        w("");
    }

    @Override // s4.a
    public void onUserDidLogin() {
        HSLogger.d("HSChatFragment", "user logged in. Updating Webchat config");
        updateWebchatConfig();
    }

    @Override // s4.a
    public void onUserDidLogout() {
        HSLogger.d("HSChatFragment", "user logged out. Updating Webchat config");
        updateWebchatConfig();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        HSLogger.d("HSChatFragment", "onViewCreated() - " + hashCode());
        HSContext.getInstance().getUserManager().addUserLifecycleListener("HSChatFragment", this);
        q(view);
        z();
    }

    @Override // d4.z
    public void onWebchatClosed() {
        HSLogger.d("HSChatFragment", "onWebchatClosed");
        z3.a aVar = this.f54274u;
        if (aVar != null) {
            aVar.closeWebchat();
        }
    }

    @Override // d4.z
    public void onWebchatError(String str) {
        HSLogger.e("HSChatFragment", "Received onWebchatError event with error message: " + str);
        w(str);
    }

    @Override // d4.z
    public void onWebchatLoaded() throws JSONException {
        HSLogger.d("HSChatFragment", "onWebchatLoaded");
        y();
        n();
        HSContext.getInstance().getUserManager().markAllMessagesAsRead();
        HSContext.getInstance().getUserManager().markAllPushMessagesAsRead();
        String migrationErrorLogs = HSContext.getInstance().getNativeToSdkxMigrator().getMigrationErrorLogs();
        if (Utils.isNotEmpty(migrationErrorLogs)) {
            f("Helpshift('sdkxMigrationLog', '" + migrationErrorLogs + "' ) ", null);
        }
        sendKeyboardToggleEvent(this.f54276w);
        sendOrientationChangeEventToWebchat(getResources().getConfiguration().orientation);
        sendNetworkConfigurationChangeEvent(HSContext.getInstance().getDevice().isOnline() ? CustomTabsCallback.ONLINE_EXTRAS_KEY : "offline");
        if (Utils.isNotEmpty(this.f54275v)) {
            sendTimeToLoadWebchatEvent(this.f54275v);
        }
    }

    @Override // b4.b
    public void openFileChooser(Intent intent, int i10) {
        this.f54266m = false;
        startActivityForResult(intent, i10);
    }

    @Override // d4.z
    public void requestConversationMetadata(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i10 = jSONObject.getInt("bclConfig");
            int i11 = jSONObject.getInt("dbglConfig");
            HSLogger.d("HSChatFragment", "Log limits: breadcrumb: " + i10 + ", debug logs: " + i11);
            f4.a configManager = HSContext.getInstance().getConfigManager();
            JSONArray breadCrumbs = configManager.getBreadCrumbs(i10);
            JSONArray debugLogs = configManager.getDebugLogs(i11);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("bcl", breadCrumbs);
            jSONObject2.put("dbgl", debugLogs);
            String string = jSONObject2.toString();
            HSLogger.d("HSChatFragment", "Sending log/crumb data to webchat: " + string);
            f("Helpshift('syncConversationMetadata',JSON.stringify(" + string + "));", null);
        } catch (Exception e10) {
            HSLogger.e("HSChatFragment", "Error with request conversation meta call", e10);
        }
    }

    @Override // b4.b
    public void sendIntentToSystemApp(Intent intent) {
        try {
            startActivity(intent);
        } catch (Exception e10) {
            HSLogger.e("HSChatFragment", "Error in opening a link in system app", e10);
        }
    }

    public void sendKeyboardToggleEvent(boolean z10) {
        f("Helpshift('onKeyboardToggle','" + (!z10 ? "close" : "open") + "');", null);
    }

    public void sendLifecycleEventToWebchat(boolean z10) {
        f("Helpshift('sdkxIsInForeground'," + z10 + ");", null);
    }

    public void sendNetworkConfigurationChangeEvent(String str) {
        f("Helpshift('onNetworkStatusChange','" + str + "');", null);
    }

    public void sendOrientationChangeEventToWebchat(int i10) {
        f("Helpshift('onOrientationChange','" + (i10 == 1 ? "portrait" : "landscape") + "');", null);
    }

    public void sendTimeToLoadWebchatEvent(String str) {
        f("Helpshift('nativeLoadTime','" + str + "');", null);
    }

    @Override // b4.b
    public void setAttachmentFilePathCallback(ValueCallback<Uri[]> valueCallback) {
        this.f54265l = valueCallback;
    }

    @Override // d4.z
    public void setHelpcenterData() {
        try {
            String additionalInfo = HSContext.getInstance().getConfigManager().getAdditionalInfo();
            if (Utils.isEmpty(additionalInfo)) {
                additionalInfo = JsonUtils.EMPTY_JSON;
            }
            f("Helpshift('setHelpcenterData',JSON.stringify(" + additionalInfo + "));", null);
            HSLogger.d("HSChatFragment", "Called setHelpcenterData function on webchat");
        } catch (Exception e10) {
            HSLogger.e("HSChatFragment", "Error with setHelpcenterData call", e10);
        }
    }

    public void setTransactionListener(z3.a aVar) {
        this.f54274u = aVar;
    }

    public void setWebchatSourceChanged(String str) {
        this.f54278y = true;
        HSLogger.d("HSChatFragment", "Webchat source changed to " + str + " from " + this.f54277x);
        this.f54277x = str;
    }

    public void updateWebchatConfig() {
        HSLogger.d("HSChatFragment", "Sending update helpshift config event to webchat");
        f("window.helpshiftConfig = JSON.parse(JSON.stringify(%config));Helpshift('updateHelpshiftConfig')".replace("%config", HSContext.getInstance().getConfigManager().getWebchatConfigJs(false, this.f54277x)), null);
    }

    @Override // d4.z
    public void webchatJsFileLoaded() {
        long jEndTimer = HSTimer.endTimer(this.f54277x);
        if (jEndTimer > 0) {
            this.f54275v = o(Long.valueOf(jEndTimer));
        }
        HSLogger.d("HSChatFragment", "Webchat.js Loaded, Stopping loading timer");
    }
}
