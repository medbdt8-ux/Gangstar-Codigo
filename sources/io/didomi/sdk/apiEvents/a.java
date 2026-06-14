package io.didomi.sdk.apiEvents;

import android.content.SharedPreferences;
import io.didomi.sdk.consent.model.ConsentChoices;
import io.didomi.sdk.consent.model.ConsentToken;
import io.didomi.sdk.consent.model.DcsUser;
import io.didomi.sdk.d;
import io.didomi.sdk.f1;
import io.didomi.sdk.g1;
import io.didomi.sdk.h8;
import io.didomi.sdk.i;
import io.didomi.sdk.il;
import io.didomi.sdk.ja;
import io.didomi.sdk.k;
import io.didomi.sdk.n0;
import io.didomi.sdk.o;
import io.didomi.sdk.r1;
import io.didomi.sdk.rk;
import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import io.didomi.sdk.user.model.UserAuthWithEncryptionParams;
import io.didomi.sdk.user.model.UserAuthWithHashParams;
import io.didomi.sdk.wk;
import io.didomi.sdk.zk;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f65246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final r1 f65247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final d f65248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final h8 f65249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final ja f65250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final rk f65251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final wk f65252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final il f65253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final g1 f65254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f65255j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final f f65256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final f f65257l;

    /* JADX INFO: renamed from: io.didomi.sdk.apiEvents.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0892a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65258a;

        static {
            int[] iArr = new int[ApiEventType.values().length];
            try {
                iArr[ApiEventType.PAGE_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApiEventType.CONSENT_ASKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ApiEventType.CONSENT_GIVEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ApiEventType.SYNC_ACKNOWLEDGED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ApiEventType.UI_ACTION_SHOWN_PURPOSES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ApiEventType.UI_ACTION_SHOWN_VENDORS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ApiEventType.UI_ACTION_PURPOSE_CHANGED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ApiEventType.UI_ACTION_PURPOSE_CATEGORY_CHANGED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ApiEventType.UI_ACTION_VENDOR_CHANGED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f65258a = iArr;
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(!a.this.f65246a.b().a().k());
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            if (o.d(a.this.f65246a.b())) {
                return Integer.valueOf(a.this.f65249d.getVersion());
            }
            return null;
        }
    }

    public a(@NotNull n0 configurationRepository, @NotNull r1 dcsRepository, @NotNull d additionalConsentRepository, @NotNull h8 iabStorageRepository, @NotNull ja organizationUserRepository, @NotNull rk tokenRepository, @NotNull wk userAgentRepository, @NotNull il userRepository, @NotNull g1 contextHelper, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(dcsRepository, "dcsRepository");
        Intrinsics.checkNotNullParameter(additionalConsentRepository, "additionalConsentRepository");
        Intrinsics.checkNotNullParameter(iabStorageRepository, "iabStorageRepository");
        Intrinsics.checkNotNullParameter(organizationUserRepository, "organizationUserRepository");
        Intrinsics.checkNotNullParameter(tokenRepository, "tokenRepository");
        Intrinsics.checkNotNullParameter(userAgentRepository, "userAgentRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f65246a = configurationRepository;
        this.f65247b = dcsRepository;
        this.f65248c = additionalConsentRepository;
        this.f65249d = iabStorageRepository;
        this.f65250e = organizationUserRepository;
        this.f65251f = tokenRepository;
        this.f65252g = userAgentRepository;
        this.f65253h = userRepository;
        this.f65254i = contextHelper;
        this.f65255j = sharedPreferences;
        this.f65256k = g.lazy(new b());
        this.f65257l = g.lazy(new c());
    }

    private final DcsUser c() {
        UserAuthParams userAuthParamsC = this.f65250e.c();
        if (userAuthParamsC != null) {
            return zk.a(userAuthParamsC);
        }
        return null;
    }

    private final String d() {
        return this.f65247b.d();
    }

    private final String e() {
        return this.f65248c.a();
    }

    private final boolean f() {
        return ((Boolean) this.f65256k.getValue()).booleanValue();
    }

    private final Integer g() {
        return (Integer) this.f65257l.getValue();
    }

    private final String a() {
        return this.f65249d.a(this.f65255j);
    }

    private final ConsentToken b() {
        return this.f65251f.a();
    }

    @NotNull
    public final List<i> a(@NotNull ConsentGivenApiEventParameters parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        List<i> listMutableListOf = b0.mutableListOf(a(this, ApiEventType.CONSENT_GIVEN, parameters, null, false, 12, null));
        UserAuthParams[] userAuthParamsArrE = this.f65250e.e();
        if (userAuthParamsArrE != null) {
            for (UserAuthParams userAuthParams : userAuthParamsArrE) {
                listMutableListOf.add(a(ApiEventType.CONSENT_GIVEN, parameters.copy((255 & 1) != 0 ? parameters.purposes : null, (255 & 2) != 0 ? parameters.legitimatePurposes : null, (255 & 4) != 0 ? parameters.previousPurposes : null, (255 & 8) != 0 ? parameters.previousLegitimatePurposes : null, (255 & 16) != 0 ? parameters.vendors : null, (255 & 32) != 0 ? parameters.vendorsLegInt : null, (255 & 64) != 0 ? parameters.previousVendors : null, (255 & 128) != 0 ? parameters.previousVendorsLegInt : null, (255 & 256) != 0 ? parameters.action : "multiple-IDs"), userAuthParams, f()));
            }
        }
        return listMutableListOf;
    }

    public static /* synthetic */ i a(a aVar, ApiEventType apiEventType, k kVar, UserAuth userAuth, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            kVar = null;
        }
        if ((i10 & 4) != 0) {
            userAuth = null;
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return aVar.a(apiEventType, kVar, userAuth, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final i a(@NotNull ApiEventType eventType, @Nullable k kVar, @Nullable UserAuth userAuth, boolean z10) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        UserAuth userAuthF = userAuth == null ? this.f65250e.f() : userAuth;
        Token token = new Token(z10 ? this.f65253h.b() : null, this.f65253h.d(), f1.b(b()), f1.s(b()), null, new ConsentChoices(f1.o(b()), f1.g(b())), new ConsentChoices(f1.k(b()), f1.c(b())), new ConsentChoices(f1.q(b()), f1.i(b())), new ConsentChoices(f1.m(b()), f1.e(b())), 16, null);
        boolean z11 = eventType == ApiEventType.CONSENT_GIVEN && userAuth == null && this.f65247b.f();
        String strB = z10 ? this.f65253h.b() : null;
        String strD = this.f65253h.d();
        String strA = this.f65246a.b().l().a();
        String strA2 = this.f65252g.a();
        String id2 = userAuthF != null ? userAuthF.getId() : null;
        boolean z12 = userAuthF instanceof UserAuthParams;
        UserAuthParams userAuthParams = z12 ? (UserAuthParams) userAuthF : null;
        String algorithm = userAuthParams != null ? userAuthParams.getAlgorithm() : null;
        UserAuthParams userAuthParams2 = z12 ? (UserAuthParams) userAuthF : null;
        String secretId = userAuthParams2 != null ? userAuthParams2.getSecretId() : null;
        UserAuthParams userAuthParams3 = z12 ? (UserAuthParams) userAuthF : null;
        Long expiration = userAuthParams3 != null ? userAuthParams3.getExpiration() : null;
        boolean z13 = userAuthF instanceof UserAuthWithHashParams;
        UserAuthWithHashParams userAuthWithHashParams = z13 ? (UserAuthWithHashParams) userAuthF : null;
        String salt = userAuthWithHashParams != null ? userAuthWithHashParams.getSalt() : null;
        UserAuthWithHashParams userAuthWithHashParams2 = z13 ? (UserAuthWithHashParams) userAuthF : null;
        String digest = userAuthWithHashParams2 != null ? userAuthWithHashParams2.getDigest() : null;
        UserAuthWithEncryptionParams userAuthWithEncryptionParams = userAuthF instanceof UserAuthWithEncryptionParams ? (UserAuthWithEncryptionParams) userAuthF : null;
        User user = new User(strB, strD, strA, strA2, token, id2, algorithm, secretId, salt, digest, expiration, userAuthWithEncryptionParams != null ? userAuthWithEncryptionParams.getInitializationVector() : null, a(), g(), e(), s0.setOf(this.f65246a.h().getValue()), z11 ? d() : null, z11 ? c() : null);
        Source source = new Source(this.f65254i.d(), this.f65246a.a(), this.f65254i.b(), this.f65254i.f(), this.f65246a.c());
        switch (C0892a.f65258a[eventType.ordinal()]) {
            case 1:
                return new PageViewApiEvent(null, null, 0.0f, user, source, null, 39, null);
            case 2:
                return new ConsentAskedApiEvent(null, null, 0.0f, user, source, kVar instanceof ConsentAskedApiEventParameters ? (ConsentAskedApiEventParameters) kVar : null, 7, null);
            case 3:
                return new ConsentGivenApiEvent(null, null, 0.0f, user, source, kVar instanceof ConsentGivenApiEventParameters ? (ConsentGivenApiEventParameters) kVar : null, 7, null);
            case 4:
                return new SyncAcknowledgedApiEvent(null, null, 0.0f, user, source, null, 39, null);
            case 5:
                return new UIActionShownPurposesApiEvent(null, null, 0.0f, user, source, null, 39, null);
            case 6:
                return new UIActionShownVendorsApiEvent(null, null, 0.0f, user, source, null, 39, null);
            case 7:
                return new UIActionPurposeChangedApiEvent(null, null, 0.0f, user, source, null, 39, null);
            case 8:
                return new UIActionPurposeCategoryChangedApiEvent(null, null, 0.0f, user, source, null, 39, null);
            case 9:
                return new UIActionVendorChangedApiEvent(null, null, 0.0f, user, source, null, 39, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
