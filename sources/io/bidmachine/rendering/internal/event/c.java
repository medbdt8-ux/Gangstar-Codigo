package io.bidmachine.rendering.internal.event;

import io.bidmachine.rendering.internal.g;
import io.bidmachine.rendering.model.EventTaskParams;
import io.bidmachine.rendering.model.EventType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f63950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f63951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f63952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f63953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f63954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f63955g;

    static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63956a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object[] f63958c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ EventType f63959d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object[] objArr, EventType eventType, jc.c cVar) {
            super(2, cVar);
            this.f63958c = objArr;
            this.f63959d = eventType;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return c.this.new a(this.f63958c, this.f63959d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f63956a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            e eVar = c.this.f63951c;
            List mutableList = b0.toMutableList((Collection) n.filterNotNull(this.f63958c));
            mutableList.add(0, this.f63959d);
            if (eVar.a(mutableList)) {
                return m.f77947a;
            }
            List list = (List) c.this.f63955g.get(this.f63959d);
            if (list != null) {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    c cVar = c.this;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (!cVar.f63950b.a(((EventTaskParams) obj2).getStateGroups())) {
                            arrayList.add(obj2);
                        }
                    }
                    c cVar2 = c.this;
                    EventType eventType = this.f63959d;
                    Object[] objArr = this.f63958c;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        cVar2.f63952d.a(eventType, (EventTaskParams) it.next(), Arrays.copyOf(objArr, objArr.length));
                    }
                }
            }
            return m.f77947a;
        }
    }

    public c(String sourceName, e stateGroupEventInterceptor, e animationEventInterceptor, d callbackProcessor, s coroutineScope, g coroutineDispatchers, Map map) {
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        Intrinsics.checkNotNullParameter(stateGroupEventInterceptor, "stateGroupEventInterceptor");
        Intrinsics.checkNotNullParameter(animationEventInterceptor, "animationEventInterceptor");
        Intrinsics.checkNotNullParameter(callbackProcessor, "callbackProcessor");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
        this.f63949a = sourceName;
        this.f63950b = stateGroupEventInterceptor;
        this.f63951c = animationEventInterceptor;
        this.f63952d = callbackProcessor;
        this.f63953e = coroutineScope;
        this.f63954f = coroutineDispatchers;
        this.f63955g = map == null ? new EnumMap(EventType.class) : map;
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void e() {
        a(EventType.OnExpand, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public String f() {
        return this.f63949a;
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void g() {
        a(EventType.OnPause, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void h() {
        a(EventType.OnCollapse, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void i() {
        a(EventType.OnMidpoint, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void j() {
        a(EventType.OnScheduled, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void k() {
        a(EventType.OnFirstQuartile, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void l() {
        a(EventType.OnStart, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void m() {
        a(EventType.OnImpression, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void onClose() {
        a(EventType.OnClose, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void onUseCustomClose(boolean z10) {
        a(EventType.OnUseCustomClose, Boolean.valueOf(z10));
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void a(int i10) {
        a(EventType.OnClick, Integer.valueOf(i10));
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void b(Integer num) {
        a(EventType.OnMute, num);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void c() {
        a(EventType.OnThirdQuartile, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void d() {
        a(EventType.OnSkip, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void a(Integer num) {
        a(EventType.OnUnMute, num);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void b() {
        a(EventType.OnResume, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void a() {
        a(EventType.OnComplete, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void a(long j10, long j11) {
        a(EventType.OnProgress, Long.valueOf(j10), Long.valueOf(j11));
    }

    @Override // io.bidmachine.rendering.internal.event.b
    public void a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        a(EventType.OnNavigate, url);
    }

    public final void a(EventType eventType, Object... params) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        BuildersKt__Builders_commonKt.launch$default(this.f63953e, this.f63954f.b(), null, new a(params, eventType, null), 2, null);
    }
}
