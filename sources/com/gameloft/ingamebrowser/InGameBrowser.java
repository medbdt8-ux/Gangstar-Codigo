package com.gameloft.ingamebrowser;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.Display;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsoluteLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.graphics.Insets;
import androidx.core.net.MailTo;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.work.WorkRequest;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.security.CertificateUtil;
import com.gameloft.ingamebrowser.a;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class InGameBrowser extends AppCompatActivity implements View.OnTouchListener {
    public static int languageIndex = 0;
    private static String lastRewardContent = "";
    private static InGameBrowser s_instance = null;
    private static boolean showCustomUrlWithPost = true;
    private ImageButton mBackButton;
    private ImageButton mForwardButton;
    private ImageButton mReloadButton;
    private static AtomicBoolean isInUse = new AtomicBoolean(false);
    private static boolean minimalUI = false;
    private static Orientation orientation = Orientation.GAME;
    private static int unreadNewsNumber = -1;
    private static int _lastUnreadNewsIndex = -1;
    private static UnreadNewsChangedCallback s_callback = null;
    private static InGameBrowserModalListener m_modalListener = null;
    private static boolean m_isInModalMode = false;
    private static boolean m_didRespond = false;
    private static String m_exitURL = null;
    private static String m_modalErrorText = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    private static Message m_modalWebViewTransportNavigator = null;
    private static String m_onModalWebviewLoad = null;
    private WebView mWebView = null;
    private RelativeLayout mView = null;
    private ImageButton mCloseButton = null;
    private RelativeLayout mVideoViewContainer = null;
    private View mVideoView = null;
    private WebChromeClient.CustomViewCallback mVideoViewClosedCallback = null;
    private AbsoluteLayout overlay = null;
    private ImageView cursor = null;
    private InputDevice m_SelectedInputDevice = null;
    private float dpadX = 0.0f;
    private float dpadY = 0.0f;
    private float leftJoystickX = 0.0f;
    private float leftJoystickY = 0.0f;
    private float rightJoystickX = 0.0f;
    private float rightJoystickY = 0.0f;
    private boolean mIsRunning = false;
    private int SCR_W = 0;
    private int SCR_H = 0;
    private boolean isKeyBoardShown = false;
    private ProgressDialog progress_loading = null;

    public interface InGameBrowserModalListener {
        void ModalResponse(String str, String str2);
    }

    public interface UnreadNewsChangedCallback {
        void onUnreadNewsChanged(int i10);
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InGameBrowser.s_instance.exit();
            } catch (Exception unused) {
            }
        }
    }

    class b implements OnApplyWindowInsetsListener {
        b() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            try {
                Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
                view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
                return WindowInsetsCompat.CONSUMED;
            } catch (Exception unused) {
                return windowInsetsCompat;
            }
        }
    }

    class c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f20404a;

        c(View view) {
            this.f20404a = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect rect = new Rect();
            this.f20404a.getWindowVisibleDisplayFrame(rect);
            int i10 = rect.bottom - rect.top;
            int height = this.f20404a.getHeight();
            if (height == 0) {
                Utils.Log("[onGlobalLayout] View Height: 0", new Object[0]);
            } else if (((double) i10) / ((double) height) <= 0.8d) {
                InGameBrowser.this.isKeyBoardShown = true;
                InGameBrowser.this.cursor.setVisibility(4);
                return;
            }
            InGameBrowser.this.isKeyBoardShown = false;
            InGameBrowser.this.cursor.setVisibility(0);
        }
    }

    class d extends Thread {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InGameBrowser.this.overlay != null) {
                    try {
                        InGameBrowser.this.overlay.setVisibility(InGameBrowser.this.m_SelectedInputDevice != null ? 0 : 8);
                    } catch (Exception unused) {
                    }
                }
            }
        }

        d() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (InGameBrowser.this.mIsRunning) {
                InGameBrowser inGameBrowser = InGameBrowser.this;
                inGameBrowser.m_SelectedInputDevice = inGameBrowser.findBySource(InputDeviceCompat.SOURCE_JOYSTICK);
                InGameBrowser.this.runOnUiThread(new a());
                try {
                    Thread.sleep(WorkRequest.MIN_BACKOFF_MILLIS);
                } catch (Exception unused) {
                }
            }
        }
    }

    class e extends Thread {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (InGameBrowser.this.cursor != null) {
                    float x10 = InGameBrowser.this.cursor.getX() + ((InGameBrowser.this.leftJoystickX + InGameBrowser.this.rightJoystickX) * 10.0f);
                    float y10 = InGameBrowser.this.cursor.getY() + ((InGameBrowser.this.leftJoystickY + InGameBrowser.this.rightJoystickY) * 10.0f);
                    InGameBrowser.this.cursor.setX(x10);
                    InGameBrowser.this.cursor.setY(y10);
                    if (x10 > InGameBrowser.this.SCR_W - (InGameBrowser.this.cursor.getWidth() / 2)) {
                        InGameBrowser.this.cursor.setX(InGameBrowser.this.SCR_W - (InGameBrowser.this.cursor.getWidth() / 2));
                    }
                    if (x10 < 0 - (InGameBrowser.this.cursor.getWidth() / 2)) {
                        InGameBrowser.this.cursor.setX(0 - (InGameBrowser.this.cursor.getWidth() / 2));
                    }
                    if (y10 > InGameBrowser.this.SCR_H - (InGameBrowser.this.cursor.getHeight() / 2)) {
                        InGameBrowser.this.cursor.setY(InGameBrowser.this.SCR_H - (InGameBrowser.this.cursor.getHeight() / 2));
                    }
                    if (y10 < 0 - (InGameBrowser.this.cursor.getHeight() / 2)) {
                        InGameBrowser.this.cursor.setY(0 - (InGameBrowser.this.cursor.getHeight() / 2));
                    }
                }
            }
        }

        e() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (InGameBrowser.this.mIsRunning) {
                if (Math.abs(InGameBrowser.this.leftJoystickX) >= 0.3d || Math.abs(InGameBrowser.this.leftJoystickY) >= 0.3d || Math.abs(InGameBrowser.this.rightJoystickX) >= 0.3d || Math.abs(InGameBrowser.this.rightJoystickY) >= 0.3d) {
                    InGameBrowser.this.runOnUiThread(new a());
                }
                try {
                    Thread.sleep(30L);
                } catch (Exception unused) {
                }
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20410a;

        f(String str) {
            this.f20410a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InGameBrowser.this.hideProgress();
                InGameBrowser inGameBrowser = InGameBrowser.this;
                inGameBrowser.progress_loading = ProgressDialog.show(inGameBrowser, null, this.f20410a);
                InGameBrowser.this.progress_loading.setCancelable(true);
            } catch (Exception unused) {
            }
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (InGameBrowser.this.progress_loading != null) {
                    InGameBrowser.this.progress_loading.dismiss();
                }
                InGameBrowser.this.progress_loading = null;
            } catch (Exception unused) {
            }
        }
    }

    static /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20413a;

        static {
            int[] iArr = new int[Orientation.values().length];
            f20413a = iArr;
            try {
                iArr[Orientation.LANDSCAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20413a[Orientation.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    class i extends WebChromeClient {
        i() {
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            try {
                InGameBrowser.this.mVideoViewContainer.setBackgroundColor(0);
                InGameBrowser.this.mVideoViewClosedCallback = null;
                if (InGameBrowser.this.mVideoView != null) {
                    InGameBrowser.this.mVideoViewContainer.removeView(InGameBrowser.this.mVideoView);
                }
                InGameBrowser.this.mVideoView = null;
            } catch (Exception unused) {
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            try {
                InGameBrowser.this.mVideoView = view;
                InGameBrowser.this.mVideoViewClosedCallback = customViewCallback;
                InGameBrowser.this.mVideoViewContainer.addView(InGameBrowser.this.mVideoView, -1, -1);
                InGameBrowser.this.mVideoViewContainer.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            } catch (Exception unused) {
            }
        }
    }

    class k extends WebView {
        public k(Context context) {
            super(context);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0028  */
        @Override // android.view.ViewGroup, android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean dispatchKeyEventPreIme(android.view.KeyEvent r3) {
            /*
                r2 = this;
                int r0 = r3.getKeyCode()
                r1 = 96
                if (r0 == r1) goto L28
                r1 = 97
                if (r0 == r1) goto L28
                r1 = 99
                if (r0 == r1) goto L28
                r1 = 100
                if (r0 == r1) goto L28
                r1 = 102(0x66, float:1.43E-43)
                if (r0 == r1) goto L28
                r1 = 103(0x67, float:1.44E-43)
                if (r0 == r1) goto L28
                r1 = 108(0x6c, float:1.51E-43)
                if (r0 == r1) goto L28
                r1 = 109(0x6d, float:1.53E-43)
                if (r0 == r1) goto L28
                switch(r0) {
                    case 19: goto L28;
                    case 20: goto L28;
                    case 21: goto L28;
                    case 22: goto L28;
                    default: goto L27;
                }
            L27:
                goto L48
            L28:
                int r0 = r3.getAction()
                if (r0 != 0) goto L38
                com.gameloft.ingamebrowser.InGameBrowser r0 = com.gameloft.ingamebrowser.InGameBrowser.this
                int r1 = r3.getKeyCode()
                r0.onKeyDown(r1, r3)
                goto L48
            L38:
                int r0 = r3.getAction()
                r1 = 1
                if (r0 != r1) goto L48
                com.gameloft.ingamebrowser.InGameBrowser r0 = com.gameloft.ingamebrowser.InGameBrowser.this
                int r1 = r3.getKeyCode()
                r0.onKeyUp(r1, r3)
            L48:
                boolean r3 = super.dispatchKeyEventPreIme(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.gameloft.ingamebrowser.InGameBrowser.k.dispatchKeyEventPreIme(android.view.KeyEvent):boolean");
        }
    }

    private static void CallNativeCheckRewardCallback(String str, boolean z10) {
        try {
            InGameBrowserCheckRewardCallback(str, z10);
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    private static void CallNativeExitCallback() {
        try {
            InGameBrowserExitCallback();
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    private static void CallNativePageFailedToOpenCallback() {
        try {
            InGameBrowserExternalPageFailedToOpenCallback();
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    private static void CallNativeStartCallback() {
        try {
            InGameBrowserStartCallback();
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    public static boolean CanOpenUrlInExternalBrowser(String str) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            intent.setFlags(268435456);
            return Utils.GetActivity().getPackageManager().queryIntentActivities(intent, 65536).size() != 0;
        } catch (Exception e10) {
            Utils.LogException(e10);
            return false;
        }
    }

    public static native void InGameBrowserCheckRewardCallback(String str, boolean z10);

    public static native void InGameBrowserExitCallback();

    public static native void InGameBrowserExternalPageFailedToOpenCallback();

    public static native void InGameBrowserStartCallback();

    private static boolean IsAndroidTV() {
        try {
            return ((UiModeManager) Utils.GetActivity().getSystemService("uimode")).getCurrentModeType() == 4;
        } catch (Exception e10) {
            Utils.LogException(e10);
            return false;
        }
    }

    public static boolean IsIGBDisplayed() {
        InGameBrowser inGameBrowser = s_instance;
        if (inGameBrowser == null) {
            return false;
        }
        return inGameBrowser.mIsRunning;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void LockOrientation() {
        /*
            r4 = this;
            int[] r0 = com.gameloft.ingamebrowser.InGameBrowser.h.f20413a
            com.gameloft.ingamebrowser.Orientation r1 = com.gameloft.ingamebrowser.InGameBrowser.orientation
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 11
            if (r0 == r1) goto L27
            r1 = 2
            r3 = 12
            if (r0 == r1) goto L26
            android.view.WindowManager r0 = r4.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            int r1 = r0.getWidth()
            int r0 = r0.getHeight()
            if (r1 >= r0) goto L27
        L26:
            r2 = r3
        L27:
            r4.setRequestedOrientation(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.ingamebrowser.InGameBrowser.LockOrientation():void");
    }

    private static void ModalModeFinish() {
        if (m_isInModalMode && !m_didRespond) {
            ModalRespond("modalwebviewerror:" + m_modalErrorText);
        }
        m_modalListener = null;
        m_isInModalMode = false;
        m_didRespond = false;
        m_exitURL = null;
        m_modalErrorText = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
        m_modalWebViewTransportNavigator = null;
        m_onModalWebviewLoad = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ModalRespond(String str) {
        InGameBrowserModalListener inGameBrowserModalListener = m_modalListener;
        if (inGameBrowserModalListener != null) {
            inGameBrowserModalListener.ModalResponse(m_exitURL, str);
            m_didRespond = true;
        }
    }

    public static void QuitIGB() {
        try {
            InGameBrowser inGameBrowser = s_instance;
            if (inGameBrowser != null && inGameBrowser.mIsRunning) {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    s_instance.exit();
                } else {
                    s_instance.mView.post(new a());
                    while (m_isInModalMode) {
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public static boolean SetActivity(Object obj) {
        return Utils.SetActivity(obj);
    }

    public static void SetGameLanguage(String str) {
        if (str.equalsIgnoreCase("ES-LT")) {
            str = "ES";
        }
        String[] strArr = com.gameloft.ingamebrowser.a.f20425a;
        int iIndexOf = Arrays.asList(strArr).indexOf(str);
        if (iIndexOf == -1) {
            iIndexOf = Arrays.asList(strArr).indexOf(str.toUpperCase());
        }
        if (iIndexOf != -1) {
            languageIndex = iIndexOf;
        }
    }

    public static void ShowInModalMode(String str, InGameBrowserModalListener inGameBrowserModalListener, Message message) {
        try {
            JSONObject jSONObject = new JSONObject(URLDecoder.decode(str));
            String strBase64decode = base64decode(jSONObject.optString("link", ""));
            String strBase64decode2 = base64decode(jSONObject.optString("exitURL", ""));
            m_exitURL = strBase64decode2;
            if (TextUtils.isEmpty(strBase64decode2) || TextUtils.isEmpty(strBase64decode)) {
                throw new Exception("ParseRequestError");
            }
            if (!isInUse.compareAndSet(false, true)) {
                throw new Exception("AlreadyInUse");
            }
            m_modalListener = inGameBrowserModalListener;
            m_isInModalMode = true;
            m_didRespond = false;
            m_modalWebViewTransportNavigator = message;
            m_onModalWebviewLoad = base64decode(jSONObject.optString("onModalWebviewLoad", ""));
            showInGameBrowserWithUrl(strBase64decode);
        } catch (Exception e10) {
            if (TextUtils.isEmpty(m_exitURL)) {
                m_exitURL = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
            }
            inGameBrowserModalListener.ModalResponse(m_exitURL, "modalwebviewerror:" + e10.getMessage());
            isInUse.set(false);
        }
    }

    private static String base64decode(String str) {
        try {
            return new String(Base64.decode(str, 0), "UTF-8");
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exit() {
        s_instance = null;
        if (this.mIsRunning) {
            WebChromeClient.CustomViewCallback customViewCallback = this.mVideoViewClosedCallback;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
                this.mVideoViewClosedCallback = null;
            }
            this.mIsRunning = false;
            finish();
            processReward(lastRewardContent);
            lastRewardContent = "";
            showCustomUrlWithPost = true;
            minimalUI = false;
            orientation = Orientation.GAME;
            ModalModeFinish();
            isInUse.set(false);
            CallNativeExitCallback();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InputDevice findBySource(int i10) {
        for (int i11 : InputDevice.getDeviceIds()) {
            InputDevice device = InputDevice.getDevice(i11);
            if ((device.getSources() & (-256) & i10) != 0) {
                String name = device.getName();
                if (!name.contains("ats_input") && !name.contains("uinput-fpc")) {
                    return device;
                }
            }
        }
        return null;
    }

    public static String getLastNewsIndex() {
        try {
            return Utils.GetApplicationContext().getSharedPreferences("InGameBrowser_lastNewsIndex", 0).getString("LAST_NEWS_INDEX", "-1");
        } catch (Exception e10) {
            Utils.LogException(e10);
            return "-1";
        }
    }

    private void handleClick(int i10) {
        if (i10 == a.b.f20432c) {
            WebView webView = this.mWebView;
            if (webView != null) {
                webView.goBack();
                return;
            }
            return;
        }
        if (i10 == a.b.f20433d) {
            WebView webView2 = this.mWebView;
            if (webView2 != null) {
                webView2.goForward();
                return;
            }
            return;
        }
        if (i10 != a.b.f20434e) {
            if (i10 == a.b.f20435f) {
                m_modalErrorText = "UserCancel";
                exit();
                return;
            }
            return;
        }
        WebView webView3 = this.mWebView;
        if (webView3 != null) {
            String url = webView3.getUrl();
            Utils.Log("[handleClick] refresh url: %s", url);
            this.mWebView.loadUrl(url);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideProgress() {
        runOnUiThread(new g());
    }

    public static native void nativeUnreadNewsChangedCallback(int i10);

    /* JADX INFO: Access modifiers changed from: private */
    public void openAmazon(String str) {
        if (!openIntent(str) && str.contains("www.amazon.com")) {
            try {
                Utils.Log("[openAmazon] amzn:// failed, trying http://", new Object[0]);
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str.replaceAll("amzn://", "http://")));
                intent.setFlags(268435456);
                intent.addCategory("android.intent.category.BROWSABLE");
                intent.setComponent(null);
                intent.setSelector(null);
                startActivity(intent, null);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean openBrowser(String str) {
        return openIntent(str);
    }

    public static void openCustomTab(String str) {
        try {
            new CustomTabsIntent.Builder().build().launchUrl(Utils.GetActivity(), Uri.parse(str));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openGooglePlay(String str) {
        if (openIntent(str)) {
            return;
        }
        try {
            Utils.Log("[openGooglePlay] market:// failed, trying http://play.google.com", new Object[0]);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str.replaceAll("market://details?", "https://play.google.com/store/apps/details?").replaceAll("market://search?", "https://play.google.com/store/search?")));
            intent.setFlags(268435456);
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setComponent(null);
            intent.setSelector(null);
            startActivity(intent, null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean openIntent(String str) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            intent.setFlags(268435456);
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setComponent(null);
            intent.setSelector(null);
            Utils.Log("[openIntent] with url: %s", str);
            if (Utils.GetActivity().getPackageManager().queryIntentActivities(intent, 65536).size() != 0) {
                Utils.Log("[openIntent] activity found for intent", new Object[0]);
                Utils.GetActivity().startActivity(intent, null);
                return true;
            }
            Utils.Log("[openIntent] no activity found for intent", new Object[0]);
            CallNativePageFailedToOpenCallback();
            return false;
        } catch (Exception unused) {
            Utils.Log("[openIntent] null intent", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openSkt(String str) {
        Utils.Log("[openSkt] productId: %s", str);
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage("com.skt.skaf.A000Z00040");
        if (launchIntentForPackage != null) {
            Utils.Log("[openSkt] intent is not null", new Object[0]);
            launchIntentForPackage.addFlags(536870912);
            launchIntentForPackage.setClassName("com.skt.skaf.A000Z00040", "com.skt.skaf.A000Z00040.A000Z00040");
            launchIntentForPackage.setAction("COLLAB_ACTION");
            launchIntentForPackage.putExtra("com.skt.skaf.COL.URI", ("PRODUCT_VIEW/" + str + "/0").getBytes());
            launchIntentForPackage.putExtra("com.skt.skaf.COL.REQUESTER", "A000Z00040");
            launchIntentForPackage.setComponent(null);
            launchIntentForPackage.setSelector(null);
        } else {
            Utils.Log("[openSkt] intent is null, opening web page", new Object[0]);
            launchIntentForPackage = new Intent("android.intent.action.VIEW", Uri.parse("http://tsto.re/" + str));
            launchIntentForPackage.setFlags(268435456);
            launchIntentForPackage.setComponent(null);
            launchIntentForPackage.setSelector(null);
        }
        startActivity(launchIntentForPackage, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String postData(java.lang.String r3, java.lang.String r4) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "[postData] making post at: %s with params: %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r4}
            com.gameloft.ingamebrowser.Utils.Log(r0, r1)
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            r1 = 0
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            java.net.URLConnection r3 = r2.openConnection()     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            r1 = 1
            r3.setInstanceFollowRedirects(r1)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r3.setDoOutput(r1)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r3.setDoInput(r1)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.lang.String r1 = "POST"
            r3.setRequestMethod(r1)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.lang.String r1 = "Content-Type"
            java.lang.String r2 = "application/x-www-form-urlencoded"
            r3.setRequestProperty(r1, r2)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.lang.String r1 = "charset"
            java.lang.String r2 = "utf-8"
            r3.setRequestProperty(r1, r2)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.lang.String r1 = "Content-Length"
            int r2 = r4.length()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.lang.String r2 = java.lang.Integer.toString(r2)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r3.setRequestProperty(r1, r2)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.io.DataOutputStream r1 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.io.OutputStream r2 = r3.getOutputStream()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r1.writeBytes(r4)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r1.close()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            int r4 = r3.getResponseCode()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r1 = 200(0xc8, float:2.8E-43)
            if (r1 > r4) goto L78
            int r4 = r3.getResponseCode()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r1 = 299(0x12b, float:4.19E-43)
            if (r4 > r1) goto L78
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.io.InputStream r2 = r3.getInputStream()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            goto L86
        L72:
            r4 = move-exception
            r1 = r3
            goto Lac
        L75:
            r4 = move-exception
            r1 = r3
            goto L9a
        L78:
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.io.InputStream r2 = r3.getErrorStream()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
        L86:
            java.lang.String r1 = r4.readLine()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            if (r1 == 0) goto L90
            r0.append(r1)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            goto L86
        L90:
            r4.close()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r3.disconnect()
            goto La2
        L97:
            r4 = move-exception
            goto Lac
        L99:
            r4 = move-exception
        L9a:
            com.gameloft.ingamebrowser.Utils.LogException(r4)     // Catch: java.lang.Throwable -> L97
            if (r1 == 0) goto La2
            r1.disconnect()
        La2:
            java.lang.String r3 = r0.toString()
            if (r3 == 0) goto La9
            goto Lab
        La9:
            java.lang.String r3 = ""
        Lab:
            return r3
        Lac:
            if (r1 == 0) goto Lb1
            r1.disconnect()
        Lb1:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.ingamebrowser.InGameBrowser.postData(java.lang.String, java.lang.String):java.lang.String");
    }

    private static void processReward(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String[] strArrSplit = str.split(CertificateUtil.DELIMITER);
            if (strArrSplit.length == 1) {
                CallNativeCheckRewardCallback(strArrSplit[0], true);
            } else if (strArrSplit.length == 3 && strArrSplit[1].equals("delivered")) {
                CallNativeCheckRewardCallback(strArrSplit[0], strArrSplit[2].equals("1"));
            }
        } catch (Exception e10) {
            Utils.LogException(e10);
        }
    }

    public static void saveLastNewsIndex(String str) {
        try {
            SharedPreferences.Editor editorEdit = Utils.GetApplicationContext().getSharedPreferences("InGameBrowser_lastNewsIndex", 0).edit();
            editorEdit.putString("LAST_NEWS_INDEX", str);
            editorEdit.commit();
        } catch (Exception e10) {
            Utils.LogException(e10);
        }
    }

    private static void showInGameBrowserWithParams(String str, String str2, boolean z10, int i10) {
        try {
            if (isInUse.compareAndSet(false, true)) {
                Utils.Log("[showInGameBrowserWithParams] starting with url: %s and postData: %s", str, str2);
                minimalUI = z10;
                orientation = Orientation.fromInt(i10);
                Intent intent = new Intent(Utils.GetActivity(), (Class<?>) InGameBrowser.class);
                intent.putExtra("extra_url", str);
                intent.putExtra("extra_postData", str2);
                Utils.GetActivity().startActivity(intent);
            }
        } catch (Exception e10) {
            Utils.LogException(e10);
            isInUse.set(false);
        }
    }

    public static void showInGameBrowserWithUrl(String str) {
        try {
            Utils.Log("[showInGameBrowserWithUrl] starting with url: %s", str);
            Intent intent = new Intent(Utils.GetActivity(), (Class<?>) InGameBrowser.class);
            intent.putExtra("extra_url", str);
            Utils.GetActivity().startActivity(intent);
        } catch (Exception e10) {
            Utils.LogException(e10);
            showCustomUrlWithPost = true;
            isInUse.set(false);
        }
    }

    private void showProgress(String str) {
        runOnUiThread(new f(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showProgressLoading() {
        showProgress(getString(com.gameloft.ingamebrowser.a.f20426b[languageIndex]));
    }

    private void simulateTouchEvent() {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jUptimeMillis2 = SystemClock.uptimeMillis() + 100;
            float x10 = this.cursor.getX() + (this.cursor.getWidth() / 2);
            float y10 = this.cursor.getY() + (this.cursor.getHeight() / 2);
            this.mView.dispatchTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis2, 0, x10, y10, 0));
            this.mView.dispatchTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis2, 1, x10, y10, 0));
        } catch (Exception unused) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        WebView webView = this.mWebView;
        if (webView != null && webView.canGoBack()) {
            this.mWebView.goBack();
        } else {
            m_modalErrorText = "UserCancel";
            exit();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EdgeToEdge.enable(this);
        s_instance = this;
        this.mIsRunning = true;
        LockOrientation();
        if (minimalUI) {
            setContentView(a.c.f20436a);
        } else {
            setContentView(a.c.f20437b);
        }
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.mVideoViewContainer = relativeLayout;
        addContentView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        this.SCR_W = defaultDisplay.getWidth();
        this.SCR_H = defaultDisplay.getHeight();
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.destroy();
            this.mWebView = null;
        }
        k kVar = new k(this);
        this.mWebView = kVar;
        kVar.getSettings().setJavaScriptEnabled(true);
        this.mWebView.getSettings().setLoadWithOverviewMode(true);
        this.mWebView.getSettings().setUseWideViewPort(false);
        this.mWebView.getSettings().setBuiltInZoomControls(false);
        this.mWebView.getSettings().setSupportZoom(true);
        this.mWebView.getSettings().setDomStorageEnabled(true);
        this.mWebView.setWebViewClient(new j());
        this.mWebView.setWebChromeClient(new i());
        this.mWebView.getSettings().setMixedContentMode(0);
        ((RelativeLayout) findViewById(a.b.f20431b)).addView(this.mWebView, -1, -1);
        this.mBackButton = (ImageButton) findViewById(a.b.f20432c);
        this.mForwardButton = (ImageButton) findViewById(a.b.f20433d);
        this.mReloadButton = (ImageButton) findViewById(a.b.f20434e);
        this.mCloseButton = (ImageButton) findViewById(a.b.f20435f);
        this.mBackButton.setOnTouchListener(this);
        this.mForwardButton.setOnTouchListener(this);
        this.mReloadButton.setOnTouchListener(this);
        this.mCloseButton.setOnTouchListener(this);
        String stringExtra = getIntent().getStringExtra("extra_url");
        String stringExtra2 = getIntent().getStringExtra("extra_postData");
        if (TextUtils.isEmpty(stringExtra2)) {
            this.mWebView.loadUrl(stringExtra);
        } else {
            this.mWebView.postUrl(stringExtra, stringExtra2.getBytes());
        }
        Message message = m_modalWebViewTransportNavigator;
        if (message != null) {
            try {
                ((WebView.WebViewTransport) message.obj).setWebView(this.mWebView);
                m_modalWebViewTransportNavigator.sendToTarget();
            } catch (Exception unused) {
                m_modalErrorText = "NavigationFailed";
                exit();
            }
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(a.b.f20430a);
        this.mView = relativeLayout2;
        ViewCompat.setOnApplyWindowInsetsListener(relativeLayout2, new b());
        View decorView = getWindow().getDecorView();
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(new c(decorView));
        AbsoluteLayout absoluteLayout = new AbsoluteLayout(this);
        this.overlay = absoluteLayout;
        absoluteLayout.setBackgroundColor(0);
        this.mView.addView(this.overlay, -1, -1);
        ImageView imageView = new ImageView(this);
        this.cursor = imageView;
        imageView.setImageResource(a.C0289a.f20429a);
        this.overlay.addView(this.cursor, new AbsoluteLayout.LayoutParams(-2, -2, this.SCR_W / 2, this.SCR_H / 2));
        this.overlay.setVisibility(8);
        InputDevice inputDeviceFindBySource = findBySource(InputDeviceCompat.SOURCE_JOYSTICK);
        this.m_SelectedInputDevice = inputDeviceFindBySource;
        if (inputDeviceFindBySource != null) {
            this.overlay.setVisibility(0);
        }
        new d().start();
        new e().start();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        exit();
        WebView webView = this.mWebView;
        if (webView != null) {
            try {
                webView.onPause();
                ViewGroup viewGroup = (ViewGroup) this.mWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.mWebView);
                }
                this.mWebView.removeAllViews();
                this.mWebView.clearHistory();
                this.mWebView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
                this.mWebView.destroyDrawingCache();
                this.mWebView.destroy();
                this.mWebView = null;
            } catch (Exception unused) {
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        WebView webView;
        if (this.isKeyBoardShown) {
            return super.onGenericMotionEvent(motionEvent);
        }
        this.leftJoystickX = motionEvent.getAxisValue(0);
        this.leftJoystickY = motionEvent.getAxisValue(1);
        this.rightJoystickX = motionEvent.getAxisValue(11);
        this.rightJoystickY = motionEvent.getAxisValue(14);
        this.dpadX = motionEvent.getAxisValue(15);
        this.dpadY = motionEvent.getAxisValue(16);
        float axisValue = motionEvent.getAxisValue(23);
        float axisValue2 = motionEvent.getAxisValue(22);
        if (axisValue >= 0.7d || axisValue2 >= 0.7d) {
            simulateTouchEvent();
        }
        if (this.dpadX != 0.0f || this.dpadY != 0.0f) {
            this.leftJoystickX = 0.0f;
            this.leftJoystickY = 0.0f;
            this.rightJoystickX = 0.0f;
            this.rightJoystickY = 0.0f;
        }
        float f10 = this.dpadY;
        if (f10 != 0.0f && (webView = this.mWebView) != null) {
            if (f10 == 1.0d) {
                webView.pageDown(false);
            } else {
                webView.pageUp(false);
            }
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!this.isKeyBoardShown) {
            if (i10 == 96 || i10 == 102 || i10 == 103) {
                simulateTouchEvent();
                return true;
            }
            switch (i10) {
                case 19:
                    float y10 = this.cursor.getY() - 10.0f;
                    if (y10 < 0.0f) {
                        WebView webView = this.mWebView;
                        if (webView != null) {
                            webView.dispatchKeyEvent(new KeyEvent(0, 92));
                            this.mWebView.dispatchKeyEvent(new KeyEvent(1, 92));
                        }
                    } else {
                        this.cursor.setY(y10);
                    }
                    break;
                case 20:
                    float y11 = this.cursor.getY() + 10.0f;
                    if (y11 > this.SCR_H - this.cursor.getHeight()) {
                        WebView webView2 = this.mWebView;
                        if (webView2 != null) {
                            webView2.dispatchKeyEvent(new KeyEvent(0, 93));
                            this.mWebView.dispatchKeyEvent(new KeyEvent(1, 93));
                        }
                    } else {
                        this.cursor.setY(y11);
                    }
                    break;
                case 21:
                    float x10 = this.cursor.getX() - 10.0f;
                    if (x10 >= 0.0f) {
                        this.cursor.setX(x10);
                    }
                    break;
                case 22:
                    float x11 = this.cursor.getX() + 10.0f;
                    if (x11 <= this.SCR_W - this.cursor.getWidth()) {
                        this.cursor.setX(x11);
                    }
                    break;
            }
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.isKeyBoardShown) {
            if (i10 != 97) {
                return super.onKeyUp(i10, keyEvent);
            }
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            WebView webView = this.mWebView;
            if (webView != null && inputMethodManager.hideSoftInputFromWindow(webView.getWindowToken(), 0)) {
                return true;
            }
            onBackPressed();
            return true;
        }
        if (i10 != 4) {
            if (i10 != 96) {
                if (i10 != 97) {
                    if (i10 != 99 && i10 != 100 && i10 != 102 && i10 != 103 && i10 != 108 && i10 != 109) {
                        return super.onKeyUp(i10, keyEvent);
                    }
                }
            }
            InputDevice inputDevice = this.m_SelectedInputDevice;
            if (inputDevice == null || inputDevice != keyEvent.getDevice()) {
                return super.onKeyUp(i10, keyEvent);
            }
            return true;
        }
        InputMethodManager inputMethodManager2 = (InputMethodManager) getSystemService("input_method");
        WebView webView2 = this.mWebView;
        if (webView2 != null && inputMethodManager2.hideSoftInputFromWindow(webView2.getWindowToken(), 0)) {
            return true;
        }
        onBackPressed();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.onResume();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            ((ImageButton) view).setBackgroundColor(Color.parseColor("#a3a3a3"));
            return true;
        }
        if (action == 1) {
            if (x10 >= 0.0f && x10 <= view.getWidth() && y10 >= 0.0f && y10 <= view.getHeight()) {
                handleClick(view.getId());
            }
            ((ImageButton) view).setBackgroundColor(0);
            return true;
        }
        if (action != 2) {
            return false;
        }
        if (x10 < 0.0f || x10 > view.getWidth() || y10 < 0.0f || y10 > view.getHeight()) {
            ((ImageButton) view).setBackgroundColor(0);
        } else {
            ((ImageButton) view).setBackgroundColor(Color.parseColor("#a3a3a3"));
        }
        return true;
    }

    class j extends WebViewClient {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ WebView f20416a;

            /* JADX INFO: renamed from: com.gameloft.ingamebrowser.InGameBrowser$j$a$a, reason: collision with other inner class name */
            class DialogInterfaceOnCancelListenerC0288a implements DialogInterface.OnCancelListener {
                DialogInterfaceOnCancelListenerC0288a() {
                }

                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    String unused = InGameBrowser.m_modalErrorText = "LoadPageFailed";
                    InGameBrowser.this.exit();
                }
            }

            class b implements DialogInterface.OnClickListener {
                b() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    String unused = InGameBrowser.m_modalErrorText = "LoadPageFailed";
                    InGameBrowser.this.exit();
                }
            }

            a(WebView webView) {
                this.f20416a = webView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f20416a.setVisibility(4);
                try {
                    AlertDialog alertDialogCreate = new AlertDialog.Builder(InGameBrowser.this).setPositiveButton(InGameBrowser.this.getString(com.gameloft.ingamebrowser.a.f20428d[InGameBrowser.languageIndex]), new b()).setOnCancelListener(new DialogInterfaceOnCancelListenerC0288a()).setMessage(InGameBrowser.this.getString(com.gameloft.ingamebrowser.a.f20427c[InGameBrowser.languageIndex])).create();
                    alertDialogCreate.setCanceledOnTouchOutside(false);
                    alertDialogCreate.show();
                } catch (Exception unused) {
                }
            }
        }

        j() {
        }

        private boolean a(WebView webView, String str) {
            if (InGameBrowser.m_isInModalMode) {
                if (!str.startsWith(InGameBrowser.m_exitURL)) {
                    return false;
                }
                InGameBrowser.ModalRespond(str.replace(InGameBrowser.m_exitURL, ""));
                InGameBrowser.this.exit();
                return true;
            }
            if (str.startsWith("exit:checkreward:")) {
                String unused = InGameBrowser.lastRewardContent = str.replace("exit:checkreward:", "");
                InGameBrowser.this.exit();
                return true;
            }
            if (str.startsWith("checkreward:")) {
                String unused2 = InGameBrowser.lastRewardContent = str.replace("checkreward:", "");
                return true;
            }
            if (str.startsWith("play:")) {
                try {
                    String str2 = str.replace("play:", "").split("[?]")[0];
                    Utils.Log("[IGBWebViewClient][shouldOverrideUrlLoading] app to be launched: %s", str2);
                    Intent launchIntentForPackage = InGameBrowser.this.getPackageManager().getLaunchIntentForPackage(str2);
                    launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
                    launchIntentForPackage.setComponent(null);
                    launchIntentForPackage.setSelector(null);
                    InGameBrowser.this.startActivity(launchIntentForPackage, null);
                } catch (Exception e10) {
                    Utils.LogException(e10);
                }
                return true;
            }
            if (str.startsWith(MailTo.MAILTO_SCHEME) || str.startsWith("instagram://")) {
                try {
                    Intent uri = Intent.parseUri(str, 1);
                    uri.addCategory("android.intent.category.BROWSABLE");
                    uri.setComponent(null);
                    uri.setSelector(null);
                    InGameBrowser.this.startActivity(uri, null);
                } catch (Exception e11) {
                    Utils.LogException(e11);
                }
                return true;
            }
            if (str.startsWith("goto:")) {
                return true;
            }
            if (str.equals("exit:") || str.equals("unavailable:")) {
                InGameBrowser.this.exit();
                return true;
            }
            if (str.startsWith("market://")) {
                InGameBrowser.this.openGooglePlay(str);
                return true;
            }
            if (str.startsWith("amzn://")) {
                InGameBrowser.this.openAmazon(str);
                return true;
            }
            if (str.contains("www.amazon.com")) {
                InGameBrowser.this.openAmazon(str.replaceAll("http://", "amzn://").replaceAll("https://", "amzn://"));
                return true;
            }
            if (str.startsWith("skt:")) {
                InGameBrowser.this.openSkt(str.replaceAll("skt:", ""));
                return true;
            }
            if (str.startsWith("link:")) {
                String strReplaceAll = str.replaceAll("link:", "");
                if (strReplaceAll.contains("www.amazon.com")) {
                    InGameBrowser.this.openAmazon(strReplaceAll.replaceAll("http://", "amzn://").replaceAll("https://", "amzn://"));
                    return true;
                }
                InGameBrowser.openBrowser(strReplaceAll);
                return true;
            }
            if (str.contains("/redir/")) {
                if (!str.contains("type=SKTMARKET")) {
                    return false;
                }
                webView.loadUrl(str.replaceAll("&pp=1", ""));
                return true;
            }
            if (!str.startsWith("intent://discordapp.page.link/?link=")) {
                return str.startsWith("fb://");
            }
            InGameBrowser.openIntent(str.replace("intent://discordapp.page.link/?link=", ""));
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Utils.Log("[IGBWebViewClient][onPageFinished] url: %s", str);
            InGameBrowser.this.hideProgress();
            try {
                if (TextUtils.isEmpty(InGameBrowser.m_onModalWebviewLoad) || str.startsWith(InGameBrowser.m_exitURL)) {
                    return;
                }
                webView.loadUrl("javascript:" + InGameBrowser.m_onModalWebviewLoad);
            } catch (Exception unused) {
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Utils.Log("[IGBWebViewClient][onPageStarted] url: %s", str);
            if (!InGameBrowser.m_isInModalMode || !str.startsWith(InGameBrowser.m_exitURL)) {
                InGameBrowser.this.showProgressLoading();
            } else {
                InGameBrowser.ModalRespond(str.replace(InGameBrowser.m_exitURL, ""));
                InGameBrowser.this.exit();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            InGameBrowser.this.runOnUiThread(new a(webView));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            Utils.Log("[IGBWebViewClient][onReceivedSslError] error: %s", sslError.toString());
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            ViewGroup viewGroup = (ViewGroup) webView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
            webView.destroy();
            InGameBrowser.this.mWebView = null;
            InGameBrowser.this.exit();
            super.onRenderProcessGone(webView, renderProcessGoneDetail);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String string = webResourceRequest.getUrl().toString();
            Utils.Log("[IGBWebViewClient][shouldOverrideUrlLoading] request url: %s", string);
            return a(webView, string);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Utils.Log("[IGBWebViewClient][shouldOverrideUrlLoading] url: %s", str);
            return a(webView, str);
        }
    }

    public static void SetGameLanguage(int i10) {
        languageIndex = i10;
    }
}
