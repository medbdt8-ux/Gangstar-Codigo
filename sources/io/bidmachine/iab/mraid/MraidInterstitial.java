package io.bidmachine.iab.mraid;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.measurer.MraidAdMeasurer;
import io.bidmachine.iab.mraid.m;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.util.UiUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
public class MraidInterstitial {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicInteger f56531k = new AtomicInteger(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final /* synthetic */ boolean f56532l = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f56536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f56537e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56533a = f56531k.getAndIncrement();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f56538f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f56539g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f56540h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f56541i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f56542j = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f56534b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n f56535c = new c();

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m.a f56543a = new m.a(MraidPlacementType.INTERSTITIAL);

        public a() {
        }

        public MraidInterstitial build(@NonNull Context context) {
            this.f56543a.setListener(MraidInterstitial.this.f56535c);
            MraidInterstitial.this.f56536d = this.f56543a.build(context);
            return MraidInterstitial.this;
        }

        public a forceUseNativeCloseButton(boolean z10) {
            this.f56543a.forceUseNativeCloseButton(z10);
            return this;
        }

        public a setAdMeasurer(@Nullable MraidAdMeasurer mraidAdMeasurer) {
            this.f56543a.setAdMeasurer(mraidAdMeasurer);
            return this;
        }

        public a setAllowedNativeFeatures(@Nullable String[] strArr) {
            this.f56543a.setAllowedNativeFeatures(strArr);
            return this;
        }

        public a setBaseUrl(String str) {
            this.f56543a.setBaseUrl(str);
            return this;
        }

        public a setCacheControl(@NonNull CacheControl cacheControl) {
            this.f56543a.setCacheControl(cacheControl);
            return this;
        }

        public a setCloseStyle(@Nullable IabElementStyle iabElementStyle) {
            this.f56543a.setCloseStyle(iabElementStyle);
            return this;
        }

        public a setCloseTime(float f10) {
            this.f56543a.setCloseTimeSec(f10);
            return this;
        }

        public a setCountDownStyle(@Nullable IabElementStyle iabElementStyle) {
            this.f56543a.setCountDownStyle(iabElementStyle);
            return this;
        }

        public a setDurationSec(float f10) {
            this.f56543a.setDurationSec(f10);
            return this;
        }

        public a setIsTag(boolean z10) {
            this.f56543a.setIsTag(z10);
            return this;
        }

        public a setListener(f fVar) {
            MraidInterstitial.this.f56537e = fVar;
            return this;
        }

        public a setLoadingStyle(@Nullable IabElementStyle iabElementStyle) {
            this.f56543a.setLoadingStyle(iabElementStyle);
            return this;
        }

        public a setPageFinishedScript(String str) {
            this.f56543a.setPageFinishedScript(str);
            return this;
        }

        public a setPlaceholderTimeoutSec(float f10) {
            this.f56543a.setPlaceholderTimeoutSec(f10);
            return this;
        }

        public a setProductLink(String str) {
            this.f56543a.setProductLink(str);
            return this;
        }

        public a setProgressStyle(@Nullable IabElementStyle iabElementStyle) {
            this.f56543a.setProgressStyle(iabElementStyle);
            return this;
        }

        public a setR1(boolean z10) {
            this.f56543a.setR1(z10);
            return this;
        }

        public a setR2(boolean z10) {
            this.f56543a.setR2(z10);
            return this;
        }
    }

