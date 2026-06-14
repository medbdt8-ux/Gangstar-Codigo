package io.didomi.sdk;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.ironsource.A1;
import io.didomi.sdk.consent.CurrentUserStatusTransaction;
import io.didomi.sdk.events.ErrorEvent;
import io.didomi.sdk.events.ErrorType;
import io.didomi.sdk.events.Event;
import io.didomi.sdk.events.EventListener;
import io.didomi.sdk.events.InitializationEventListener;
import io.didomi.sdk.events.LanguageUpdateFailedEvent;
import io.didomi.sdk.events.LanguageUpdatedEvent;
import io.didomi.sdk.events.ReadyEvent;
import io.didomi.sdk.events.SyncErrorEvent;
import io.didomi.sdk.events.SyncReadyEvent;
import io.didomi.sdk.events.SyncUserChangedEvent;
import io.didomi.sdk.exceptions.DidomiNotReadyException;
import io.didomi.sdk.functionalinterfaces.DidomiCallable;
import io.didomi.sdk.functionalinterfaces.DidomiEventListener;
import io.didomi.sdk.functionalinterfaces.DidomiVendorStatusListener;
import io.didomi.sdk.lifecycle.DidomiLifecycleHandler;
import io.didomi.sdk.models.CurrentUserStatus;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.models.UserStatus;
import io.didomi.sdk.p;
import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import io.didomi.sdk.user.model.UserAuthWithoutParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class Didomi {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String VIEW_PURPOSES = "purposes";

    @NotNull
    public static final String VIEW_SENSITIVE_PERSONAL_INFORMATION = "purposes";

    @NotNull
    public static final String VIEW_VENDORS = "vendors";

    @Nullable
    private static Didomi currentInstance;
    public io.didomi.sdk.apiEvents.b apiEventsRepository;

    @NotNull
    private final t2 componentProvider;
    public n0 configurationRepository;
    public p0 connectivityHelper;
    public b1 consentRepository;
    public g1 contextHelper;
    public r1 dcsRepository;

    @NotNull
    private final kotlin.f eventsRepository$delegate;
    public i7 gcmRepository;
    public z7 httpRequestHelper;
    public h8 iabStorageRepository;

    @NotNull
    private final Object initializationEventLock;
    public CoroutineDispatcher ioDispatcher;
    private boolean isError;
    private boolean isInitializeInProgress;
    private boolean isInitialized;
    private boolean isReady;
    public c9 javaScriptEngine;
    public h9 languagesHelper;

    @NotNull
    private final DidomiLifecycleHandler lifecycleHandler;

    @NotNull
    private final kotlin.f localPropertiesRepository$delegate;
    public CoroutineDispatcher mainDispatcher;
    public u9 multiUserSyncManager;
    public ba navigationManager;

    @NotNull
    private final kotlin.f organizationUserRepository$delegate;
    public sc purposesTranslationsRepository;
    public hd remoteFilesHelper;
    private boolean requestResetAtInitialize;
    public od resourcesHelper;
    public SharedPreferences sharedPreferences;
    public me syncManager;
    public rk tokenRepository;
    public uk uiProvider;
    public vk uiStateRepository;

    @NotNull
    private final kotlin.f userAgentRepository$delegate;
    public al userChoicesInfoProvider;
    public il userRepository;
    public ll userStatusRepository;
    public pl userStorageRepository;
    public wl vendorRepository;

    @Keep
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        public static /* synthetic */ void getVIEW_SENSITIVE_PERSONAL_INFORMATION$annotations() {
        }

        @VisibleForTesting
        public final void clearInstance() {
            Didomi.currentInstance = null;
        }

        @NotNull
        public final Didomi getInstance() {
            if (Didomi.currentInstance == null) {
                Didomi.currentInstance = new Didomi(null);
            }
            Didomi didomi = Didomi.currentInstance;
            Intrinsics.checkNotNull(didomi, "null cannot be cast to non-null type io.didomi.sdk.Didomi");
            return didomi;
        }

        private Companion() {
        }
    }

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f65118a = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d7 invoke() {
            return new d7(null, 1, 0 == true ? 1 : 0);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.Didomi$initialize$2", f = "Didomi.kt", i = {}, l = {653}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DidomiInitializeParameters f65120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Didomi f65121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f65122d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(DidomiInitializeParameters didomiInitializeParameters, Didomi didomi, Application application, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f65120b = didomiInitializeParameters;
            this.f65121c = didomi;
            this.f65122d = application;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new b(this.f65120b, this.f65121c, this.f65122d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.m mVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f65119a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    f6.a(this.f65120b);
                    Didomi didomi = this.f65121c;
                    if (didomi.javaScriptEngine != null) {
                        didomi.getJavaScriptEngine$android_release().close();
                    }
                    t2 t2Var = this.f65121c.componentProvider;
                    Context applicationContext = this.f65122d.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    t2Var.a(applicationContext, this.f65121c.getEventsRepository$android_release(), this.f65121c.getUserAgentRepository$android_release(), this.f65121c.getOrganizationUserRepository$android_release(), this.f65121c.getLocalPropertiesRepository(), this.f65120b);
                    this.f65121c.componentProvider.a().a(this.f65121c);
                    this.f65121c.getUserChoicesInfoProvider$android_release().j();
                    qk qkVar = qk.f67414a;
                    qkVar.a("SDK configuration loaded");
                    this.f65121c.getIabStorageRepository$android_release().a(this.f65121c.getConfigurationRepository(), this.f65121c.getSharedPreferences$android_release());
                    qkVar.a("Consent parameters initialized");
                    b1 consentRepository$android_release = this.f65121c.getConsentRepository$android_release();
                    this.f65119a = 1;
                    if (consentRepository$android_release.c(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e10) {
                    Object obj2 = this.f65121c.initializationEventLock;
                    Didomi didomi2 = this.f65121c;
                    synchronized (obj2) {
                        try {
                            if (!didomi2.ready$android_release()) {
                                didomi2.setInitializeInProgress$android_release(false);
                                didomi2.isError = true;
                            }
                            didomi2.onInitializationException(e10);
                            return kotlin.m.f77947a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Object obj3 = this.f65121c.initializationEventLock;
            Didomi didomi3 = this.f65121c;
            DidomiInitializeParameters didomiInitializeParameters = this.f65120b;
            Application application = this.f65122d;
            synchronized (obj3) {
                try {
                    didomi3.isReady = true;
                    didomi3.setInitializeInProgress$android_release(false);
                    try {
                        didomi3.getIabStorageRepository$android_release().a(didomi3.getSharedPreferences$android_release(), o0.d(didomi3.getConfigurationRepository()));
                        if (didomi3.requestResetAtInitialize) {
                            didomi3.resetComponents();
                        }
                        didomi3.getOrganizationUserRepository$android_release().a(didomiInitializeParameters.isUnderage);
                        didomi3.getUserStorageRepository$android_release().c(didomi3.getSharedPreferences$android_release());
                        Didomi.sync$android_release$default(didomi3, true, null, 2, null);
                        didomi3.getGcmRepository$android_release().a(!didomi3.getConsentRepository$android_release().m());
                        didomi3.getEventsRepository$android_release().c(new ReadyEvent());
                        qk.f67414a.a("SDK is ready!");
                        didomi3.preparePageViewEvent(application);
                    } catch (Exception e11) {
                        didomi3.onInitializationException(e11);
                    }
                    mVar = kotlin.m.f77947a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return mVar;
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f65123a = new c();

        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m9 invoke() {
            return new m9();
        }
    }

    public static final class d extends InitializationEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DidomiCallable f65124a;

        d(DidomiCallable didomiCallable) {
            this.f65124a = didomiCallable;
        }

        @Override // io.didomi.sdk.events.EventListener, io.didomi.sdk.functionalinterfaces.DidomiEventListener
        public void error(@NotNull ErrorEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            try {
                this.f65124a.call();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public static final class e extends InitializationEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DidomiCallable f65125a;

        e(DidomiCallable didomiCallable) {
            this.f65125a = didomiCallable;
        }

        @Override // io.didomi.sdk.events.EventListener, io.didomi.sdk.functionalinterfaces.DidomiEventListener
        public void ready(@NotNull ReadyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            try {
                this.f65125a.call();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f65126a = new f();

        f() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ja invoke() {
            return new ja();
        }
    }

    public static final class g implements p.a {
        g() {
        }

        @Override // io.didomi.sdk.p.a
        public void a() {
            Didomi.this.getApiEventsRepository().h();
        }
    }

    public static final class h extends EventListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FragmentActivity f65129b;

        h(FragmentActivity fragmentActivity) {
            this.f65129b = fragmentActivity;
        }

        @Override // io.didomi.sdk.events.EventListener, io.didomi.sdk.functionalinterfaces.DidomiEventListener
        public void syncError(@NotNull SyncErrorEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            Didomi.this.removeEventListener(this);
        }

        @Override // io.didomi.sdk.events.EventListener, io.didomi.sdk.functionalinterfaces.DidomiEventListener
        public void syncReady(@NotNull SyncReadyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            Didomi.this.removeEventListener(this);
            Didomi.this.setupUI(this.f65129b);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.Didomi$updateSelectedLanguage$1", f = "Didomi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65130a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f65132c;

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f65133a;

            static {
                int[] iArr = new int[g9.values().length];
                try {
                    iArr[g9.f65855a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[g9.f65856b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[g9.f65857c.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f65133a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, jc.c<? super i> cVar) {
            super(2, cVar);
            this.f65132c = str;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((i) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return Didomi.this.new i(this.f65132c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws w8 {
            LanguageUpdateFailedEvent languageUpdateFailedEvent;
            Event languageUpdatedEvent;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f65130a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i10 = a.f65133a[Didomi.this.getLanguagesHelper().g(this.f65132c).ordinal()];
            if (i10 == 1) {
                String str = "Language code " + this.f65132c + " is not valid";
                Log.w$default(str, null, 2, null);
                languageUpdateFailedEvent = new LanguageUpdateFailedEvent(str);
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Didomi.this.getPurposesTranslationsRepository$android_release().c();
                    Didomi.this.getVendorRepository$android_release().C();
                    languageUpdatedEvent = new LanguageUpdatedEvent(Didomi.this.getLanguagesHelper().f());
                    Didomi.this.getEventsRepository$android_release().c(languageUpdatedEvent);
                    return kotlin.m.f77947a;
                }
                String str2 = "Language code " + this.f65132c + " is not enabled in the SDK";
                Log.w$default(str2, null, 2, null);
                languageUpdateFailedEvent = new LanguageUpdateFailedEvent(str2);
            }
            languageUpdatedEvent = languageUpdateFailedEvent;
            Didomi.this.getEventsRepository$android_release().c(languageUpdatedEvent);
            return kotlin.m.f77947a;
        }
    }

    static final class j extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f65134a = new j();

        j() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final wk invoke() {
            return new wk();
        }
    }

    public /* synthetic */ Didomi(kotlin.jvm.internal.l lVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addVendorStatusListener$lambda$6(Didomi this$0, String id2, DidomiVendorStatusListener listener) throws DidomiNotReadyException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(id2, "$id");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        this$0.registerVendorStatusListener(id2, listener);
    }

    @VisibleForTesting
    public static final void clearInstance() {
        Companion.clearInstance();
    }

    @VisibleForTesting
    public static /* synthetic */ void getApiEventsRepository$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getConfigurationRepository$annotations() {
    }

    @NotNull
    public static final Didomi getInstance() {
        return Companion.getInstance();
    }

    public static /* synthetic */ void getIoDispatcher$android_release$annotations() {
    }

    public static /* synthetic */ String getJavaScriptForWebView$default(Didomi didomi, String str, int i10, Object obj) throws DidomiNotReadyException {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return didomi.getJavaScriptForWebView(str);
    }

    @VisibleForTesting
    public static /* synthetic */ void getLanguagesHelper$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m9 getLocalPropertiesRepository() {
        return (m9) this.localPropertiesRepository$delegate.getValue();
    }

    public static /* synthetic */ void getMainDispatcher$android_release$annotations() {
    }

    public static /* synthetic */ void getUserStatus$annotations() {
    }

    private final boolean handleOrganizationUserChange() {
        boolean zD;
        if (!getConfigurationRepository().b().h().getEnabled()) {
            if (getTokenRepository$android_release().d()) {
                Log.i$default("Organization User changed but sync is not enabled, user status will not be updated", null, 2, null);
                getEventsRepository$android_release().c(new SyncUserChangedEvent(getOrganizationUserRepository$android_release().f()));
            }
            return false;
        }
        if (!getTokenRepository$android_release().d()) {
            return false;
        }
        if (o.b(getConfigurationRepository().b())) {
            getConsentRepository$android_release().h();
            getUserChoicesInfoProvider$android_release().j();
            getUiStateRepository$android_release().a(false);
            this.requestResetAtInitialize = false;
            zD = getTokenRepository$android_release().d();
        } else {
            reset();
            zD = true;
        }
        getEventsRepository$android_release().c(new SyncUserChangedEvent(getOrganizationUserRepository$android_release().f()));
        return zD;
    }

    public static /* synthetic */ void isConsentRequired$annotations() {
    }

    public static /* synthetic */ void isUserConsentStatusPartial$annotations() {
    }

    public static /* synthetic */ void isUserLegitimateInterestStatusPartial$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInitializationException(Exception exc) {
        Log.e("Unable to initialize the SDK", exc);
        qk.f67414a.a("SDK encountered an error");
        if (exc instanceof w8) {
            getEventsRepository$android_release().c(((w8) exc).a());
        } else {
            getEventsRepository$android_release().c(new ErrorEvent(exc.getMessage(), ErrorType.INITIALIZATION_ERROR));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void preparePageViewEvent(Application application) {
        p.f67177a.a(application, new g());
    }

    private final void registerVendorStatusListener(String str, DidomiVendorStatusListener didomiVendorStatusListener) throws DidomiNotReadyException {
        CurrentUserStatus.VendorStatus vendorStatus = getCurrentUserStatus().getVendors().get(str);
        if (vendorStatus == null) {
            Log.w$default("Vendor with id '" + str + "' not found", null, 2, null);
            return;
        }
        if (getEventsRepository$android_release().a(vendorStatus.getId(), getConsentRepository$android_release().a(str) ? null : Boolean.valueOf(vendorStatus.getEnabled()), didomiVendorStatusListener)) {
            return;
        }
        Log.w$default("Listener for vendor with id '" + str + "' not added", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeVendorStatusListener$lambda$7(Didomi this$0, String id2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(id2, "$id");
        this$0.getEventsRepository$android_release().a(id2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetComponents() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        getMultiUserSyncManager$android_release().a();
        getConsentRepository$android_release().k();
        getUserChoicesInfoProvider$android_release().j();
        getUserRepository$android_release().e();
        getUiStateRepository$android_release().a(false);
        this.requestResetAtInitialize = false;
    }

    public static /* synthetic */ void setUser$default(Didomi didomi, String str, FragmentActivity fragmentActivity, Boolean bool, int i10, Object obj) throws InterruptedException {
        if ((i10 & 2) != 0) {
            fragmentActivity = null;
        }
        if ((i10 & 4) != 0) {
            bool = null;
        }
        didomi.setUser(str, fragmentActivity, bool);
    }

    private final void setupUIOnSyncReady(FragmentActivity fragmentActivity) {
        addEventListener((EventListener) new h(fragmentActivity));
    }

    public static /* synthetic */ void showPreferences$default(Didomi didomi, FragmentActivity fragmentActivity, String str, int i10, Object obj) throws DidomiNotReadyException {
        if ((i10 & 2) != 0) {
            str = null;
        }
        didomi.showPreferences(fragmentActivity, str);
    }

    public static /* synthetic */ void sync$android_release$default(Didomi didomi, boolean z10, FragmentActivity fragmentActivity, int i10, Object obj) throws InterruptedException {
        if ((i10 & 2) != 0) {
            fragmentActivity = null;
        }
        didomi.sync$android_release(z10, fragmentActivity);
    }

    public final void addEventListener(@NotNull EventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getEventsRepository$android_release().a(listener);
    }

    public final void addVendorStatusListener(@NotNull final String id2, @NotNull final DidomiVendorStatusListener listener) throws Exception {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (ready$android_release()) {
            registerVendorStatusListener(id2, listener);
        } else {
            onReady(new DidomiCallable() { // from class: io.didomi.sdk.um
                @Override // io.didomi.sdk.functionalinterfaces.DidomiCallable
                public final void call() throws DidomiNotReadyException {
                    Didomi.addVendorStatusListener$lambda$6(this.f68109a, id2, listener);
                }
            });
        }
    }

    public final void clearAllUsers() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        if (!o.b(getConfigurationRepository().b())) {
            Log.w$default("Multiple storage is not enabled, `clearUser()` will be called instead", null, 2, null);
            clearUser();
        } else {
            getMultiUserSyncManager$android_release().a();
            getUserStorageRepository$android_release().a(getSharedPreferences$android_release());
            clearUser();
        }
    }

    public final void clearUser() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        getMultiUserSyncManager$android_release().a();
        getDcsRepository$android_release().h();
        getUserStorageRepository$android_release().b(getSharedPreferences$android_release());
        getTokenRepository$android_release().h();
        getOrganizationUserRepository$android_release().b();
        getUserRepository$android_release().e();
        getConsentRepository$android_release().a((Set<String>) ((255 & 1) != 0 ? kotlin.collections.s0.emptySet() : null), (Set<String>) ((255 & 2) != 0 ? kotlin.collections.s0.emptySet() : null), (Set<String>) ((255 & 4) != 0 ? kotlin.collections.s0.emptySet() : null), (Set<String>) ((255 & 8) != 0 ? kotlin.collections.s0.emptySet() : null), (Set<String>) ((255 & 16) != 0 ? kotlin.collections.s0.emptySet() : null), (Set<String>) ((255 & 32) != 0 ? kotlin.collections.s0.emptySet() : null), (Set<String>) ((255 & 64) != 0 ? kotlin.collections.s0.emptySet() : null), (Set<String>) ((255 & 128) != 0 ? kotlin.collections.s0.emptySet() : null), true, A1.f34184e);
    }

    public final void forceShowNotice(@Nullable FragmentActivity fragmentActivity) throws DidomiNotReadyException {
        readyOrThrow$android_release();
        getMultiUserSyncManager$android_release().a();
        getNavigationManager$android_release().a(fragmentActivity);
    }

    @NotNull
    public final io.didomi.sdk.apiEvents.b getApiEventsRepository() {
        io.didomi.sdk.apiEvents.b bVar = this.apiEventsRepository;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("apiEventsRepository");
        return null;
    }

    @NotNull
    public final Regulation getApplicableRegulation() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getConfigurationRepository().h();
    }

    @Nullable
    public final s2 getComponent$android_release() {
        if (this.isReady) {
            return this.componentProvider.a();
        }
        Log.e$default("Injection Component requested while Didomi is not initialized!", null, 2, null);
        return null;
    }

    @NotNull
    public final n0 getConfigurationRepository() {
        n0 n0Var = this.configurationRepository;
        if (n0Var != null) {
            return n0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configurationRepository");
        return null;
    }

    @NotNull
    public final p0 getConnectivityHelper$android_release() {
        p0 p0Var = this.connectivityHelper;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectivityHelper");
        return null;
    }

    @NotNull
    public final b1 getConsentRepository$android_release() {
        b1 b1Var = this.consentRepository;
        if (b1Var != null) {
            return b1Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("consentRepository");
        return null;
    }

    @NotNull
    public final g1 getContextHelper$android_release() {
        g1 g1Var = this.contextHelper;
        if (g1Var != null) {
            return g1Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contextHelper");
        return null;
    }

    @NotNull
    public final CurrentUserStatus getCurrentUserStatus() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return ml.a(getUserStatusRepository$android_release(), getConsentRepository$android_release());
    }

    @NotNull
    public final r1 getDcsRepository$android_release() {
        r1 r1Var = this.dcsRepository;
        if (r1Var != null) {
            return r1Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dcsRepository");
        return null;
    }

    @NotNull
    public final n2 getDeviceType() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getContextHelper$android_release().g() ? n2.f66888b : n2.f66887a;
    }

    @NotNull
    public final d7 getEventsRepository$android_release() {
        return (d7) this.eventsRepository$delegate.getValue();
    }

    @NotNull
    public final i7 getGcmRepository$android_release() {
        i7 i7Var = this.gcmRepository;
        if (i7Var != null) {
            return i7Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gcmRepository");
        return null;
    }

    public final boolean getHasAnyStatus() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getConsentRepository$android_release().d();
    }

    @NotNull
    public final z7 getHttpRequestHelper$android_release() {
        z7 z7Var = this.httpRequestHelper;
        if (z7Var != null) {
            return z7Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("httpRequestHelper");
        return null;
    }

    @NotNull
    public final h8 getIabStorageRepository$android_release() {
        h8 h8Var = this.iabStorageRepository;
        if (h8Var != null) {
            return h8Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iabStorageRepository");
        return null;
    }

    public final int getIabVendorCount() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getVendorRepository$android_release().b();
    }

    @NotNull
    public final CoroutineDispatcher getIoDispatcher$android_release() {
        CoroutineDispatcher coroutineDispatcher = this.ioDispatcher;
        if (coroutineDispatcher != null) {
            return coroutineDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
        return null;
    }

    @NotNull
    public final c9 getJavaScriptEngine$android_release() {
        c9 c9Var = this.javaScriptEngine;
        if (c9Var != null) {
            return c9Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("javaScriptEngine");
        return null;
    }

    @NotNull
    public final String getJavaScriptForWebView() throws DidomiNotReadyException {
        return getJavaScriptForWebView$default(this, null, 1, null);
    }

    @NotNull
    public final h9 getLanguagesHelper() {
        h9 h9Var = this.languagesHelper;
        if (h9Var != null) {
            return h9Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("languagesHelper");
        return null;
    }

    @NotNull
    public final CoroutineDispatcher getMainDispatcher$android_release() {
        CoroutineDispatcher coroutineDispatcher = this.mainDispatcher;
        if (coroutineDispatcher != null) {
            return coroutineDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainDispatcher");
        return null;
    }

    @NotNull
    public final u9 getMultiUserSyncManager$android_release() {
        u9 u9Var = this.multiUserSyncManager;
        if (u9Var != null) {
            return u9Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("multiUserSyncManager");
        return null;
    }

    @NotNull
    public final ba getNavigationManager$android_release() {
        ba baVar = this.navigationManager;
        if (baVar != null) {
            return baVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationManager");
        return null;
    }

    public final int getNonIabVendorCount() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getVendorRepository$android_release().c();
    }

    @NotNull
    public final ja getOrganizationUserRepository$android_release() {
        return (ja) this.organizationUserRepository$delegate.getValue();
    }

    @Nullable
    public final Purpose getPurpose(@NotNull String purposeId) throws DidomiNotReadyException {
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        readyOrThrow$android_release();
        InternalPurpose internalPurposeC = getVendorRepository$android_release().c(purposeId);
        if (internalPurposeC != null) {
            return x8.a(internalPurposeC);
        }
        return null;
    }

    @NotNull
    public final sc getPurposesTranslationsRepository$android_release() {
        sc scVar = this.purposesTranslationsRepository;
        if (scVar != null) {
            return scVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("purposesTranslationsRepository");
        return null;
    }

    @NotNull
    public final String getQueryStringForWebView() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return mm.f66649a.a(getTokenRepository$android_release().a(), getContextHelper$android_release().b(), getUserRepository$android_release().b());
    }

    @NotNull
    public final hd getRemoteFilesHelper$android_release() {
        hd hdVar = this.remoteFilesHelper;
        if (hdVar != null) {
            return hdVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteFilesHelper");
        return null;
    }

    @NotNull
    public final Set<String> getRequiredPurposeIds() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getVendorRepository$android_release().i();
    }

    @NotNull
    public final Set<Purpose> getRequiredPurposes() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        Set<InternalPurpose> setK = getVendorRepository$android_release().k();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(setK, 10));
        Iterator<T> it = setK.iterator();
        while (it.hasNext()) {
            arrayList.add(x8.a((InternalPurpose) it.next()));
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<String> getRequiredVendorIds() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getVendorRepository$android_release().t();
    }

    @NotNull
    public final Set<Vendor> getRequiredVendors() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        Set setA = wl.a(getVendorRepository$android_release(), false, 1, null);
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(setA, 10));
        Iterator it = setA.iterator();
        while (it.hasNext()) {
            arrayList.add(y8.k((InternalVendor) it.next()));
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final od getResourcesHelper$android_release() {
        od odVar = this.resourcesHelper;
        if (odVar != null) {
            return odVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resourcesHelper");
        return null;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences$android_release() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    @NotNull
    public final me getSyncManager$android_release() {
        me meVar = this.syncManager;
        if (meVar != null) {
            return meVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    @Nullable
    public final Map<String, String> getText(@NotNull String key) throws DidomiNotReadyException {
        Intrinsics.checkNotNullParameter(key, "key");
        readyOrThrow$android_release();
        return getLanguagesHelper().c(key);
    }

    @NotNull
    public final rk getTokenRepository$android_release() {
        rk rkVar = this.tokenRepository;
        if (rkVar != null) {
            return rkVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tokenRepository");
        return null;
    }

    public final int getTotalVendorCount() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getVendorRepository$android_release().w();
    }

    @NotNull
    public final String getTranslatedText(@NotNull String key) throws DidomiNotReadyException {
        Intrinsics.checkNotNullParameter(key, "key");
        readyOrThrow$android_release();
        return h9.a(getLanguagesHelper(), key, (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final uk getUiProvider$android_release() {
        uk ukVar = this.uiProvider;
        if (ukVar != null) {
            return ukVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiProvider");
        return null;
    }

    @NotNull
    public final vk getUiStateRepository$android_release() {
        vk vkVar = this.uiStateRepository;
        if (vkVar != null) {
            return vkVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiStateRepository");
        return null;
    }

    @NotNull
    public final wk getUserAgentRepository$android_release() {
        return (wk) this.userAgentRepository$delegate.getValue();
    }

    @NotNull
    public final al getUserChoicesInfoProvider$android_release() {
        al alVar = this.userChoicesInfoProvider;
        if (alVar != null) {
            return alVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userChoicesInfoProvider");
        return null;
    }

    @NotNull
    public final il getUserRepository$android_release() {
        il ilVar = this.userRepository;
        if (ilVar != null) {
            return ilVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userRepository");
        return null;
    }

    @NotNull
    public final UserStatus getUserStatus() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getUserStatusRepository$android_release().g();
    }

    @NotNull
    public final ll getUserStatusRepository$android_release() {
        ll llVar = this.userStatusRepository;
        if (llVar != null) {
            return llVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userStatusRepository");
        return null;
    }

    @NotNull
    public final pl getUserStorageRepository$android_release() {
        pl plVar = this.userStorageRepository;
        if (plVar != null) {
            return plVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userStorageRepository");
        return null;
    }

    @Nullable
    public final Vendor getVendor(@NotNull String vendorId) throws DidomiNotReadyException {
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        readyOrThrow$android_release();
        InternalVendor internalVendorG = getVendorRepository$android_release().g(vendorId);
        if (internalVendorG != null) {
            return y8.k(internalVendorG);
        }
        return null;
    }

    @NotNull
    public final wl getVendorRepository$android_release() {
        wl wlVar = this.vendorRepository;
        if (wlVar != null) {
            return wlVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vendorRepository");
        return null;
    }

    public final void hideNotice() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        getNavigationManager$android_release().a();
    }

    public final void hidePreferences() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        getNavigationManager$android_release().b();
    }

    public final void initialize(@NotNull Application application, @NotNull DidomiInitializeParameters parameters) throws Exception {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        if (ready$android_release()) {
            getMultiUserSyncManager$android_release().a();
        }
        synchronized (this.initializationEventLock) {
            if (this.isInitializeInProgress) {
                Log.w$default("Not initializing the SDK as an initialization is already in progress.", null, 2, null);
                return;
            }
            if (ready$android_release() && (isNoticeVisible() || isPreferencesVisible())) {
                Log.w$default("Not initializing the SDK as UI is already displayed. Close all UI elements before initializing again.", null, 2, null);
                return;
            }
            this.isError = false;
            this.isInitializeInProgress = true;
            kotlin.m mVar = kotlin.m.f77947a;
            qk.a(qk.f67414a, null, 1, null);
            this.isInitialized = true;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new b(parameters, this, application, null), 3, null);
        }
    }

    public final boolean isConsentRequired() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return o0.d(getConfigurationRepository());
    }

    public final boolean isError() {
        return this.isError;
    }

    public final boolean isInitializeInProgress$android_release() {
        return this.isInitializeInProgress;
    }

    public final boolean isInitialized() {
        return this.isInitialized;
    }

    public final boolean isNoticeVisible() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getUiProvider$android_release().g();
    }

    public final boolean isPreferencesVisible() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getUiProvider$android_release().a();
    }

    public final boolean isReady() {
        return this.isReady;
    }

    public final boolean isUserConsentStatusPartial() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getConsentRepository$android_release().e();
    }

    public final boolean isUserLegitimateInterestStatusPartial() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getConsentRepository$android_release().f();
    }

    public final boolean isUserStatusPartial() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getConsentRepository$android_release().g();
    }

    public final void loadUserStatuses(@NotNull DidomiUserParameters[] users, @NotNull oc.l callback) throws DidomiNotReadyException {
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(callback, "callback");
        readyOrThrow$android_release();
        getMultiUserSyncManager$android_release().a(users, callback);
    }

    public final void onError(@NotNull DidomiCallable callback) throws Exception {
        boolean z10;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.initializationEventLock) {
            try {
                if (this.isInitializeInProgress || !this.isError) {
                    getEventsRepository$android_release().a(new d(callback));
                    z10 = false;
                } else {
                    kotlin.m mVar = kotlin.m.f77947a;
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            callback.call();
        }
    }

    public final void onReady(@NotNull DidomiCallable callback) throws Exception {
        boolean z10;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.initializationEventLock) {
            try {
                if (this.isInitializeInProgress || !ready$android_release()) {
                    getEventsRepository$android_release().a(new e(callback));
                    z10 = false;
                } else {
                    kotlin.m mVar = kotlin.m.f77947a;
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            callback.call();
        }
    }

    @NotNull
    public final CurrentUserStatusTransaction openCurrentUserStatusTransaction() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        getMultiUserSyncManager$android_release().a();
        return new CurrentUserStatusTransaction(getConsentRepository$android_release(), getUserStatusRepository$android_release(), getVendorRepository$android_release());
    }

    @NotNull
    public final CurrentUserStatusTransaction openCurrentUserTransaction() throws DidomiNotReadyException {
        return openCurrentUserStatusTransaction();
    }

    public final boolean ready$android_release() {
        return this.isReady;
    }

    public final void readyOrThrow$android_release() throws DidomiNotReadyException {
        if (!ready$android_release()) {
            throw new DidomiNotReadyException();
        }
    }

    public final void removeEventListener(@NotNull DidomiEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getEventsRepository$android_release().b(listener);
    }

    public final void removeVendorStatusListener(@NotNull final String id2) throws Exception {
        Intrinsics.checkNotNullParameter(id2, "id");
        if (ready$android_release()) {
            getEventsRepository$android_release().a(id2);
        } else {
            onReady(new DidomiCallable() { // from class: io.didomi.sdk.if
                @Override // io.didomi.sdk.functionalinterfaces.DidomiCallable
                public final void call() {
                    Didomi.removeVendorStatusListener$lambda$7(this.f66106a, id2);
                }
            });
        }
    }

    public final void reset() {
        synchronized (this.initializationEventLock) {
            try {
                if (ready$android_release()) {
                    resetComponents();
                } else {
                    this.requestResetAtInitialize = true;
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setApiEventsRepository(@NotNull io.didomi.sdk.apiEvents.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.apiEventsRepository = bVar;
    }

    public final void setConfigurationRepository(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "<set-?>");
        this.configurationRepository = n0Var;
    }

    public final void setConnectivityHelper$android_release(@NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "<set-?>");
        this.connectivityHelper = p0Var;
    }

    public final void setConsentRepository$android_release(@NotNull b1 b1Var) {
        Intrinsics.checkNotNullParameter(b1Var, "<set-?>");
        this.consentRepository = b1Var;
    }

    public final void setContextHelper$android_release(@NotNull g1 g1Var) {
        Intrinsics.checkNotNullParameter(g1Var, "<set-?>");
        this.contextHelper = g1Var;
    }

    public final boolean setCurrentUserStatus(@NotNull CurrentUserStatus currentUserStatus) throws DidomiNotReadyException {
        Intrinsics.checkNotNullParameter(currentUserStatus, "currentUserStatus");
        readyOrThrow$android_release();
        getMultiUserSyncManager$android_release().a();
        ol olVarA = getUserStatusRepository$android_release().a(currentUserStatus);
        if (olVarA != null) {
            return getConsentRepository$android_release().a(olVarA.e(), olVarA.a(), olVarA.g(), olVarA.c(), olVarA.f(), olVarA.b(), olVarA.h(), olVarA.d(), null, true, A1.f34184e);
        }
        return false;
    }

    public final void setDcsRepository$android_release(@NotNull r1 r1Var) {
        Intrinsics.checkNotNullParameter(r1Var, "<set-?>");
        this.dcsRepository = r1Var;
    }

    public final void setGcmRepository$android_release(@NotNull i7 i7Var) {
        Intrinsics.checkNotNullParameter(i7Var, "<set-?>");
        this.gcmRepository = i7Var;
    }

    public final void setHttpRequestHelper$android_release(@NotNull z7 z7Var) {
        Intrinsics.checkNotNullParameter(z7Var, "<set-?>");
        this.httpRequestHelper = z7Var;
    }

    public final void setIabStorageRepository$android_release(@NotNull h8 h8Var) {
        Intrinsics.checkNotNullParameter(h8Var, "<set-?>");
        this.iabStorageRepository = h8Var;
    }

    public final void setInitializeInProgress$android_release(boolean z10) {
        this.isInitializeInProgress = z10;
    }

    public final void setIoDispatcher$android_release(@NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "<set-?>");
        this.ioDispatcher = coroutineDispatcher;
    }

    public final void setJavaScriptEngine$android_release(@NotNull c9 c9Var) {
        Intrinsics.checkNotNullParameter(c9Var, "<set-?>");
        this.javaScriptEngine = c9Var;
    }

    public final void setLanguagesHelper(@NotNull h9 h9Var) {
        Intrinsics.checkNotNullParameter(h9Var, "<set-?>");
        this.languagesHelper = h9Var;
    }

    public final void setLocalProperty(@NotNull String key, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        getLocalPropertiesRepository().a(key, obj);
    }

    public final void setLogLevel(int i10) {
        Log.setLevel(i10);
    }

    public final void setMainDispatcher$android_release(@NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "<set-?>");
        this.mainDispatcher = coroutineDispatcher;
    }

    public final void setMultiUserSyncManager$android_release(@NotNull u9 u9Var) {
        Intrinsics.checkNotNullParameter(u9Var, "<set-?>");
        this.multiUserSyncManager = u9Var;
    }

    public final void setNavigationManager$android_release(@NotNull ba baVar) {
        Intrinsics.checkNotNullParameter(baVar, "<set-?>");
        this.navigationManager = baVar;
    }

    public final void setPurposesTranslationsRepository$android_release(@NotNull sc scVar) {
        Intrinsics.checkNotNullParameter(scVar, "<set-?>");
        this.purposesTranslationsRepository = scVar;
    }

    public final void setRemoteFilesHelper$android_release(@NotNull hd hdVar) {
        Intrinsics.checkNotNullParameter(hdVar, "<set-?>");
        this.remoteFilesHelper = hdVar;
    }

    public final void setResourcesHelper$android_release(@NotNull od odVar) {
        Intrinsics.checkNotNullParameter(odVar, "<set-?>");
        this.resourcesHelper = odVar;
    }

    public final void setSharedPreferences$android_release(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setSyncManager$android_release(@NotNull me meVar) {
        Intrinsics.checkNotNullParameter(meVar, "<set-?>");
        this.syncManager = meVar;
    }

    public final void setTokenRepository$android_release(@NotNull rk rkVar) {
        Intrinsics.checkNotNullParameter(rkVar, "<set-?>");
        this.tokenRepository = rkVar;
    }

    public final void setUiProvider$android_release(@NotNull uk ukVar) {
        Intrinsics.checkNotNullParameter(ukVar, "<set-?>");
        this.uiProvider = ukVar;
    }

    public final void setUiStateRepository$android_release(@NotNull vk vkVar) {
        Intrinsics.checkNotNullParameter(vkVar, "<set-?>");
        this.uiStateRepository = vkVar;
    }

    public final void setUser(@NotNull UserAuthParams userAuthParams) throws InterruptedException {
        Intrinsics.checkNotNullParameter(userAuthParams, "userAuthParams");
        setUser$default(this, userAuthParams, null, null, null, null, 30, null);
    }

    public final void setUserAgent(@NotNull String name, @NotNull String version) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        getUserAgentRepository$android_release().a(name, version);
    }

    public final boolean setUserAgreeToAll() throws DidomiNotReadyException {
        return setUserStatus(true, true, true, true);
    }

    public final void setUserChoicesInfoProvider$android_release(@NotNull al alVar) {
        Intrinsics.checkNotNullParameter(alVar, "<set-?>");
        this.userChoicesInfoProvider = alVar;
    }

    public final boolean setUserDisagreeToAll() throws DidomiNotReadyException {
        return setUserStatus(false, false, false, false);
    }

    public final void setUserRepository$android_release(@NotNull il ilVar) {
        Intrinsics.checkNotNullParameter(ilVar, "<set-?>");
        this.userRepository = ilVar;
    }

    public final boolean setUserStatus(@Nullable Set<String> set, @Nullable Set<String> set2, @Nullable Set<String> set3, @Nullable Set<String> set4, @Nullable Set<String> set5, @Nullable Set<String> set6, @Nullable Set<String> set7, @Nullable Set<String> set8) throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getConsentRepository$android_release().a(new kl(set, set2, set3, set4, set5, set6, set7, set8, true, A1.f34184e, null, 1024, null));
    }

    public final void setUserStatusRepository$android_release(@NotNull ll llVar) {
        Intrinsics.checkNotNullParameter(llVar, "<set-?>");
        this.userStatusRepository = llVar;
    }

    public final void setUserStorageRepository$android_release(@NotNull pl plVar) {
        Intrinsics.checkNotNullParameter(plVar, "<set-?>");
        this.userStorageRepository = plVar;
    }

    public final void setVendorRepository$android_release(@NotNull wl wlVar) {
        Intrinsics.checkNotNullParameter(wlVar, "<set-?>");
        this.vendorRepository = wlVar;
    }

    public final void setupUI(@Nullable FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            Log.w$default("Activity passed to setupUI is null", null, 2, null);
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Log.e$default("IMPORTANT: you are calling the setupUI method from a thread other than the main thread. This method must be called from the main thread to prevent unexpected issues.", null, 2, null);
        }
        if (ready$android_release()) {
            getMultiUserSyncManager$android_release().a();
        }
        this.lifecycleHandler.b(fragmentActivity);
    }

    public final boolean shouldConsentBeCollected() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getConsentRepository$android_release().m();
    }

    public final boolean shouldUserStatusBeCollected() throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return getConsentRepository$android_release().m();
    }

    public final void showNotice(@Nullable FragmentActivity fragmentActivity) throws DidomiNotReadyException {
        readyOrThrow$android_release();
        getMultiUserSyncManager$android_release().a();
        getNavigationManager$android_release().b(fragmentActivity);
    }

    public final void showPreferences(@Nullable FragmentActivity fragmentActivity) throws DidomiNotReadyException {
        showPreferences$default(this, fragmentActivity, null, 2, null);
    }

    public final void sync$android_release(boolean z10, @Nullable FragmentActivity fragmentActivity) throws InterruptedException {
        handleOrganizationUserChange();
        if (getTokenRepository$android_release().c()) {
            getDcsRepository$android_release().h();
        }
        if (fragmentActivity != null) {
            setupUIOnSyncReady(fragmentActivity);
        }
        if (z10) {
            me.a(getSyncManager$android_release(), (oc.l) null, 1, (Object) null);
        } else {
            me.b(getSyncManager$android_release(), null, 1, null);
        }
    }

    public final void updateSelectedLanguage(@NotNull String languageCode) throws DidomiNotReadyException {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        readyOrThrow$android_release();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(getIoDispatcher$android_release()), null, null, new i(languageCode, null), 3, null);
    }

    private Didomi() {
        this.eventsRepository$delegate = kotlin.g.lazy(a.f65118a);
        this.organizationUserRepository$delegate = kotlin.g.lazy(f.f65126a);
        this.userAgentRepository$delegate = kotlin.g.lazy(j.f65134a);
        this.localPropertiesRepository$delegate = kotlin.g.lazy(c.f65123a);
        this.componentProvider = t2.f67784a;
        this.lifecycleHandler = new DidomiLifecycleHandler();
        this.initializationEventLock = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setUser$default(Didomi didomi, UserAuthParams userAuthParams, List list, FragmentActivity fragmentActivity, Boolean bool, UserAuthParams userAuthParams2, int i10, Object obj) throws InterruptedException {
        didomi.setUser(userAuthParams, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : fragmentActivity, (i10 & 8) != 0 ? null : bool, (i10 & 16) != 0 ? null : userAuthParams2);
    }

    public final void addEventListener(@NotNull DidomiEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getEventsRepository$android_release().a(listener);
    }

    @NotNull
    public final String getJavaScriptForWebView(@Nullable String str) throws DidomiNotReadyException {
        readyOrThrow$android_release();
        return mm.a(mm.f66649a, getTokenRepository$android_release().a(), getContextHelper$android_release().b(), getUserRepository$android_release().b(), str, false, 16, null);
    }

    public final void setUser(@NotNull UserAuthParams userAuthParams, @Nullable List<? extends UserAuthParams> list) throws InterruptedException {
        Intrinsics.checkNotNullParameter(userAuthParams, "userAuthParams");
        setUser$default(this, userAuthParams, list, null, null, null, 28, null);
    }

    public final void showPreferences(@Nullable FragmentActivity fragmentActivity, @Nullable String str) throws DidomiNotReadyException {
        readyOrThrow$android_release();
        getMultiUserSyncManager$android_release().a();
        if (o0.n(getConfigurationRepository())) {
            Log.w$default("User consent is not required, preferences will not be shown", null, 2, null);
        } else {
            getNavigationManager$android_release().a(fragmentActivity, Intrinsics.areEqual(str, VIEW_VENDORS) ? ke.f66331a : ke.f66332b);
        }
    }

    @Nullable
    public final CurrentUserStatus getCurrentUserStatus(@NotNull UserAuth userAuth) throws DidomiNotReadyException {
        Intrinsics.checkNotNullParameter(userAuth, "userAuth");
        readyOrThrow$android_release();
        if (!o.b(getConfigurationRepository().b())) {
            Log.e$default("Multi-Storage feature must be activated to use this method", null, 2, null);
            return null;
        }
        if (!getUserStorageRepository$android_release().a(getSharedPreferences$android_release(), userAuth)) {
            Log.d$default("No cache data available for: " + userAuth, null, 2, null);
            return null;
        }
        getMultiUserSyncManager$android_release().a();
        getOrganizationUserRepository$android_release().a();
        getOrganizationUserRepository$android_release().a(userAuth);
        getConsentRepository$android_release().h();
        CurrentUserStatus currentUserStatus = getCurrentUserStatus();
        getOrganizationUserRepository$android_release().i();
        getConsentRepository$android_release().h();
        return currentUserStatus;
    }

    public final void setUser(@NotNull UserAuthParams userAuthParams, @Nullable List<? extends UserAuthParams> list, @Nullable FragmentActivity fragmentActivity) throws InterruptedException {
        Intrinsics.checkNotNullParameter(userAuthParams, "userAuthParams");
        setUser$default(this, userAuthParams, list, fragmentActivity, null, null, 24, null);
    }

    public final void setUser(@NotNull UserAuthParams userAuthParams, @Nullable List<? extends UserAuthParams> list, @Nullable FragmentActivity fragmentActivity, @Nullable Boolean bool) throws InterruptedException {
        Intrinsics.checkNotNullParameter(userAuthParams, "userAuthParams");
        setUser$default(this, userAuthParams, list, fragmentActivity, bool, null, 16, null);
    }

    public final void setUser(@NotNull String organizationUserId) throws InterruptedException {
        Intrinsics.checkNotNullParameter(organizationUserId, "organizationUserId");
        setUser$default(this, organizationUserId, null, null, 6, null);
    }

    public final void setUser(@NotNull String organizationUserId, @Nullable FragmentActivity fragmentActivity) throws InterruptedException {
        Intrinsics.checkNotNullParameter(organizationUserId, "organizationUserId");
        setUser$default(this, organizationUserId, fragmentActivity, null, 4, null);
    }

    public final boolean setUserStatus(boolean z10, boolean z11, boolean z12, boolean z13) throws DidomiNotReadyException {
        readyOrThrow$android_release();
        getMultiUserSyncManager$android_release().a();
        return getConsentRepository$android_release().a(z10, z11, z12, z13, A1.f34184e);
    }

    public final void setUser(@NotNull String organizationUserId, @Nullable FragmentActivity fragmentActivity, @Nullable Boolean bool) throws InterruptedException {
        Intrinsics.checkNotNullParameter(organizationUserId, "organizationUserId");
        setUser(new DidomiUserParameters(new UserAuthWithoutParams(organizationUserId), null, fragmentActivity, bool, 2, null));
    }

    public final void setUser(@NotNull UserAuthParams userAuthParams, @Nullable List<? extends UserAuthParams> list, @Nullable FragmentActivity fragmentActivity, @Nullable Boolean bool, @Nullable UserAuthParams userAuthParams2) throws InterruptedException {
        DidomiUserParameters didomiMultiUserParameters;
        Intrinsics.checkNotNullParameter(userAuthParams, "userAuthParams");
        if (list == null) {
            didomiMultiUserParameters = new DidomiUserParameters(userAuthParams, userAuthParams2, fragmentActivity, bool);
        } else {
            didomiMultiUserParameters = new DidomiMultiUserParameters(userAuthParams, userAuthParams2, (UserAuthParams[]) list.toArray(new UserAuthParams[0]), fragmentActivity, bool, false, 32, null);
        }
        setUser(didomiMultiUserParameters);
    }

    public final void setUser(@NotNull DidomiUserParameters parameters) throws InterruptedException {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        if (ready$android_release()) {
            getMultiUserSyncManager$android_release().a();
        }
        getOrganizationUserRepository$android_release().b(parameters.getUserAuth());
        getOrganizationUserRepository$android_release().a(parameters.getDcsUserAuth());
        Boolean boolIsUnderage = parameters.isUnderage();
        if (boolIsUnderage != null) {
            getOrganizationUserRepository$android_release().a(boolIsUnderage.booleanValue());
        }
        DidomiMultiUserParameters didomiMultiUserParameters = parameters instanceof DidomiMultiUserParameters ? (DidomiMultiUserParameters) parameters : null;
        if (didomiMultiUserParameters != null) {
            getOrganizationUserRepository$android_release().a(didomiMultiUserParameters.getSynchronizedUsers());
            getOrganizationUserRepository$android_release().a(Boolean.valueOf(didomiMultiUserParameters.getOverrideMainStorage()));
        }
        if (ready$android_release()) {
            getUserStorageRepository$android_release().c(getSharedPreferences$android_release());
            sync$android_release(false, parameters.getActivity());
        }
    }
}
