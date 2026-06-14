package io.didomi.sdk;

import android.content.Context;
import io.didomi.sdk.e7;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class u implements e7 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final a f67923h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Context f67924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final d7 f67925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final dd f67926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f67927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67930g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f67931a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(n0 n0Var) {
            super(0);
            this.f67931a = n0Var;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return this.f67931a.b();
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
            return Boolean.valueOf(u.this.d().c().b().a().e().c().a());
        }
    }

    static final class d extends Lambda implements oc.a {
        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o.f(u.this.d()) == Regulation.GDPR);
        }
    }

    public u(@NotNull Context context, @NotNull n0 configurationRepository, @NotNull d7 eventsRepository, @NotNull dd reflectionHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(reflectionHelper, "reflectionHelper");
        this.f67924a = context;
        this.f67925b = eventsRepository;
        this.f67926c = reflectionHelper;
        this.f67927d = "Branch SDK";
        this.f67928e = kotlin.g.lazy(new b(configurationRepository));
        this.f67929f = kotlin.g.lazy(new c());
        this.f67930g = kotlin.g.lazy(new d());
    }

    private final Object c() {
        try {
            Method methodA = this.f67926c.a(b(), "io.branch.referral.Branch", "getAutoInstance", Context.class);
            if (methodA != null) {
                return methodA.invoke(null, this.f67924a);
            }
            return null;
        } catch (Exception e10) {
            a("Error while getting instance of " + b(), e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n d() {
        return (n) this.f67928e.getValue();
    }

    private final boolean e() {
        return ((Boolean) this.f67929f.getValue()).booleanValue();
    }

    private final Method f() {
        dd ddVar = this.f67926c;
        String strB = b();
        Class cls = Boolean.TYPE;
        return ddVar.a(strB, "io.branch.referral.Branch", "setDMAParamsForEEA", cls, cls, cls);
    }

    private final boolean g() {
        return ((Boolean) this.f67930g.getValue()).booleanValue();
    }

    @Override // io.didomi.sdk.e7
    public void a(boolean z10) {
    }

    @Override // io.didomi.sdk.e7
    @NotNull
    public String b() {
        return this.f67927d;
    }

    @Override // io.didomi.sdk.e7
    public boolean isEnabled() {
        return (!e() || c() == null || f() == null) ? false : true;
    }

    @Override // io.didomi.sdk.e7
    public void a(@NotNull String str, @Nullable Throwable th) {
        e7.a.a(this, str, th);
    }

    @Override // io.didomi.sdk.e7
    @NotNull
    public d7 a() {
        return this.f67925b;
    }

    @Override // io.didomi.sdk.e7
    public void a(@NotNull ua privacySignals, boolean z10) {
        Intrinsics.checkNotNullParameter(privacySignals, "privacySignals");
        a(g(), privacySignals.c(), privacySignals.b());
    }

    private final void a(boolean z10, boolean z11, boolean z12) {
        Method methodF;
        Object objC = c();
        if (objC == null || (methodF = f()) == null) {
            return;
        }
        try {
            methodF.invoke(objC, Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12));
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
