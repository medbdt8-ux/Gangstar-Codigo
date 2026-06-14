package io.didomi.sdk;

import io.didomi.sdk.e7;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements e7 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f65939g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final d7 f65940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final dd f65941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f65942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f65944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f65945f;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f65946a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(n0 n0Var) {
            super(0);
            this.f65946a = n0Var;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return this.f65946a.b();
        }
    }

    public h(@NotNull n0 configurationRepository, @NotNull d7 eventsRepository, @NotNull dd reflectionHelper) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(reflectionHelper, "reflectionHelper");
        this.f65940a = eventsRepository;
        this.f65941b = reflectionHelper;
        this.f65942c = "Airbridge SDK";
        this.f65943d = kotlin.g.lazy(new b(configurationRepository));
        this.f65944e = c().c().b().a().e().a().a();
    }

    private final n c() {
        return (n) this.f65943d.getValue();
    }

    private final Method d() {
        return this.f65941b.a(b(), "co.ab180.airbridge.Airbridge", "startTracking", new Class[0]);
    }

    private final void e() {
        Method methodD;
        if (this.f65945f || (methodD = d()) == null) {
            return;
        }
        try {
            methodD.invoke(null, null);
            this.f65945f = true;
            Log.d$default(b() + ": Tracking started successfully", null, 2, null);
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

    @Override // io.didomi.sdk.e7
    public void a(@NotNull String str, @Nullable Throwable th) {
        e7.a.a(this, str, th);
    }

    @Override // io.didomi.sdk.e7
    @NotNull
    public String b() {
        return this.f65942c;
    }

    @Override // io.didomi.sdk.e7
    public boolean isEnabled() {
        return this.f65944e && d() != null;
    }

    @Override // io.didomi.sdk.e7
    @NotNull
    public d7 a() {
        return this.f65940a;
    }

    @Override // io.didomi.sdk.e7
    public void a(boolean z10) {
        if (z10) {
            e();
        }
    }

    @Override // io.didomi.sdk.e7
    public void a(@NotNull ua privacySignals, boolean z10) {
        Intrinsics.checkNotNullParameter(privacySignals, "privacySignals");
        if (z10) {
            return;
        }
        e();
    }
}
