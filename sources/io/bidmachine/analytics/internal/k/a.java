package io.bidmachine.analytics.internal.k;

import android.content.Context;
import android.os.Bundle;
import io.bidmachine.analytics.internal.g.e;
import io.bidmachine.analytics.internal.i.a;
import io.bidmachine.analytics.internal.j.a;
import io.bidmachine.analytics.internal.m.a;
import io.bidmachine.util.UtilsKt;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends io.bidmachine.analytics.internal.j.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h f55995m = new h(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final kotlin.f f55996n = kotlin.g.lazy(d.f56011a);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final kotlin.f f55997o = kotlin.g.lazy(c.f56010a);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final kotlin.f f55998p = kotlin.g.lazy(b.f56009a);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final kotlin.f f55999q = kotlin.g.lazy(C0801a.f56008a);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final kotlin.f f56000r = kotlin.g.lazy(g.f56014a);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final kotlin.f f56001s = kotlin.g.lazy(e.f56012a);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final kotlin.f f56002t = kotlin.g.lazy(f.f56013a);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i f56003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f56004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final kotlin.f f56005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f56006k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile Bundle f56007l;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.k.a$a, reason: collision with other inner class name */
    static final class C0801a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0801a f56008a = new C0801a();

        C0801a() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("YW5kcm9pZC5vcy5CdW5kbGU=");
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f56009a = new b();

        b() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("Y29tLnNhZmVkay5hbmRyb2lkLnV0aWxzLlBlcnNpc3RlbnRDb25jdXJyZW50SGFzaE1hcA==");
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f56010a = new c();

        c() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("Y29tLnNhZmVkay5hbmRyb2lkLmFuYWx5dGljcy5TdGF0c0NvbGxlY3Rvcg==");
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f56011a = new d();

        d() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final i invoke() {
            h hVar = a.f55995m;
            return new i(hVar.c(), hVar.b());
        }
    }

    static final class e extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f56012a = new e();

        e() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("Y2xpY2tfdXJs");
        }
    }

    static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f56013a = new f();

        f() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("ZXZlbnRfaWQ=");
        }
    }

    static final class g extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f56014a = new g();

        g() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("aXNfY2xpY2tlZA==");
        }
    }

    public static final class h {
        public /* synthetic */ h(l lVar) {
            this();
        }

        public final String a() {
            return (String) a.f55999q.getValue();
        }

        public final String b() {
            return (String) a.f55998p.getValue();
        }

        public final String c() {
            return (String) a.f55997o.getValue();
        }

        public final i d() {
            return (i) a.f55996n.getValue();
        }

        public final String e() {
            return (String) a.f56001s.getValue();
        }

        public final String f() {
            return (String) a.f56002t.getValue();
        }

        public final String g() {
            return (String) a.f56000r.getValue();
        }

        private h() {
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f56015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f56016b;

        public i(String str, String str2) {
            this.f56015a = str;
            this.f56016b = str2;
        }

        public final String a() {
            return this.f56016b;
        }

        public final String b() {
            return this.f56015a;
        }
    }

    static final class j extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56017a;

        j(jc.c cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((j) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new j(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long duration;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f56017a;
            if (i10 != 0 && i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            do {
                Object objL = a.this.l();
                if (Result.m8237isSuccessimpl(objL)) {
                    Duration.Companion companion = Duration.f78311b;
                    duration = DurationKt.toDuration(2, DurationUnit.f78321e);
                } else {
                    if (Result.m8234exceptionOrNullimpl(objL) instanceof IllegalStateException) {
                        return m.f77947a;
                    }
                    Duration.Companion companion2 = Duration.f78311b;
                    duration = DurationKt.toDuration(30, DurationUnit.f78321e);
                }
                this.f56017a = 1;
            } while (DelayKt.m8805delayVtjQ1oo(duration, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    static final class k extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.analytics.internal.a.d f56019a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(io.bidmachine.analytics.internal.a.d dVar) {
            super(0);
            this.f56019a = dVar;
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s invoke() {
            return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(this.f56019a.b()));
        }
    }

    public /* synthetic */ a(i iVar, io.bidmachine.analytics.internal.a.d dVar, int i10, l lVar) {
        this((i10 & 1) != 0 ? f55995m.d() : iVar, (i10 & 2) != 0 ? io.bidmachine.analytics.internal.a.d.f55887g.a() : dVar);
    }

    private final Object k() {
        try {
            Result.a aVar = Result.f77513a;
            Class<?> cls = Class.forName(this.f56003h.b());
            for (Field field : cls.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) && field.getType() == cls) {
                    field.setAccessible(true);
                    Result.a aVar2 = Result.f77513a;
                    return Result.m8231constructorimpl(field.get(null));
                }
            }
            return Result.m8231constructorimpl(null);
        } catch (Throwable th) {
            Result.a aVar3 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public String a() {
        return this.f56004i;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public void d(Context context) {
    }

    public final s j() {
        return (s) this.f56005j.getValue();
    }

    public final Object l() {
        try {
            Result.a aVar = Result.f77513a;
            Object objK = k();
            Object obj = Result.m8236isFailureimpl(objK) ? null : objK;
            if (obj == null) {
                if (Result.m8236isFailureimpl(objK)) {
                    a(e.a.MONITOR_INVALID, "Collector not found");
                    return Result.m8231constructorimpl(ResultKt.createFailure(new IllegalStateException()));
                }
                a(e.a.MONITOR_NO_CONTENT, "Collector disabled");
                return Result.m8231constructorimpl(ResultKt.createFailure(new RuntimeException()));
            }
            Object objD = d(obj);
            Object obj2 = Result.m8236isFailureimpl(objD) ? null : objD;
            if (obj2 == null) {
                if (!Result.m8236isFailureimpl(objD)) {
                    return Result.m8231constructorimpl(m.f77947a);
                }
                a(e.a.MONITOR_INVALID, "List not found");
                return Result.m8231constructorimpl(ResultKt.createFailure(new IllegalStateException()));
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj2;
            Iterator it = b0.toSet(concurrentHashMap.keySet()).iterator();
            while (it.hasNext()) {
                Object obj3 = concurrentHashMap.get(it.next());
                if (obj3 != null) {
                    Object objC = c(obj3);
                    if (Result.m8236isFailureimpl(objC)) {
                        objC = null;
                    }
                    Bundle bundle = (Bundle) objC;
                    if (bundle != null) {
                        a(bundle);
                    }
                }
            }
            return Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // io.bidmachine.analytics.internal.h.d
    /* JADX INFO: renamed from: a */
    public void b(a.C0799a c0799a) throws ClassNotFoundException {
        super.b(c0799a);
        Class.forName(this.f56003h.b());
    }

    @Override // io.bidmachine.analytics.internal.j.a
    public a.b b(Map map) {
        String string;
        Boolean booleanOrDefault$default;
        h hVar = f55995m;
        Object obj = map.get(hVar.f());
        if (obj == null || (string = obj.toString()) == null) {
            string = UUID.randomUUID().toString();
        }
        Object obj2 = map.get(hVar.e());
        String string2 = obj2 != null ? obj2.toString() : null;
        Object obj3 = map.get(hVar.g());
        return new a.b(string, 0, null, null, string2, (obj3 == null || (booleanOrDefault$default = UtilsKt.toBooleanOrDefault$default(obj3, null, 1, null)) == null) ? false : booleanOrDefault$default.booleanValue(), 14, null);
    }

    @Override // io.bidmachine.analytics.internal.j.a
    public a.EnumC0800a c(Map map) {
        String string;
        String upperCase;
        Object obj = map.get("ad_format_type");
        if (obj == null || (string = obj.toString()) == null || (upperCase = string.toUpperCase(Locale.US)) == null) {
            return null;
        }
        a.j jVar = io.bidmachine.analytics.internal.m.a.f56024k;
        if (Intrinsics.areEqual(upperCase, jVar.a()) ? true : Intrinsics.areEqual(upperCase, jVar.e()) ? true : Intrinsics.areEqual(upperCase, jVar.d())) {
            return a.EnumC0800a.BANNER;
        }
        if (Intrinsics.areEqual(upperCase, jVar.b()) ? true : Intrinsics.areEqual(upperCase, jVar.c())) {
            return a.EnumC0800a.INTERSTITIAL;
        }
        if (Intrinsics.areEqual(upperCase, jVar.g()) ? true : Intrinsics.areEqual(upperCase, jVar.h()) ? true : Intrinsics.areEqual(upperCase, jVar.i())) {
            return a.EnumC0800a.REWARDED;
        }
        if (Intrinsics.areEqual(upperCase, jVar.f())) {
            return a.EnumC0800a.NATIVE;
        }
        return null;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public void e(Context context) {
        JobKt__JobKt.cancelChildren$default(j().getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }

    @Override // io.bidmachine.analytics.internal.j.a, io.bidmachine.analytics.internal.h.d
    public void f(Context context) {
        super.f(context);
        BuildersKt__Builders_commonKt.launch$default(j(), null, null, new j(null), 3, null);
    }

    private final Object d(Object obj) {
        Field field;
        try {
            Result.a aVar = Result.f77513a;
            Class<?> cls = Class.forName(this.f56003h.a());
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            int length = declaredFields.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    field = null;
                    break;
                }
                field = declaredFields[i10];
                if (!Modifier.isStatic(field.getModifiers()) && cls.isAssignableFrom(field.getType())) {
                    break;
                }
                i10++;
            }
            if (field == null) {
                return Result.m8231constructorimpl(null);
            }
            field.setAccessible(true);
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(field.get(obj));
        } catch (Throwable th) {
            Result.a aVar3 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    public a(i iVar, io.bidmachine.analytics.internal.a.d dVar) {
        this.f56003h = iVar;
        this.f56004i = "bic";
        this.f56005j = kotlin.g.lazy(new k(dVar));
        this.f56006k = b0.emptyList();
    }

    private final void a(Bundle bundle) {
        h hVar = f55995m;
        String str = bundle.getString(hVar.f(), "") + '-' + bundle.getBoolean(hVar.g(), false);
        if (this.f56006k.contains(str)) {
            return;
        }
        this.f56007l = bundle;
        List mutableList = b0.toMutableList((Collection) this.f56006k);
        mutableList.add(str);
        if (mutableList.size() > 30) {
            b0.removeFirstOrNull(mutableList);
        }
        this.f56006k = b0.toList(mutableList);
        a(io.bidmachine.analytics.internal.a.e.a(bundle));
    }

    public final Object c(Object obj) {
        Method method;
        try {
            Result.a aVar = Result.f77513a;
            Class<?> cls = obj.getClass();
            Class<?> cls2 = Class.forName(f55995m.a());
            Method[] declaredMethods = cls.getDeclaredMethods();
            int length = declaredMethods.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i11];
                if (io.bidmachine.analytics.internal.k.b.a(method) == 0 && cls2.isAssignableFrom(method.getReturnType())) {
                    break;
                }
                i11++;
            }
            if (method == null) {
                Method[] methods = cls.getMethods();
                int length2 = methods.length;
                while (true) {
                    if (i10 >= length2) {
                        break;
                    }
                    Method method2 = methods[i10];
                    if (io.bidmachine.analytics.internal.k.b.a(method2) == 0 && cls2.isAssignableFrom(method2.getReturnType())) {
                        method = method2;
                        break;
                    }
                    i10++;
                }
            }
            if (method == null) {
                return Result.m8231constructorimpl(null);
            }
            method.setAccessible(true);
            Object objInvoke = method.invoke(obj, null);
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl((Bundle) objInvoke);
        } catch (Throwable th) {
            Result.a aVar3 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void a(e.a aVar, String str) {
        this.f56007l = null;
        a(new io.bidmachine.analytics.internal.g.e("bic", aVar, str));
    }
}
