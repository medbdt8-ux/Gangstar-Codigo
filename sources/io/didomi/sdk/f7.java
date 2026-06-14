package io.didomi.sdk;

import android.content.Context;
import com.unity3d.services.core.fid.Constants;
import io.didomi.sdk.e7;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f7 implements e7 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f65685g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Context f65686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final d7 f65687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final dd f65688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f65689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65691f;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f65692a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(n0 n0Var) {
            super(0);
            this.f65692a = n0Var;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return this.f65692a.b();
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(f7.this.c().c().b().a().e().d().a());
        }
    }

    public f7(@NotNull Context context, @NotNull n0 configurationRepository, @NotNull d7 eventsRepository, @NotNull dd reflectionHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(reflectionHelper, "reflectionHelper");
        this.f65686a = context;
        this.f65687b = eventsRepository;
        this.f65688c = reflectionHelper;
        this.f65689d = "Firebase SDK";
        this.f65690e = kotlin.g.lazy(new b(configurationRepository));
        this.f65691f = kotlin.g.lazy(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n c() {
        return (n) this.f65690e.getValue();
    }

    private final boolean d() {
        return ((Boolean) this.f65691f.getValue()).booleanValue();
    }

    private final Object e() {
        try {
            Method methodA = this.f65688c.a(b(), Constants.FID_CLASS, Constants.GET_INSTANCE, Context.class);
            if (methodA != null) {
                return methodA.invoke(null, this.f65686a.getApplicationContext());
            }
            return null;
        } catch (Exception e10) {
            a("Error while getting instance of " + b(), e10);
            return null;
        }
    }

    private final Method f() {
        return this.f65688c.a(b(), Constants.FID_CLASS, "setConsent", Map.class);
    }

    @Override // io.didomi.sdk.e7
    public void a(boolean z10) {
    }

    @Override // io.didomi.sdk.e7
    @NotNull
    public String b() {
        return this.f65689d;
    }

    @Override // io.didomi.sdk.e7
    public boolean isEnabled() {
        return d() && e() != null;
    }

    private final Object b(boolean z10) {
        return z10 ? this.f65688c.a(b(), "com.google.firebase.analytics.FirebaseAnalytics$ConsentStatus", "GRANTED") : this.f65688c.a(b(), "com.google.firebase.analytics.FirebaseAnalytics$ConsentStatus", "DENIED");
    }

    @Override // io.didomi.sdk.e7
    public void a(@NotNull String str, @Nullable Throwable th) {
        e7.a.a(this, str, th);
    }

    @Override // io.didomi.sdk.e7
    @NotNull
    public d7 a() {
        return this.f65687b;
    }

    @Override // io.didomi.sdk.e7
    public void a(@NotNull ua privacySignals, boolean z10) {
        Intrinsics.checkNotNullParameter(privacySignals, "privacySignals");
        a(privacySignals.d(), privacySignals.a(), privacySignals.c(), privacySignals.b());
    }

    private final void a(boolean z10, boolean z11, boolean z12, boolean z13) {
        Method methodF;
        Object objE = e();
        if (objE == null || (methodF = f()) == null) {
            return;
        }
        try {
            methodF.invoke(objE, kotlin.collections.o0.mapOf(TuplesKt.to(this.f65688c.a(b(), "com.google.firebase.analytics.FirebaseAnalytics$ConsentType", "ANALYTICS_STORAGE"), b(z10)), TuplesKt.to(this.f65688c.a(b(), "com.google.firebase.analytics.FirebaseAnalytics$ConsentType", "AD_STORAGE"), b(z11)), TuplesKt.to(this.f65688c.a(b(), "com.google.firebase.analytics.FirebaseAnalytics$ConsentType", "AD_USER_DATA"), b(z12)), TuplesKt.to(this.f65688c.a(b(), "com.google.firebase.analytics.FirebaseAnalytics$ConsentType", "AD_PERSONALIZATION"), b(z13))));
            Log.d$default(b() + ": Consent updated successfully", null, 2, null);
        } catch (IllegalAccessException e10) {
            a("Unable to access required field", e10);
        } catch (IllegalArgumentException e11) {
            a("Wrong argument for method", e11);
        } catch (NoSuchFieldException e12) {
            a("Required field not found", e12);
        } catch (InvocationTargetException e13) {
            a("Error invoking method", e13);
        }
    }
}
