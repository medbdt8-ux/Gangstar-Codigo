package io.bidmachine.analytics;

import android.content.Context;
import android.util.Base64;
import io.bidmachine.analytics.internal.b.C4011a;
import io.bidmachine.analytics.internal.c.C4013a;
import io.bidmachine.analytics.internal.d.C4015a;
import io.bidmachine.analytics.internal.h.e;
import io.bidmachine.analytics.internal.j.a;
import java.util.Map;
import java.util.concurrent.Executors;
import jc.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.n;
import kotlin.collections.o0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Lambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class BidMachineAnalytics {
    public static final BidMachineAnalytics INSTANCE = new BidMachineAnalytics();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f55830a = g.lazy(b.f55839a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f55831b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C4011a f55832c;

    static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f55834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AnalyticsConfig f55835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f55836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f55837e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ConfigureListener f55838f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AnalyticsConfig analyticsConfig, String str, Context context, ConfigureListener configureListener, c cVar) {
            super(2, cVar);
            this.f55835c = analyticsConfig;
            this.f55836d = str;
            this.f55837e = context;
            this.f55838f = configureListener;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, c cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final c create(Object obj, c cVar) {
            a aVar = new a(this.f55835c, this.f55836d, this.f55837e, this.f55838f, cVar);
            aVar.f55834b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8231constructorimpl;
            Object objM8231constructorimpl2;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f55833a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AnalyticsConfig analyticsConfig = this.f55835c;
            try {
                Result.a aVar = Result.f77513a;
                BidMachineAnalytics bidMachineAnalytics = BidMachineAnalytics.INSTANCE;
                bidMachineAnalytics.setEncryptionManager$bidmachine_android_sdk_bg_3_5_0(bidMachineAnalytics.a(Base64.decode(analyticsConfig.getBpk(), 2)));
                objM8231constructorimpl = Result.m8231constructorimpl(m.f77947a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m8237isSuccessimpl(objM8231constructorimpl)) {
            }
            Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
            try {
                BidMachineAnalytics.INSTANCE.a(this.f55837e, this.f55835c, this.f55838f);
                objM8231constructorimpl2 = Result.m8231constructorimpl(m.f77947a);
            } catch (Throwable th2) {
                Result.a aVar3 = Result.f77513a;
                objM8231constructorimpl2 = Result.m8231constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m8237isSuccessimpl(objM8231constructorimpl2)) {
            }
            Result.m8234exceptionOrNullimpl(objM8231constructorimpl2);
            return m.f77947a;
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f55839a = new b();

        b() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s invoke() {
            return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(ExecutorsKt.from(Executors.newSingleThreadExecutor())));
        }
    }

    private BidMachineAnalytics() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C4011a a(byte[] bArr) {
        C4013a c4013a = new C4013a();
        return new C4011a(c4013a, new C4015a(bArr, c4013a.getName(), null, false, 12, null));
    }

    public static final void configure(Context context, AnalyticsConfig analyticsConfig) {
        configure(context, analyticsConfig, null);
    }

    public static final Map<String, Map<String, Object>> getImpData(int i10) {
        a.EnumC0800a enumC0800a = (a.EnumC0800a) n.getOrNull(a.EnumC0800a.values(), i10);
        return enumC0800a == null ? o0.emptyMap() : e.f55963a.a(enumC0800a);
    }

    public static final Object getProperty(String str) {
        return e.f55963a.a(str);
    }

    public static /* synthetic */ void getScope$bidmachine_android_sdk_bg_3_5_0$annotations() {
    }

    public static final void initialize(Context context) {
        e.f55963a.b(context.getApplicationContext());
    }

    public final C4011a getEncryptionManager$bidmachine_android_sdk_bg_3_5_0() {
        return f55832c;
    }

    public final s getScope$bidmachine_android_sdk_bg_3_5_0() {
        return (s) f55830a.getValue();
    }

    public final String getSessionId$bidmachine_android_sdk_bg_3_5_0() {
        return f55831b;
    }

    public final void setEncryptionManager$bidmachine_android_sdk_bg_3_5_0(C4011a c4011a) {
        f55832c = c4011a;
    }

    public static final void configure(Context context, AnalyticsConfig analyticsConfig, ConfigureListener configureListener) {
        String sessionId = analyticsConfig.getSessionId();
        f55831b = sessionId;
        initialize(context);
        BuildersKt__Builders_commonKt.launch$default(INSTANCE.getScope$bidmachine_android_sdk_bg_3_5_0(), null, null, new a(analyticsConfig, sessionId, context.getApplicationContext(), configureListener, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context, AnalyticsConfig analyticsConfig, ConfigureListener configureListener) {
        io.bidmachine.analytics.internal.v.a.f56279a.a(context, analyticsConfig);
        e.f55963a.a(context, analyticsConfig);
        if (configureListener != null) {
            configureListener.onConfigured();
        }
    }
}
