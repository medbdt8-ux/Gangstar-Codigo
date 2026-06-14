package io.didomi.sdk;

import android.webkit.JavascriptInterface;
import io.didomi.sdk.events.ErrorEvent;
import io.didomi.sdk.events.ErrorType;
import io.didomi.sdk.events.HidePreferencesEvent;
import io.didomi.sdk.events.NoticeClickAgreeEvent;
import io.didomi.sdk.events.NoticeClickDisagreeEvent;
import io.didomi.sdk.events.NoticeClickMoreInfoEvent;
import io.didomi.sdk.events.NoticeClickViewVendorsEvent;
import io.didomi.sdk.events.PreferencesClickAgreeToAllEvent;
import io.didomi.sdk.events.PreferencesClickCategoryAgreeEvent;
import io.didomi.sdk.events.PreferencesClickCategoryDisagreeEvent;
import io.didomi.sdk.events.PreferencesClickDisagreeToAllEvent;
import io.didomi.sdk.events.PreferencesClickPurposeAgreeEvent;
import io.didomi.sdk.events.PreferencesClickPurposeDisagreeEvent;
import io.didomi.sdk.events.PreferencesClickSaveChoicesEvent;
import io.didomi.sdk.events.PreferencesClickVendorAgreeEvent;
import io.didomi.sdk.events.PreferencesClickVendorDisagreeEvent;
import io.didomi.sdk.events.PreferencesClickVendorSaveChoicesEvent;
import io.didomi.sdk.events.PreferencesClickViewVendorsEvent;
import io.didomi.sdk.events.ShowNoticeEvent;
import io.didomi.sdk.events.ShowPreferencesEvent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final tm f65550a;

    public d9(@NotNull tm model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.f65550a = model;
    }

    @JavascriptInterface
    public final void onConsentChanged(@NotNull String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.f65550a.b(status);
    }

    @JavascriptInterface
    public final void onDismissPreferences() {
        this.f65550a.a();
        this.f65550a.b(false);
    }

    @JavascriptInterface
    public final void onError(@NotNull String id2, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.f65550a.a(new ErrorEvent(id2 + " - " + reason, ErrorType.WEB_SDK_ERROR));
    }

    @JavascriptInterface
    public final void onErrorLoadingResource(@NotNull String errorJson) {
        Intrinsics.checkNotNullParameter(errorJson, "errorJson");
        this.f65550a.c(errorJson);
    }

    @JavascriptInterface
    public final void onNoticeClickAgree() {
        this.f65550a.a(new NoticeClickAgreeEvent());
    }

    @JavascriptInterface
    public final void onNoticeClickDisagree() {
        this.f65550a.a(new NoticeClickDisagreeEvent());
    }

    @JavascriptInterface
    public final void onNoticeClickMoreInfo() {
        this.f65550a.a(new NoticeClickMoreInfoEvent());
    }

    @JavascriptInterface
    public final void onNoticeClickViewVendors() {
        this.f65550a.c(true);
        this.f65550a.a(new NoticeClickViewVendorsEvent());
    }

    @JavascriptInterface
    public final void onNoticeHidden() {
        this.f65550a.a();
        this.f65550a.a(false);
    }

    @JavascriptInterface
    public final void onNoticeShown() {
        this.f65550a.a(true);
        this.f65550a.a(new ShowNoticeEvent());
    }

    @JavascriptInterface
    public final void onPreferencesClickAgreeToAll() {
        this.f65550a.a(new PreferencesClickAgreeToAllEvent());
    }

    @JavascriptInterface
    public final void onPreferencesClickCategoryAgree(@NotNull String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.f65550a.a(new PreferencesClickCategoryAgreeEvent(categoryId));
    }

    @JavascriptInterface
    public final void onPreferencesClickCategoryDisagree(@NotNull String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.f65550a.a(new PreferencesClickCategoryDisagreeEvent(categoryId));
    }

    @JavascriptInterface
    public final void onPreferencesClickDisagreeToAll() {
        this.f65550a.a(new PreferencesClickDisagreeToAllEvent());
    }

    @JavascriptInterface
    public final void onPreferencesClickPurposeAgree(@NotNull String purposeId) {
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        this.f65550a.a(new PreferencesClickPurposeAgreeEvent(purposeId));
        this.f65550a.j();
    }

    @JavascriptInterface
    public final void onPreferencesClickPurposeDisagree(@NotNull String purposeId) {
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        this.f65550a.a(new PreferencesClickPurposeDisagreeEvent(purposeId));
        this.f65550a.j();
    }

    @JavascriptInterface
    public final void onPreferencesClickSaveChoices() {
        this.f65550a.a(new PreferencesClickSaveChoicesEvent());
    }

    @JavascriptInterface
    public final void onPreferencesClickVendorAgree(@NotNull String vendorId) {
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        this.f65550a.a(new PreferencesClickVendorAgreeEvent(vendorId));
    }

    @JavascriptInterface
    public final void onPreferencesClickVendorDisagree(@NotNull String vendorId) {
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        this.f65550a.a(new PreferencesClickVendorDisagreeEvent(vendorId));
    }

    @JavascriptInterface
    public final void onPreferencesClickVendorSaveChoices() {
        this.f65550a.c(false);
        this.f65550a.a(new PreferencesClickVendorSaveChoicesEvent());
    }

    @JavascriptInterface
    public final void onPreferencesClickViewVendors() {
        this.f65550a.c(true);
        this.f65550a.a(new PreferencesClickViewVendorsEvent());
    }

    @JavascriptInterface
    public final void onPreferencesHidden() {
        this.f65550a.b(false);
        this.f65550a.a(new HidePreferencesEvent());
    }

    @JavascriptInterface
    public final void onPreferencesShown() {
        this.f65550a.b(true);
        this.f65550a.a(new ShowPreferencesEvent());
    }
}
