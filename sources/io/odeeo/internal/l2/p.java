package io.odeeo.internal.l2;

import android.view.View;
import com.unity3d.services.core.fid.Constants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static Object f73301d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p f73298a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final kotlin.f f73299b = kotlin.g.lazy(d.f73307a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final kotlin.f f73300c = kotlin.g.lazy(a.f73304a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final kotlin.f f73302e = kotlin.g.lazy(c.f73306a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final kotlin.f f73303f = kotlin.g.lazy(b.f73305a);

    public static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f73304a = new a();

        public a() {
            super(0);
        }

        @Override // oc.a
        public final Method invoke() {
            return p.f73298a.getWmgClass().getMethod(Constants.GET_INSTANCE, null);
        }
    }

    public static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f73305a = new b();

        public b() {
            super(0);
        }

        @Override // oc.a
        public final Method invoke() {
            return p.f73298a.getWmgClass().getMethod("getRootView", String.class);
        }
    }

    public static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f73306a = new c();

        public c() {
            super(0);
        }

        @Override // oc.a
        public final Method invoke() {
            return p.f73298a.getWmgClass().getMethod("getViewRootNames", null);
        }
    }

    public static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f73307a = new d();

        public d() {
            super(0);
        }

        @Override // oc.a
        public final Class<?> invoke() {
            return Class.forName("android.view.WindowManagerGlobal");
        }
    }

    public final Method getGetInstanceMethod() {
        return (Method) f73300c.getValue();
    }

    public final Method getGetRootViewMethod() {
        return (Method) f73303f.getValue();
    }

    public final Method getGetViewRootNamesMethod() {
        return (Method) f73302e.getValue();
    }

    @Nullable
    public final View getRootView(@NotNull String rootViewName) {
        Intrinsics.checkNotNullParameter(rootViewName, "rootViewName");
        try {
            return (View) getGetRootViewMethod().invoke(getWmgInstance(), rootViewName);
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.e(Intrinsics.stringPlus("Failed to get root view for ", rootViewName), e10);
            return null;
        }
    }

    @NotNull
    public final String[] getRootViewNames() {
        try {
            Object objInvoke = getGetViewRootNamesMethod().invoke(getWmgInstance(), null);
            if (objInvoke != null) {
                return (String[]) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.e("Failed to fetch root view names", e10);
            return new String[0];
        }
    }

    public final Class<?> getWmgClass() {
        return (Class) f73299b.getValue();
    }

    @Nullable
    public final Object getWmgGlobalInstance() {
        return f73301d;
    }

    @NotNull
    public final Object getWmgInstance() throws IllegalAccessException, InvocationTargetException {
        Object obj = f73301d;
        if (obj != null) {
            return obj;
        }
        Object objInvoke = getGetInstanceMethod().invoke(null, null);
        f73298a.setWmgGlobalInstance(objInvoke);
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getInstanceMethod.invoke… wmgGlobalInstance = it }");
        return objInvoke;
    }

    public final void setWmgGlobalInstance(@Nullable Object obj) {
        f73301d = obj;
    }
}
