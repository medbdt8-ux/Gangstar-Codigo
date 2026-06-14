package com.kpadplayer.sdk.ads.fullscreen;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Handler;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.kpadplayer.general.EventMessage;
import com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper;
import org.greenrobot.eventbus.EventBus;
import rd.c;

/* JADX INFO: loaded from: classes7.dex */
public class KPAdPlayerActivity extends Activity {
    public static final String AD_TYPE_KEY = "ad_type_key";
    public static final String DISABLE_BACK_KEY = "disableBack";
    public static final String STYLE_ID_KEY = "styleId";
    public static final String TAG = "KPAdPlayerActivity";
    public static final String UNIQUE_PLACEMENT_ID_KEY = "unique_placement_id_key";
    private Handler mHandler;
    protected RelativeLayout mInnerContainer;
    private int mPreviousOrientation;
    protected HtmlViewWrapper mWebView;
    protected int mBgColor = ViewCompat.MEASURED_STATE_MASK;
    private boolean mIsImmersive = true;
    private boolean mIsFirstLaunch = true;
    private boolean mIsBackDisabled = false;
    private String mUniquePlacementId = "-1";
    boolean isShowFailed = false;

    private void applyImmersiveMode() {
        final View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(5894);
        decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.kpadplayer.sdk.ads.fullscreen.KPAdPlayerActivity.1
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i10) {
                if ((i10 & 4) == 0) {
                    decorView.setSystemUiVisibility(5894);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDestroy$0() {
        try {
            HtmlViewWrapper htmlViewWrapper = this.mWebView;
            if (htmlViewWrapper != null) {
                htmlViewWrapper.destroy();
                RelativeLayout relativeLayout = this.mInnerContainer;
                if (relativeLayout != null) {
                    relativeLayout.removeView(this.mWebView);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.mIsBackDisabled) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083 A[Catch: Exception -> 0x00c4, TryCatch #0 {Exception -> 0x00c4, blocks: (B:3:0x0003, B:5:0x000d, B:6:0x0014, B:8:0x0038, B:10:0x0053, B:12:0x005d, B:14:0x0061, B:16:0x0067, B:18:0x0079, B:20:0x008e, B:19:0x0083, B:21:0x00bc, B:11:0x005a, B:22:0x00c0), top: B:26:0x0003 }] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onCreate(android.os.Bundle r4) {
        /*
            r3 = this;
            super.onCreate(r4)
            org.greenrobot.eventbus.EventBus r4 = org.greenrobot.eventbus.EventBus.getDefault()     // Catch: java.lang.Exception -> Lc4
            boolean r4 = r4.isRegistered(r3)     // Catch: java.lang.Exception -> Lc4
            if (r4 != 0) goto L14
            org.greenrobot.eventbus.EventBus r4 = org.greenrobot.eventbus.EventBus.getDefault()     // Catch: java.lang.Exception -> Lc4
            r4.register(r3)     // Catch: java.lang.Exception -> Lc4
        L14:
            r4 = 16973841(0x1030011, float:2.4060948E-38)
            r3.setTheme(r4)     // Catch: java.lang.Exception -> Lc4
            r4 = 4
            r3.setRequestedOrientation(r4)     // Catch: java.lang.Exception -> Lc4
            android.view.Window r4 = r3.getWindow()     // Catch: java.lang.Exception -> Lc4
            r0 = 16777216(0x1000000, float:2.3509887E-38)
            r4.setFlags(r0, r0)     // Catch: java.lang.Exception -> Lc4
            android.os.Handler r4 = new android.os.Handler     // Catch: java.lang.Exception -> Lc4
            android.os.Looper r0 = r3.getMainLooper()     // Catch: java.lang.Exception -> Lc4
            r4.<init>(r0)     // Catch: java.lang.Exception -> Lc4
            r3.mHandler = r4     // Catch: java.lang.Exception -> Lc4
            android.content.Intent r4 = r3.getIntent()     // Catch: java.lang.Exception -> Lc4
            if (r4 == 0) goto Lc0
            java.lang.String r0 = "unique_placement_id_key"
            java.lang.String r0 = r4.getStringExtra(r0)     // Catch: java.lang.Exception -> Lc4
            r3.mUniquePlacementId = r0     // Catch: java.lang.Exception -> Lc4
            java.lang.String r0 = "styleId"
            java.lang.String r0 = r4.getStringExtra(r0)     // Catch: java.lang.Exception -> Lc4
            java.lang.String r1 = "disableBack"
            r2 = 0
            boolean r4 = r4.getBooleanExtra(r1, r2)     // Catch: java.lang.Exception -> Lc4
            r3.mIsBackDisabled = r4     // Catch: java.lang.Exception -> Lc4
            java.lang.String r4 = r3.mUniquePlacementId     // Catch: java.lang.Exception -> Lc4
            if (r4 == 0) goto L5a
            com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper r4 = com.kpadplayer.sdk.ads.internal.html_view.HtmlManager.getIntrstDefaultHtmlView(r4)     // Catch: java.lang.Exception -> Lc4
            r3.mWebView = r4     // Catch: java.lang.Exception -> Lc4
            goto L5d
        L5a:
            r3.finish()     // Catch: java.lang.Exception -> Lc4
        L5d:
            com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper r4 = r3.mWebView     // Catch: java.lang.Exception -> Lc4
            if (r4 == 0) goto Lbc
            java.lang.String r4 = r4.getWidgetType()     // Catch: java.lang.Exception -> Lc4
            if (r4 == 0) goto L83
            com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper r4 = r3.mWebView     // Catch: java.lang.Exception -> Lc4
            java.lang.String r4 = r4.getWidgetType()     // Catch: java.lang.Exception -> Lc4
            com.kpadplayer.general.WidgetType r1 = com.kpadplayer.general.WidgetType.WIDGET_TYPE_INTERSTITIAL_REWARDED     // Catch: java.lang.Exception -> Lc4
            java.lang.String r2 = r1.getStringValue()     // Catch: java.lang.Exception -> Lc4
            boolean r4 = r4.equals(r2)     // Catch: java.lang.Exception -> Lc4
            if (r4 == 0) goto L83
            com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper r4 = r3.mWebView     // Catch: java.lang.Exception -> Lc4
            java.lang.String r1 = r1.getStringValue()     // Catch: java.lang.Exception -> Lc4
            r4.setWidgetType(r1)     // Catch: java.lang.Exception -> Lc4
            goto L8e
        L83:
            com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper r4 = r3.mWebView     // Catch: java.lang.Exception -> Lc4
            com.kpadplayer.general.WidgetType r1 = com.kpadplayer.general.WidgetType.WIDGET_TYPE_INTERSTITIAL     // Catch: java.lang.Exception -> Lc4
            java.lang.String r1 = r1.getStringValue()     // Catch: java.lang.Exception -> Lc4
            r4.setWidgetType(r1)     // Catch: java.lang.Exception -> Lc4
        L8e:
            com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper r4 = r3.mWebView     // Catch: java.lang.Exception -> Lc4
            r4.setStyleID(r0)     // Catch: java.lang.Exception -> Lc4
            com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper r4 = r3.mWebView     // Catch: java.lang.Exception -> Lc4
            r4.setInFocusActivityContext(r3)     // Catch: java.lang.Exception -> Lc4
            android.widget.RelativeLayout r4 = new android.widget.RelativeLayout     // Catch: java.lang.Exception -> Lc4
            r4.<init>(r3)     // Catch: java.lang.Exception -> Lc4
            r3.mInnerContainer = r4     // Catch: java.lang.Exception -> Lc4
            int r0 = r3.mBgColor     // Catch: java.lang.Exception -> Lc4
            r4.setBackgroundColor(r0)     // Catch: java.lang.Exception -> Lc4
            android.widget.RelativeLayout r4 = r3.mInnerContainer     // Catch: java.lang.Exception -> Lc4
            com.kpadplayer.sdk.ads.internal.html_view.HtmlViewWrapper r0 = r3.mWebView     // Catch: java.lang.Exception -> Lc4
            android.widget.RelativeLayout$LayoutParams r1 = new android.widget.RelativeLayout$LayoutParams     // Catch: java.lang.Exception -> Lc4
            r2 = -1
            r1.<init>(r2, r2)     // Catch: java.lang.Exception -> Lc4
            r4.addView(r0, r1)     // Catch: java.lang.Exception -> Lc4
            android.widget.RelativeLayout r4 = r3.mInnerContainer     // Catch: java.lang.Exception -> Lc4
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams     // Catch: java.lang.Exception -> Lc4
            r0.<init>(r2, r2)     // Catch: java.lang.Exception -> Lc4
            r3.setContentView(r4, r0)     // Catch: java.lang.Exception -> Lc4
            goto Lc7
        Lbc:
            r3.finish()     // Catch: java.lang.Exception -> Lc4
            goto Lc7
        Lc0:
            r3.finish()     // Catch: java.lang.Exception -> Lc4
            goto Lc7
        Lc4:
            r3.finish()
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kpadplayer.sdk.ads.fullscreen.KPAdPlayerActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        HtmlViewWrapper htmlViewWrapper = this.mWebView;
        if (htmlViewWrapper != null) {
            htmlViewWrapper.stopVastAd();
            this.mHandler.postDelayed(new Runnable() { // from class: com.kpadplayer.sdk.ads.fullscreen.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f40049a.lambda$onDestroy$0();
                }
            }, 1000L);
        }
        if (this.mUniquePlacementId != "-1") {
            EventMessage eventMessage = new EventMessage(EventMessage.MessageType.INTERSTITIAL_AD_CLOSE);
            eventMessage.setAdditionalParam(this.mUniquePlacementId);
            EventBus.getDefault().post(eventMessage);
        }
        if (!this.isShowFailed) {
            EventMessage eventMessage2 = new EventMessage(EventMessage.MessageType.CLOSED);
            eventMessage2.setAdditionalParam(this.mUniquePlacementId);
            EventBus.getDefault().post(eventMessage2);
        }
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        setRequestedOrientation(this.mPreviousOrientation);
        setContentView(new View(this));
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
        super.onDestroy();
    }

    @c
    public void onHandleEvent(EventMessage eventMessage) {
        if (eventMessage.getMessageType() != EventMessage.MessageType.CLOSE_FULL_SCREEN_AD) {
            if (eventMessage.getMessageType() == EventMessage.MessageType.PARENTAL_DIALOG_CLOSE) {
                onResume();
            }
        } else {
            this.isShowFailed = eventMessage.isFlag();
            this.mHandler.removeCallbacksAndMessages(null);
            if (isFinishing()) {
                return;
            }
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.mHandler.removeCallbacksAndMessages(null);
        HtmlViewWrapper htmlViewWrapper = this.mWebView;
        if (htmlViewWrapper != null) {
            try {
                htmlViewWrapper.pauseVastAd();
            } catch (Exception unused) {
            }
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.mPreviousOrientation = getRequestedOrientation();
        HtmlViewWrapper htmlViewWrapper = this.mWebView;
        if (htmlViewWrapper != null) {
            if (this.mIsFirstLaunch) {
                this.mIsFirstLaunch = false;
                this.mHandler.postDelayed(new Runnable() { // from class: com.kpadplayer.sdk.ads.fullscreen.KPAdPlayerActivity.2
                    @Override // java.lang.Runnable
                    public void run() {
                        KPAdPlayerActivity.this.mWebView.startAd();
                    }
                }, 100L);
            } else {
                htmlViewWrapper.resumeVastAd();
            }
            this.mHandler.postDelayed(new Runnable() { // from class: com.kpadplayer.sdk.ads.fullscreen.KPAdPlayerActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    KPAdPlayerActivity.this.mWebView.bringToFront();
                }
            }, 200L);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (z10 && this.mIsImmersive) {
            applyImmersiveMode();
        }
    }
}
