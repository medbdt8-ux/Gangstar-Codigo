package com.helpshift.faq;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import b4.b;
import c4.d;
import com.helpshift.R$drawable;
import com.helpshift.R$id;
import com.helpshift.R$layout;
import com.helpshift.activities.HSMainActivity;
import com.helpshift.core.HSContext;
import com.helpshift.log.HSLogger;
import com.helpshift.notification.t;
import com.helpshift.user.s;
import com.helpshift.util.SdkURLs;
import com.helpshift.util.Utils;
import com.helpshift.util.ValuePair;
import com.helpshift.util.ViewUtil;
import com.helpshift.views.HSWebView;
import com.ironsource.D5;
import e4.e;
import i4.l;
import i4.n;
import i4.o;
import i4.p;
import java.lang.ref.WeakReference;
import t4.c;

/* JADX INFO: loaded from: classes7.dex */
public class HSHelpcenterFragment extends Fragment implements p, t, View.OnClickListener, b, s4.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private HSWebView f30978l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f30979m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ImageView f30980n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f30981o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LinearLayout f30982p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b4.a f30983q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueCallback f30984r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private z3.a f30985s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private l f30986t;

    class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f30987c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e eVar, String str) {
            super(eVar);
            this.f30987c = str;
        }

        @Override // t4.c
        public void consume(Boolean bool) {
            HSHelpcenterFragment.this.g(this.f30987c);
        }
    }

    private ValuePair d(Bundle bundle) {
        String string;
        String string2 = bundle.getString("HELPCENTER_MODE");
        string2.hashCode();
        String string3 = "";
        if (string2.equals("FAQ_SECTION")) {
            string = bundle.getString("FAQ_SECTION_ID");
        } else if (string2.equals("SINGLE_FAQ")) {
            string3 = bundle.getString("SINGLE_FAQ_PUBLISH_ID");
            string = "";
        } else {
            string = "";
        }
        return new ValuePair(string3, string);
    }

    private String e(Bundle bundle) {
        HSContext hSContext = HSContext.getInstance();
        ValuePair valuePairD = d(bundle);
        String string = bundle.getString("source");
        return hSContext.getJsGenerator().getHelpcenterEmbeddedCodeString(SdkURLs.f31282d, hSContext.getAssetStore().getAssetContent("helpshift/Helpcenter.js"), (String) valuePairD.f31284a, (String) valuePairD.f31285b, n(), string);
    }

    private void f(View view) {
        this.f30978l = (HSWebView) view.findViewById(R$id.f30905g);
        this.f30979m = view.findViewById(R$id.f30906h);
        this.f30980n = (ImageView) view.findViewById(R$id.f30902d);
        ((ImageView) view.findViewById(R$id.f30900b)).setVisibility(8);
        this.f30981o = view.findViewById(R$id.f30909k);
        this.f30982p = (LinearLayout) view.findViewById(R$id.f30904f);
        view.findViewById(R$id.f30910l).setOnClickListener(this);
        view.findViewById(R$id.f30907i).setOnClickListener(this);
        view.findViewById(R$id.f30908j).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(String str) {
        HSLogger.d("HelpCenter", "Webview is launched");
        HSContext hSContext = HSContext.getInstance();
        d helpcenterResourceCacheManager = hSContext.getHelpcenterResourceCacheManager();
        l lVar = new l(hSContext.getUserManager(), hSContext.getConfigManager(), hSContext.getHsThreadingService(), helpcenterResourceCacheManager);
        this.f30986t = lVar;
        lVar.setHelpcenterUiCallback(this);
        b4.a aVar = new b4.a("HCWVClient", new b4.d(this, hSContext.getHsThreadingService()));
        this.f30983q = aVar;
        aVar.setFilePathCallback(this.f30984r);
        this.f30978l.setWebChromeClient(this.f30983q);
        this.f30978l.setWebViewClient(new n(helpcenterResourceCacheManager, this.f30986t));
        this.f30978l.addJavascriptInterface(new o(this.f30986t), "HCInterface");
        this.f30978l.loadDataWithBaseURL("https://localhost/", str, "text/html", D5.N, null);
    }

    private boolean n() {
        FragmentActivity activity = getActivity();
        if (activity instanceof HSMainActivity) {
            return ((HSMainActivity) activity).isWebchatFragmentInStack();
        }
        return false;
    }

    public static HSHelpcenterFragment newInstance(Bundle bundle) {
        HSHelpcenterFragment hSHelpcenterFragment = new HSHelpcenterFragment();
        hSHelpcenterFragment.setArguments(bundle);
        return hSHelpcenterFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(String str) {
        if (this.f30978l == null) {
            HSLogger.d("HelpCenter", "error callHelpcenterApi, webview is null");
            return;
        }
        HSLogger.d("HelpCenter", "Executing command: " + str);
        ViewUtil.callJavascriptCode(this.f30978l, str, null);
    }

    private void p() {
        if (HSContext.getInstance().getDevice().isOnline()) {
            this.f30980n.setImageResource(R$drawable.f30897b);
        } else {
            this.f30980n.setImageResource(R$drawable.f30898c);
        }
        ViewUtil.setVisibility(this.f30981o, true);
        ViewUtil.setVisibility(this.f30979m, false);
    }

    private void q() {
        ViewUtil.setVisibility(this.f30979m, false);
        ViewUtil.setVisibility(this.f30981o, false);
    }

    private void r() {
        ViewUtil.setVisibility(this.f30979m, true);
        ViewUtil.setVisibility(this.f30981o, false);
    }

    private void s(Bundle bundle) {
        if (bundle == null) {
            HSLogger.e("HelpCenter", "Bundle received in Helpcenter fragment is null.");
            onHelpcenterError();
            return;
        }
        String strE = e(bundle);
        if (Utils.isEmpty(strE)) {
            HSLogger.e("HelpCenter", "Error in reading the source code from assets folder.");
            onHelpcenterError();
        } else {
            r();
            HSContext hSContext = HSContext.getInstance();
            hSContext.getUserManager().delayForDataSync(new WeakReference<>(new a(hSContext.getHsThreadingService(), strE)));
        }
    }

    private void t() {
        HSLogger.d("HelpCenter", "Sending update helpshift config event to helpcenter");
        Bundle arguments = getArguments();
        callHelpcenterApi("Helpcenter( JSON.stringify({ \"eventType\": \"updateHelpshiftConfig\", \"config\": %helpshiftConfig }));".replace("%helpshiftConfig", HSContext.getInstance().getConfigManager().getHelpcenterConfigJs("", "", n(), arguments != null ? arguments.getString("source", "") : "api")));
    }

    @Override // b4.b
    public void addWebviewToCurrentUI(WebView webView) {
        this.f30982p.addView(webView);
    }

    public void callHelpcenterApi(final String str) {
        HSContext.getInstance().getHsThreadingService().runOnUIThread(new Runnable() { // from class: i4.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f55269a.o(str);
            }
        });
    }

    public boolean canHelpCenterNavigateBack() {
        if (this.f30981o.getVisibility() == 0 || this.f30979m.getVisibility() == 0) {
            return false;
        }
        return canHelpcenterWebviewGoBack();
    }

    public boolean canHelpcenterWebviewGoBack() {
        return this.f30978l.canGoBack();
    }

    @Override // i4.p
    public void closeHelpcenter() {
        z3.a aVar = this.f30985s;
        if (aVar != null) {
            aVar.closeHelpcenter();
        }
    }

    @Override // i4.p
    public void getWebchatData() {
        setWebChatLocalStorageData();
    }

    public void helpcenterWebviewGoBack() {
        callHelpcenterApi("Helpcenter( JSON.stringify({ \"eventType\": \"backBtnClick\", \"config\": {} }));");
        this.f30978l.goBack();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        HSLogger.d("HelpCenter", "onActivityResult, request code: " + i10 + " , resultCode: " + i11);
        if (i10 == 0) {
            this.f30984r.onReceiveValue(null);
            return;
        }
        if (i10 != 1001) {
            super.onActivityResult(i10, i11, intent);
            return;
        }
        if (this.f30984r == null) {
            HSLogger.d("HelpCenter", "filePathCallback is null, return");
            return;
        }
        if (intent == null) {
            HSLogger.d("HelpCenter", "intent is null");
        }
        this.f30984r.onReceiveValue(ViewUtil.parseResultForFileFromWebView(intent, i11));
        this.f30984r = null;
        this.f30983q.setFilePathCallback(null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R$id.f30907i || id2 == R$id.f30910l) {
            closeHelpcenter();
        } else if (id2 == R$id.f30908j) {
            r();
            this.f30978l.reload();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        HSLogger.d("HelpCenter", "onCreateView - " + hashCode());
        return layoutInflater.inflate(R$layout.f30917c, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        HSLogger.d("HelpCenter", "onDestroy - " + hashCode());
        HSContext hSContext = HSContext.getInstance();
        hSContext.getNotificationManager().setNotificationReceivedCallback(null);
        hSContext.getUserManager().removeUserLifeCycleListener("HelpCenter");
        l lVar = this.f30986t;
        if (lVar != null) {
            lVar.setHelpcenterUiCallback(null);
        }
        hSContext.setIsWebchatOpenedFromHelpcenter(false);
        this.f30982p.removeView(this.f30978l);
        this.f30978l.destroyCustomWebview();
        this.f30978l = null;
    }

    @Override // i4.p
    public void onHelpcenterError() {
        p();
    }

    @Override // i4.p
    public void onHelpcenterLoaded() {
        q();
    }

    @Override // com.helpshift.notification.t
    public void onNotificationReceived() {
        s userManager = HSContext.getInstance().getUserManager();
        int unreadNotificationCount = userManager.getUnreadNotificationCount();
        int pushUnreadNotificationCount = userManager.getPushUnreadNotificationCount();
        if (unreadNotificationCount > 0 || pushUnreadNotificationCount > 0) {
            callHelpcenterApi("Helpcenter(JSON.stringify({ \"eventType\": \"showNotifBadge\", \"config\": { \"notifCount\": %count } }));".replace("%count", String.valueOf(Math.max(unreadNotificationCount, pushUnreadNotificationCount))));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        HSLogger.d("HelpCenter", "onStart - " + hashCode());
        HSContext.getInstance().getNotificationManager().setNotificationReceivedCallback(this);
        sendLifecycleEventToHelpCenter(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        sendLifecycleEventToHelpCenter(false);
    }

    @Override // s4.a
    public void onUserDidLogin() {
        HSLogger.d("HelpCenter", "user logged in. Updating HC config");
        t();
    }

    @Override // s4.a
    public void onUserDidLogout() {
        HSLogger.d("HelpCenter", "user logged out. Updating HC config");
        t();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        HSLogger.d("HelpCenter", "onViewCreated - " + hashCode());
        Bundle arguments = getArguments();
        HSContext.getInstance().getUserManager().addUserLifecycleListener("HelpCenter", this);
        f(view);
        s(arguments);
    }

    @Override // b4.b
    public void openFileChooser(Intent intent, int i10) {
        startActivityForResult(intent, i10);
    }

    @Override // i4.p
    public void openWebchat() {
        if (this.f30985s != null) {
            HSContext.getInstance().setIsWebchatOpenedFromHelpcenter(true);
            this.f30985s.openWebchat();
        }
    }

    public void reloadIframe(Bundle bundle) {
        ValuePair valuePairD = d(bundle);
        callHelpcenterApi("Helpcenter( JSON.stringify({ \"eventType\": \"reloadHelpcenter\", \"config\": %helpshiftConfig }));".replace("%helpshiftConfig", HSContext.getInstance().getConfigManager().getHelpcenterConfigJs((String) valuePairD.f31284a, (String) valuePairD.f31285b, n(), bundle.getString("source"))));
    }

    @Override // b4.b
    public void sendIntentToSystemApp(Intent intent) {
        try {
            startActivity(intent);
        } catch (Exception e10) {
            HSLogger.e("HelpCenter", "Unable to resolve the activity for this intent", e10);
        }
    }

    public void sendLifecycleEventToHelpCenter(boolean z10) {
        if (this.f30979m.getVisibility() != 0) {
            callHelpcenterApi("Helpcenter( JSON.stringify({ \"eventType\": \"sdkxIsInForeground\", \"config\": %foreground }));".replace("%foreground", "" + z10));
        }
    }

    @Override // b4.b
    public void setAttachmentFilePathCallback(ValueCallback<Uri[]> valueCallback) {
        this.f30984r = valueCallback;
    }

    public void setFragmentTransactionListener(z3.a aVar) {
        this.f30985s = aVar;
    }

    @Override // i4.p
    public void setNativeUiColors(String str) {
        z3.a aVar = this.f30985s;
        if (aVar != null) {
            aVar.changeStatusBarColor(str);
        }
    }

    public void setWebChatLocalStorageData() {
        callHelpcenterApi("Helpcenter( JSON.stringify({ \"eventType\": \"setWebchatData\", \"config\": %data }));".replace("%data", HSContext.getInstance().getConfigManager().getLocalStorageData()));
    }

    @Override // i4.p
    public void showNotificationBadgeOnHCLoad() {
        onNotificationReceived();
    }
}
