package com.moloco.sdk.acm.services;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.collections.n;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.text.j;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f47853a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f47854b = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f47855c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f47856d = com.moloco.sdk.acm.services.a.f47844a.a("debug.moloco.enable_logs");

    public interface a {
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.services.MolocoMetricsLogger$fireListeners$1", f = "MolocoMetricsLogger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f47858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f47859c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f47858b = str;
            this.f47859c = str2;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return new b(this.f47858b, this.f47859c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f47857a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = e.f47855c;
            String str = this.f47858b;
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                return m.f77947a;
            }
            coil.intercept.a.a(it.next());
            e.f47853a.b(str);
            throw null;
        }
    }

    public static /* synthetic */ void b(e eVar, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "ACM";
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        eVar.b(str, str2, z10);
    }

    public static final boolean c() {
        return f47856d;
    }

    public static /* synthetic */ void d() {
    }

    public final void b(@NotNull String tag, @NotNull String msg, boolean z10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (f47856d || z10) {
            String strB = b(tag);
            String strA = a(msg);
            Log.i(strB, strA);
            a(strB, strA);
        }
    }

    public final void c(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.i("==tlog==", a(msg));
    }

    public static final void a(boolean z10) {
        f47856d = z10;
    }

    public static final void a(@NotNull a loggerListener) {
        Intrinsics.checkNotNullParameter(loggerListener, "loggerListener");
        f47855c.add(loggerListener);
    }

    public static /* synthetic */ void a(e eVar, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "ACM";
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        eVar.a(str, str2, z10);
    }

    public final void a(@NotNull String tag, @NotNull String msg, boolean z10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (f47856d || z10) {
            String strB = b(tag);
            String strA = a(msg);
            Log.d(strB, strA);
            a(strB, strA);
        }
    }

    public static /* synthetic */ void b(e eVar, String str, String str2, Throwable th, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "ACM";
        }
        if ((i10 & 4) != 0) {
            th = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        eVar.b(str, str2, th, z10);
    }

    public final void b(@NotNull String tag, @NotNull String msg, @Nullable Throwable th, boolean z10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (f47856d || z10) {
            String strB = b(tag);
            String strA = a(msg);
            Log.w(strB, strA, th);
            a(strB, strA);
        }
    }

    public static /* synthetic */ void a(e eVar, String str, String str2, Throwable th, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "ACM";
        }
        if ((i10 & 4) != 0) {
            th = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        eVar.a(str, str2, th, z10);
    }

    public final void a(@NotNull String tag, @NotNull String msg, @Nullable Throwable th, boolean z10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (f47856d || z10) {
            String strB = b(tag);
            String strA = a(msg);
            Log.e(strB, strA, th);
            a(strB, strA);
        }
    }

    @NotNull
    public final String b() throws ClassNotFoundException {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        StackTraceElement stackTraceElementA = a(stackTrace);
        String className = stackTraceElementA.getClassName();
        stackTraceElementA.getMethodName();
        Class<?> cls = Class.forName(className);
        cls.isAnonymousClass();
        cls.getDeclaredMethods();
        String methodName = stackTraceElementA.getMethodName();
        if (Intrinsics.areEqual(methodName, "invokeSuspend")) {
            String className2 = stackTraceElementA.getClassName();
            Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
            methodName = j.substringAfterLast$default(j.removeSuffix(className2, (CharSequence) "$1"), "$", (String) null, 2, (Object) null);
        }
        Intrinsics.checkNotNullExpressionValue(methodName, "let(...)");
        return methodName;
    }

    public final void a(String str, String str2) {
        BuildersKt__Builders_commonKt.launch$default(f47854b, null, null, new b(str, str2, null), 3, null);
    }

    public final String a(String str) {
        try {
            return '[' + b() + "] " + str;
        } catch (Exception unused) {
            return str;
        }
    }

    public final StackTraceElement a(StackTraceElement[] stackTraceElementArr) {
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (!Intrinsics.areEqual(stackTraceElement.getClassName(), f47853a.getClass().getCanonicalName())) {
                return stackTraceElement;
            }
        }
        return (StackTraceElement) n.first(stackTraceElementArr);
    }

    public final String b(String str) {
        if (j.startsWith$default(str, "ACM", false, 2, (Object) null)) {
            return str;
        }
        return "ACM" + str;
    }
}
