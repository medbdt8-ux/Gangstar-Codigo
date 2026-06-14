package com.ironsource;

import android.content.Context;
import com.ironsource.C3707sb;
import com.ironsource.C9;
import com.ironsource.D0;
import com.ironsource.I8;
import com.ironsource.Ib;
import com.ironsource.K7;
import com.ironsource.Ld;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayConfiguration;
import com.unity3d.mediation.LevelPlayInitError;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.unity3d.mediation.segment.LevelPlaySegment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.sb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3707sb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3707sb f38939a = new C3707sb();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final C3724tb f38940b = new C3724tb();

    /* JADX INFO: renamed from: com.ironsource.sb$a */
    public static final class a implements InterfaceC3556je {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LevelPlayInitRequest f38941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f38942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3531i5 f38943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LevelPlayInitListener f38944d;

        a(LevelPlayInitRequest levelPlayInitRequest, Context context, C3531i5 c3531i5, LevelPlayInitListener levelPlayInitListener) {
            this.f38941a = levelPlayInitRequest;
            this.f38942b = context;
            this.f38943c = c3531i5;
            this.f38944d = levelPlayInitListener;
        }

        @Override // com.ironsource.InterfaceC3556je
        public void a(@NotNull final C3455de sdkConfig) {
            Intrinsics.checkNotNullParameter(sdkConfig, "sdkConfig");
            C3724tb c3724tb = C3707sb.f38940b;
            final LevelPlayInitRequest levelPlayInitRequest = this.f38941a;
            final Context context = this.f38942b;
            final C3531i5 c3531i5 = this.f38943c;
            final LevelPlayInitListener levelPlayInitListener = this.f38944d;
            c3724tb.a(new Runnable() { // from class: com.ironsource.rl
                @Override // java.lang.Runnable
                public final void run() {
                    C3707sb.a.a(levelPlayInitRequest, sdkConfig, context, c3531i5, levelPlayInitListener);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(LevelPlayInitRequest initRequest, C3455de sdkConfig, Context context, C3531i5 initDuration, LevelPlayInitListener levelPlayInitListener) {
            Intrinsics.checkNotNullParameter(initRequest, "$initRequest");
            Intrinsics.checkNotNullParameter(sdkConfig, "$sdkConfig");
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(initDuration, "$initDuration");
            C3707sb.f38939a.a(initRequest, sdkConfig, context, initDuration, levelPlayInitListener);
        }

        @Override // com.ironsource.InterfaceC3556je
        public void a(@NotNull final C3489fe error) {
            Intrinsics.checkNotNullParameter(error, "error");
            C3724tb c3724tb = C3707sb.f38940b;
            final LevelPlayInitListener levelPlayInitListener = this.f38944d;
            final C3531i5 c3531i5 = this.f38943c;
            c3724tb.a(new Runnable() { // from class: com.ironsource.sl
                @Override // java.lang.Runnable
                public final void run() {
                    C3707sb.a.a(levelPlayInitListener, c3531i5, error);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(LevelPlayInitListener levelPlayInitListener, C3531i5 initDuration, C3489fe error) {
            Intrinsics.checkNotNullParameter(initDuration, "$initDuration");
            Intrinsics.checkNotNullParameter(error, "$error");
            C3707sb.f38939a.a(levelPlayInitListener, initDuration, error);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sb$b */
    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Xa f38945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3531i5 f38946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f38947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LevelPlayInitListener f38948d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Xa xa2, C3531i5 c3531i5, long j10, LevelPlayInitListener levelPlayInitListener) {
            super(0);
            this.f38945a = xa2;
            this.f38946b = c3531i5;
            this.f38947c = j10;
            this.f38948d = levelPlayInitListener;
        }

        public final void a() {
            C3707sb.f38939a.a(this.f38945a, this.f38946b, this.f38947c, this.f38948d);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sb$c */
    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f38949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<String> f38950b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, List<String> list) {
            super(0);
            this.f38949a = str;
            this.f38950b = list;
        }

        public final void a() {
            com.ironsource.mediationsdk.r.m().a(this.f38949a, this.f38950b);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    private C3707sb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Context context, LevelPlayInitRequest initRequest, LevelPlayInitListener levelPlayInitListener) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(initRequest, "$initRequest");
        f38939a.c(context, initRequest, levelPlayInitListener);
    }

    private final void c(Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener) {
        IronLog.API.info("LevelPlay.init() appkey: " + levelPlayInitRequest.getAppKey() + ", userId: " + levelPlayInitRequest.getUserId() + ", legacyAdFormats: " + levelPlayInitRequest.getLegacyAdFormats() + ", context: " + context.getClass().getSimpleName());
        C3531i5 c3531i5 = new C3531i5();
        C3724tb c3724tb = f38940b;
        LevelPlay.AdFormat[] adFormatArr = (LevelPlay.AdFormat[]) levelPlayInitRequest.getLegacyAdFormats().toArray(new LevelPlay.AdFormat[0]);
        C3710se.f39444a.a(context, new C3590le(levelPlayInitRequest.getAppKey(), levelPlayInitRequest.getUserId(), kotlin.collections.n.toMutableList(c3724tb.a((LevelPlay.AdFormat[]) Arrays.copyOf(adFormatArr, adFormatArr.length)))), new a(levelPlayInitRequest, context, c3531i5, levelPlayInitListener));
    }

    public final void b(@NotNull LevelPlaySegment segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        com.ironsource.mediationsdk.r.m().a(a(segment));
    }

    public final void b(@NotNull LevelPlayImpressionDataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        com.ironsource.mediationsdk.r.m().a(new C3418bb(listener));
    }

    public static /* synthetic */ void a(C3707sb c3707sb, Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            levelPlayInitListener = null;
        }
        c3707sb.a(context, levelPlayInitRequest, levelPlayInitListener);
    }

    public final void a(@NotNull final Context context, @NotNull final LevelPlayInitRequest initRequest, @Nullable final LevelPlayInitListener levelPlayInitListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initRequest, "initRequest");
        f38940b.d(new Runnable() { // from class: com.ironsource.pl
            @Override // java.lang.Runnable
            public final void run() {
                C3707sb.b(context, initRequest, levelPlayInitListener);
            }
        });
    }

    public final void a(@NotNull LevelPlayImpressionDataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        com.ironsource.mediationsdk.r.m().b(new C3418bb(listener));
    }

    private final C3417ba a(LevelPlaySegment levelPlaySegment) {
        C3417ba c3417ba = new C3417ba();
        c3417ba.a(levelPlaySegment.getLevel());
        c3417ba.a(levelPlaySegment.getIapTotal());
        c3417ba.a(levelPlaySegment.isPaying());
        c3417ba.a(levelPlaySegment.getUserCreationDate());
        c3417ba.a(levelPlaySegment.getSegmentName());
        Iterator<T> it = levelPlaySegment.getCustoms$mediationsdk_release().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            c3417ba.a((String) pair.getFirst(), (String) pair.getSecond());
        }
        return c3417ba;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LevelPlayInitRequest levelPlayInitRequest, C3455de c3455de, Context context, C3531i5 c3531i5, LevelPlayInitListener levelPlayInitListener) {
        Ib.b bVar = Ib.f35102s;
        I8.a aVarD = bVar.a().D();
        Xa xa2 = new Xa(c3455de);
        if (xa2.k()) {
            f38940b.a(context);
        }
        K7.a aVarA = bVar.a().a();
        C3724tb c3724tb = f38940b;
        xa2.b(c3724tb).a(aVarA);
        xa2.a(c3724tb).a(bVar.a().l());
        xa2.c(c3724tb).a(bVar.a().v());
        C3707sb c3707sb = f38939a;
        c3707sb.a(levelPlayInitRequest, xa2);
        long jD = bVar.d().g().d();
        c3707sb.a(jD, new b(xa2, c3531i5, jD, levelPlayInitListener));
        aVarD.a(xa2);
        if (c3455de.a().e()) {
            new C3794xd(null, null, null, IronSourceThreadManager.INSTANCE.getThreadPoolExecutor(), 7, null).c(context);
        }
    }

    private final void a(long j10, oc.a aVar) {
        if (!Ib.f35102s.d().e().c() && j10 > 0) {
            f38940b.a(aVar, j10);
        } else {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(final Xa xa2, C3531i5 c3531i5, long j10, final LevelPlayInitListener levelPlayInitListener) {
        Ib.f35102s.a().D().d();
        long jA = C3531i5.a(c3531i5);
        C3724tb c3724tb = f38940b;
        C3724tb.a(c3724tb, jA, xa2.f(), j10, null, 8, null);
        c3724tb.e(new Runnable() { // from class: com.ironsource.ol
            @Override // java.lang.Runnable
            public final void run() {
                C3707sb.a(levelPlayInitListener, xa2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LevelPlayInitListener levelPlayInitListener, Xa levelPlayConfig) {
        Intrinsics.checkNotNullParameter(levelPlayConfig, "$levelPlayConfig");
        IronLog.CALLBACK.info("LevelPlayInitListener.onInitSuccess()");
        if (levelPlayInitListener != null) {
            levelPlayInitListener.onInitSuccess(new LevelPlayConfiguration(levelPlayConfig.j()));
        }
    }

    private final void a(LevelPlayInitRequest levelPlayInitRequest, Xa xa2) {
        LevelPlay.AdFormat adFormat = LevelPlay.AdFormat.REWARDED;
        if (a(levelPlayInitRequest, adFormat) && xa2.d().c().f() != null) {
            Ld.a aVar = Ld.f35300z;
            IronSource.a aVar2 = IronSource.a.REWARDED_VIDEO;
            Ld ldA = aVar.a(new C3475f0(aVar2, C3771w7.f39738a.a(), "", null, null, null, 56, null), xa2, true);
            List<C3759vc> listC = xa2.c(adFormat);
            D0.b bVar = D0.b.MEDIATION;
            new C3676qd(new V0(new C3612n0(aVar2, bVar), ldA, bVar), adFormat, listC, ldA).a();
        }
        LevelPlay.AdFormat adFormat2 = LevelPlay.AdFormat.INTERSTITIAL;
        if (a(levelPlayInitRequest, adFormat2) && xa2.d().c().d() != null) {
            C9.a aVar3 = C9.f34493z;
            IronSource.a aVar4 = IronSource.a.INTERSTITIAL;
            C9 c9A = aVar3.a(new C3475f0(aVar4, C3771w7.f39738a.a(), "", null, null, null, 56, null), xa2, true);
            List<C3759vc> listC2 = xa2.c(adFormat2);
            D0.b bVar2 = D0.b.MEDIATION;
            new C3676qd(new V0(new C3612n0(aVar4, bVar2), c9A, bVar2), adFormat2, listC2, c9A).a();
        }
        LevelPlay.AdFormat adFormat3 = LevelPlay.AdFormat.BANNER;
        if (!a(levelPlayInitRequest, adFormat3) || xa2.d().c().c() == null) {
            return;
        }
        L2 l2A = L2.f35237z.a(new I2(), xa2, true);
        List<C3759vc> listC3 = xa2.c(adFormat3);
        IronSource.a aVar5 = IronSource.a.BANNER;
        D0.b bVar3 = D0.b.MEDIATION;
        new C3676qd(new V0(new C3612n0(aVar5, bVar3), l2A, bVar3), adFormat3, listC3, l2A).a();
    }

    private final boolean a(LevelPlayInitRequest levelPlayInitRequest, LevelPlay.AdFormat adFormat) {
        return !levelPlayInitRequest.getLegacyAdFormats().contains(adFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(final LevelPlayInitListener levelPlayInitListener, C3531i5 c3531i5, final C3489fe c3489fe) {
        long jA = C3531i5.a(c3531i5);
        C3724tb c3724tb = f38940b;
        final C3489fe c3489feB = c3724tb.b(c3489fe);
        C3724tb.a(c3724tb, c3489feB, jA, null, 4, null);
        c3724tb.e(new Runnable() { // from class: com.ironsource.ql
            @Override // java.lang.Runnable
            public final void run() {
                C3707sb.a(c3489fe, levelPlayInitListener, c3489feB);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3489fe error, LevelPlayInitListener levelPlayInitListener, C3489fe eventError) {
        Intrinsics.checkNotNullParameter(error, "$error");
        Intrinsics.checkNotNullParameter(eventError, "$eventError");
        IronLog.CALLBACK.info("LevelPlayInitListener.LevelPlayInitError() error: " + error);
        if (levelPlayInitListener != null) {
            levelPlayInitListener.onInitFailed(new LevelPlayInitError(f38940b.a(eventError)));
        }
    }

    public final void a(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ArrayList arrayList = new ArrayList();
        arrayList.add(value);
        a(key, arrayList);
    }

    public final void a(@NotNull String key, @NotNull List<String> values) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
        a(new c(key, values));
    }

    public final void a(@NotNull oc.a task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Ib.f35102s.c().g().h()) {
            IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, AbstractRunnableC3403ae.f36448a.a(task), 0L, 2, null);
        } else {
            task.invoke();
        }
    }
}
