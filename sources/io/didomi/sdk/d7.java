package io.didomi.sdk;

import android.os.Handler;
import android.os.Looper;
import io.didomi.sdk.events.ConsentChangedEvent;
import io.didomi.sdk.events.DcsSignatureErrorEvent;
import io.didomi.sdk.events.DcsSignatureReadyEvent;
import io.didomi.sdk.events.ErrorEvent;
import io.didomi.sdk.events.Event;
import io.didomi.sdk.events.HideNoticeEvent;
import io.didomi.sdk.events.HidePreferencesEvent;
import io.didomi.sdk.events.InitializationEventListener;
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
import io.didomi.sdk.functionalinterfaces.DidomiEventListener;
import io.didomi.sdk.functionalinterfaces.DidomiVendorStatusListener;
import io.didomi.sdk.models.CurrentUserStatus;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Handler f65546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Set<DidomiEventListener> f65547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Set<yl> f65548c;

    static final class a extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65549a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(1);
            this.f65549a = str;
        }

        @Override // oc.l
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull yl it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(Intrinsics.areEqual(it.b(), this.f65549a));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public Set<DidomiEventListener> a() {
        return this.f65547b;
    }

    public d7(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f65546a = handler;
        this.f65547b = new CopyOnWriteArraySet();
        this.f65548c = new CopyOnWriteArraySet();
    }

    public boolean a(@NotNull DidomiEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return a().add(listener);
    }

    @NotNull
    public Set<yl> b() {
        return this.f65548c;
    }

    public synchronized void c(@NotNull final Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!b(event)) {
            this.f65546a.post(new Runnable() { // from class: io.didomi.sdk.on
                @Override // java.lang.Runnable
                public final void run() {
                    d7.a(this.f67168a, event);
                }
            });
            return;
        }
        Log.e$default("Unable to trigger event of unknown type " + event.getClass().getName(), null, 2, null);
    }

    public boolean a(@NotNull String vendorId, @Nullable Boolean bool, @NotNull DidomiVendorStatusListener listener) {
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return b().add(new yl(vendorId, bool, listener));
    }

    public boolean b(@NotNull DidomiEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return a().remove(listener);
    }

    private boolean b(Event event) {
        return !(event instanceof ConsentChangedEvent ? true : event instanceof ErrorEvent ? true : event instanceof ReadyEvent ? true : event instanceof HideNoticeEvent ? true : event instanceof ShowNoticeEvent ? true : event instanceof NoticeClickAgreeEvent ? true : event instanceof NoticeClickDisagreeEvent ? true : event instanceof NoticeClickViewVendorsEvent ? true : event instanceof NoticeClickViewSPIPurposesEvent ? true : event instanceof NoticeClickMoreInfoEvent ? true : event instanceof NoticeClickPrivacyPolicyEvent ? true : event instanceof HidePreferencesEvent ? true : event instanceof ShowPreferencesEvent ? true : event instanceof PreferencesClickViewPurposesEvent ? true : event instanceof PreferencesClickViewVendorsEvent ? true : event instanceof PreferencesClickViewSPIPurposesEvent ? true : event instanceof PreferencesClickAgreeToAllEvent ? true : event instanceof PreferencesClickDisagreeToAllEvent ? true : event instanceof PreferencesClickAgreeToAllPurposesEvent ? true : event instanceof PreferencesClickDisagreeToAllPurposesEvent ? true : event instanceof PreferencesClickResetAllPurposesEvent ? true : event instanceof PreferencesClickPurposeAgreeEvent ? true : event instanceof PreferencesClickPurposeDisagreeEvent ? true : event instanceof PreferencesClickCategoryAgreeEvent ? true : event instanceof PreferencesClickCategoryDisagreeEvent ? true : event instanceof PreferencesClickSaveChoicesEvent ? true : event instanceof PreferencesClickAgreeToAllVendorsEvent ? true : event instanceof PreferencesClickDisagreeToAllVendorsEvent ? true : event instanceof PreferencesClickVendorAgreeEvent ? true : event instanceof PreferencesClickVendorDisagreeEvent ? true : event instanceof PreferencesClickVendorSaveChoicesEvent ? true : event instanceof PreferencesClickSPIPurposeAgreeEvent ? true : event instanceof PreferencesClickSPIPurposeDisagreeEvent ? true : event instanceof PreferencesClickSPICategoryAgreeEvent ? true : event instanceof PreferencesClickSPICategoryDisagreeEvent ? true : event instanceof PreferencesClickSPIPurposeSaveChoicesEvent ? true : event instanceof SyncUserChangedEvent ? true : event instanceof SyncDoneEvent ? true : event instanceof SyncReadyEvent ? true : event instanceof SyncErrorEvent ? true : event instanceof LanguageUpdatedEvent ? true : event instanceof LanguageUpdateFailedEvent ? true : event instanceof DcsSignatureErrorEvent ? true : event instanceof DcsSignatureReadyEvent ? true : event instanceof IntegrationErrorEvent);
    }

    public boolean a(@NotNull String vendorId) {
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        Set<yl> setB = b();
        final a aVar = new a(vendorId);
        return setB.removeIf(new Predicate() { // from class: io.didomi.sdk.nn
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return d7.a(aVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(oc.l tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    public /* synthetic */ d7(Handler handler, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? new Handler(Looper.getMainLooper()) : handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(d7 this$0, Event event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(event, "$event");
        for (DidomiEventListener didomiEventListener : this$0.a()) {
            if (event instanceof ConsentChangedEvent) {
                didomiEventListener.consentChanged((ConsentChangedEvent) event);
            } else if (event instanceof ErrorEvent) {
                didomiEventListener.error((ErrorEvent) event);
            } else if (event instanceof ReadyEvent) {
                didomiEventListener.ready((ReadyEvent) event);
            } else if (event instanceof HideNoticeEvent) {
                didomiEventListener.hideNotice((HideNoticeEvent) event);
            } else if (event instanceof ShowNoticeEvent) {
                didomiEventListener.showNotice((ShowNoticeEvent) event);
            } else if (event instanceof NoticeClickAgreeEvent) {
                didomiEventListener.noticeClickAgree((NoticeClickAgreeEvent) event);
            } else if (event instanceof NoticeClickDisagreeEvent) {
                didomiEventListener.noticeClickDisagree((NoticeClickDisagreeEvent) event);
            } else if (event instanceof NoticeClickMoreInfoEvent) {
                didomiEventListener.noticeClickMoreInfo((NoticeClickMoreInfoEvent) event);
            } else if (event instanceof NoticeClickPrivacyPolicyEvent) {
                didomiEventListener.noticeClickPrivacyPolicy((NoticeClickPrivacyPolicyEvent) event);
            } else if (event instanceof NoticeClickViewVendorsEvent) {
                didomiEventListener.noticeClickViewVendors((NoticeClickViewVendorsEvent) event);
            } else if (event instanceof NoticeClickViewSPIPurposesEvent) {
                didomiEventListener.noticeClickViewSPIPurposes((NoticeClickViewSPIPurposesEvent) event);
            } else if (event instanceof HidePreferencesEvent) {
                didomiEventListener.hidePreferences((HidePreferencesEvent) event);
            } else if (event instanceof ShowPreferencesEvent) {
                didomiEventListener.showPreferences((ShowPreferencesEvent) event);
            } else if (event instanceof PreferencesClickViewPurposesEvent) {
                didomiEventListener.preferencesClickViewPurposes((PreferencesClickViewPurposesEvent) event);
            } else if (event instanceof PreferencesClickViewVendorsEvent) {
                didomiEventListener.preferencesClickViewVendors((PreferencesClickViewVendorsEvent) event);
            } else if (event instanceof PreferencesClickViewSPIPurposesEvent) {
                didomiEventListener.preferencesClickViewSPIPurposes((PreferencesClickViewSPIPurposesEvent) event);
            } else if (event instanceof PreferencesClickAgreeToAllEvent) {
                didomiEventListener.preferencesClickAgreeToAll((PreferencesClickAgreeToAllEvent) event);
            } else if (event instanceof PreferencesClickDisagreeToAllEvent) {
                didomiEventListener.preferencesClickDisagreeToAll((PreferencesClickDisagreeToAllEvent) event);
            } else if (event instanceof PreferencesClickAgreeToAllPurposesEvent) {
                didomiEventListener.preferencesClickAgreeToAllPurposes((PreferencesClickAgreeToAllPurposesEvent) event);
            } else if (event instanceof PreferencesClickDisagreeToAllPurposesEvent) {
                didomiEventListener.preferencesClickDisagreeToAllPurposes((PreferencesClickDisagreeToAllPurposesEvent) event);
            } else if (event instanceof PreferencesClickResetAllPurposesEvent) {
                didomiEventListener.preferencesClickResetAllPurposes((PreferencesClickResetAllPurposesEvent) event);
            } else if (event instanceof PreferencesClickPurposeAgreeEvent) {
                didomiEventListener.preferencesClickPurposeAgree((PreferencesClickPurposeAgreeEvent) event);
            } else if (event instanceof PreferencesClickPurposeDisagreeEvent) {
                didomiEventListener.preferencesClickPurposeDisagree((PreferencesClickPurposeDisagreeEvent) event);
            } else if (event instanceof PreferencesClickCategoryAgreeEvent) {
                didomiEventListener.preferencesClickCategoryAgree((PreferencesClickCategoryAgreeEvent) event);
            } else if (event instanceof PreferencesClickCategoryDisagreeEvent) {
                didomiEventListener.preferencesClickCategoryDisagree((PreferencesClickCategoryDisagreeEvent) event);
            } else if (event instanceof PreferencesClickSaveChoicesEvent) {
                didomiEventListener.preferencesClickSaveChoices((PreferencesClickSaveChoicesEvent) event);
            } else if (event instanceof PreferencesClickAgreeToAllVendorsEvent) {
                didomiEventListener.preferencesClickAgreeToAllVendors((PreferencesClickAgreeToAllVendorsEvent) event);
            } else if (event instanceof PreferencesClickDisagreeToAllVendorsEvent) {
                didomiEventListener.preferencesClickDisagreeToAllVendors((PreferencesClickDisagreeToAllVendorsEvent) event);
            } else if (event instanceof PreferencesClickVendorAgreeEvent) {
                didomiEventListener.preferencesClickVendorAgree((PreferencesClickVendorAgreeEvent) event);
            } else if (event instanceof PreferencesClickVendorDisagreeEvent) {
                didomiEventListener.preferencesClickVendorDisagree((PreferencesClickVendorDisagreeEvent) event);
            } else if (event instanceof PreferencesClickVendorSaveChoicesEvent) {
                didomiEventListener.preferencesClickVendorSaveChoices((PreferencesClickVendorSaveChoicesEvent) event);
            } else if (event instanceof SyncUserChangedEvent) {
                didomiEventListener.syncUserChanged((SyncUserChangedEvent) event);
            } else if (event instanceof SyncDoneEvent) {
                didomiEventListener.syncDone((SyncDoneEvent) event);
            } else if (event instanceof SyncReadyEvent) {
                didomiEventListener.syncReady((SyncReadyEvent) event);
            } else if (event instanceof SyncErrorEvent) {
                didomiEventListener.syncError((SyncErrorEvent) event);
            } else if (event instanceof LanguageUpdatedEvent) {
                didomiEventListener.languageUpdated((LanguageUpdatedEvent) event);
            } else if (event instanceof LanguageUpdateFailedEvent) {
                didomiEventListener.languageUpdateFailed((LanguageUpdateFailedEvent) event);
            } else if (event instanceof DcsSignatureErrorEvent) {
                didomiEventListener.dcsSignatureError((DcsSignatureErrorEvent) event);
            } else if (event instanceof DcsSignatureReadyEvent) {
                didomiEventListener.dcsSignatureReady((DcsSignatureReadyEvent) event);
            } else if (event instanceof IntegrationErrorEvent) {
                didomiEventListener.integrationError((IntegrationErrorEvent) event);
            }
            if (this$0.a(event) && (didomiEventListener instanceof InitializationEventListener)) {
                this$0.b(didomiEventListener);
            }
        }
    }

    public void a(@NotNull CurrentUserStatus currentUserStatus) {
        Intrinsics.checkNotNullParameter(currentUserStatus, "currentUserStatus");
        for (yl ylVar : b()) {
            CurrentUserStatus.VendorStatus vendorStatus = currentUserStatus.getVendors().get(ylVar.b());
            if (vendorStatus != null && !Intrinsics.areEqual(Boolean.valueOf(vendorStatus.getEnabled()), ylVar.a())) {
                ylVar.c().onVendorStatusChanged(vendorStatus);
                ylVar.a(Boolean.valueOf(vendorStatus.getEnabled()));
            }
        }
    }

    private boolean a(Event event) {
        return (event instanceof ReadyEvent) || (event instanceof ErrorEvent);
    }
}
