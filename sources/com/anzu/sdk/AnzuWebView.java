package com.anzu.sdk;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Process;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.webkit.internal.AssetHelper;
import com.ironsource.D5;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public class AnzuWebView extends WebView {
    private int FULLSCREEN_BACK_COLOR;
    private String campaignId;
    private ImageButton closeButton;
    private boolean didFinish;
    private FrameLayout fullscreenContainerViewGroup;
    private boolean isDrawable;
    private int physicalHeight;
    private int physicalWidth;
    private boolean shouldBeSetVisible;
    private Context theAppContext;
    private int viewHeight;
    private int viewWidth;
    private FrameLayout webviewContainerViewGroup;
    private PersistentAnzuWebView wrapper;

    public AnzuWebView(Context context, String str, boolean z10, boolean z11, int i10, int i11, int i12, int i13) {
        super(context);
        this.shouldBeSetVisible = false;
        this.didFinish = false;
        this.fullscreenContainerViewGroup = null;
        this.webviewContainerViewGroup = null;
        this.closeButton = null;
        this.FULLSCREEN_BACK_COLOR = -2013265920;
        this.campaignId = str;
        this.theAppContext = context;
        this.isDrawable = z10;
        this.viewWidth = i10;
        this.viewHeight = i11;
        this.physicalWidth = i12;
        this.physicalHeight = i13;
        init(z11);
    }

    private void addToViewHierarchy() {
        int i10;
        Context context = this.theAppContext;
        if (!(context instanceof Activity)) {
            Anzu.Log("Context is not type of Activity");
            return;
        }
        Window window = ((Activity) context).getWindow();
        if (window == null) {
            Anzu.Log("Error detecting root window");
            return;
        }
        FrameLayout frameLayout = new FrameLayout(this.theAppContext);
        this.fullscreenContainerViewGroup = frameLayout;
        if (this.isDrawable) {
            frameLayout.setVisibility(0);
            this.fullscreenContainerViewGroup.setBackgroundColor(this.FULLSCREEN_BACK_COLOR);
        } else {
            frameLayout.setVisibility(4);
            this.fullscreenContainerViewGroup.setBackgroundColor(0);
        }
        this.fullscreenContainerViewGroup.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        int i11 = this.viewWidth;
        if (i11 != 0 && (i10 = this.viewHeight) != 0) {
            layoutParams.width = i11;
            layoutParams.height = i10;
        }
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, 0, 0, 0);
        FrameLayout frameLayout2 = new FrameLayout(this.theAppContext);
        this.webviewContainerViewGroup = frameLayout2;
        frameLayout2.setLayoutParams(layoutParams);
        setLayoutParams(new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height));
        this.webviewContainerViewGroup.addView(this);
        this.fullscreenContainerViewGroup.addView(this.webviewContainerViewGroup);
        WaitAnimation.createWaitAnimation(this.theAppContext, this.fullscreenContainerViewGroup);
        ViewGroup viewGroup = (ViewGroup) window.findViewById(R.id.content);
        if (viewGroup != null) {
            viewGroup.addView(this.fullscreenContainerViewGroup);
            bringToFront();
            ImageButton imageButton = this.closeButton;
            if (imageButton != null) {
                imageButton.bringToFront();
            }
            this.fullscreenContainerViewGroup.requestLayout();
            Anzu.Log("WebView added to root content view with LayoutParams: " + layoutParams.width + "x" + layoutParams.height);
        }
    }

    private void init(boolean z10) {
        Anzu.Log("WebView init");
        int i10 = Build.VERSION.SDK_INT;
        WebView.setWebContentsDebuggingEnabled(z10);
        if (i10 >= 26) {
            setRendererPriorityPolicy(this.isDrawable ? 2 : 0, true);
        }
        setWebChromeClient(new WebChromeClient() { // from class: com.anzu.sdk.AnzuWebView.2
            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                Anzu.logicLogCallback(consoleMessage.message());
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i11) {
            }
        });
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setMixedContentMode(2);
        if (this.isDrawable) {
            setLayerType(2, null);
        }
        settings.setMediaPlaybackRequiresUserGesture(!this.isDrawable);
        settings.setCacheMode(1);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setGeolocationEnabled(false);
        settings.setSaveFormData(false);
        setVisibility(4);
        setBackgroundColor(0);
        setWebViewClient(new WebViewClient() { // from class: com.anzu.sdk.AnzuWebView.3
            private int running = 0;

            private boolean handleClick(String str) {
                if (!AnzuWebView.this.shouldBeSetVisible) {
                    return false;
                }
                Anzu.Log("Handling URL: " + str);
                Anzu.nativeOpenUrl(AnzuWebView.this.campaignId, str);
                Anzu.interstitialCallback("click");
                Anzu.interstitialCallback("close");
                return true;
            }

            private boolean looksLikeMedia(String str) {
                String lowerCase = str.toLowerCase();
                if (lowerCase.contains("?")) {
                    lowerCase = lowerCase.substring(0, lowerCase.indexOf("?"));
                }
                if (lowerCase.endsWith(".js") || lowerCase.endsWith(".html") || lowerCase.endsWith(".htm")) {
                    return false;
                }
                return lowerCase.endsWith(".mp3") || lowerCase.endsWith(".m4a") || lowerCase.endsWith(".aac") || lowerCase.endsWith(".wav") || lowerCase.endsWith(".ogg") || lowerCase.endsWith(".oga") || lowerCase.endsWith(".flac") || lowerCase.endsWith(".opus") || lowerCase.endsWith(".mp4") || lowerCase.endsWith(".m4v") || lowerCase.endsWith(".webm") || lowerCase.endsWith(".mkv") || lowerCase.endsWith(".mov") || lowerCase.endsWith(".m3u8") || lowerCase.contains("/audio/") || lowerCase.contains("/video/");
            }

            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView webView, String str) {
                Anzu.logicCallback("load " + str);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                int i11 = this.running - 1;
                this.running = i11;
                if (i11 == 0) {
                    Anzu.logicCallback("load_finish");
                }
                AnzuWebView.this.didFinish = true;
                if (!AnzuWebView.this.isDrawable) {
                    AnzuWebView.this.eval("(function(){\n  const muteMedia = (root=document) => {\n    const nodes = root.querySelectorAll('audio,video');\n    nodes.forEach(e => { try{ e.muted = true; e.volume = 0; e.autoplay = false; e.removeAttribute('autoplay'); e.pause(); }catch(_){} });\n  };\n  muteMedia();\n  new MutationObserver(list => list.forEach(m => m.addedNodes.forEach(n => {\n    if(n && n.nodeType===1){\n      if(n.matches && n.matches('audio,video')) muteMedia(n);\n      else if(n.querySelector) muteMedia(n);\n    }\n  }))).observe(document.documentElement, {childList:true, subtree:true});\n  // Block HTMLMediaElement.play()\n  if (window.HTMLMediaElement && HTMLMediaElement.prototype.play){\n    const _play = HTMLMediaElement.prototype.play;\n    HTMLMediaElement.prototype.play = function(){\n      try{ this.muted = true; this.volume = 0; this.pause(); }catch(_){ }\n      return Promise.reject(new DOMException('Blocked by app','NotAllowedError'));\n    };\n  }\n  // Neuter (most) WebAudio\n  (function(){\n    const AC = window.AudioContext || window.webkitAudioContext;\n    if(!AC) return;\n    const proto = AC.prototype;\n    if (proto && proto.resume){\n      proto.resume = function(){ return Promise.resolve(); };\n      const _suspend = proto.suspend; proto.suspend = function(){ return _suspend.call(this); };\n    }\n    const _AC = AC;\n    function WrappedAC(){ const ctx = new _AC(); try{ ctx.suspend(); }catch(_){} return ctx; }\n    WrappedAC.prototype = _AC.prototype; window.AudioContext = WrappedAC; window.webkitAudioContext = WrappedAC;\n  })();\n})();");
                }
                String strRegistryGet = Anzu.registryGet("wv_on_finish");
                if (!strRegistryGet.isEmpty()) {
                    AnzuWebView.this.eval(strRegistryGet);
                }
                if (AnzuWebView.this.shouldBeSetVisible) {
                    WaitAnimation.remove();
                    Anzu.Log("load success - URL: " + str);
                    AnzuWebView.this.setVisibility(0);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                this.running = Math.max(this.running, 1);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (AnzuWebView.this.shouldBeSetVisible) {
                    Anzu.Log("load fail - request: " + webResourceRequest);
                }
                Anzu.logicCallback("load_fail");
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                AnzuWebView anzuWebView = AnzuWebView.this.wrapper.get();
                if (anzuWebView == null || anzuWebView != webView) {
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    if (renderProcessGoneDetail.didCrash()) {
                        Log.w("ANZU", "The WebView rendering process crashed!");
                    } else {
                        Log.w("ANZU", "System killed the WebView rendering process to reclaim memory...");
                    }
                }
                AnzuWebView.this.wrapper.clean();
                Anzu.Log("Killing AnzuWebView because Render Process is Gone");
                AnzuWebView.setDataDirectorySuffixIfNeeded(webView.getContext());
                return true;
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                if (!AnzuWebView.this.isDrawable) {
                    String string = webResourceRequest.getUrl().toString();
                    if (looksLikeMedia(string)) {
                        Anzu.Warning("Intercepting media request: " + string);
                        return new WebResourceResponse(AssetHelper.DEFAULT_MIME_TYPE, D5.N, new ByteArrayInputStream(new byte[0]));
                    }
                }
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return false;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                this.running++;
                String string = webResourceRequest.getUrl().toString();
                if (!webResourceRequest.isRedirect() && webResourceRequest.getMethod().equals("GET") && webResourceRequest.hasGesture()) {
                    return handleClick(string);
                }
                if (AnzuWebView.this.shouldBeSetVisible) {
                    Anzu.Log("WebHost: internal handling URL: " + string);
                }
                return false;
            }
        });
        addToViewHierarchy();
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        int i11 = getResources().getDisplayMetrics().densityDpi;
        settings.setDefaultZoom(i11 <= 120 ? WebSettings.ZoomDensity.FAR : i11 <= 240 ? WebSettings.ZoomDensity.MEDIUM : WebSettings.ZoomDensity.CLOSE);
        setInitialScale(100);
    }

    public static void setDataDirectorySuffixIfNeeded(Context context) {
        String str = Anzu.getProcessName(context) + "." + Process.myPid();
        Anzu.Log("WebView - will try setting DataDirSuffix to " + str);
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                AnzuWebView.class.getMethod("setDataDirectorySuffix", String.class).invoke(null, str);
                Anzu.Log("AnzuWebView - Successfully set Data Dir Suffix to " + str);
            } else {
                Anzu.Log("AnzuWebView - SDK version is too low for setDataDirectorySuffix");
            }
        } catch (ExceptionInInitializerError e10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AnzuWebView - Failed setting Data Dir Suffix to '");
            sb2.append(str);
            sb2.append("' : ExceptionInInitializerError ");
            sb2.append(e10.getLocalizedMessage().compareTo("") == 0 ? e10.getCause().getLocalizedMessage() : e10.getLocalizedMessage());
            Anzu.Log(sb2.toString());
        } catch (IllegalAccessException e11) {
            Anzu.Log("AnzuWebView - Failed setting Data Dir Suffix to '" + str + "' : IllegalAccessException " + e11.getLocalizedMessage());
        } catch (IllegalArgumentException e12) {
            Anzu.Log("AnzuWebView - Failed setting Data Dir Suffix to '" + str + "' : IllegalArgumentException " + e12.getLocalizedMessage());
        } catch (NullPointerException e13) {
            Anzu.Log("AnzuWebView - Failed setting Data Dir Suffix to '" + str + "' : NullPointerException " + e13.getLocalizedMessage());
        } catch (InvocationTargetException e14) {
            Anzu.Log("AnzuWebView - Failed setting Data Dir Suffix to '" + str + "' : InvocationTargetException " + e14.getCause().getLocalizedMessage());
        } catch (Exception e15) {
            Anzu.Log("AnzuWebView - Failed setting Data Dir Suffix to '" + str + "' : Generic Exception " + e15.getLocalizedMessage());
        }
    }

    public FrameLayout GetContainerView() {
        return this.fullscreenContainerViewGroup;
    }

    public void addCloseButton(int i10, byte[] bArr) {
        this.closeButton = new ImageButton(this.theAppContext);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        float f10 = this.theAppContext.getResources().getDisplayMetrics().density;
        int width = (int) ((bitmapDecodeByteArray.getWidth() * f10) / 2.0f);
        int height = (int) ((bitmapDecodeByteArray.getHeight() * f10) / 2.0f);
        this.closeButton.setImageBitmap(Bitmap.createScaledBitmap(bitmapDecodeByteArray, width, height, true));
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.anzu.sdk.AnzuWebView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    Anzu.interstitialCallback("close");
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        });
        this.closeButton.setBackgroundColor(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
        int i11 = (int) (f10 * 10.0f);
        layoutParams.setMargins(i11, i11, i11, i11);
        FrameLayout frameLayout = this.webviewContainerViewGroup;
        if (frameLayout != null) {
            frameLayout.addView(this.closeButton, layoutParams);
            this.closeButton.bringToFront();
            this.webviewContainerViewGroup.requestLayout();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.isDrawable) {
            super.draw(canvas);
        }
    }

    void eval(String str) {
        if (str.isEmpty()) {
            return;
        }
        evaluateJavascript(str, new ValueCallback<String>() { // from class: com.anzu.sdk.AnzuWebView.4
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str2) {
                str2.compareTo("null");
            }
        });
    }

    void html(String str, int i10, int i11) {
        if (str != null) {
            resize(i10, i11);
            Anzu.Log("WebView loading html (" + i10 + "x" + i11 + ") len: " + str.length());
            try {
                loadData(Base64.encodeToString(str.getBytes("UTF-8"), 0), "text/html; charset=utf-8", "base64");
            } catch (UnsupportedEncodingException unused) {
                try {
                    loadData(str, "text/html; charset=utf-8", null);
                } catch (Exception e10) {
                    Anzu.Log("Exception loading html: " + e10);
                }
            } catch (Exception e11) {
                Log.println(6, "ANZU", "Exception loading base64 html: " + e11);
            }
        }
    }

    public void removeFromViewHierarchy() {
        loadData("", "text/html; charset=utf-8", null);
        if (this.fullscreenContainerViewGroup != null) {
            Anzu.Log("WebView is removed from view hierarchy");
            this.webviewContainerViewGroup.removeView(this);
            ImageButton imageButton = this.closeButton;
            if (imageButton != null) {
                this.webviewContainerViewGroup.removeView(imageButton);
                this.closeButton = null;
            }
            this.fullscreenContainerViewGroup.removeView(this.webviewContainerViewGroup);
            ViewGroup viewGroup = (ViewGroup) this.fullscreenContainerViewGroup.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.fullscreenContainerViewGroup);
            }
            this.fullscreenContainerViewGroup = null;
        }
    }

    public void resize(int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            return;
        }
        if (this.viewWidth == i10 && this.viewHeight == i11) {
            return;
        }
        this.viewWidth = i10;
        this.viewHeight = i11;
        FrameLayout frameLayout = this.webviewContainerViewGroup;
        if (frameLayout != null) {
            if (i10 == 0 || i11 == 0) {
                i10 = -1;
                i11 = -1;
            }
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i10;
                layoutParams.height = i11;
                Anzu.Log("WebView resize to " + i10 + "x" + i11);
                this.webviewContainerViewGroup.setLayoutParams(layoutParams);
                ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = i10;
                    layoutParams2.height = i11;
                    setLayoutParams(layoutParams2);
                }
                Anzu.Log("WebView Final LayoutParams: " + getLayoutParams().width + "x" + getLayoutParams().height);
            }
        }
    }

    public void setWrapper(PersistentAnzuWebView persistentAnzuWebView) {
        this.wrapper = persistentAnzuWebView;
    }

    public void show() {
        this.shouldBeSetVisible = true;
        if (this.didFinish) {
            setVisibility(0);
        }
    }
}
