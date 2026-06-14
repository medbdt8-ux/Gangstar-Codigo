package io.bidmachine.analytics.internal.v;

import android.content.Context;
import io.bidmachine.analytics.AnalyticsConfig;
import io.bidmachine.analytics.MonitorConfig;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.a.d;
import io.bidmachine.analytics.internal.h.e;
import io.bidmachine.analytics.internal.v.b;
import io.bidmachine.analytics.internal.v.c;
import io.bidmachine.analytics.internal.y.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f56279a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f56280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s f56281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static io.bidmachine.analytics.internal.A.a f56282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static io.bidmachine.analytics.internal.D.a f56283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static io.bidmachine.analytics.internal.D.c f56284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Map f56285g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Map f56286h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List f56287i;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.v.a$a, reason: collision with other inner class name */
    static final class C0818a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.analytics.internal.D.a f56289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f56290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f56291d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0818a(io.bidmachine.analytics.internal.D.a aVar, String str, List list, jc.c cVar) {
            super(2, cVar);
            this.f56289b = aVar;
            this.f56290c = str;
            this.f56291d = list;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((C0818a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return new C0818a(this.f56289b, this.f56290c, this.f56291d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f56288a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f56289b.a(this.f56290c, this.f56291d);
            return m.f77947a;
        }
    }

    static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.analytics.internal.D.c f56293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f56294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f56295d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(io.bidmachine.analytics.internal.D.c cVar, List list, List list2, jc.c cVar2) {
            super(2, cVar2);
            this.f56293b = cVar;
            this.f56294c = list;
            this.f56295d = list2;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return new b(this.f56293b, this.f56294c, this.f56295d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f56292a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f56293b.a(this.f56294c, this.f56295d);
            return m.f77947a;
        }
    }

    static {
        d dVarA = d.f55887g.a();
        f56280b = dVarA;
        f56281c = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(dVarA.b()));
        f56285g = o0.emptyMap();
        f56286h = o0.emptyMap();
        f56287i = Collections.synchronizedList(new ArrayList());
    }

    private a() {
    }

    private final synchronized io.bidmachine.analytics.internal.D.c b(io.bidmachine.analytics.internal.A.a aVar) {
        io.bidmachine.analytics.internal.D.c cVar;
        io.bidmachine.analytics.internal.D.c cVar2 = f56284f;
        cVar = cVar2;
        if (cVar2 == null) {
            io.bidmachine.analytics.internal.D.d dVar = new io.bidmachine.analytics.internal.D.d(aVar);
            dVar.b();
            f56284f = dVar;
            cVar = dVar;
        }
        return cVar;
    }

    public final void a(Context context, AnalyticsConfig analyticsConfig) {
        synchronized (this) {
            try {
                a aVar = f56279a;
                io.bidmachine.analytics.internal.A.a aVarA = aVar.a(context);
                io.bidmachine.analytics.internal.D.a aVarA2 = aVar.a(aVarA);
                io.bidmachine.analytics.internal.D.c cVarB = aVar.b(aVarA);
                aVar.a(f56285g);
                f56285g = aVar.a(analyticsConfig, aVarA2);
                f56286h = aVar.a(context, analyticsConfig, cVarB);
                aVar.a(analyticsConfig.getSessionId());
                String sessionId = analyticsConfig.getSessionId();
                List<MonitorConfig> monitorConfigList = analyticsConfig.getMonitorConfigList();
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(monitorConfigList, 10));
                Iterator<T> it = monitorConfigList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MonitorConfig) it.next()).getName());
                }
                aVar.a(aVarA2, sessionId, arrayList);
                a aVar2 = f56279a;
                List<ReaderConfig> readerConfigList = analyticsConfig.getReaderConfigList();
                ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(readerConfigList, 10));
                Iterator<T> it2 = readerConfigList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ReaderConfig) it2.next()).getName());
                }
                List<ReaderConfig> readerConfigList2 = analyticsConfig.getReaderConfigList();
                ArrayList<List> arrayList3 = new ArrayList(b0.collectionSizeOrDefault(readerConfigList2, 10));
                Iterator<T> it3 = readerConfigList2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((ReaderConfig) it3.next()).getRules());
                }
                ArrayList arrayList4 = new ArrayList();
                for (List list : arrayList3) {
                    ArrayList arrayList5 = new ArrayList(b0.collectionSizeOrDefault(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(io.bidmachine.analytics.internal.g.d.a((ReaderConfig.Rule) it4.next()));
                    }
                    b0.addAll(arrayList4, arrayList5);
                }
                aVar2.a(cVarB, arrayList2, arrayList4);
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void a(Map map) {
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((io.bidmachine.analytics.internal.v.b) it.next()).a();
        }
    }

    private final io.bidmachine.analytics.internal.D.a a(io.bidmachine.analytics.internal.A.a aVar) {
        io.bidmachine.analytics.internal.D.a aVar2 = f56283e;
        if (aVar2 != null) {
            return aVar2;
        }
        io.bidmachine.analytics.internal.D.b bVar = new io.bidmachine.analytics.internal.D.b(aVar);
        bVar.b();
        f56283e = bVar;
        return bVar;
    }

    private final synchronized io.bidmachine.analytics.internal.A.a a(Context context) {
        io.bidmachine.analytics.internal.A.a aVar;
        aVar = f56282d;
        if (aVar == null) {
            aVar = new io.bidmachine.analytics.internal.A.a(context);
            f56282d = aVar;
        }
        return aVar;
    }

    private final Map a(AnalyticsConfig analyticsConfig, io.bidmachine.analytics.internal.D.a aVar) {
        List<MonitorConfig> monitorConfigList = analyticsConfig.getMonitorConfigList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : monitorConfigList) {
            if (((MonitorConfig) obj).isReportEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new io.bidmachine.analytics.internal.v.b(d.f55887g.a(), new b.C0819b((MonitorConfig) it.next(), analyticsConfig.getSessionId(), analyticsConfig.getExtras()), aVar));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Object obj2 : arrayList2) {
            linkedHashMap.put(((io.bidmachine.analytics.internal.v.b) obj2).b(), obj2);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Map a(Context context, AnalyticsConfig analyticsConfig, io.bidmachine.analytics.internal.D.c cVar) {
        c cVar2;
        a.InterfaceC0823a bVar;
        List<ReaderConfig> readerConfigList = analyticsConfig.getReaderConfigList();
        ArrayList arrayList = new ArrayList();
        for (ReaderConfig readerConfig : readerConfigList) {
            String name = readerConfig.getName();
            switch (name.hashCode()) {
                case 2986528:
                    if (name.equals("aapp")) {
                        bVar = new io.bidmachine.analytics.internal.z.b(e.f55963a.a().a());
                        cVar2 = new c(d.f55887g.a(), new c.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getExtras(), bVar), cVar);
                    }
                    cVar2 = null;
                    break;
                case 2990623:
                    if (name.equals("aexs")) {
                        bVar = new io.bidmachine.analytics.internal.z.a();
                        cVar2 = new c(d.f55887g.a(), new c.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getExtras(), bVar), cVar);
                    }
                    cVar2 = null;
                    break;
                case 2997059:
                    if (name.equals("alog")) {
                        bVar = new io.bidmachine.analytics.internal.z.d(e.f55963a.a().b());
                        cVar2 = new c(d.f55887g.a(), new c.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getExtras(), bVar), cVar);
                    }
                    cVar2 = null;
                    break;
                case 3001100:
                    if (name.equals("apur")) {
                        bVar = new io.bidmachine.analytics.internal.z.e(e.f55963a.a().c());
                        cVar2 = new c(d.f55887g.a(), new c.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getExtras(), bVar), cVar);
                    }
                    cVar2 = null;
                    break;
                case 92819013:
                    if (name.equals("aints")) {
                        bVar = new io.bidmachine.analytics.internal.z.c(context.getFilesDir().getParentFile());
                        cVar2 = new c(d.f55887g.a(), new c.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getExtras(), bVar), cVar);
                    }
                    cVar2 = null;
                    break;
                default:
                    cVar2 = null;
                    break;
            }
            if (cVar2 != null) {
                arrayList.add(cVar2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Object obj : arrayList) {
            linkedHashMap.put(((c) obj).a(), obj);
        }
        return linkedHashMap;
    }

    private final void a(String str) {
        List list = f56287i;
        List list2 = b0.toList(list);
        list.clear();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            f56279a.a(io.bidmachine.analytics.internal.g.b.a((io.bidmachine.analytics.internal.g.b) it.next(), null, null, str, 0L, null, null, 59, null));
        }
    }

    private final void a(io.bidmachine.analytics.internal.D.a aVar, String str, List list) {
        BuildersKt__Builders_commonKt.launch$default(f56281c, f56280b.c(), null, new C0818a(aVar, str, list, null), 2, null);
    }

    private final void a(io.bidmachine.analytics.internal.D.c cVar, List list, List list2) {
        BuildersKt__Builders_commonKt.launch$default(f56281c, f56280b.c(), null, new b(cVar, list, list2, null), 2, null);
    }

    public final void a(io.bidmachine.analytics.internal.g.b bVar) {
        if (Intrinsics.areEqual(bVar.e(), "")) {
            f56287i.add(bVar);
            return;
        }
        io.bidmachine.analytics.internal.v.b bVar2 = (io.bidmachine.analytics.internal.v.b) f56285g.get(bVar.d());
        if (bVar2 != null) {
            bVar2.b(bVar);
        }
    }

    public final void a(io.bidmachine.analytics.internal.g.c cVar) {
        a(cVar.d(), b0.listOf(cVar));
    }

    public final void a(String str, List list) {
        c cVar = (c) f56286h.get(str);
        if (cVar != null) {
            cVar.b(str, list);
        }
    }
}
