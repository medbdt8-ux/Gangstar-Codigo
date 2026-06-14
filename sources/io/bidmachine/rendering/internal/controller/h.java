package io.bidmachine.rendering.internal.controller;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import com.facebook.appevents.AppEventsConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.rendering.internal.c0;
import io.bidmachine.rendering.internal.d0;
import io.bidmachine.rendering.internal.e0;
import io.bidmachine.rendering.internal.f0;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.NetworkRequest;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements io.bidmachine.rendering.internal.controller.u {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f63715t = new d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f63716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w9.d f63717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.state.c f63718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.controller.v f63719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.animation.b f63720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f63721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final kotlin.f f63722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final kotlin.f f63723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.bidmachine.rendering.internal.controller.w f63724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.event.f f63725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.detector.brokencreative.b f63726k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final kotlin.f f63727l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final kotlin.f f63728m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ca.d f63729n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map f63730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f63731p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f63732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f63733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final kotlin.f f63734s;

    private abstract class b implements f9.c {
        public b() {
        }

        @Override // f9.c
        public void a(f9.a adForm) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            io.bidmachine.rendering.internal.n.b(h.this.f63717b, "AdsElement (" + adForm + ") - onAdFormShown", new Object[0]);
        }

        @Override // f9.c
        public void b(f9.a adForm) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            io.bidmachine.rendering.internal.n.b(h.this.f63717b, "AdsElement (" + adForm + ") - onAdFormLoaded", new Object[0]);
            h.this.f63730o.remove(adForm);
        }

        @Override // f9.c
        public void c(f9.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            io.bidmachine.rendering.internal.n.a(h.this.f63717b, "AdsElement (" + adForm + ") - onAdFormFailToLoad - " + error, new Object[0]);
            h.this.f63730o.remove(adForm);
        }

        @Override // f9.c
        public void a(f9.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            io.bidmachine.rendering.internal.n.a(h.this.f63717b, "AdsElement (" + adForm + ") - onAdFormFailToShow - " + error, new Object[0]);
        }

        @Override // f9.c
        public void b(f9.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            io.bidmachine.rendering.internal.n.a(h.this.f63717b, "AdsElement (" + adForm + ") - onAdFormExpired - " + error, new Object[0]);
        }
    }

    private final class c implements io.bidmachine.rendering.internal.detector.brokencreative.b {
        public c() {
        }

        @Override // io.bidmachine.rendering.internal.detector.brokencreative.b
        public void a(BrokenCreativeEvent brokenCreativeEvent) {
            Intrinsics.checkNotNullParameter(brokenCreativeEvent, "brokenCreativeEvent");
            h.this.e(brokenCreativeEvent);
        }
    }

    public static final class d {
        public /* synthetic */ d(kotlin.jvm.internal.l lVar) {
            this();
        }

        private d() {
        }
    }

    private final class f implements io.bidmachine.rendering.internal.event.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f63739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f63740b;

        public static final class a implements io.bidmachine.rendering.internal.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f63741a;

            public a(Object obj) {
                this.f63741a = obj;
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                ((io.bidmachine.rendering.internal.m) this.f63741a).b();
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class b implements io.bidmachine.rendering.internal.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f63742a;

            public b(Object obj) {
                this.f63742a = obj;
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                ((io.bidmachine.rendering.internal.m) this.f63742a).b();
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class c implements io.bidmachine.rendering.internal.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f63743a;

            public c(Object obj) {
                this.f63743a = obj;
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                ((io.bidmachine.rendering.internal.m) this.f63743a).b();
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class d implements io.bidmachine.rendering.internal.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f63744a;

            public d(Object obj) {
                this.f63744a = obj;
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                ((io.bidmachine.rendering.internal.m) this.f63744a).b();
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class e extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63745a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f63746b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f63747c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f63748d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Class f63749e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f63750f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ h f63751g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Integer f63752h;

            public static final class a implements io.bidmachine.rendering.internal.t {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f63753a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ h f63754b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Integer f63755c;

                public a(Object obj, h hVar, Integer num) {
                    this.f63753a = obj;
                    this.f63754b = hVar;
                    this.f63755c = num;
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    w9.g gVar = (w9.g) this.f63753a;
                    this.f63754b.h(gVar, false, this.f63755c != null, new C0867f(gVar));
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(h hVar, String str, String str2, Class cls, String str3, jc.c cVar, h hVar2, Integer num) {
                super(2, cVar);
                this.f63746b = hVar;
                this.f63747c = str;
                this.f63748d = str2;
                this.f63749e = cls;
                this.f63750f = str3;
                this.f63751g = hVar2;
                this.f63752h = num;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((e) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new e(this.f63746b, this.f63747c, this.f63748d, this.f63749e, this.f63750f, cVar, this.f63751g, this.f63752h);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f63745a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.f63746b.b(this.f63747c);
                if (objB == null) {
                    this.f63746b.f(this.f63748d, this.f63747c);
                } else if (!this.f63749e.isInstance(objB)) {
                    this.f63746b.g(this.f63748d, this.f63747c, this.f63750f);
                } else if (this.f63749e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.f63751g, this.f63752h));
                }
                return kotlin.m.f77947a;
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$f$f, reason: collision with other inner class name */
        static final class C0867f implements io.bidmachine.rendering.internal.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ w9.g f63756a;

            C0867f(w9.g gVar) {
                this.f63756a = gVar;
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                this.f63756a.setVisibility(false);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class g extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63757a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f63758b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f63759c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f63760d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Class f63761e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f63762f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ boolean f63763g;

            public static final class a implements io.bidmachine.rendering.internal.t {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f63764a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ boolean f63765b;

                public a(Object obj, boolean z10) {
                    this.f63764a = obj;
                    this.f63765b = z10;
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    ((w9.g) this.f63764a).lockVisibility(this.f63765b);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(h hVar, String str, String str2, Class cls, String str3, jc.c cVar, boolean z10) {
                super(2, cVar);
                this.f63758b = hVar;
                this.f63759c = str;
                this.f63760d = str2;
                this.f63761e = cls;
                this.f63762f = str3;
                this.f63763g = z10;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((g) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new g(this.f63758b, this.f63759c, this.f63760d, this.f63761e, this.f63762f, cVar, this.f63763g);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f63757a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.f63758b.b(this.f63759c);
                if (objB == null) {
                    this.f63758b.f(this.f63760d, this.f63759c);
                } else if (!this.f63761e.isInstance(objB)) {
                    this.f63758b.g(this.f63760d, this.f63759c, this.f63762f);
                } else if (this.f63761e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.f63763g));
                }
                return kotlin.m.f77947a;
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$f$h, reason: collision with other inner class name */
        public static final class C0868h extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63766a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f63767b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f63768c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f63769d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Class f63770e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f63771f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Integer f63772g;

            /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$f$h$a */
            public static final class a implements io.bidmachine.rendering.internal.t {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f63773a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Integer f63774b;

                public a(Object obj, Integer num) {
                    this.f63773a = obj;
                    this.f63774b = num;
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.v) this.f63773a).b(this.f63774b);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0868h(h hVar, String str, String str2, Class cls, String str3, jc.c cVar, Integer num) {
                super(2, cVar);
                this.f63767b = hVar;
                this.f63768c = str;
                this.f63769d = str2;
                this.f63770e = cls;
                this.f63771f = str3;
                this.f63772g = num;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((C0868h) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new C0868h(this.f63767b, this.f63768c, this.f63769d, this.f63770e, this.f63771f, cVar, this.f63772g);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f63766a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.f63767b.b(this.f63768c);
                if (objB == null) {
                    this.f63767b.f(this.f63769d, this.f63768c);
                } else if (!this.f63770e.isInstance(objB)) {
                    this.f63767b.g(this.f63769d, this.f63768c, this.f63771f);
                } else if (this.f63770e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.f63772g));
                }
                return kotlin.m.f77947a;
            }
        }

        public static final class i implements io.bidmachine.rendering.internal.s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f63775a;

            i(h hVar) {
                this.f63775a = hVar;
            }

            public void a(boolean z10) {
                io.bidmachine.rendering.internal.controller.w wVarO = this.f63775a.o();
                if (wVarO != null) {
                    wVarO.f();
                }
            }

            @Override // io.bidmachine.rendering.internal.s, io.bidmachine.util.m, io.bidmachine.util.f
            @CallSuper
            public /* bridge */ /* synthetic */ void execute(Object obj) {
                super.execute(obj);
            }

            @Override // io.bidmachine.rendering.internal.s, io.bidmachine.util.m, io.bidmachine.util.f
            public /* bridge */ /* synthetic */ boolean executeSafely(@Nullable Object obj) {
                return super.executeSafely(obj);
            }

            @Override // io.bidmachine.rendering.internal.s, io.bidmachine.util.m
            public /* bridge */ /* synthetic */ void onExecute(Object obj) {
                a(((Boolean) obj).booleanValue());
            }

            @Override // io.bidmachine.rendering.internal.s, io.bidmachine.util.m
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }
        }

        public static final class j extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63776a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f63777b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f63778c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f63779d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Class f63780e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f63781f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ long f63782g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ long f63783h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ float f63784i;

            public static final class a implements io.bidmachine.rendering.internal.t {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f63785a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ long f63786b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ long f63787c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ float f63788e;

                public a(Object obj, long j10, long j11, float f10) {
                    this.f63785a = obj;
                    this.f63786b = j10;
                    this.f63787c = j11;
                    this.f63788e = f10;
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.x) this.f63785a).a(this.f63786b, this.f63787c, this.f63788e);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(h hVar, String str, String str2, Class cls, String str3, jc.c cVar, long j10, long j11, float f10) {
                super(2, cVar);
                this.f63777b = hVar;
                this.f63778c = str;
                this.f63779d = str2;
                this.f63780e = cls;
                this.f63781f = str3;
                this.f63782g = j10;
                this.f63783h = j11;
                this.f63784i = f10;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((j) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new j(this.f63777b, this.f63778c, this.f63779d, this.f63780e, this.f63781f, cVar, this.f63782g, this.f63783h, this.f63784i);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f63776a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.f63777b.b(this.f63778c);
                if (objB == null) {
                    this.f63777b.f(this.f63779d, this.f63778c);
                } else if (!this.f63780e.isInstance(objB)) {
                    this.f63777b.g(this.f63779d, this.f63778c, this.f63781f);
                } else if (this.f63780e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.f63782g, this.f63783h, this.f63784i));
                }
                return kotlin.m.f77947a;
            }
        }

        public static final class k extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63789a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f63790b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f63791c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f63792d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Class f63793e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f63794f;

            public static final class a implements io.bidmachine.rendering.internal.t {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f63795a;

                public a(Object obj) {
                    this.f63795a = obj;
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.a0) this.f63795a).k();
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(h hVar, String str, String str2, Class cls, String str3, jc.c cVar) {
                super(2, cVar);
                this.f63790b = hVar;
                this.f63791c = str;
                this.f63792d = str2;
                this.f63793e = cls;
                this.f63794f = str3;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((k) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new k(this.f63790b, this.f63791c, this.f63792d, this.f63793e, this.f63794f, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f63789a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.f63790b.b(this.f63791c);
                if (objB == null) {
                    this.f63790b.f(this.f63792d, this.f63791c);
                } else if (!this.f63793e.isInstance(objB)) {
                    this.f63790b.g(this.f63792d, this.f63791c, this.f63794f);
                } else if (this.f63793e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB));
                }
                return kotlin.m.f77947a;
            }
        }

        public static final class l extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63796a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f63797b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f63798c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f63799d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Class f63800e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f63801f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ long f63802g;

            public static final class a implements io.bidmachine.rendering.internal.t {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f63803a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ long f63804b;

                public a(Object obj, long j10) {
                    this.f63803a = obj;
                    this.f63804b = j10;
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    ((c0) this.f63803a).a(this.f63804b);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(h hVar, String str, String str2, Class cls, String str3, jc.c cVar, long j10) {
                super(2, cVar);
                this.f63797b = hVar;
                this.f63798c = str;
                this.f63799d = str2;
                this.f63800e = cls;
                this.f63801f = str3;
                this.f63802g = j10;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((l) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new l(this.f63797b, this.f63798c, this.f63799d, this.f63800e, this.f63801f, cVar, this.f63802g);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f63796a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.f63797b.b(this.f63798c);
                if (objB == null) {
                    this.f63797b.f(this.f63799d, this.f63798c);
                } else if (!this.f63800e.isInstance(objB)) {
                    this.f63797b.g(this.f63799d, this.f63798c, this.f63801f);
                } else if (this.f63800e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.f63802g));
                }
                return kotlin.m.f77947a;
            }
        }

        public static final class m extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63805a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f63806b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f63807c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f63808d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Class f63809e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f63810f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ h f63811g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Integer f63812h;

            public static final class a implements io.bidmachine.rendering.internal.t {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f63813a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ h f63814b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Integer f63815c;

                public a(Object obj, h hVar, Integer num) {
                    this.f63813a = obj;
                    this.f63814b = hVar;
                    this.f63815c = num;
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    w9.g gVar = (w9.g) this.f63813a;
                    this.f63814b.h(gVar, true, this.f63815c != null, new n(gVar));
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(h hVar, String str, String str2, Class cls, String str3, jc.c cVar, h hVar2, Integer num) {
                super(2, cVar);
                this.f63806b = hVar;
                this.f63807c = str;
                this.f63808d = str2;
                this.f63809e = cls;
                this.f63810f = str3;
                this.f63811g = hVar2;
                this.f63812h = num;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((m) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new m(this.f63806b, this.f63807c, this.f63808d, this.f63809e, this.f63810f, cVar, this.f63811g, this.f63812h);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f63805a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.f63806b.b(this.f63807c);
                if (objB == null) {
                    this.f63806b.f(this.f63808d, this.f63807c);
                } else if (!this.f63809e.isInstance(objB)) {
                    this.f63806b.g(this.f63808d, this.f63807c, this.f63810f);
                } else if (this.f63809e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.f63811g, this.f63812h));
                }
                return kotlin.m.f77947a;
            }
        }

        static final class n implements io.bidmachine.rendering.internal.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ w9.g f63816a;

            n(w9.g gVar) {
                this.f63816a = gVar;
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                this.f63816a.setVisibility(true);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class o extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63817a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f63818b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f63819c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f63820d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Class f63821e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f63822f;

            public static final class a implements io.bidmachine.rendering.internal.t {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f63823a;

                public a(Object obj) {
                    this.f63823a = obj;
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.f) this.f63823a).m();
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(h hVar, String str, String str2, Class cls, String str3, jc.c cVar) {
                super(2, cVar);
                this.f63818b = hVar;
                this.f63819c = str;
                this.f63820d = str2;
                this.f63821e = cls;
                this.f63822f = str3;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((o) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new o(this.f63818b, this.f63819c, this.f63820d, this.f63821e, this.f63822f, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f63817a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.f63818b.b(this.f63819c);
                if (objB == null) {
                    this.f63818b.f(this.f63820d, this.f63819c);
                } else if (!this.f63821e.isInstance(objB)) {
                    this.f63818b.g(this.f63820d, this.f63819c, this.f63822f);
                } else if (this.f63821e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB));
                }
                return kotlin.m.f77947a;
            }
        }

        public static final class p implements io.bidmachine.rendering.internal.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f63824a;

            public p(Object obj) {
                this.f63824a = obj;
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                ((d0) this.f63824a).e();
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class q implements io.bidmachine.rendering.internal.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f63825a;

            public q(Object obj) {
                this.f63825a = obj;
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                ((d0) this.f63825a).e();
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class r implements io.bidmachine.rendering.internal.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f63826a;

            public r(Object obj) {
                this.f63826a = obj;
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                ((d0) this.f63826a).e();
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class s implements io.bidmachine.rendering.internal.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f63827a;

            public s(Object obj) {
                this.f63827a = obj;
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                ((d0) this.f63827a).e();
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class t extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63828a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f63829b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f63830c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f63831d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Class f63832e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f63833f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ String f63834g;

            public static final class a implements io.bidmachine.rendering.internal.t {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f63835a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ String f63836b;

                public a(Object obj, String str) {
                    this.f63835a = obj;
                    this.f63836b = str;
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    ((e0) this.f63835a).a(this.f63836b);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(h hVar, String str, String str2, Class cls, String str3, jc.c cVar, String str4) {
                super(2, cVar);
                this.f63829b = hVar;
                this.f63830c = str;
                this.f63831d = str2;
                this.f63832e = cls;
                this.f63833f = str3;
                this.f63834g = str4;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((t) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new t(this.f63829b, this.f63830c, this.f63831d, this.f63832e, this.f63833f, cVar, this.f63834g);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f63828a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.f63829b.b(this.f63830c);
                if (objB == null) {
                    this.f63829b.f(this.f63831d, this.f63830c);
                } else if (!this.f63832e.isInstance(objB)) {
                    this.f63829b.g(this.f63831d, this.f63830c, this.f63833f);
                } else if (this.f63832e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.f63834g));
                }
                return kotlin.m.f77947a;
            }
        }

        public static final class u extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63837a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f63838b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f63839c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f63840d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Class f63841e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f63842f;

            public static final class a implements io.bidmachine.rendering.internal.t {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f63843a;

                public a(Object obj) {
                    this.f63843a = obj;
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    ((w9.g) this.f63843a).unlockVisibility();
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public u(h hVar, String str, String str2, Class cls, String str3, jc.c cVar) {
                super(2, cVar);
                this.f63838b = hVar;
                this.f63839c = str;
                this.f63840d = str2;
                this.f63841e = cls;
                this.f63842f = str3;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((u) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new u(this.f63838b, this.f63839c, this.f63840d, this.f63841e, this.f63842f, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f63837a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.f63838b.b(this.f63839c);
                if (objB == null) {
                    this.f63838b.f(this.f63840d, this.f63839c);
                } else if (!this.f63841e.isInstance(objB)) {
                    this.f63838b.g(this.f63840d, this.f63839c, this.f63842f);
                } else if (this.f63841e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB));
                }
                return kotlin.m.f77947a;
            }
        }

        public static final class v extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63844a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f63845b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f63846c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f63847d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Class f63848e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f63849f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Integer f63850g;

            public static final class a implements io.bidmachine.rendering.internal.t {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f63851a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Integer f63852b;

                public a(Object obj, Integer num) {
                    this.f63851a = obj;
                    this.f63852b = num;
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.v) this.f63851a).a(this.f63852b);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public v(h hVar, String str, String str2, Class cls, String str3, jc.c cVar, Integer num) {
                super(2, cVar);
                this.f63845b = hVar;
                this.f63846c = str;
                this.f63847d = str2;
                this.f63848e = cls;
                this.f63849f = str3;
                this.f63850g = num;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((v) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new v(this.f63845b, this.f63846c, this.f63847d, this.f63848e, this.f63849f, cVar, this.f63850g);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f63844a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.f63845b.b(this.f63846c);
                if (objB == null) {
                    this.f63845b.f(this.f63847d, this.f63846c);
                } else if (!this.f63848e.isInstance(objB)) {
                    this.f63845b.g(this.f63847d, this.f63846c, this.f63849f);
                } else if (this.f63848e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.f63850g));
                }
                return kotlin.m.f77947a;
            }
        }

        public f(h hVar, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f63740b = hVar;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            this.f63739a = applicationContext;
        }

        private final void h(String str) {
            io.bidmachine.rendering.internal.controller.w wVarO = this.f63740b.o();
            if (wVarO != null) {
                wVarO.d();
            }
            UrlHandler.openUrl(this.f63739a, str, new i(this.f63740b));
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String targetElementName, Integer num) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.f63740b;
            BuildersKt__Builders_commonKt.launch$default(hVar.k(hVar), hVar.j(hVar).b(), null, new e(hVar, targetElementName, "hide", w9.g.class, "VisibilityChanger", null, hVar, num), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void b(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            h(url);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void c(String targetElementName, Integer num) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.f63740b;
            BuildersKt__Builders_commonKt.launch$default(hVar.k(hVar), hVar.j(hVar).b(), null, new C0868h(hVar, targetElementName, CampaignEx.JSON_NATIVE_VIDEO_MUTE, io.bidmachine.rendering.internal.v.class, "Mutable", null, num), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void d(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            io.bidmachine.rendering.internal.controller.w wVarO = this.f63740b.o();
            if (wVarO != null) {
                wVarO.g();
            }
            h(url);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void e() {
            h hVar = this.f63740b;
            for (io.bidmachine.rendering.internal.f fVar : hVar.k()) {
                if (d0.class.isInstance(fVar)) {
                    UiUtils.onUiThread(new p(fVar));
                }
            }
            for (io.bidmachine.rendering.internal.f fVar2 : hVar.l()) {
                if (d0.class.isInstance(fVar2)) {
                    UiUtils.onUiThread(new q(fVar2));
                }
            }
            for (io.bidmachine.rendering.internal.u uVar : hVar.n()) {
                if (d0.class.isInstance(uVar)) {
                    UiUtils.onUiThread(new r(uVar));
                }
            }
            f0 f0VarM = hVar.m();
            if (d0.class.isInstance(f0VarM)) {
                UiUtils.onUiThread(new s(f0VarM));
            }
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void f(String targetElementName) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.f63740b;
            BuildersKt__Builders_commonKt.launch$default(hVar.k(hVar), hVar.j(hVar).b(), null, new o(hVar, targetElementName, "simulateClick", io.bidmachine.rendering.internal.f.class, "AdElement", null), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void g(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            new NetworkRequest.a(url, NetworkRequest.Method.Get).setUserAgent(Rendering.getUserAgent()).send();
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void b() {
            h hVar = this.f63740b;
            for (io.bidmachine.rendering.internal.f fVar : hVar.k()) {
                if (io.bidmachine.rendering.internal.m.class.isInstance(fVar)) {
                    UiUtils.onUiThread(new a(fVar));
                }
            }
            for (io.bidmachine.rendering.internal.f fVar2 : hVar.l()) {
                if (io.bidmachine.rendering.internal.m.class.isInstance(fVar2)) {
                    UiUtils.onUiThread(new b(fVar2));
                }
            }
            for (io.bidmachine.rendering.internal.u uVar : hVar.n()) {
                if (io.bidmachine.rendering.internal.m.class.isInstance(uVar)) {
                    UiUtils.onUiThread(new c(uVar));
                }
            }
            f0 f0VarM = hVar.m();
            if (io.bidmachine.rendering.internal.m.class.isInstance(f0VarM)) {
                UiUtils.onUiThread(new d(f0VarM));
            }
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String targetElementName, long j10, long j11, float f10) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.f63740b;
            BuildersKt__Builders_commonKt.launch$default(hVar.k(hVar), hVar.j(hVar).b(), null, new j(hVar, targetElementName, "progress", io.bidmachine.rendering.internal.x.class, "Progress", null, j10, j11, f10), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void c(String targetElementName) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.f63740b;
            BuildersKt__Builders_commonKt.launch$default(hVar.k(hVar), hVar.j(hVar).b(), null, new k(hVar, targetElementName, "repeat", io.bidmachine.rendering.internal.a0.class, "Repeatable", null), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void d(String targetElementName, Integer num) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.f63740b;
            BuildersKt__Builders_commonKt.launch$default(hVar.k(hVar), hVar.j(hVar).b(), null, new v(hVar, targetElementName, CampaignEx.JSON_NATIVE_VIDEO_UNMUTE, io.bidmachine.rendering.internal.v.class, "Mutable", null, num), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String targetElementName, long j10) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.f63740b;
            BuildersKt__Builders_commonKt.launch$default(hVar.k(hVar), hVar.j(hVar).b(), null, new l(hVar, targetElementName, "schedule", c0.class, AppEventsConstants.EVENT_NAME_SCHEDULE, null, j10), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void c() {
            io.bidmachine.rendering.internal.controller.w wVarO = this.f63740b.o();
            if (wVarO != null) {
                wVarO.c();
            }
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String targetElementName, String str) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.f63740b;
            BuildersKt__Builders_commonKt.launch$default(hVar.k(hVar), hVar.j(hVar).b(), null, new t(hVar, targetElementName, "start", e0.class, "Startable", null, str), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String targetElementName, boolean z10) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.f63740b;
            BuildersKt__Builders_commonKt.launch$default(hVar.k(hVar), hVar.j(hVar).b(), null, new g(hVar, targetElementName, "lockVisibility", w9.g.class, "VisibilityChanger", null, z10), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(PrivacySheetParams privacySheetParams) {
            Intrinsics.checkNotNullParameter(privacySheetParams, "privacySheetParams");
            io.bidmachine.rendering.internal.controller.w wVarO = this.f63740b.o();
            if (wVarO != null) {
                wVarO.a(privacySheetParams);
            }
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String stateGroups) {
            Intrinsics.checkNotNullParameter(stateGroups, "stateGroups");
            this.f63740b.q().a(stateGroups);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a() {
            io.bidmachine.rendering.internal.controller.w wVarO = this.f63740b.o();
            if (wVarO != null) {
                wVarO.a();
            }
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void e(String targetElementName) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.f63740b;
            BuildersKt__Builders_commonKt.launch$default(hVar.k(hVar), hVar.j(hVar).b(), null, new u(hVar, targetElementName, "unlockVisibility", w9.g.class, "VisibilityChanger", null), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void b(String targetElementName, Integer num) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.f63740b;
            BuildersKt__Builders_commonKt.launch$default(hVar.k(hVar), hVar.j(hVar).b(), null, new m(hVar, targetElementName, "show", w9.g.class, "VisibilityChanger", null, hVar, num), 2, null);
        }
    }

    private final class g extends f0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f63853c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(h hVar, io.bidmachine.rendering.internal.event.b eventCallback) {
            super(eventCallback);
            Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
            this.f63853c = hVar;
        }

        @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.v
        public void a(Integer num) {
            p().a(num);
        }

        @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.v
        public void b(Integer num) {
            p().b(num);
        }

        @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.d0
        public void e() {
            io.bidmachine.rendering.internal.controller.w wVarO = this.f63853c.o();
            if (wVarO != null) {
                wVarO.e();
            }
        }

        @Override // io.bidmachine.rendering.internal.f0
        public String q() {
            return p().f();
        }

        @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.m
        public void b() {
            io.bidmachine.rendering.internal.controller.w wVarO = this.f63853c.o();
            if (wVarO != null) {
                wVarO.b();
            }
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$h, reason: collision with other inner class name */
    static final class C0869h extends Lambda implements oc.a {
        C0869h() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f9.b invoke() {
            Context applicationContext = h.this.f63721f;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return new f9.b(applicationContext, h.this.p());
        }
    }

    static final class i extends Lambda implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdPhaseParams f63856b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(AdPhaseParams adPhaseParams) {
            super(0);
            this.f63856b = adPhaseParams;
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.rendering.internal.k invoke() {
            Object obj = h.this.f63716a;
            Context applicationContext = h.this.f63721f;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return new io.bidmachine.rendering.internal.k(obj, applicationContext, h.this.p(), this.f63856b);
        }
    }

    static final class j extends Lambda implements oc.a {
        j() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            ViewGroup viewGroupC = h.this.f().c();
            if (viewGroupC != null) {
                return Integer.valueOf(viewGroupC.getId());
            }
            return null;
        }
    }

    static final class k extends Lambda implements oc.a {
        k() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g invoke() {
            h hVar = h.this;
            return new g(hVar, hVar.a("system"));
        }
    }

    static final class l extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63859a;

        l(jc.c cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((l) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return h.this.new l(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f63859a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (h.this.r()) {
                h.this.s();
                h.this.t();
            }
            return kotlin.m.f77947a;
        }
    }

    public static final class m implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63861a;

        public m(Object obj) {
            this.f63861a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((io.bidmachine.rendering.internal.f) this.f63861a).o();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class n implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63862a;

        public n(Object obj) {
            this.f63862a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((io.bidmachine.rendering.internal.f) this.f63862a).o();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class o implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63863a;

        public o(Object obj) {
            this.f63863a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((io.bidmachine.rendering.internal.f) this.f63863a).o();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class p implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63864a;

        public p(Object obj) {
            this.f63864a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((io.bidmachine.rendering.internal.f) this.f63864a).o();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class q implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63865a;

        public q(Object obj) {
            this.f63865a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((c0) this.f63865a).pause();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class r implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63866a;

        public r(Object obj) {
            this.f63866a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((c0) this.f63866a).pause();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class s implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63867a;

        public s(Object obj) {
            this.f63867a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((c0) this.f63867a).pause();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class t implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63868a;

        public t(Object obj) {
            this.f63868a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((c0) this.f63868a).pause();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class u implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63869a;

        public u(Object obj) {
            this.f63869a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((c0) this.f63869a).l();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class v implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63870a;

        public v(Object obj) {
            this.f63870a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((c0) this.f63870a).l();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class w implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63871a;

        public w(Object obj) {
            this.f63871a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((c0) this.f63871a).l();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class x implements io.bidmachine.rendering.internal.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63872a;

        public x(Object obj) {
            this.f63872a = obj;
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public final void onRun() {
            ((c0) this.f63872a).l();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    static final class y extends Lambda implements oc.a {

        static final class a extends Lambda implements oc.a {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final a f63874l = new a();

            a() {
                super(0);
            }

            @Override // oc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MediaFileCacheManager invoke() {
                oc.a mediaFileCacheManagerProvider = Rendering.getMediaFileCacheManagerProvider();
                if (mediaFileCacheManagerProvider != null) {
                    return (MediaFileCacheManager) mediaFileCacheManagerProvider.invoke();
                }
                return null;
            }
        }

        y() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.rendering.internal.repository.a invoke() {
            a aVar = a.f63874l;
            h hVar = h.this;
            kotlinx.coroutines.s sVarK = hVar.k(hVar);
            h hVar2 = h.this;
            return new io.bidmachine.rendering.internal.repository.a(aVar, sVarK, hVar2.j(hVar2));
        }
    }

    static final class z extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdPhaseParams f63875a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(AdPhaseParams adPhaseParams) {
            super(0);
            this.f63875a = adPhaseParams;
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final r9.a invoke() {
            return new r9.a(this.f63875a.getStateGroups());
        }
    }

    public h(Context context, AdPhaseParams adPhaseParams, Object assetsHolder, w9.d tag, io.bidmachine.rendering.internal.state.c adState, io.bidmachine.rendering.internal.controller.v adPhaseControllerListener, io.bidmachine.rendering.internal.animation.b adAnimationController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adPhaseParams, "adPhaseParams");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(adState, "adState");
        Intrinsics.checkNotNullParameter(adPhaseControllerListener, "adPhaseControllerListener");
        Intrinsics.checkNotNullParameter(adAnimationController, "adAnimationController");
        this.f63716a = assetsHolder;
        this.f63717b = tag;
        this.f63718c = adState;
        this.f63719d = adPhaseControllerListener;
        this.f63720e = adAnimationController;
        this.f63721f = context.getApplicationContext();
        this.f63722g = kotlin.g.lazy(new y());
        this.f63723h = kotlin.g.lazy(new i(adPhaseParams));
        this.f63725j = new f(this, context);
        this.f63726k = new c();
        this.f63727l = kotlin.g.lazy(new z(adPhaseParams));
        this.f63728m = kotlin.g.lazy(new k());
        this.f63729n = new CoroutineTaskManager(k(this).getCoroutineContext().plus(j(this).c()));
        this.f63730o = new ConcurrentHashMap();
        this.f63731p = new CopyOnWriteArrayList();
        this.f63732q = new CopyOnWriteArrayList();
        this.f63733r = new CopyOnWriteArrayList();
        this.f63734s = kotlin.g.lazy(new C0869h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f0 m() {
        return (f0) this.f63728m.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.bidmachine.rendering.a p() {
        return (io.bidmachine.rendering.a) this.f63722g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final r9.b q() {
        return (r9.b) this.f63727l.getValue();
    }

    public final void h() {
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Cancel loading AdElements", new Object[0]);
        Iterator it = this.f63730o.entrySet().iterator();
        while (it.hasNext()) {
            this.f63729n.cancel((Runnable) ((Map.Entry) it.next()).getValue());
        }
        this.f63730o.clear();
    }

    public final void i() {
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Destroy AdPhase", new Object[0]);
        this.f63720e.a(f());
        final io.bidmachine.rendering.internal.k kVarF = f();
        UiUtils.onUiThread(new io.bidmachine.rendering.internal.t() { // from class: io.bidmachine.rendering.internal.controller.a0
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                kVarF.a();
            }
        });
    }

    public final f9.b j() {
        return (f9.b) this.f63734s.getValue();
    }

    public final List k() {
        return this.f63731p;
    }

    public final List l() {
        return this.f63732q;
    }

    public final List n() {
        return this.f63733r;
    }

    public io.bidmachine.rendering.internal.controller.w o() {
        return this.f63724i;
    }

    @Override // io.bidmachine.rendering.internal.controller.u
    public void onShown() {
        if (this.f63718c.i()) {
            io.bidmachine.rendering.internal.n.b(this.f63717b, "AdPhase - onShown", new Object[0]);
            b(this.f63731p, true);
            b(this.f63732q, true);
            m().p().m();
        }
    }

    public final boolean r() {
        List<AdElementParams> adsList = f().b().getAdsList();
        if (adsList.isEmpty()) {
            a(new Error("AdPhase does not contain any ads part"));
            return false;
        }
        if (b()) {
            u();
            return false;
        }
        if (!this.f63718c.c()) {
            return false;
        }
        this.f63731p.addAll(a(adsList, new a()));
        if (!this.f63731p.isEmpty()) {
            return true;
        }
        a(new Error("No supported ads found for the given parameters"));
        return false;
    }

    public final void s() {
        this.f63732q.addAll(a(f().b().getControlsList(), new e()));
    }

    public final void t() {
        List<v9.w> methodParamsList = f().b().getMethodParamsList();
        List list = this.f63733r;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(methodParamsList, 10));
        for (v9.w wVar : methodParamsList) {
            arrayList.add(new io.bidmachine.rendering.internal.u(wVar, a(wVar.getName())));
        }
        list.addAll(arrayList);
    }

    public String toString() {
        String string = this.f63717b.toString();
        Intrinsics.checkNotNullExpressionValue(string, "tag.toString()");
        return string;
    }

    public final void u() {
        if (this.f63718c.a(true)) {
            this.f63719d.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.bidmachine.rendering.internal.g j(h hVar) {
        return hVar.f63718c.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlinx.coroutines.s k(h hVar) {
        return hVar.f63718c.o();
    }

    @Override // io.bidmachine.rendering.internal.controller.u
    public void c() {
        io.bidmachine.rendering.internal.n.b(this.f63717b, "AdPhase - load", new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(k(this), j(this).c(), null, new l(null), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.controller.u
    public void d() {
        io.bidmachine.rendering.internal.n.b(this.f63717b, "AdPhase - performShow", new Object[0]);
        for (io.bidmachine.rendering.internal.f fVar : k()) {
            if (c0.class.isInstance(fVar)) {
                UiUtils.onUiThread(new u(fVar));
            }
        }
        for (io.bidmachine.rendering.internal.f fVar2 : l()) {
            if (c0.class.isInstance(fVar2)) {
                UiUtils.onUiThread(new v(fVar2));
            }
        }
        for (io.bidmachine.rendering.internal.u uVar : n()) {
            if (c0.class.isInstance(uVar)) {
                UiUtils.onUiThread(new w(uVar));
            }
        }
        f0 f0VarM = m();
        if (c0.class.isInstance(f0VarM)) {
            UiUtils.onUiThread(new x(f0VarM));
        }
        if (this.f63718c.m()) {
            b(this.f63731p, false);
            b(this.f63732q, false);
        }
        this.f63718c.l();
    }

    @Override // io.bidmachine.rendering.internal.controller.u
    public void e() {
        io.bidmachine.rendering.internal.n.b(this.f63717b, "AdPhase - onCollapsed", new Object[0]);
        m().p().h();
        for (io.bidmachine.rendering.internal.f fVar : k()) {
            if (io.bidmachine.rendering.internal.f.class.isInstance(fVar)) {
                UiUtils.onUiThread(new m(fVar));
            }
        }
        for (io.bidmachine.rendering.internal.f fVar2 : l()) {
            if (io.bidmachine.rendering.internal.f.class.isInstance(fVar2)) {
                UiUtils.onUiThread(new n(fVar2));
            }
        }
        for (io.bidmachine.rendering.internal.u uVar : n()) {
            if (io.bidmachine.rendering.internal.f.class.isInstance(uVar)) {
                UiUtils.onUiThread(new o(uVar));
            }
        }
        f0 f0VarM = m();
        if (io.bidmachine.rendering.internal.f.class.isInstance(f0VarM)) {
            UiUtils.onUiThread(new p(f0VarM));
        }
    }

    @Override // io.bidmachine.rendering.internal.controller.u
    public io.bidmachine.rendering.internal.k f() {
        return (io.bidmachine.rendering.internal.k) this.f63723h.getValue();
    }

    @Override // io.bidmachine.rendering.internal.controller.u
    public void g() {
        io.bidmachine.rendering.internal.n.b(this.f63717b, "AdPhase - onExpanded", new Object[0]);
        m().p().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(String str, String str2) {
        io.bidmachine.rendering.internal.n.a(this.f63717b, "EventTask - " + str + ", target object (" + str2 + ") not found", new Object[0]);
    }

    private final io.bidmachine.rendering.internal.detector.brokencreative.a c(AdElementParams adElementParams) {
        v9.i brokenCreativeDetectorParams = adElementParams.getBrokenCreativeDetectorParams();
        if (brokenCreativeDetectorParams != null) {
            return new io.bidmachine.rendering.internal.detector.brokencreative.a(f().b().getSequence(), adElementParams.getName(), brokenCreativeDetectorParams, this.f63726k);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(String str, String str2, String str3) {
        io.bidmachine.rendering.internal.n.a(this.f63717b, "EventTask - " + str + ", target object (" + str2 + ") not " + str3, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(io.bidmachine.rendering.internal.f item) {
        Intrinsics.checkNotNullParameter(item, "$item");
        item.d();
    }

    @Override // io.bidmachine.rendering.internal.controller.u
    public boolean b() {
        return this.f63718c.b();
    }

    private final class a extends b {
        public a() {
            super();
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, f9.c
        public void a(f9.a adForm) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            super.a(adForm);
            h.this.f().a(adForm);
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, f9.c
        public void b(f9.a adForm) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            super.b(adForm);
            if (h.a(h.this, adForm, false, 2, (Object) null)) {
                if (h.this.f63730o.isEmpty()) {
                    h.this.u();
                }
            } else {
                c(adForm, new Error("Failed to setup ad element (" + adForm + ')'));
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, f9.c
        public void c(f9.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            super.c(adForm, error);
            h.this.a(error);
            h.this.f().a(adForm);
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, f9.c
        public void b(f9.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            super.b(adForm, error);
            h.this.a(error);
            h.this.f().a(adForm);
        }
    }

    private final class e extends b {
        public e() {
            super();
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, f9.c
        public void b(f9.a adForm) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            super.b(adForm);
            if (!h.this.a(adForm, true)) {
                c(adForm, new Error("Failed to setup ad element (" + adForm + ')'));
            }
            if (h.this.f63730o.isEmpty()) {
                h.this.u();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, f9.c
        public void c(f9.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            super.c(adForm, error);
            h hVar = h.this;
            hVar.a((io.bidmachine.rendering.internal.f) adForm, hVar.l());
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, f9.c
        public void b(f9.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            super.b(adForm, error);
            h hVar = h.this;
            hVar.a((io.bidmachine.rendering.internal.f) adForm, hVar.l());
        }
    }

    public final void b(final io.bidmachine.rendering.internal.f item, boolean z10) {
        Intrinsics.checkNotNullParameter(item, "item");
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Show AdElement - " + item.h().getName() + ", animated: " + z10, new Object[0]);
        io.bidmachine.rendering.internal.t tVar = new io.bidmachine.rendering.internal.t() { // from class: io.bidmachine.rendering.internal.controller.z
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                h.i(item);
            }
        };
        if (z10) {
            io.bidmachine.rendering.internal.animation.b.a(this.f63720e, item, AnimationEventType.Appear, false, tVar, null, 20, null);
        } else {
            tVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(w9.g gVar, boolean z10, boolean z11, Runnable runnable) {
        if ((gVar instanceof io.bidmachine.rendering.internal.f) && this.f63718c.d() && !this.f63718c.h()) {
            this.f63720e.b((io.bidmachine.rendering.internal.f) gVar, z10 ? AnimationEventType.Appear : AnimationEventType.Disappear, z11, z10 ? runnable : null, z10 ? null : runnable);
        } else {
            runnable.run();
        }
    }

    @Override // io.bidmachine.rendering.internal.controller.u
    public void a(io.bidmachine.rendering.internal.controller.w wVar) {
        this.f63724i = wVar;
    }

    @Override // io.bidmachine.rendering.internal.controller.u
    public boolean a(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return f().a(container, this.f63731p, this.f63732q);
    }

    public final void b(List items, boolean z10) {
        Intrinsics.checkNotNullParameter(items, "items");
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Show AdElements, animated: " + z10, new Object[0]);
        Iterator it = items.iterator();
        while (it.hasNext()) {
            b((io.bidmachine.rendering.internal.f) it.next(), z10);
        }
    }

    @Override // io.bidmachine.rendering.internal.controller.u
    public void a(boolean z10) {
        io.bidmachine.rendering.internal.n.b(this.f63717b, "AdPhase - performHide, isFinishing: " + z10, new Object[0]);
        for (io.bidmachine.rendering.internal.f fVar : k()) {
            if (c0.class.isInstance(fVar)) {
                UiUtils.onUiThread(new q(fVar));
            }
        }
        for (io.bidmachine.rendering.internal.f fVar2 : l()) {
            if (c0.class.isInstance(fVar2)) {
                UiUtils.onUiThread(new r(fVar2));
            }
        }
        for (io.bidmachine.rendering.internal.u uVar : n()) {
            if (c0.class.isInstance(uVar)) {
                UiUtils.onUiThread(new s(uVar));
            }
        }
        f0 f0VarM = m();
        if (c0.class.isInstance(f0VarM)) {
            UiUtils.onUiThread(new t(f0VarM));
        }
        a(this.f63731p, z10);
        a(this.f63732q, z10);
    }

    public final void b(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Destroy TargetObjects", new Object[0]);
        Iterator it = items.iterator();
        while (it.hasNext()) {
            a((f0) it.next(), items);
        }
        items.clear();
    }

    public final Object b(String name) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(name, "name");
        if (kotlin.text.j.isBlank(name)) {
            return null;
        }
        Iterator it = this.f63731p.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.text.j.equals(((io.bidmachine.rendering.internal.f) next).h().getName(), name, true)) {
                break;
            }
        }
        Object next3 = (io.bidmachine.rendering.internal.f) next;
        if (next3 == null) {
            Iterator it2 = this.f63732q.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                if (kotlin.text.j.equals(((io.bidmachine.rendering.internal.f) next2).h().getName(), name, true)) {
                    break;
                }
            }
            next3 = (io.bidmachine.rendering.internal.f) next2;
            if (next3 == null) {
                Iterator it3 = this.f63733r.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                    if (kotlin.text.j.equals(((io.bidmachine.rendering.internal.u) next3).r().getName(), name, true)) {
                        break;
                    }
                }
            }
        }
        if (next3 != null) {
            return next3;
        }
        if (Intrinsics.areEqual(m().q(), name)) {
            return m();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(BrokenCreativeEvent brokenCreativeEvent) {
        io.bidmachine.rendering.internal.controller.w wVarO;
        if (this.f63718c.h() || (wVarO = o()) == null) {
            return;
        }
        wVarO.a(brokenCreativeEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(io.bidmachine.rendering.internal.f item) {
        Intrinsics.checkNotNullParameter(item, "$item");
        item.f();
    }

    @Override // io.bidmachine.rendering.internal.controller.u
    public void a() {
        io.bidmachine.rendering.internal.n.b(this.f63717b, "AdPhase - destroy", new Object[0]);
        h();
        a(this.f63731p);
        a(this.f63732q);
        i();
        b(this.f63733r);
        a(this, m(), (List) null, 2, (Object) null);
        a((io.bidmachine.rendering.internal.controller.w) null);
        this.f63718c.a();
    }

    public final io.bidmachine.rendering.internal.event.b a(String sourceName) {
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        return new io.bidmachine.rendering.internal.event.c(sourceName, new r9.c(q()), new io.bidmachine.rendering.internal.animation.e(this.f63720e, new j()), new io.bidmachine.rendering.internal.event.a(this.f63725j, sourceName), k(this), j(this), f().b().getEventTypeMap(sourceName));
    }

    public final f9.a a(AdElementParams elementParams, f9.c adFormListener) {
        Intrinsics.checkNotNullParameter(elementParams, "elementParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Create AdElement - " + elementParams.getName(), new Object[0]);
        return j().a(this.f63716a, elementParams, adFormListener, a(elementParams.getName()), c(elementParams));
    }

    public final void a(f9.a adForm, f9.c adFormListener) {
        Intrinsics.checkNotNullParameter(adForm, "adForm");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Load AdElement - " + adForm.h().getName(), new Object[0]);
        io.bidmachine.rendering.internal.controller.t tVar = new io.bidmachine.rendering.internal.controller.t(adForm);
        this.f63730o.put(adForm, tVar);
        try {
            this.f63729n.execute(tVar);
        } catch (Throwable th) {
            adFormListener.c(adForm, Error.f64553b.create(th));
        }
    }

    public static /* synthetic */ boolean a(h hVar, f9.a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return hVar.a(aVar, z10);
    }

    public final boolean a(f9.a item, boolean z10) {
        Intrinsics.checkNotNullParameter(item, "item");
        boolean zD = item.D();
        if (zD) {
            this.f63720e.a(item, z10, AnimationEventType.Appear);
        }
        return zD;
    }

    public final void a(final io.bidmachine.rendering.internal.f item, boolean z10) {
        Intrinsics.checkNotNullParameter(item, "item");
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Hide AdElement - " + item.h().getName() + ", animated: " + z10, new Object[0]);
        io.bidmachine.rendering.internal.t tVar = new io.bidmachine.rendering.internal.t() { // from class: io.bidmachine.rendering.internal.controller.b0
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                h.d(item);
            }
        };
        if (z10) {
            io.bidmachine.rendering.internal.animation.b.a(this.f63720e, item, AnimationEventType.Disappear, false, null, tVar, 12, null);
        } else {
            tVar.run();
        }
    }

    public final void a(List items, boolean z10) {
        Intrinsics.checkNotNullParameter(items, "items");
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Hide AdElements, animated: " + z10, new Object[0]);
        Iterator it = items.iterator();
        while (it.hasNext()) {
            a((io.bidmachine.rendering.internal.f) it.next(), z10);
        }
    }

    public final void a(final io.bidmachine.rendering.internal.f item, List list) {
        Intrinsics.checkNotNullParameter(item, "item");
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Destroy AdElement - " + item.h().getName(), new Object[0]);
        this.f63720e.a(item);
        if (list != null) {
            list.remove(item);
        }
        UiUtils.onUiThread(new io.bidmachine.rendering.internal.t() { // from class: io.bidmachine.rendering.internal.controller.y
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                item.a();
            }
        });
    }

    public final void a(List item) {
        Intrinsics.checkNotNullParameter(item, "item");
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Destroy AdElements", new Object[0]);
        Iterator it = item.iterator();
        while (it.hasNext()) {
            a((io.bidmachine.rendering.internal.f) it.next(), item);
        }
        item.clear();
    }

    public static /* synthetic */ void a(h hVar, f0 f0Var, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        hVar.a(f0Var, list);
    }

    public final void a(final f0 item, List list) {
        Intrinsics.checkNotNullParameter(item, "item");
        io.bidmachine.rendering.internal.n.b(this.f63717b, "Destroy TargetObject - " + item.q(), new Object[0]);
        if (list != null) {
            TypeIntrinsics.asMutableCollection(list).remove(item);
        }
        UiUtils.onUiThread(new io.bidmachine.rendering.internal.t() { // from class: io.bidmachine.rendering.internal.controller.x
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                item.a();
            }
        });
    }

    public final void a(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.f63718c.a(false)) {
            this.f63719d.a(this, error);
        }
    }

    public final List a(List elementsParams, f9.c adFormListener) {
        Intrinsics.checkNotNullParameter(elementsParams, "elementsParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(elementsParams, 10));
        Iterator it = elementsParams.iterator();
        while (it.hasNext()) {
            arrayList.add(a((AdElementParams) it.next(), adFormListener));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a((f9.a) it2.next(), adFormListener);
        }
        return arrayList;
    }
}
