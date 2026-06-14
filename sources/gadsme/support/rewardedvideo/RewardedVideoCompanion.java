package gadsme.support.rewardedvideo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes8.dex */
public class RewardedVideoCompanion extends FrameLayout {
    private static final float MAX_SCALE_FACTOR = 2.0f;
    private String mCompanionContent;
    private String mCompanionUrl;
    private ExecutorService mExecutor;
    private Handler mHandler;
    private ImageView mImageView;
    private boolean mIsHtml;
    private boolean mIsLoaded;
    private Listener mListener;
    private int mMaxHeight;
    private int mMaxWidth;
    private int mOriginalHeight;
    private int mOriginalWidth;
    private WebView mWebView;

    public interface Listener {
        void onCompanionClick(String str);
    }

    public RewardedVideoCompanion(Context context, String str, String str2, int i10, int i11, boolean z10) {
        super(context);
        this.mMaxWidth = 0;
        this.mMaxHeight = 0;
        this.mCompanionUrl = str;
        this.mCompanionContent = str2;
        float f10 = context.getResources().getDisplayMetrics().density;
        this.mOriginalWidth = Math.round(i10 * f10);
        this.mOriginalHeight = Math.round(i11 * f10);
        this.mIsHtml = z10;
        this.mIsLoaded = false;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mExecutor = Executors.newSingleThreadExecutor();
        setBackgroundColor(0);
        setClipChildren(true);
        setClickable(true);
        if (this.mIsHtml) {
            return;
        }
        setOnClickListener(new View.OnClickListener() { // from class: gadsme.support.rewardedvideo.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54865a.lambda$new$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadImageContent$1(Bitmap bitmap) {
        this.mImageView.setImageBitmap(bitmap);
        this.mIsLoaded = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadImageContent$2() {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.mCompanionUrl).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();
            final Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
            inputStream.close();
            if (bitmapDecodeStream != null) {
                this.mHandler.post(new Runnable() { // from class: gadsme.support.rewardedvideo.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54863a.lambda$loadImageContent$1(bitmapDecodeStream);
                    }
                });
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onCompanionClick(null);
        }
    }

    private void loadHtmlContent() {
        WebView webView = new WebView(getContext());
        this.mWebView = webView;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        this.mWebView.setBackgroundColor(0);
        this.mWebView.setVerticalScrollBarEnabled(false);
        this.mWebView.setHorizontalScrollBarEnabled(false);
        this.mWebView.setWebViewClient(new WebViewClient() { // from class: gadsme.support.rewardedvideo.RewardedVideoCompanion.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                RewardedVideoCompanion.this.mIsLoaded = true;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                String string = webResourceRequest.getUrl().toString();
                if (RewardedVideoCompanion.this.mListener == null) {
                    return true;
                }
                RewardedVideoCompanion.this.mListener.onCompanionClick(string);
                return true;
            }
        });
        addView(this.mWebView, new FrameLayout.LayoutParams(-1, -1));
        String str = this.mCompanionContent;
        if (str != null && !str.isEmpty()) {
            this.mWebView.loadDataWithBaseURL(null, this.mCompanionContent, "text/html", "UTF-8", null);
            this.mIsLoaded = true;
            return;
        }
        String str2 = this.mCompanionUrl;
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        this.mWebView.loadUrl(this.mCompanionUrl);
        this.mIsLoaded = true;
    }

    private void loadImageContent() {
        String str = this.mCompanionUrl;
        if (str == null || str.isEmpty()) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.mImageView = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        addView(this.mImageView, new FrameLayout.LayoutParams(-1, -1));
        this.mExecutor.execute(new Runnable() { // from class: gadsme.support.rewardedvideo.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f54862a.lambda$loadImageContent$2();
            }
        });
    }

    public void destroy() {
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.stopLoading();
            this.mWebView.destroy();
            this.mWebView = null;
        }
        ExecutorService executorService = this.mExecutor;
        if (executorService != null) {
            executorService.shutdown();
            this.mExecutor = null;
        }
        this.mImageView = null;
        this.mListener = null;
    }

    public void loadCompanion() {
        if (this.mIsLoaded) {
            return;
        }
        if (this.mIsHtml) {
            loadHtmlContent();
        } else {
            loadImageContent();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14 = this.mOriginalWidth;
        if (i14 <= 0 || (i12 = this.mOriginalHeight) <= 0) {
            super.onMeasure(i10, i11);
            return;
        }
        float f10 = i14 / i12;
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824 && mode2 != 1073741824) {
            float f11 = size;
            i13 = (int) (f11 / f10);
            int i15 = this.mMaxHeight;
            if (i15 <= 0 || i13 <= i15) {
                size2 = i13;
            } else {
                float f12 = i15 * f10;
                if (f12 <= f11) {
                    f11 = f12;
                }
                size = (int) f11;
                size2 = i15;
            }
        } else if (mode2 == 1073741824 && mode != 1073741824) {
            float f13 = size2;
            int i16 = (int) (f13 * f10);
            int i17 = this.mMaxWidth;
            if (i17 <= 0 || i16 <= i17) {
                size = i16;
            } else {
                float f14 = i17 / f10;
                if (f14 <= f13) {
                    f13 = f14;
                }
                size2 = (int) f13;
                size = i17;
            }
        } else if (mode != 1073741824 || mode2 != 1073741824) {
            if (size <= 0) {
                size = this.mOriginalWidth;
            }
            if (size2 <= 0) {
                size2 = this.mOriginalHeight;
            }
            float f15 = size;
            float f16 = size2;
            if (f10 > f15 / f16) {
                size2 = (int) (f15 / f10);
            } else {
                size = (int) (f16 * f10);
            }
            int i18 = this.mMaxWidth;
            if (i18 > 0 && size > i18) {
                size2 = (int) (i18 / f10);
                size = i18;
            }
            i13 = this.mMaxHeight;
            if (i13 > 0 && size2 > i13) {
                size = (int) (i13 * f10);
                size2 = i13;
            }
        }
        int i19 = (int) (this.mOriginalWidth * 2.0f);
        int i20 = (int) (this.mOriginalHeight * 2.0f);
        if (size > i19 || size2 > i20) {
            float f17 = size;
            float f18 = size2;
            float fMin = Math.min(i19 / f17, i20 / f18);
            size = (int) (f17 * fMin);
            size2 = (int) (f18 * fMin);
        }
        setMeasuredDimension(size, size2);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    public void setListener(Listener listener) {
        this.mListener = listener;
    }

    public void setMaxSize(int i10, int i11) {
        this.mMaxWidth = i10;
        this.mMaxHeight = i11;
        requestLayout();
    }
}
