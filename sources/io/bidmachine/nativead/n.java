package io.bidmachine.nativead;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.ImageData;
import io.bidmachine.LabelData;
import io.bidmachine.PrivacySheetData;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class n implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f63400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f63401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f63402c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageData f63404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageData f63405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f63406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f63407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f63408j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f63409k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private LabelData f63411m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private PrivacySheetData f63412n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f63403e = -1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f63410l = true;

    @Nullable
    public ViewGroup configureContainer(@NonNull Context context) {
        return null;
    }

    @Nullable
    public View createCustomMediaView(@NonNull Context context) {
        return null;
    }

    @Nullable
    public View createProviderView(@NonNull Context context) {
        if (this.f63411m == null && this.f63412n == null) {
            return null;
        }
        io.bidmachine.nativead.view.o oVar = new io.bidmachine.nativead.view.o(context);
        oVar.bindNativeData(this);
        oVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return oVar;
    }

    public void destroy() {
    }

    @Override // io.bidmachine.nativead.i
    @Nullable
    public LabelData getAdLabelData() {
        return this.f63411m;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    public String getCallToAction() {
        return this.f63402c;
    }

    @Override // io.bidmachine.nativead.i
    @Nullable
    public String getClickUrl() {
        return this.f63406h;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    public String getDescription() {
        return this.f63401b;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    @Nullable
    public ImageData getIcon() {
        return this.f63404f;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    @Nullable
    public ImageData getMainImage() {
        return this.f63405g;
    }

    @Override // io.bidmachine.nativead.i
    @Nullable
    public PrivacySheetData getPrivacySheetData() {
        return this.f63412n;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    public float getRating() {
        return this.f63403e;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    public String getTitle() {
        return this.f63400a;
    }

    @Override // io.bidmachine.nativead.i
    @Nullable
    public String getVideoAdm() {
        return this.f63408j;
    }

    @Override // io.bidmachine.nativead.i
    @Nullable
    public String getVideoUrl() {
        return this.f63407i;
    }

    @Override // io.bidmachine.nativead.i, io.bidmachine.nativead.o
    public boolean hasVideo() {
        return this.f63409k;
    }

    public boolean isNetworkControlLoadingAssets() {
        return this.f63410l;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(getTitle()) || TextUtils.isEmpty(getDescription()) || TextUtils.isEmpty(getCallToAction())) ? false : true;
    }

    public void registerNative(@NonNull ViewGroup viewGroup, @Nullable ImageView imageView, @Nullable io.bidmachine.nativead.view.p pVar, @Nullable Set<View> set) {
    }

    @NonNull
    public n setAdLabelData(@Nullable LabelData labelData) {
        this.f63411m = labelData;
        return this;
    }

    public n setCallToAction(String str) {
        this.f63402c = str;
        return this;
    }

    public n setClickUrl(String str) {
        this.f63406h = str;
        return this;
    }

    public n setDescription(String str) {
        this.f63401b = str;
        return this;
    }

    public n setHasVideo(boolean z10) {
        this.f63409k = z10;
        return this;
    }

    public n setIcon(ImageData imageData) {
        this.f63404f = imageData;
        return this;
    }

    public n setMainImage(ImageData imageData) {
        this.f63405g = imageData;
        return this;
    }

    public n setNetworkControlLoadingAssets(boolean z10) {
        this.f63410l = z10;
        return this;
    }

    @NonNull
    public n setPrivacySheetData(@Nullable PrivacySheetData privacySheetData) {
        this.f63412n = privacySheetData;
        return this;
    }

    public n setRating(float f10) {
        this.f63403e = f10;
        return this;
    }

    public n setTitle(String str) {
        this.f63400a = str;
        return this;
    }

    public n setVideoAdm(String str) {
        this.f63408j = str;
        return this;
    }

    public n setVideoUrl(String str) {
        this.f63407i = str;
        return this;
    }

    public void unregisterNative() {
    }
}
