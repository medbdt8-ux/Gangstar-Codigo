package io.bidmachine.nativead;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdObjectImpl;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.Executable;
import io.bidmachine.ImageData;
import io.bidmachine.ImageDataImpl;
import io.bidmachine.LabelData;
import io.bidmachine.MediaAssetType;
import io.bidmachine.PrivacySheetData;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.internal.BidMachineAssetCacheInitializer;
import io.bidmachine.nativead.utils.ImageHelper;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.util.Tag;
import io.bidmachine.util.ViewUtils;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.ViewHelper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends AdObjectImpl implements i, l, h, j, View.OnClickListener {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final WeakHashMap f63372t = new WeakHashMap(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Tag f63373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k7.b f63374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewGroup f63375c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediaView f63376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f63377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ProgressDialog f63378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f63379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f63380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Handler f63381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Runnable f63382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f63383l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f63384m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ImageDataImpl f63385n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageDataImpl f63386o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Uri f63387p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private VastRequest f63388q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private n f63389r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ga.a f63390s;

    class a implements k7.p {
        a() {
        }

        @Override // k7.p
        public boolean onViewShown() {
            return f.this.dispatchShown();
        }

        @Override // k7.p
        public void onViewTrackingFinished() {
            f.this.f63383l = true;
            f.this.dispatchImpression();
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NonNull View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NonNull View view) {
            view.removeOnAttachStateChangeListener(this);
            f.this.m();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.m();
        }
    }

    private static class d implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f63394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f63395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f63396c;

        public d(@NonNull View view) {
            this.f63394a = new WeakReference(view);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            View view2;
            if (view == null) {
                return;
            }
            int i18 = i12 - i10;
            int i19 = i13 - i11;
            if ((i18 == this.f63395b && i19 == this.f63396c) || (view2 = (View) this.f63394a.get()) == null) {
                return;
            }
            this.f63395b = i18;
            this.f63396c = i19;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams == null) {
                view2.setLayoutParams(new ViewGroup.LayoutParams(i18, i19));
                return;
            }
            layoutParams.width = i18;
            layoutParams.height = i19;
            view2.requestLayout();
        }
    }

    private final class e extends AdObjectImpl.BaseUnifiedAdCallback implements aa.m {
        e(AdProcessCallback adProcessCallback) {
            super(adProcessCallback);
        }

        @Override // aa.m
        public void onAdLoaded(@NonNull n nVar) {
            try {
                f.this.setNativeNetworkAdapter(nVar);
                if (((g) ((p) f.this.getAdRequest()).getAdRequestParameters()).isValidateAssets() && !nVar.isValid()) {
                    this.processCallback.processLoadFail(BMError.incorrectContent("Native ad does not contain all required assets"));
                } else if (nVar.isNetworkControlLoadingAssets()) {
                    this.processCallback.processLoadSuccess();
                } else {
                    f fVar = f.this;
                    fVar.q(fVar.getApplicationContext(), nVar);
                }
            } catch (Exception e10) {
                Logger.w(f.this.f63373a, e10);
                this.processCallback.processLoadFail(BMError.throwable("Exception loading native ad assets", e10));
            }
        }
    }

    f(final ContextProvider contextProvider, AdProcessCallback adProcessCallback, p pVar, b9.b bVar, aa.l lVar) {
        super(contextProvider, adProcessCallback, pVar, bVar, lVar);
        this.f63373a = new Tag("NativeAdObject");
        this.f63374b = new k7.b();
        this.f63390s = new ga.a(new ga.b() { // from class: io.bidmachine.nativead.b
            @Override // ga.b
            public final Object get() {
                return f.o(contextProvider);
            }
        });
    }

    private void g(ViewGroup viewGroup, Set set) {
        l(viewGroup);
        if (set == null || set.isEmpty()) {
            return;
        }
        WeakHashMap weakHashMap = new WeakHashMap();
        f63372t.put(viewGroup, weakHashMap);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null) {
                view.setOnClickListener(this);
                weakHashMap.put(view, this);
            }
        }
    }

    private ImageView h(View view) {
        ImageView imageView;
        if (view instanceof ImageView) {
            imageView = (ImageView) view;
        } else if (view instanceof ViewGroup) {
            ImageView imageView2 = new ImageView(view.getContext());
            imageView2.setId(100);
            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.removeAllViews();
            viewGroup.addView(imageView2, new ViewGroup.LayoutParams(-1, -1));
            imageView = imageView2;
        } else {
            imageView = null;
        }
        if (imageView != null && this.f63385n != null) {
            ImageHelper.fillImageView(imageView.getContext(), imageView, this.f63385n.getLocalUri(), this.f63385n.getImage());
        }
        return imageView;
    }

    private void i(io.bidmachine.nativead.view.p pVar) {
        if (pVar == null) {
            return;
        }
        View viewK = k(pVar.getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        ViewUtils.addSingleViewSafely(pVar, viewK, layoutParams);
    }

    private void j(ViewGroup viewGroup, RendererConfiguration rendererConfiguration) {
        Drawable watermarkDrawable;
        u(viewGroup);
        t();
        if (rendererConfiguration == null || (watermarkDrawable = rendererConfiguration.getWatermarkDrawable(getApplicationContext())) == null) {
            return;
        }
        io.bidmachine.rendering.view.b bVar = new io.bidmachine.rendering.view.b(viewGroup.getContext().getApplicationContext());
        bVar.setLayoutParams(ViewUtils.createMatchParentParams());
        bVar.setWatermark(watermarkDrawable);
        this.f63379h = bVar;
        d dVar = new d(bVar);
        this.f63380i = dVar;
        viewGroup.addOnLayoutChangeListener(dVar);
        viewGroup.addView(bVar);
    }

    private View k(Context context) {
        View viewCreateCustomMediaView;
        n nVar = this.f63389r;
        if (nVar != null && (viewCreateCustomMediaView = nVar.createCustomMediaView(context)) != null) {
            return viewCreateCustomMediaView;
        }
        MediaView mediaView = new MediaView(context);
        mediaView.setId(200);
        g gVar = (g) ((p) getAdRequest()).getAdRequestParameters();
        if (gVar.containsAssetType(MediaAssetType.Image) || gVar.containsAssetType(MediaAssetType.Video)) {
            mediaView.setNativeAdObject(this);
        }
        this.f63376e = mediaView;
        return mediaView;
    }

    private void l(ViewGroup viewGroup) {
        WeakHashMap weakHashMap = (WeakHashMap) f63372t.get(viewGroup);
        if (weakHashMap != null) {
            for (Map.Entry entry : weakHashMap.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    ((View) entry.getKey()).setOnClickListener(null);
                }
            }
            f63372t.remove(viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        Handler handler;
        ProgressDialog progressDialog = this.f63378g;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f63378g.dismiss();
            this.f63378g = null;
        }
        Runnable runnable = this.f63382k;
        if (runnable == null || (handler = this.f63381j) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f63381j = null;
        this.f63382k = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ io.bidmachine.rendering.a o(ContextProvider contextProvider) {
        return Rendering.f63546a.createRepository(BidMachineAssetCacheInitializer.getMediaFileCacheManager(contextProvider.getApplicationContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(Boolean bool) {
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(Context context, i iVar) {
        new AssetLoader(context, this.f63373a, (g) ((p) getAdRequest()).getAdRequestParameters(), getProcessCallback(), iVar, this).downloadNativeAdsImages(context);
    }

    private boolean r() {
        ProgressDialog progressDialog = this.f63378g;
        return progressDialog == null || !progressDialog.isShowing();
    }

    private void t() {
        View view = this.f63379h;
        if (view != null) {
            ViewUtils.removeFromParent(view);
            this.f63379h = null;
        }
    }

    private void u(ViewGroup viewGroup) {
        d dVar = this.f63380i;
        if (dVar != null) {
            viewGroup.removeOnLayoutChangeListener(dVar);
            this.f63380i = null;
        }
    }

    private void v(Activity activity) {
        if (this.f63375c != null && r() && Utils.canAddWindowToActivity(activity)) {
            this.f63375c.addOnAttachStateChangeListener(new b());
            ProgressDialog progressDialogShow = ProgressDialog.show(activity, "", "Loading...");
            this.f63378g = progressDialogShow;
            progressDialogShow.setProgressStyle(0);
            this.f63378g.setCancelable(false);
            this.f63382k = new c();
            Handler handler = new Handler(Looper.getMainLooper());
            this.f63381j = handler;
            handler.postDelayed(this.f63382k, 5000L);
        }
    }

    @Override // io.bidmachine.nativead.j
    public void dispatchClick() {
        getProcessCallback().processClicked();
    }

    @Override // io.bidmachine.nativead.j
    public void dispatchFillAd() {
        getProcessCallback().processFillAd();
    }

    @Override // io.bidmachine.nativead.j
    public void dispatchImpression() {
        getProcessCallback().processVisibilityTrackerImpression();
    }

    @Override // io.bidmachine.nativead.j
    public boolean dispatchShown() {
        return getProcessCallback().processVisibilityTrackerShown();
    }

    @Override // io.bidmachine.nativead.j
    public void dispatchVideoPlayFinished() {
    }

    @Override // io.bidmachine.nativead.i
    @Nullable
    public LabelData getAdLabelData() {
        n nVar = this.f63389r;
        if (nVar != null) {
            return nVar.getAdLabelData();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    @NonNull
    public String getCallToAction() {
        n nVar = this.f63389r;
        String callToAction = nVar != null ? nVar.getCallToAction() : null;
        return TextUtils.isEmpty(callToAction) ? "Install" : callToAction;
    }

    @Override // io.bidmachine.nativead.i
    @Nullable
    public String getClickUrl() {
        n nVar = this.f63389r;
        if (nVar != null) {
            return nVar.getClickUrl();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    @Nullable
    public String getDescription() {
        n nVar = this.f63389r;
        if (nVar != null) {
            return nVar.getDescription();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    @Nullable
    public ImageData getIcon() {
        return this.f63385n;
    }

    @Override // io.bidmachine.nativead.l, io.bidmachine.nativead.m
    @Nullable
    public Drawable getIconDrawable() {
        ImageDataImpl imageDataImpl = this.f63385n;
        if (imageDataImpl != null) {
            return imageDataImpl.getImage();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.l, io.bidmachine.nativead.m
    @Nullable
    public Uri getIconUri() {
        ImageDataImpl imageDataImpl = this.f63385n;
        if (imageDataImpl != null) {
            return imageDataImpl.getLocalUri();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.l, io.bidmachine.nativead.m
    @Nullable
    public Drawable getImageDrawable() {
        ImageDataImpl imageDataImpl = this.f63386o;
        if (imageDataImpl != null) {
            return imageDataImpl.getImage();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.l, io.bidmachine.nativead.m
    @Nullable
    public Uri getImageUri() {
        ImageDataImpl imageDataImpl = this.f63386o;
        if (imageDataImpl != null) {
            return imageDataImpl.getLocalUri();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    @Nullable
    public ImageData getMainImage() {
        return this.f63386o;
    }

    @Override // io.bidmachine.nativead.i
    @Nullable
    public PrivacySheetData getPrivacySheetData() {
        n nVar = this.f63389r;
        if (nVar != null) {
            return nVar.getPrivacySheetData();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.h
    @Nullable
    public View getProviderView(@NonNull Context context) {
        n nVar;
        if (this.f63377f == null && (nVar = this.f63389r) != null) {
            this.f63377f = nVar.createProviderView(context);
        }
        return this.f63377f;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    public float getRating() {
        n nVar = this.f63389r;
        if (nVar != null) {
            return nVar.getRating();
        }
        return -1.0f;
    }

    @NonNull
    public Tag getTag() {
        return this.f63373a;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    @Nullable
    public String getTitle() {
        n nVar = this.f63389r;
        if (nVar != null) {
            return nVar.getTitle();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.l
    @Nullable
    public VastRequest getVastRequest() {
        return this.f63388q;
    }

    @Override // io.bidmachine.nativead.i
    @Nullable
    public String getVideoAdm() {
        n nVar = this.f63389r;
        if (nVar != null) {
            return nVar.getVideoAdm();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.l, io.bidmachine.nativead.m
    @Nullable
    public Uri getVideoUri() {
        return this.f63387p;
    }

    @Override // io.bidmachine.nativead.i
    @Nullable
    public String getVideoUrl() {
        n nVar = this.f63389r;
        if (nVar != null) {
            return nVar.getVideoUrl();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    public boolean hasVideo() {
        n nVar;
        return this.f63387p != null || ((nVar = this.f63389r) != null && nVar.hasVideo());
    }

    @Override // io.bidmachine.nativead.h
    public boolean isViewRegistered() {
        return this.f63384m;
    }

    boolean n(ViewGroup viewGroup, View view, io.bidmachine.nativead.view.p pVar) {
        if (viewGroup == null) {
            Logger.d(this.f63373a, "NativeAdView cannot be null. NativeAd is NOT registered");
            return false;
        }
        if (view == null && pVar == null) {
            Logger.d(this.f63373a, "ImageView or NativeMediaView cannot be null. NativeAd is NOT registered");
            return false;
        }
        if (view != null && !ViewHelper.belongTo(viewGroup, view)) {
            Logger.d(this.f63373a, "ImageView should belong to NativeAdView");
        }
        if (pVar == null || ViewHelper.belongTo(viewGroup, pVar)) {
            return true;
        }
        Logger.d(this.f63373a, "NativeMediaView should belong to NativeAdView");
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dispatchClick();
    }

    @Override // io.bidmachine.AdObjectImpl, b9.a
    public void onClicked() {
        super.onClicked();
        String clickUrl = getClickUrl();
        if (TextUtils.isEmpty(clickUrl)) {
            return;
        }
        v(getActivity());
        UrlHandler.openUrl(getApplicationContext(), clickUrl, new io.bidmachine.util.m() { // from class: io.bidmachine.nativead.c
            @Override // io.bidmachine.util.m
            public final void onExecute(Object obj) {
                this.f63371a.p((Boolean) obj);
            }
        });
    }

    @Override // io.bidmachine.AdObjectImpl, b9.a
    public void onDestroy() {
        try {
            super.onDestroy();
            unregisterView();
            Utils.ifNotNull(this.f63385n, new Executable() { // from class: io.bidmachine.nativead.d
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((ImageDataImpl) obj).destroy();
                }
            });
            Utils.ifNotNull(this.f63386o, new Executable() { // from class: io.bidmachine.nativead.d
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((ImageDataImpl) obj).destroy();
                }
            });
            Utils.ifNotNull(this.f63389r, new Executable() { // from class: io.bidmachine.nativead.e
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((n) obj).destroy();
                }
            });
            this.f63385n = null;
            this.f63386o = null;
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // io.bidmachine.nativead.h
    public void registerView(@NonNull ViewGroup viewGroup, @Nullable View view, @Nullable io.bidmachine.nativead.view.p pVar, @Nullable Set<View> set) {
        s(viewGroup, view, pVar, set, null);
    }

    void s(ViewGroup viewGroup, View view, io.bidmachine.nativead.view.p pVar, Set set, RendererConfiguration rendererConfiguration) {
        try {
            if (!n(viewGroup, view, pVar)) {
                getProcessCallback().processShowFail(BMError.internal("Native ad views are invalid"));
                return;
            }
            g(viewGroup, set);
            ImageView imageViewH = h(view);
            i(pVar);
            this.f63375c = viewGroup;
            if (!this.f63383l) {
                getProcessCallback().processStartVisibilityTracker();
                this.f63374b.startTracking(viewGroup, getParams().getVisibilityParams(), new a());
                dispatchFillAd();
            }
            MediaView mediaView = this.f63376e;
            if (mediaView != null) {
                mediaView.onViewAppearOnScreen();
                this.f63376e.startVideoVisibilityCheckerTimer();
            }
            n nVar = this.f63389r;
            if (nVar != null) {
                nVar.registerNative(viewGroup, imageViewH, pVar, set);
            }
            j(viewGroup, rendererConfiguration);
            View view2 = this.f63379h;
            if (view2 != null) {
                view2.bringToFront();
            }
            this.f63384m = true;
        } catch (Throwable th) {
            Logger.w(this.f63373a, th);
            unregisterView();
            getProcessCallback().processShowFail(BMError.throwable("Exception registering view for native ad object", th));
        }
    }

    @Override // io.bidmachine.nativead.l
    public void setIconBitmap(@Nullable Bitmap bitmap) {
        ImageDataImpl imageDataImpl = this.f63385n;
        if (imageDataImpl != null) {
            imageDataImpl.setImage(new BitmapDrawable(getApplicationContext().getResources(), bitmap));
        }
    }

    @Override // io.bidmachine.nativead.l
    public void setIconUri(@Nullable Uri uri) {
        ImageDataImpl imageDataImpl = this.f63385n;
        if (imageDataImpl != null) {
            imageDataImpl.setLocalUri(uri);
        }
    }

    @Override // io.bidmachine.nativead.l
    public void setImageBitmap(@Nullable Bitmap bitmap) {
        ImageDataImpl imageDataImpl = this.f63386o;
        if (imageDataImpl != null) {
            imageDataImpl.setImage(new BitmapDrawable(getApplicationContext().getResources(), bitmap));
        }
    }

    @Override // io.bidmachine.nativead.l
    public void setImageUri(@Nullable Uri uri) {
        ImageDataImpl imageDataImpl = this.f63386o;
        if (imageDataImpl != null) {
            imageDataImpl.setLocalUri(uri);
        }
    }

    public void setNativeNetworkAdapter(@Nullable n nVar) {
        this.f63389r = nVar;
        if (nVar != null) {
            this.f63385n = new ImageDataImpl(nVar.getIcon());
            this.f63386o = new ImageDataImpl(nVar.getMainImage());
        }
    }

    @Override // io.bidmachine.nativead.l
    public void setVastRequest(@Nullable VastRequest vastRequest) {
        this.f63388q = vastRequest;
    }

    @Override // io.bidmachine.nativead.l
    public void setVideoUri(@Nullable Uri uri) {
        this.f63387p = uri;
    }

    @Override // io.bidmachine.nativead.h
    public void unregisterView() {
        try {
            this.f63374b.stopTracking();
            ViewGroup viewGroup = this.f63375c;
            if (viewGroup != null) {
                u(viewGroup);
                l(this.f63375c);
                this.f63375c = null;
            }
            MediaView mediaView = this.f63376e;
            if (mediaView != null) {
                mediaView.stopVideoVisibilityCheckerTimer();
                this.f63376e.release();
                this.f63376e = null;
            }
            n nVar = this.f63389r;
            if (nVar != null) {
                nVar.unregisterNative();
            }
            t();
            this.f63384m = false;
        } catch (Throwable th) {
            Logger.w(this.f63373a, th);
        }
    }

    @Override // io.bidmachine.AdObjectImpl, b9.a
    @NonNull
    public aa.m createUnifiedCallback(@NonNull AdProcessCallback adProcessCallback) {
        return new e(adProcessCallback);
    }
}
