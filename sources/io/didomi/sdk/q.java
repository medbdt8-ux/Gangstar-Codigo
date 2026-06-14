package io.didomi.sdk;

import android.content.Context;
import com.unity3d.services.core.fid.Constants;
import io.didomi.sdk.e7;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class q implements e7 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final a f67312j = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Context f67313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final d7 f67314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final dd f67315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f67316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f67321i;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f67322a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(n0 n0Var) {
            super(0);
            this.f67322a = n0Var;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return this.f67322a.b();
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
            return Boolean.valueOf(q.this.f().c().b().a().d());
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
            return Boolean.valueOf(q.this.f().c().b().a().e().b().a());
        }
    }

    static final class e extends Lambda implements oc.a {
        e() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Regulation invoke() {
            return o.f(q.this.f());
        }
    }

    public q(@NotNull Context context, @NotNull n0 configurationRepository, @NotNull d7 eventsRepository, @NotNull dd reflectionHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(reflectionHelper, "reflectionHelper");
        this.f67313a = context;
        this.f67314b = eventsRepository;
        this.f67315c = reflectionHelper;
        this.f67316d = "AppsFlyer SDK";
        this.f67317e = kotlin.g.lazy(new b(configurationRepository));
        this.f67318f = kotlin.g.lazy(new d());
        this.f67319g = kotlin.g.lazy(new c());
        this.f67320h = kotlin.g.lazy(new e());
    }

    private final Class<?> c() {
        return this.f67315c.a(b(), "com.appsflyer.AppsFlyerConsent");
    }

    private final Object d() {
        try {
            Method methodA = this.f67315c.a(b(), "com.appsflyer.AppsFlyerLib", Constants.GET_INSTANCE, new Class[0]);
            if (methodA != null) {
                return methodA.invoke(null, null);
            }
            return null;
        } catch (Exception e10) {
            a("Error while getting instance of " + b(), e10);
            return null;
        }
    }

    private final Class<?> e() {
        return this.f67315c.a(b(), "com.appsflyer.attribution.AppsFlyerRequestListener");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n f() {
        return (n) this.f67317e.getValue();
    }

    private final Constructor<?> g() {
        return this.f67315c.a(b(), "com.appsflyer.AppsFlyerConsent", Boolean.class, Boolean.class, Boolean.class, Boolean.class);
    }

    private final Method h() {
        return this.f67315c.a(b(), "com.appsflyer.AppsFlyerLib", "enableTCFDataCollection", Boolean.TYPE);
    }

    private final boolean i() {
        return ((Boolean) this.f67319g.getValue()).booleanValue();
    }

    private final boolean j() {
        return ((Boolean) this.f67318f.getValue()).booleanValue();
    }

    private final Regulation k() {
        return (Regulation) this.f67320h.getValue();
    }

    private final Object l() {
        return this.f67315c.a(b(), "com.appsflyer.attribution.AppsFlyerRequestListener", new Class[]{e()}, new InvocationHandler() { // from class: io.didomi.sdk.lq
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return q.a(this.f66522a, obj, method, objArr);
            }
        });
    }

    private final Method m() {
        return this.f67315c.a(b(), "com.appsflyer.AppsFlyerLib", "setConsentData", c());
    }

    private final Method n() {
        return this.f67315c.a(b(), "com.appsflyer.AppsFlyerLib", "start", Context.class, String.class, e());
    }

    private final void o() {
        Method methodN;
        if (this.f67321i || (methodN = n()) == null) {
            return;
        }
        try {
            methodN.invoke(d(), this.f67313a.getApplicationContext(), null, l());
            Log.d$default("Invoked `start` from " + b(), null, 2, null);
            this.f67321i = true;
        } catch (Exception e10) {
            a("Can't invoke `start` from " + b(), e10);
        }
    }

    @Override // io.didomi.sdk.e7
    public boolean isEnabled() {
        return (!j() || g() == null || h() == null || m() == null || n() == null || d() == null) ? false : true;
    }

    @Override // io.didomi.sdk.e7
    public void a(@NotNull String str, @Nullable Throwable th) {
        e7.a.a(this, str, th);
    }

    @Override // io.didomi.sdk.e7
    @NotNull
    public String b() {
        return this.f67316d;
    }

    @Override // io.didomi.sdk.e7
    @NotNull
    public d7 a() {
        return this.f67314b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m a(q this$0, Object obj, Method method, Object[] objArr) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String name = method.getName();
        if (Intrinsics.areEqual(name, "onSuccess")) {
            Log.d$default("AppsFlyer start success", null, 2, null);
        } else if (Intrinsics.areEqual(name, "onError")) {
            Object obj2 = objArr != null ? objArr[0] : null;
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            int iIntValue = num != null ? num.intValue() : -1;
            Object obj3 = objArr != null ? objArr[1] : null;
            String str = obj3 instanceof String ? (String) obj3 : null;
            if (str == null) {
                str = "Unknown error";
            }
            e7.a.a(this$0, this$0.b() + " start error: code=" + iIntValue + ", message=" + str, null, 2, null);
        }
        return kotlin.m.f77947a;
    }

    @Override // io.didomi.sdk.e7
    public void a(boolean z10) {
        if (z10) {
            o();
        }
    }

    @Override // io.didomi.sdk.e7
    public void a(@NotNull ua privacySignals, boolean z10) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(privacySignals, "privacySignals");
        if (i()) {
            if (!this.f67321i) {
                Method methodH = h();
                if (methodH == null) {
                    return;
                }
                try {
                    methodH.invoke(d(), Boolean.TRUE);
                    Log.d$default("Invoked `enableTCFDataCollection` from " + b() + " (only once)", null, 2, null);
                } catch (Exception e10) {
                    a("Can't invoke `enableTCFDataCollection` from " + b(), e10);
                }
            } else {
                Log.d$default("updating the consents from " + b() + " was aborted because TCF Ad consent mode is enabled", null, 2, null);
            }
        } else if (k() == Regulation.GDPR) {
            a(true, Boolean.valueOf(privacySignals.c()), Boolean.valueOf(privacySignals.b()), Boolean.valueOf(privacySignals.a()));
        } else {
            a(this, false, null, null, null, 14, null);
        }
        o();
    }

    static /* synthetic */ void a(q qVar, boolean z10, Boolean bool, Boolean bool2, Boolean bool3, int i10, Object obj) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        if ((i10 & 2) != 0) {
            bool = null;
        }
        if ((i10 & 4) != 0) {
            bool2 = null;
        }
        if ((i10 & 8) != 0) {
            bool3 = null;
        }
        qVar.a(z10, bool, bool2, bool3);
    }

    private final void a(boolean z10, Boolean bool, Boolean bool2, Boolean bool3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Constructor<?> constructorG = g();
        if (constructorG == null) {
            return;
        }
        Object objNewInstance = constructorG.newInstance(Boolean.valueOf(z10), bool, bool2, bool3);
        Method methodM = m();
        if (methodM == null) {
            return;
        }
        try {
            methodM.invoke(d(), objNewInstance);
            Log.d$default("Invoked `setConsentData` from " + b() + " with " + objNewInstance, null, 2, null);
        } catch (Exception e10) {
            a("Can't invoke `setConsentData` from " + b() + " with " + objNewInstance, e10);
        }
    }
}