    private class c implements n {
        private c() {
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onCalendarEvent(m mVar, String str, e7.d dVar) {
            MraidLog.d("MraidInterstitial", "ViewListener - onCalendarEvent (%s)", str);
            if (MraidInterstitial.this.f56537e != null) {
                MraidInterstitial.this.f56537e.onCalendarEvent(MraidInterstitial.this, str, dVar);
            }
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onClose(m mVar) {
            MraidLog.d("MraidInterstitial", "ViewListener - onClose", new Object[0]);
            MraidInterstitial.this.c();
            MraidInterstitial.this.g();
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onExpand(m mVar) {
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onExpired(m mVar, IabError iabError) {
            MraidLog.d("MraidInterstitial", "ViewListener - onExpired (%s)", iabError);
            if (MraidInterstitial.this.f56537e != null) {
                MraidInterstitial.this.f56537e.onExpired(MraidInterstitial.this, iabError);
            }
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onLoadFailed(m mVar, IabError iabError) {
            MraidLog.d("MraidInterstitial", "ViewListener - onLoadFailed (%s)", iabError);
            MraidInterstitial.this.c();
            MraidInterstitial.this.f(iabError);
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onLoaded(m mVar) {
            MraidLog.d("MraidInterstitial", "ViewListener - onLoaded", new Object[0]);
            MraidInterstitial.this.j();
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onOpenPrivacySheet(m mVar, PrivacySheetParams privacySheetParams) {
            MraidLog.d("MraidInterstitial", "ViewListener - onOpenPrivacySheet (%s)", privacySheetParams.toString());
            if (MraidInterstitial.this.f56537e != null) {
                MraidInterstitial.this.f56537e.onOpenPrivacySheet(MraidInterstitial.this, privacySheetParams);
            }
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onOpenUrl(m mVar, String str, e7.d dVar) {
            MraidLog.d("MraidInterstitial", "ViewListener - onOpenBrowser (%s)", str);
            if (MraidInterstitial.this.f56537e != null) {
                MraidInterstitial.this.f56537e.onOpenUrl(MraidInterstitial.this, str, dVar);
            }
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onPlayVideo(m mVar, String str) {
            MraidLog.d("MraidInterstitial", "ViewListener - onPlayVideo (%s)", str);
            if (MraidInterstitial.this.f56537e != null) {
                MraidInterstitial.this.f56537e.onPlayVideo(MraidInterstitial.this, str);
            }
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onShowFailed(m mVar, IabError iabError) {
            MraidLog.d("MraidInterstitial", "ViewListener - onShowFailed (%s)", iabError);
            MraidInterstitial.this.c();
            MraidInterstitial.this.h(iabError);
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onShown(m mVar) {
            MraidLog.d("MraidInterstitial", "ViewListener - onShown", new Object[0]);
            MraidInterstitial.this.l();
        }

        @Override // io.bidmachine.iab.mraid.n
        public void onStorePicture(m mVar, String str, e7.d dVar) {
            MraidLog.d("MraidInterstitial", "ViewListener - onCalendarEvent (%s)", str);
            if (MraidInterstitial.this.f56537e != null) {
                MraidInterstitial.this.f56537e.onStorePicture(MraidInterstitial.this, str, dVar);
            }
        }
    }

    private MraidInterstitial() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        m mVar;
        Activity activityPeekActivity;
        if (!this.f56542j || (mVar = this.f56536d) == null || (activityPeekActivity = mVar.peekActivity()) == null) {
            return;
        }
        UiUtils.finishActivityWithoutAnimation(activityPeekActivity);
    }

    @NonNull
    public static a newBuilder() {
        return new MraidInterstitial().new a();
    }

    public boolean canBeClosed() {
        m mVar = this.f56536d;
        return mVar == null || mVar.canBeClosed() || isReceivedError();
    }

    void d(Activity activity, ViewGroup viewGroup, boolean z10, boolean z11) {
        if (!isReady()) {
            if (activity != null && z10) {
                UiUtils.finishActivityWithoutAnimation(activity);
            }
            k(IabError.incorrectState("Interstitial is not ready"));
            MraidLog.w("MraidInterstitial", "Show failed: interstitial is not ready", new Object[0]);
            return;
        }
        if (!f56532l && this.f56536d == null) {
            throw new AssertionError();
        }
        this.f56541i = z11;
        this.f56542j = z10;
        Utils.removeFromParent(this.f56536d);
        viewGroup.addView(this.f56536d, new ViewGroup.LayoutParams(-1, -1));
        this.f56536d.show(activity);
    }

    public void destroy() {
        MraidLog.d("MraidInterstitial", "destroy", new Object[0]);
        this.f56538f = false;
        this.f56537e = null;
        m mVar = this.f56536d;
        if (mVar != null) {
            mVar.destroy();
            this.f56536d = null;
        }
    }

    public void dispatchClose() {
        if (this.f56536d == null || !canBeClosed()) {
            return;
        }
        this.f56536d.V();
    }

    void e(Activity activity, boolean z10) {
        d(activity, (ViewGroup) activity.findViewById(R.id.content), true, z10);
    }

    void f(IabError iabError) {
        this.f56538f = false;
        this.f56540h = true;
        f fVar = this.f56537e;
        if (fVar != null) {
            fVar.onLoadFailed(this, iabError);
        }
    }

    void g() {
        if (isClosed()) {
            return;
        }
        this.f56539g = true;
        f fVar = this.f56537e;
        if (fVar != null) {
            fVar.onClose(this);
        }
        if (this.f56541i) {
            destroy();
        }
    }

    void h(IabError iabError) {
        this.f56538f = false;
        this.f56540h = true;
        k(iabError);
    }

    public boolean isClosed() {
        return this.f56539g;
    }

    public boolean isReady() {
        return this.f56538f && this.f56536d != null;
    }

    public boolean isReceivedError() {
        return this.f56540h;
    }

    public boolean isShown() {
        return this.f56534b.get();
    }

    void j() {
        this.f56538f = true;
        f fVar = this.f56537e;
        if (fVar != null) {
            fVar.onLoaded(this);
        }
    }

    void k(IabError iabError) {
        f fVar = this.f56537e;
        if (fVar != null) {
            fVar.onShowFailed(this, iabError);
        }
    }

    void l() {
        this.f56534b.set(true);
        f fVar = this.f56537e;
        if (fVar != null) {
            fVar.onShown(this);
        }
    }

    public void load(@Nullable String str) {
        m mVar = this.f56536d;
        if (mVar == null) {
            throw new IllegalStateException("MraidView not created (mraidView == null)");
        }
        mVar.load(str);
    }

    @Nullable
    public Context peekContext() {
        m mVar = this.f56536d;
        if (mVar == null) {
            return null;
        }
        return mVar.peekContext();
    }

    public void show(@Nullable Context context, @Nullable MraidType mraidType) {
        MraidActivity.show(context, this, mraidType);
    }

    public void showInView(@NonNull ViewGroup viewGroup, boolean z10) {
        d(null, viewGroup, false, z10);
    }
}
