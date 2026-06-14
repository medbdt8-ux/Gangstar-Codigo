package io.bidmachine.analytics.internal.m;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import io.bidmachine.analytics.internal.g.e;
import io.bidmachine.analytics.internal.i.a;
import io.bidmachine.analytics.internal.j.a;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends io.bidmachine.analytics.internal.j.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final j f56024k = new j(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final kotlin.f f56025l = kotlin.g.lazy(C0803a.f56037a);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final kotlin.f f56026m = kotlin.g.lazy(e.f56041a);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final kotlin.f f56027n = kotlin.g.lazy(d.f56040a);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final kotlin.f f56028o = kotlin.g.lazy(b.f56038a);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final kotlin.f f56029p = kotlin.g.lazy(c.f56039a);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final kotlin.f f56030q = kotlin.g.lazy(g.f56043a);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final kotlin.f f56031r = kotlin.g.lazy(h.f56044a);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final kotlin.f f56032s = kotlin.g.lazy(i.f56045a);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final kotlin.f f56033t = kotlin.g.lazy(f.f56042a);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m f56035i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f56034h = "mimp";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final kotlin.f f56036j = kotlin.g.lazy(n.f56051a);

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.m.a$a, reason: collision with other inner class name */
    static final class C0803a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0803a f56037a = new C0803a();

        C0803a() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("QkFOTkVS");
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f56038a = new b();

        b() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("SU5URVI=");
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f56039a = new c();

        c() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("SU5URVJTVElUSUFM");
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f56040a = new d();

        d() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("TEVBREVS");
        }
    }

    static final class e extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f56041a = new e();

        e() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("TVJFQw==");
        }
    }

    static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f56042a = new f();

        f() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("TkFUSVZF");
        }
    }

    static final class g extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f56043a = new g();

        g() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("UkVXQVJE");
        }
    }

    static final class h extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f56044a = new h();

        h() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("UkVXQVJERUQ=");
        }
    }

    static final class i extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f56045a = new i();

        i() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.a.e.a("UkVXQVJERURfSU5URVJTVElUSUFM");
        }
    }

    public static final class j {
        public /* synthetic */ j(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final String a() {
            return (String) a.f56025l.getValue();
        }

        public final String b() {
            return (String) a.f56028o.getValue();
        }

        public final String c() {
            return (String) a.f56029p.getValue();
        }

        public final String d() {
            return (String) a.f56027n.getValue();
        }

        public final String e() {
            return (String) a.f56026m.getValue();
        }

        public final String f() {
            return (String) a.f56033t.getValue();
        }

        public final String g() {
            return (String) a.f56030q.getValue();
        }

        public final String h() {
            return (String) a.f56031r.getValue();
        }

        public final String i() {
            return (String) a.f56032s.getValue();
        }

        private j() {
        }
    }

    private static final class k implements AppLovinCommunicatorSubscriber {
        @Override // com.applovin.communicator.AppLovinCommunicatorEntity
        public String getCommunicatorId() {
            return "";
        }

        @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
        public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        }
    }

    private static final class l implements AppLovinCommunicatorSubscriber {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.bidmachine.analytics.internal.h.b f56046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlin.f f56047b = kotlin.g.lazy(C0804a.f56048a);

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.m.a$l$a, reason: collision with other inner class name */
        static final class C0804a extends Lambda implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0804a f56048a = new C0804a();

            C0804a() {
                super(0);
            }

            @Override // oc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return UUID.randomUUID().toString();
            }
        }

        public l(io.bidmachine.analytics.internal.h.b bVar) {
            this.f56046a = bVar;
        }

        private final String a() {
            return (String) this.f56047b.getValue();
        }

        @Override // com.applovin.communicator.AppLovinCommunicatorEntity
        public String getCommunicatorId() {
            return a();
        }

        @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
        public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
            Object eVar;
            try {
                Result.a aVar = Result.f77513a;
                if (appLovinCommunicatorMessage != null && Intrinsics.areEqual("max_revenue_events", appLovinCommunicatorMessage.getTopic())) {
                    Bundle messageData = appLovinCommunicatorMessage.getMessageData();
                    if (messageData == null || messageData.size() <= 0) {
                        this.f56046a.a(new io.bidmachine.analytics.internal.g.e("mimp", e.a.MONITOR_NO_CONTENT, null, 4, null));
                        return;
                    }
                    try {
                        this.f56046a.a(io.bidmachine.analytics.internal.a.e.a(messageData));
                        eVar = kotlin.m.f77947a;
                    } catch (Throwable th) {
                        eVar = new io.bidmachine.analytics.internal.g.e("mimp", e.a.MONITOR_BAD_CONTENT, io.bidmachine.analytics.internal.a.e.a(th));
                    }
                    Result.m8231constructorimpl(eVar);
                }
            } catch (Throwable th2) {
                Result.a aVar2 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    public static final class m implements AppLovinBroadcastManager.Receiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f56049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile AppLovinCommunicatorSubscriber f56050b;

        public final void a(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber) {
            this.f56050b = appLovinCommunicatorSubscriber;
        }

        @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
        public void onReceive(Intent intent, Map map) {
            AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber;
            if (this.f56049a && (intent instanceof AppLovinCommunicatorMessage) && (appLovinCommunicatorSubscriber = this.f56050b) != null) {
                appLovinCommunicatorSubscriber.onMessageReceived((AppLovinCommunicatorMessage) intent);
            }
        }

        public final void a(boolean z10) {
            this.f56049a = z10;
        }
    }

    static final class n extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f56051a = new n();

        n() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k invoke() {
            return new k();
        }
    }

    private final AppLovinCommunicatorSubscriber l() {
        return (AppLovinCommunicatorSubscriber) this.f56036j.getValue();
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public String a() {
        return this.f56034h;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    /* JADX INFO: renamed from: a */
    public void b(a.C0799a c0799a) {
        super.b(c0799a);
        m mVar = this.f56035i;
        if (mVar == null) {
            return;
        }
        mVar.a(new l(this));
    }

    @Override // io.bidmachine.analytics.internal.j.a
    public a.b b(Map map) {
        Object obj;
        String string;
        Float fA = io.bidmachine.analytics.internal.a.b.a(map.get("revenue"));
        if (fA == null || (obj = map.get("network_name")) == null || (string = obj.toString()) == null) {
            return null;
        }
        return new a.b(null, 0, fA, string, null, false, 51, null);
    }

    @Override // io.bidmachine.analytics.internal.j.a
    public a.EnumC0800a c(Map map) {
        String string;
        String upperCase;
        Object obj = map.get("ad_format");
        if (obj == null || (string = obj.toString()) == null || (upperCase = string.toUpperCase(Locale.US)) == null) {
            return null;
        }
        j jVar = f56024k;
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
    public void d(Context context) {
        m mVar = new m();
        AppLovinBroadcastManager.registerReceiver(mVar, new IntentFilter("max_revenue_events"));
        this.f56035i = mVar;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public void e(Context context) {
        m mVar = this.f56035i;
        if (mVar != null) {
            mVar.a(false);
        }
        AppLovinCommunicator.getInstance(context).unsubscribe(l(), "max_revenue_events");
    }

    @Override // io.bidmachine.analytics.internal.j.a, io.bidmachine.analytics.internal.h.d
    public void f(Context context) {
        super.f(context);
        m mVar = this.f56035i;
        if (mVar != null) {
            mVar.a(true);
        }
        AppLovinCommunicator.getInstance(context).subscribe(l(), "max_revenue_events");
    }
}
