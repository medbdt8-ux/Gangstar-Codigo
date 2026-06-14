package com.audiomob.sdk.services;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import com.audiomob.sdk.data.responses.AdCompanionBanner;
import com.audiomob.sdk.managers.ClickthroughManager;
import com.audiomob.sdk.managers.UiManager;
import com.audiomob.sdk.services.BannerLoadResult;
import com.audiomob.sdk.services.exceptionhandler.ErrorHandler;
import com.audiomob.sdk.services.exceptionhandler.UnknownError;
import com.bumptech.glide.Glide;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import g0.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class BannerLoaderService {

    @NotNull
    private final ClickthroughManager clickthroughManager;

    @NotNull
    private final Context context;

    @Nullable
    private WebView currentWebView;

    @NotNull
    private final ErrorHandler errorHandler;
    private boolean isCancelled;

    public BannerLoaderService(@NotNull Context context, @NotNull ErrorHandler errorHandler, @NotNull ClickthroughManager clickthroughManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        Intrinsics.checkNotNullParameter(clickthroughManager, "clickthroughManager");
        this.context = context;
        this.errorHandler = errorHandler;
        this.clickthroughManager = clickthroughManager;
    }

    private final ImageView createImageView() {
        ImageView imageView = new ImageView(this.context);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setClickable(false);
        return imageView;
    }

    @SuppressLint({"ClickableViewAccessibility", "SetJavaScriptEnabled"})
    private final WebView createWebView(String str) {
        WebView webView = new WebView(this.context);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setTextZoom(100);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccess(false);
        settings.setDomStorageEnabled(false);
        webView.setInitialScale(100);
        ClickthroughManager clickthroughManager = this.clickthroughManager;
        Context context = webView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        webView.setWebViewClient(new UiManager.CustomWebViewClient(clickthroughManager, context, str));
        webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.audiomob.sdk.services.a
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return BannerLoaderService.createWebView$lambda$7$lambda$6(view, motionEvent);
            }
        });
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createWebView$lambda$7$lambda$6(View view, MotionEvent motionEvent) {
        return motionEvent != null && motionEvent.getAction() == 2;
    }

    private final void destroyCurrentWebView() {
        WebView webView = this.currentWebView;
        if (webView != null) {
            webView.stopLoading();
            webView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
            ViewParent parent = webView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
            webView.destroy();
        }
        this.currentWebView = null;
    }

    private final boolean isGifMimeType(String str) {
        return str != null && j.equals(str, "image/gif", true);
    }

    private final void loadFallBackBannerImmediately(ViewGroup viewGroup, Drawable drawable, oc.a aVar, l lVar) {
        if (((Boolean) aVar.invoke()).booleanValue()) {
            return;
        }
        ImageView imageViewCreateImageView = createImageView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(imageViewCreateImageView);
            viewGroup.setVisibility(0);
        }
        loadFallbackBanner(imageViewCreateImageView, drawable, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadFallbackBanner(ImageView imageView, Drawable drawable, l lVar) {
        imageView.setImageDrawable(drawable);
        imageView.setVisibility(0);
        if (drawable == null) {
            lVar.invoke(new BannerLoadResult.Fallback(null));
        } else {
            lVar.invoke(new BannerLoadResult.Fallback(drawableToBitmap(drawable)));
        }
    }

    private final void loadGifImage(String str, final ImageView imageView, final Drawable drawable, final oc.a aVar, final l lVar) {
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Glide.with(this.context).asGif().load(str).into(new c() { // from class: com.audiomob.sdk.services.BannerLoaderService.loadGifImage.1
            @Override // g0.c, g0.i
            public void onLoadCleared(@Nullable Drawable drawable2) {
                ImageView imageView2 = imageView;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(drawable2);
                }
            }

            @Override // g0.c, g0.i
            public void onLoadFailed(@Nullable Drawable drawable2) {
                if (BannerLoaderService.this.isCancelled || ((Boolean) aVar.invoke()).booleanValue()) {
                    return;
                }
                Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                if (ref$BooleanRef2.element) {
                    return;
                }
                ref$BooleanRef2.element = true;
                ImageView imageView2 = imageView;
                if (imageView2 != null) {
                    Glide.with(BannerLoaderService.this.context).clear(imageView2);
                }
                ImageView imageView3 = imageView;
                if (imageView3 != null) {
                    BannerLoaderService.this.loadFallbackBanner(imageView3, drawable, lVar);
                } else {
                    Drawable drawable3 = drawable;
                    lVar.invoke(new BannerLoadResult.Fallback(drawable3 != null ? BannerLoaderService.this.drawableToBitmap(drawable3) : null));
                }
                ErrorHandler.DefaultImpls.recordError$default(BannerLoaderService.this.errorHandler, new UnknownError(600, "Failed to load gif image"), null, null, 6, null);
            }

            @Override // g0.c, g0.i
            public void onResourceReady(@NotNull c0.c resource, @Nullable com.bumptech.glide.request.transition.c cVar) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                if (BannerLoaderService.this.isCancelled || ((Boolean) aVar.invoke()).booleanValue() || ref$BooleanRef.element) {
                    return;
                }
                ImageView imageView2 = imageView;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(resource);
                    imageView2.setVisibility(0);
                    resource.start();
                }
                Drawable drawable2 = drawable;
                lVar.invoke(new BannerLoadResult.Success(drawable2 != null ? BannerLoaderService.this.drawableToBitmap(drawable2) : null));
            }
        });
    }

    private final void loadHtmlBanner(String str, ViewGroup viewGroup, String str2, oc.a aVar, l lVar) {
        if (((Boolean) aVar.invoke()).booleanValue()) {
            return;
        }
        destroyCurrentWebView();
        WebView webViewCreateWebView = createWebView(str2);
        webViewCreateWebView.loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
        this.currentWebView = webViewCreateWebView;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(webViewCreateWebView);
            viewGroup.setVisibility(0);
        }
        lVar.invoke(new BannerLoadResult.Success(null));
    }

    private final void loadImageBanner(String str, String str2, ViewGroup viewGroup, Drawable drawable, oc.a aVar, l lVar) {
        if (((Boolean) aVar.invoke()).booleanValue()) {
            return;
        }
        ImageView imageViewCreateImageView = createImageView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(imageViewCreateImageView);
            viewGroup.setVisibility(0);
        }
        if (isGifMimeType(str2)) {
            loadGifImage(str, imageViewCreateImageView, drawable, aVar, lVar);
        } else {
            loadStaticImage(str, imageViewCreateImageView, drawable, aVar, lVar);
        }
    }

    private final void loadStaticImage(String str, final ImageView imageView, final Drawable drawable, final oc.a aVar, final l lVar) {
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Glide.with(this.context).load(str).into(new c() { // from class: com.audiomob.sdk.services.BannerLoaderService.loadStaticImage.1
            @Override // g0.c, g0.i
            public void onLoadCleared(@Nullable Drawable drawable2) {
                ImageView imageView2 = imageView;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(drawable2);
                }
            }

            @Override // g0.c, g0.i
            public void onLoadFailed(@Nullable Drawable drawable2) {
                if (BannerLoaderService.this.isCancelled || ((Boolean) aVar.invoke()).booleanValue()) {
                    return;
                }
                Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                if (ref$BooleanRef2.element) {
                    return;
                }
                ref$BooleanRef2.element = true;
                ImageView imageView2 = imageView;
                if (imageView2 != null) {
                    Glide.with(BannerLoaderService.this.context).clear(imageView2);
                }
                ImageView imageView3 = imageView;
                if (imageView3 != null) {
                    BannerLoaderService.this.loadFallbackBanner(imageView3, drawable, lVar);
                } else {
                    Drawable drawable3 = drawable;
                    lVar.invoke(new BannerLoadResult.Fallback(drawable3 != null ? BannerLoaderService.this.drawableToBitmap(drawable3) : null));
                }
                ErrorHandler.DefaultImpls.recordError$default(BannerLoaderService.this.errorHandler, new UnknownError(600, "Failed to load image"), null, null, 6, null);
            }

            @Override // g0.c, g0.i
            public void onResourceReady(@NotNull Drawable resource, @Nullable com.bumptech.glide.request.transition.c cVar) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                if (BannerLoaderService.this.isCancelled || ((Boolean) aVar.invoke()).booleanValue() || ref$BooleanRef.element) {
                    return;
                }
                ImageView imageView2 = imageView;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(resource);
                    imageView2.setVisibility(0);
                }
                lVar.invoke(new BannerLoadResult.Success(resource instanceof BitmapDrawable ? ((BitmapDrawable) resource).getBitmap() : null));
            }
        });
    }

    private final void resetCancellationState() {
        this.isCancelled = false;
    }

    public final void cleanup() {
        this.isCancelled = true;
        destroyCurrentWebView();
    }

    @Nullable
    public final Bitmap drawableToBitmap(@NotNull Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final void loadBanner(@Nullable AdCompanionBanner adCompanionBanner, @NotNull String adUnitId, @Nullable ViewGroup viewGroup, @Nullable Drawable drawable, @NotNull oc.a onAdCompleted, @NotNull l callback) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(onAdCompleted, "onAdCompleted");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((Boolean) onAdCompleted.invoke()).booleanValue()) {
            return;
        }
        resetCancellationState();
        if ((adCompanionBanner != null ? adCompanionBanner.getMarkup() : null) != null) {
            loadHtmlBanner(adCompanionBanner.getMarkup(), viewGroup, adUnitId, onAdCompleted, callback);
            return;
        }
        if ((adCompanionBanner != null ? adCompanionBanner.getUrl() : null) != null) {
            loadImageBanner(adCompanionBanner.getUrl(), adCompanionBanner.getMimeType(), viewGroup, drawable, onAdCompleted, callback);
        } else if (adCompanionBanner == null) {
            loadFallBackBannerImmediately(viewGroup, drawable, onAdCompleted, callback);
        } else {
            callback.invoke(new BannerLoadResult.Failed("No banner content available"));
        }
    }
}
