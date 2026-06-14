package io.bidmachine.analytics.internal.q;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import io.bidmachine.analytics.internal.q.d;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i f56123l = new i(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final kotlin.f f56124m = kotlin.g.lazy(d.f56146a);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final kotlin.f f56125n = kotlin.g.lazy(e.f56147a);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final kotlin.f f56126o = kotlin.g.lazy(f.f56148a);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final kotlin.f f56127p = kotlin.g.lazy(C0810b.f56144a);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final kotlin.f f56128q = kotlin.g.lazy(h.f56150a);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final kotlin.f f56129r = kotlin.g.lazy(c.f56145a);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final kotlin.f f56130s = kotlin.g.lazy(g.f56149a);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final kotlin.f f56131t = kotlin.g.lazy(a.f56143a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f56132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile io.bidmachine.analytics.internal.q.c f56133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f56134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f56135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.f f56136e = kotlin.g.lazy(o.f56157a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final kotlin.f f56137f = kotlin.g.lazy(new l());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final kotlin.f f56138g = kotlin.g.lazy(new m());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final kotlin.f f56139h = kotlin.g.lazy(new n());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final kotlin.f f56140i = kotlin.g.lazy(new p());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final kotlin.f f56141j = kotlin.g.lazy(new j());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ServiceConnection f56142k = new q();

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f56143a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("cGxheUJpbGxpbmdMaWJyYXJ5VmVyc2lvbg==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$b, reason: collision with other inner class name */
    static final class C0810b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0810b f56144a = new C0810b();

        C0810b() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("VkVSU0lPTl9OQU1F");
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f56145a = new c();

        c() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("Y29tLmFuZHJvaWQudmVuZGluZy5iaWxsaW5nLkluQXBwQmlsbGluZ1NlcnZpY2UuQklORA==");
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f56146a = new d();

        d() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("Y29tLmFuZHJvaWQuYmlsbGluZ2NsaWVudC5CdWlsZENvbmZpZw==");
        }
    }

    static final class e extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f56147a = new e();

        e() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("Y29tLmFuZHJvaWQuYmlsbGluZ2NsaWVudC5rdHguQnVpbGRDb25maWc=");
        }
    }

    static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f56148a = new f();

        f() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("Y29tLmdvb2dsZS5hbmRyb2lkLnBsYXkuYmlsbGluZ2NsaWVudC52ZXJzaW9u");
        }
    }

    static final class g extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f56149a = new g();

        g() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("Y29tLmFuZHJvaWQudmVuZGluZw==");
        }
    }

    static final class h extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f56150a = new h();

        h() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("Y29tLmFuZHJvaWQudmVuZGluZy5CSUxMSU5H");
        }
    }

    public static final class i {
        public /* synthetic */ i(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final String a() {
            return (String) b.f56131t.getValue();
        }

        public final String b() {
            return (String) b.f56127p.getValue();
        }

        public final String c() {
            return (String) b.f56129r.getValue();
        }

        public final String d() {
            return (String) b.f56124m.getValue();
        }

        public final String e() {
            return (String) b.f56125n.getValue();
        }

        public final String f() {
            return (String) b.f56126o.getValue();
        }

        public final String g() {
            return (String) b.f56130s.getValue();
        }

        public final String h() {
            return (String) b.f56128q.getValue();
        }

        private i() {
        }
    }

    static final class j extends Lambda implements oc.a {
        j() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.a.f invoke() {
            Object objM8231constructorimpl;
            io.bidmachine.analytics.internal.a.f fVarA;
            b bVar = b.this;
            try {
                Result.a aVar = Result.f77513a;
                String strP = bVar.p();
                if (strP == null || (fVarA = io.bidmachine.analytics.internal.a.f.f55901d.a(strP)) == null) {
                    String strN = bVar.n();
                    fVarA = strN != null ? io.bidmachine.analytics.internal.a.f.f55901d.a(strN) : null;
                }
                objM8231constructorimpl = Result.m8231constructorimpl(fVarA);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            return (io.bidmachine.analytics.internal.a.f) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
        }
    }

    static final class k extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56152a;

        k(jc.c cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((k) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return b.this.new k(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f56152a;
            if (i10 != 0 && i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            while (b.this.f56133b == null) {
                this.f56152a = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            io.bidmachine.analytics.internal.q.c cVar = b.this.f56133b;
            if (cVar != null) {
                return cVar.s();
            }
            return null;
        }
    }

    static final class l extends Lambda implements oc.a {
        l() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return b.this.a(b.f56123l.d());
        }
    }

    static final class m extends Lambda implements oc.a {
        m() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return b.this.a(b.f56123l.e());
        }
    }

    static final class n extends Lambda implements oc.a {
        n() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return b.this.m();
        }
    }

    static final class o extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f56157a = new o();

        o() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Random invoke() {
            return RandomKt.Random(System.nanoTime());
        }
    }

    static final class p extends Lambda implements oc.a {
        p() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String strO = b.this.o();
            if (strO != null) {
                return strO;
            }
            String strN = b.this.n();
            return strN == null ? b.this.p() : strN;
        }
    }

    public static final class q implements ServiceConnection {
        q() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            io.bidmachine.analytics.internal.q.c cVar;
            io.bidmachine.analytics.internal.a.f fVarL = b.this.l();
            if (fVarL == null) {
                throw new IllegalArgumentException("Version not found in connected callback");
            }
            b bVar = b.this;
            String strR = bVar.r();
            if (strR != null) {
                b bVar2 = b.this;
                cVar = new io.bidmachine.analytics.internal.q.c(new d.a(iBinder, d.a.f56206d.a(fVarL), null, 4, null), bVar2.f56132a.getPackageName(), fVarL, strR, bVar2.q().nextLong());
            } else {
                cVar = null;
            }
            bVar.f56133b = cVar;
            b bVar3 = b.this;
            bVar3.f56134c = bVar3.f56133b != null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            b.this.f56134c = false;
            b.this.f56133b = null;
        }
    }

    public b(Context context) {
        this.f56132a = context;
    }

    private final Intent k() {
        i iVar = f56123l;
        Intent intent = new Intent(iVar.c());
        intent.setPackage(iVar.g());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String m() {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            Bundle bundle = this.f56132a.getPackageManager().getApplicationInfo(this.f56132a.getPackageName(), 128).metaData;
            objM8231constructorimpl = Result.m8231constructorimpl(bundle != null ? bundle.getString(f56123l.f()) : null);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String n() {
        return (String) this.f56137f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String o() {
        return (String) this.f56138g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String p() {
        return (String) this.f56139h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Random q() {
        return (Random) this.f56136e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String r() {
        return (String) this.f56140i.getValue();
    }

    private final ComponentName s() {
        ServiceInfo serviceInfo;
        List<ResolveInfo> listQueryIntentServices = this.f56132a.getPackageManager().queryIntentServices(k(), 0);
        if (listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            return null;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!Intrinsics.areEqual(f56123l.g(), str) || str2 == null) {
            return null;
        }
        return new ComponentName(str, str2);
    }

    public final void i() {
        ComponentName componentNameS = s();
        if (componentNameS == null) {
            throw new IllegalArgumentException("Component name not found");
        }
        String strR = r();
        if (strR == null) {
            throw new IllegalArgumentException("Library version not found");
        }
        Context context = this.f56132a;
        Intent intentK = k();
        intentK.setComponent(componentNameS);
        intentK.putExtra(f56123l.a(), strR);
        if (!context.bindService(intentK, this.f56142k, 1)) {
            throw new IllegalStateException("Can't connect");
        }
        this.f56135d = true;
    }

    public final void j() {
        if (this.f56135d) {
            this.f56132a.unbindService(this.f56142k);
        }
        this.f56135d = false;
    }

    public final io.bidmachine.analytics.internal.a.f l() {
        return (io.bidmachine.analytics.internal.a.f) this.f56141j.getValue();
    }

    public final boolean t() {
        return this.f56132a.getPackageManager().checkPermission(f56123l.h(), this.f56132a.getPackageName()) == 0;
    }

    public final boolean u() {
        return s() != null;
    }

    public final Object a(long j10, jc.c cVar) {
        return TimeoutKt.withTimeoutOrNull(j10, new k(null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str) {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            Object obj = Class.forName(str).getField(f56123l.b()).get(null);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            objM8231constructorimpl = Result.m8231constructorimpl((String) obj);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
    }
}
