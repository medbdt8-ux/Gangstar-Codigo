package com.applovin.mediation.nativeAds;

import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;

/* JADX INFO: loaded from: classes3.dex */
public class MaxNativeAdViewBinder {

    @IdRes
    protected final int advertiserTextViewId;

    @IdRes
    protected final int bodyTextViewId;

    @IdRes
    protected final int callToActionButtonId;

    @IdRes
    protected final int iconContentViewId;

    @IdRes
    protected final int iconImageViewId;

    @LayoutRes
    protected final int layoutResourceId;
    protected final View mainView;

    @IdRes
    protected final int mediaContentFrameLayoutId;

    @IdRes
    protected final int mediaContentViewGroupId;

    @IdRes
    protected final int optionsContentFrameLayoutId;

    @IdRes
    protected final int optionsContentViewGroupId;

    @IdRes
    protected final int starRatingContentViewGroupId;
    protected final String templateType;

    @IdRes
    protected final int titleTextViewId;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f10255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10257c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f10258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f10259e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f10260f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f10261g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f10262h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f10263i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f10264j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f10265k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f10266l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f10267m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f10268n;

        public Builder(View view) {
            this(-1, view);
        }

        public MaxNativeAdViewBinder build() {
            return new MaxNativeAdViewBinder(this.f10255a, this.f10256b, this.f10257c, this.f10258d, this.f10259e, this.f10260f, this.f10261g, this.f10264j, this.f10262h, this.f10263i, this.f10265k, this.f10266l, this.f10267m, this.f10268n);
        }

        public Builder setAdvertiserTextViewId(@IdRes int i10) {
            this.f10258d = i10;
            return this;
        }

        public Builder setBodyTextViewId(@IdRes int i10) {
            this.f10259e = i10;
            return this;
        }

        public Builder setCallToActionButtonId(@IdRes int i10) {
            this.f10267m = i10;
            return this;
        }

        @Deprecated
        protected Builder setIconContentViewId(@IdRes int i10) {
            this.f10261g = i10;
            return this;
        }

        public Builder setIconImageViewId(@IdRes int i10) {
            this.f10260f = i10;
            return this;
        }

        @Deprecated
        protected Builder setMediaContentFrameLayoutId(@IdRes int i10) {
            this.f10266l = i10;
            return this;
        }

        public Builder setMediaContentViewGroupId(@IdRes int i10) {
            this.f10265k = i10;
            return this;
        }

        @Deprecated
        protected Builder setOptionsContentFrameLayoutId(@IdRes int i10) {
            this.f10263i = i10;
            return this;
        }

        public Builder setOptionsContentViewGroupId(@IdRes int i10) {
            this.f10262h = i10;
            return this;
        }

        public Builder setStarRatingContentViewGroupId(@IdRes int i10) {
            this.f10264j = i10;
            return this;
        }

        protected Builder setTemplateType(String str) {
            this.f10268n = str;
            return this;
        }

        public Builder setTitleTextViewId(@IdRes int i10) {
            this.f10257c = i10;
            return this;
        }

        public Builder(@LayoutRes int i10) {
            this(i10, null);
        }

        private Builder(int i10, View view) {
            this.f10257c = -1;
            this.f10258d = -1;
            this.f10259e = -1;
            this.f10260f = -1;
            this.f10261g = -1;
            this.f10262h = -1;
            this.f10263i = -1;
            this.f10264j = -1;
            this.f10265k = -1;
            this.f10266l = -1;
            this.f10267m = -1;
            this.f10256b = i10;
            this.f10255a = view;
        }
    }

    private MaxNativeAdViewBinder(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, String str) {
        this.mainView = view;
        this.layoutResourceId = i10;
        this.titleTextViewId = i11;
        this.advertiserTextViewId = i12;
        this.bodyTextViewId = i13;
        this.iconImageViewId = i14;
        this.iconContentViewId = i15;
        this.starRatingContentViewGroupId = i16;
        this.optionsContentViewGroupId = i17;
        this.optionsContentFrameLayoutId = i18;
        this.mediaContentViewGroupId = i19;
        this.mediaContentFrameLayoutId = i20;
        this.callToActionButtonId = i21;
        this.templateType = str;
    }
}
