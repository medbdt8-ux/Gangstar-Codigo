package io.didomi.sdk.functionalinterfaces;

import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import io.didomi.sdk.events.ConsentChangedEvent;
import io.didomi.sdk.events.DcsSignatureErrorEvent;
import io.didomi.sdk.events.DcsSignatureReadyEvent;
import io.didomi.sdk.events.ErrorEvent;
import io.didomi.sdk.events.HideNoticeEvent;
import io.didomi.sdk.events.HidePreferencesEvent;
import io.didomi.sdk.events.IntegrationErrorEvent;
import io.didomi.sdk.events.LanguageUpdateFailedEvent;
import io.didomi.sdk.events.LanguageUpdatedEvent;
import io.didomi.sdk.events.NoticeClickAgreeEvent;
import io.didomi.sdk.events.NoticeClickDisagreeEvent;
import io.didomi.sdk.events.NoticeClickMoreInfoEvent;
import io.didomi.sdk.events.NoticeClickPrivacyPolicyEvent;
import io.didomi.sdk.events.NoticeClickViewSPIPurposesEvent;
import io.didomi.sdk.events.NoticeClickViewVendorsEvent;
import io.didomi.sdk.events.PreferencesClickAgreeToAllEvent;
import io.didomi.sdk.events.PreferencesClickAgreeToAllPurposesEvent;
import io.didomi.sdk.events.PreferencesClickAgreeToAllVendorsEvent;
import io.didomi.sdk.events.PreferencesClickCategoryAgreeEvent;
import io.didomi.sdk.events.PreferencesClickCategoryDisagreeEvent;
import io.didomi.sdk.events.PreferencesClickDisagreeToAllEvent;
import io.didomi.sdk.events.PreferencesClickDisagreeToAllPurposesEvent;
import io.didomi.sdk.events.PreferencesClickDisagreeToAllVendorsEvent;
import io.didomi.sdk.events.PreferencesClickPurposeAgreeEvent;
import io.didomi.sdk.events.PreferencesClickPurposeDisagreeEvent;
import io.didomi.sdk.events.PreferencesClickResetAllPurposesEvent;
import io.didomi.sdk.events.PreferencesClickSPICategoryAgreeEvent;
import io.didomi.sdk.events.PreferencesClickSPICategoryDisagreeEvent;
import io.didomi.sdk.events.PreferencesClickSPIPurposeAgreeEvent;
import io.didomi.sdk.events.PreferencesClickSPIPurposeDisagreeEvent;
import io.didomi.sdk.events.PreferencesClickSPIPurposeSaveChoicesEvent;
import io.didomi.sdk.events.PreferencesClickSaveChoicesEvent;
import io.didomi.sdk.events.PreferencesClickVendorAgreeEvent;
import io.didomi.sdk.events.PreferencesClickVendorDisagreeEvent;
import io.didomi.sdk.events.PreferencesClickVendorSaveChoicesEvent;
import io.didomi.sdk.events.PreferencesClickViewPurposesEvent;
import io.didomi.sdk.events.PreferencesClickViewSPIPurposesEvent;
import io.didomi.sdk.events.PreferencesClickViewVendorsEvent;
import io.didomi.sdk.events.ReadyEvent;
import io.didomi.sdk.events.ShowNoticeEvent;
import io.didomi.sdk.events.ShowPreferencesEvent;
import io.didomi.sdk.events.SyncDoneEvent;
import io.didomi.sdk.events.SyncErrorEvent;
import io.didomi.sdk.events.SyncReadyEvent;
import io.didomi.sdk.events.SyncUserChangedEvent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public interface DidomiEventListener {
    @UiThread
    void consentChanged(@NotNull ConsentChangedEvent consentChangedEvent);

    @UiThread
    void dcsSignatureError(@NotNull DcsSignatureErrorEvent dcsSignatureErrorEvent);

    @UiThread
    void dcsSignatureReady(@NotNull DcsSignatureReadyEvent dcsSignatureReadyEvent);

    @UiThread
    void error(@NotNull ErrorEvent errorEvent);

    @UiThread
    void hideNotice(@NotNull HideNoticeEvent hideNoticeEvent);

    @UiThread
    void hidePreferences(@NotNull HidePreferencesEvent hidePreferencesEvent);

    @UiThread
    void integrationError(@NotNull IntegrationErrorEvent integrationErrorEvent);

    @UiThread
    void languageUpdateFailed(@NotNull LanguageUpdateFailedEvent languageUpdateFailedEvent);

    @UiThread
    void languageUpdated(@NotNull LanguageUpdatedEvent languageUpdatedEvent);

    @UiThread
    void noticeClickAgree(@NotNull NoticeClickAgreeEvent noticeClickAgreeEvent);

    @UiThread
    void noticeClickDisagree(@NotNull NoticeClickDisagreeEvent noticeClickDisagreeEvent);

    @UiThread
    void noticeClickMoreInfo(@NotNull NoticeClickMoreInfoEvent noticeClickMoreInfoEvent);

    @UiThread
    void noticeClickPrivacyPolicy(@NotNull NoticeClickPrivacyPolicyEvent noticeClickPrivacyPolicyEvent);

    @UiThread
    void noticeClickViewSPIPurposes(@NotNull NoticeClickViewSPIPurposesEvent noticeClickViewSPIPurposesEvent);

    @UiThread
    void noticeClickViewVendors(@NotNull NoticeClickViewVendorsEvent noticeClickViewVendorsEvent);

    @UiThread
    void preferencesClickAgreeToAll(@NotNull PreferencesClickAgreeToAllEvent preferencesClickAgreeToAllEvent);

    @UiThread
    void preferencesClickAgreeToAllPurposes(@NotNull PreferencesClickAgreeToAllPurposesEvent preferencesClickAgreeToAllPurposesEvent);

    @UiThread
    void preferencesClickAgreeToAllVendors(@NotNull PreferencesClickAgreeToAllVendorsEvent preferencesClickAgreeToAllVendorsEvent);

    @UiThread
    void preferencesClickCategoryAgree(@NotNull PreferencesClickCategoryAgreeEvent preferencesClickCategoryAgreeEvent);

    @UiThread
    void preferencesClickCategoryDisagree(@NotNull PreferencesClickCategoryDisagreeEvent preferencesClickCategoryDisagreeEvent);

    @UiThread
    void preferencesClickDisagreeToAll(@NotNull PreferencesClickDisagreeToAllEvent preferencesClickDisagreeToAllEvent);

    @UiThread
    void preferencesClickDisagreeToAllPurposes(@NotNull PreferencesClickDisagreeToAllPurposesEvent preferencesClickDisagreeToAllPurposesEvent);

    @UiThread
    void preferencesClickDisagreeToAllVendors(@NotNull PreferencesClickDisagreeToAllVendorsEvent preferencesClickDisagreeToAllVendorsEvent);

    @UiThread
    void preferencesClickPurposeAgree(@NotNull PreferencesClickPurposeAgreeEvent preferencesClickPurposeAgreeEvent);

    @UiThread
    void preferencesClickPurposeDisagree(@NotNull PreferencesClickPurposeDisagreeEvent preferencesClickPurposeDisagreeEvent);

    @UiThread
    void preferencesClickResetAllPurposes(@NotNull PreferencesClickResetAllPurposesEvent preferencesClickResetAllPurposesEvent);

    @UiThread
    void preferencesClickSPICategoryAgree(@NotNull PreferencesClickSPICategoryAgreeEvent preferencesClickSPICategoryAgreeEvent);

    @UiThread
    void preferencesClickSPICategoryDisagree(@NotNull PreferencesClickSPICategoryDisagreeEvent preferencesClickSPICategoryDisagreeEvent);

    @UiThread
    void preferencesClickSPIPurposeAgree(@NotNull PreferencesClickSPIPurposeAgreeEvent preferencesClickSPIPurposeAgreeEvent);

    @UiThread
    void preferencesClickSPIPurposeDisagree(@NotNull PreferencesClickSPIPurposeDisagreeEvent preferencesClickSPIPurposeDisagreeEvent);

    @UiThread
    void preferencesClickSPIPurposeSaveChoices(@NotNull PreferencesClickSPIPurposeSaveChoicesEvent preferencesClickSPIPurposeSaveChoicesEvent);

    @UiThread
    void preferencesClickSaveChoices(@NotNull PreferencesClickSaveChoicesEvent preferencesClickSaveChoicesEvent);

    @UiThread
    void preferencesClickVendorAgree(@NotNull PreferencesClickVendorAgreeEvent preferencesClickVendorAgreeEvent);

    @UiThread
    void preferencesClickVendorDisagree(@NotNull PreferencesClickVendorDisagreeEvent preferencesClickVendorDisagreeEvent);

    @UiThread
    void preferencesClickVendorSaveChoices(@NotNull PreferencesClickVendorSaveChoicesEvent preferencesClickVendorSaveChoicesEvent);

    @UiThread
    void preferencesClickViewPurposes(@NotNull PreferencesClickViewPurposesEvent preferencesClickViewPurposesEvent);

    @UiThread
    void preferencesClickViewSPIPurposes(@NotNull PreferencesClickViewSPIPurposesEvent preferencesClickViewSPIPurposesEvent);

    @UiThread
    void preferencesClickViewVendors(@NotNull PreferencesClickViewVendorsEvent preferencesClickViewVendorsEvent);

    @UiThread
    void ready(@NotNull ReadyEvent readyEvent);

    @UiThread
    void showNotice(@NotNull ShowNoticeEvent showNoticeEvent);

    @UiThread
    void showPreferences(@NotNull ShowPreferencesEvent showPreferencesEvent);

    @UiThread
    void syncDone(@NotNull SyncDoneEvent syncDoneEvent);

    @UiThread
    void syncError(@NotNull SyncErrorEvent syncErrorEvent);

    @UiThread
    void syncReady(@NotNull SyncReadyEvent syncReadyEvent);

    @UiThread
    void syncUserChanged(@NotNull SyncUserChangedEvent syncUserChangedEvent);
}
