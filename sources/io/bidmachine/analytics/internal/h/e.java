package io.bidmachine.analytics.internal.h;

import android.content.Context;
import ba.g;
import io.bidmachine.analytics.AnalyticsConfig;
import io.bidmachine.analytics.MonitorConfig;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.g.c;
import io.bidmachine.analytics.internal.g.e;
import io.bidmachine.analytics.internal.h.c;
import io.bidmachine.analytics.internal.i.a;
import io.bidmachine.analytics.internal.j.a;
import io.bidmachine.analytics.internal.k.a;
import io.bidmachine.analytics.internal.n.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Lambda;
import kotlin.m;
import kotlin.sequences.i;
import kotlin.text.j;
import oc.l;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f55963a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f55964b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map f55965c = o0.emptyMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f f55966d = new f();

    private static final class b implements io.bidmachine.analytics.internal.h.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f55969a;

        public b(String str) {
            this.f55969a = str;
        }

        @Override // io.bidmachine.analytics.internal.h.c
        public void a(List list) {
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c.a aVar = (c.a) it.next();
                String str = this.f55969a;
                String strA = aVar.a();
                if (strA == null) {
                    strA = "";
                }
                arrayList.add(new io.bidmachine.analytics.internal.g.c(null, str, 0L, strA, io.bidmachine.analytics.internal.g.d.a(aVar.c()), aVar.b(), false, 69, null));
            }
            io.bidmachine.analytics.internal.v.a.f56279a.a(this.f55969a, arrayList);
        }
    }

    static final class c extends Lambda implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f55970a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(1);
            this.f55970a = str;
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(io.bidmachine.analytics.internal.h.a aVar) {
            return aVar.a(this.f55970a);
        }
    }

    private e() {
    }

    public final void b(Context context) {
        if (f55964b.compareAndSet(false, true) && !io.bidmachine.analytics.internal.a.e.a(context)) {
            f55965c = a(context);
        }
    }

    public final f a() {
        return f55966d;
    }

    private final void b(Context context, String str, Set set) {
        Object objM8231constructorimpl;
        Context applicationContext = context.getApplicationContext();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            d dVar = (d) f55965c.get((String) it.next());
            if (dVar != null) {
                try {
                    Result.a aVar = Result.f77513a;
                    dVar.c(applicationContext);
                    objM8231constructorimpl = Result.m8231constructorimpl(m.f77947a);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.f77513a;
                    objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
                if (thM8234exceptionOrNullimpl != null) {
                    f55963a.a(dVar, str, thM8234exceptionOrNullimpl);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map a(Context context) {
        Object objM8231constructorimpl;
        Object objM8231constructorimpl2;
        Object objM8231constructorimpl3;
        Object objM8231constructorimpl4;
        Object objM8231constructorimpl5;
        Object objM8231constructorimpl6;
        Object objM8231constructorimpl7;
        Object objM8231constructorimpl8;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Result.a aVar = Result.f77513a;
            io.bidmachine.analytics.internal.m.a aVar2 = new io.bidmachine.analytics.internal.m.a();
            aVar2.a(context);
            linkedHashMap.put(aVar2.a(), aVar2);
            objM8231constructorimpl = Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th) {
            Result.a aVar3 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
        if (thM8234exceptionOrNullimpl != null) {
            f55963a.a("mimp", "", thM8234exceptionOrNullimpl);
        }
        try {
            io.bidmachine.analytics.internal.l.a aVar4 = new io.bidmachine.analytics.internal.l.a();
            aVar4.a(context);
            linkedHashMap.put(aVar4.a(), aVar4);
            objM8231constructorimpl2 = Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th2) {
            Result.a aVar5 = Result.f77513a;
            objM8231constructorimpl2 = Result.m8231constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM8234exceptionOrNullimpl2 = Result.m8234exceptionOrNullimpl(objM8231constructorimpl2);
        if (thM8234exceptionOrNullimpl2 != null) {
            f55963a.a("isimp", "", thM8234exceptionOrNullimpl2);
        }
        a.i iVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            io.bidmachine.analytics.internal.k.a aVar6 = new io.bidmachine.analytics.internal.k.a(iVar, 0 == true ? 1 : 0, 3, objArr3 == true ? 1 : 0);
            aVar6.a(context);
            linkedHashMap.put(aVar6.a(), aVar6);
            objM8231constructorimpl3 = Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th3) {
            Result.a aVar7 = Result.f77513a;
            objM8231constructorimpl3 = Result.m8231constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM8234exceptionOrNullimpl3 = Result.m8234exceptionOrNullimpl(objM8231constructorimpl3);
        if (thM8234exceptionOrNullimpl3 != null) {
            f55963a.a("bic", "", thM8234exceptionOrNullimpl3);
        }
        try {
            io.bidmachine.analytics.internal.u.a aVar8 = new io.bidmachine.analytics.internal.u.a(context.getFilesDir().getParentFile());
            aVar8.a(context);
            linkedHashMap.put(aVar8.a(), aVar8);
            objM8231constructorimpl4 = Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th4) {
            Result.a aVar9 = Result.f77513a;
            objM8231constructorimpl4 = Result.m8231constructorimpl(ResultKt.createFailure(th4));
        }
        Throwable thM8234exceptionOrNullimpl4 = Result.m8234exceptionOrNullimpl(objM8231constructorimpl4);
        if (thM8234exceptionOrNullimpl4 != null) {
            f55963a.a("aints", thM8234exceptionOrNullimpl4);
        }
        try {
            io.bidmachine.analytics.internal.t.a aVar10 = new io.bidmachine.analytics.internal.t.a();
            aVar10.a(context);
            linkedHashMap.put(aVar10.a(), aVar10);
            objM8231constructorimpl5 = Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th5) {
            Result.a aVar11 = Result.f77513a;
            objM8231constructorimpl5 = Result.m8231constructorimpl(ResultKt.createFailure(th5));
        }
        Throwable thM8234exceptionOrNullimpl5 = Result.m8234exceptionOrNullimpl(objM8231constructorimpl5);
        if (thM8234exceptionOrNullimpl5 != null) {
            f55963a.a("aexs", thM8234exceptionOrNullimpl5);
        }
        int i10 = 2;
        try {
            io.bidmachine.analytics.internal.p.c cVar = new io.bidmachine.analytics.internal.p.c(f55966d.b(), null, 2, null);
            cVar.a(context);
            linkedHashMap.put(cVar.a(), cVar);
            objM8231constructorimpl6 = Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th6) {
            Result.a aVar12 = Result.f77513a;
            objM8231constructorimpl6 = Result.m8231constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM8234exceptionOrNullimpl6 = Result.m8234exceptionOrNullimpl(objM8231constructorimpl6);
        if (thM8234exceptionOrNullimpl6 != null) {
            f55963a.a("alog", thM8234exceptionOrNullimpl6);
        }
        try {
            io.bidmachine.analytics.internal.q.f fVar = new io.bidmachine.analytics.internal.q.f(f55966d.c(), objArr2 == true ? 1 : 0, i10, objArr == true ? 1 : 0);
            fVar.a(context);
            linkedHashMap.put(fVar.a(), fVar);
            objM8231constructorimpl7 = Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th7) {
            Result.a aVar13 = Result.f77513a;
            objM8231constructorimpl7 = Result.m8231constructorimpl(ResultKt.createFailure(th7));
        }
        Throwable thM8234exceptionOrNullimpl7 = Result.m8234exceptionOrNullimpl(objM8231constructorimpl7);
        if (thM8234exceptionOrNullimpl7 != null) {
            f55963a.a("apur", thM8234exceptionOrNullimpl7);
        }
        try {
            io.bidmachine.analytics.internal.o.a aVar14 = new io.bidmachine.analytics.internal.o.a(f55966d.a());
            aVar14.a(context);
            linkedHashMap.put(aVar14.a(), aVar14);
            objM8231constructorimpl8 = Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th8) {
            Result.a aVar15 = Result.f77513a;
            objM8231constructorimpl8 = Result.m8231constructorimpl(ResultKt.createFailure(th8));
        }
        Throwable thM8234exceptionOrNullimpl8 = Result.m8234exceptionOrNullimpl(objM8231constructorimpl8);
        if (thM8234exceptionOrNullimpl8 != null) {
            f55963a.a("aapp", thM8234exceptionOrNullimpl8);
        }
        return linkedHashMap;
    }

    private static final class a implements io.bidmachine.analytics.internal.h.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f55967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f55968b;

        public a(String str, String str2) {
            this.f55967a = str;
            this.f55968b = str2;
        }

        @Override // io.bidmachine.analytics.internal.h.b
        public void a(Map map) {
            io.bidmachine.analytics.internal.v.a.f56279a.a(new io.bidmachine.analytics.internal.g.b(null, this.f55967a, this.f55968b, 0L, map, null, 41, null));
        }

        @Override // io.bidmachine.analytics.internal.h.b
        public void a(io.bidmachine.analytics.internal.g.e eVar) {
            io.bidmachine.analytics.internal.v.a.f56279a.a(new io.bidmachine.analytics.internal.g.b(null, this.f55967a, this.f55968b, 0L, null, eVar, 25, null));
        }
    }

    public final void a(Context context, AnalyticsConfig analyticsConfig) {
        a(context, analyticsConfig.getSessionId(), f55965c.keySet());
        HashSet hashSet = new HashSet();
        a(analyticsConfig.getSessionId(), analyticsConfig.getMonitorConfigList(), hashSet);
        a(analyticsConfig.getReaderConfigList(), hashSet);
        b(context, analyticsConfig.getSessionId(), hashSet);
    }

    public final Map a(a.EnumC0800a enumC0800a) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : f55965c.entrySet()) {
            String str = (String) entry.getKey();
            d dVar = (d) entry.getValue();
            if (dVar instanceof io.bidmachine.analytics.internal.j.a) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                io.bidmachine.analytics.internal.j.a aVar = (io.bidmachine.analytics.internal.j.a) dVar;
                a.b bVarB = aVar.b();
                if (bVarB != null) {
                    linkedHashMap2.put("imd", Integer.valueOf(bVarB.b()));
                    Float fC = bVarB.c();
                    if (fC != null) {
                        linkedHashMap2.put("wp", Float.valueOf(fC.floatValue()));
                    }
                    String strE = bVarB.e();
                    if (strE != null) {
                        if (!j.isBlank(strE)) {
                            linkedHashMap2.put("agency", strE);
                        }
                        List listEmptyList = b0.emptyList();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listEmptyList) {
                            if (obj instanceof g) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    String strA = bVarB.a();
                    if (strA != null) {
                        if (!j.isBlank(strA)) {
                            linkedHashMap2.put("imcurl", strA);
                            if (bVarB.f()) {
                                linkedHashMap2.put("clcurl", strA);
                            }
                        }
                        List listEmptyList2 = b0.emptyList();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : listEmptyList2) {
                            if (obj2 instanceof g) {
                                arrayList2.add(obj2);
                            }
                        }
                    }
                }
                a.b bVarA = aVar.a(enumC0800a);
                if (bVarA != null) {
                    linkedHashMap2.put("imimd", Integer.valueOf(bVarA.b()));
                    Float fC2 = bVarA.c();
                    if (fC2 != null) {
                        linkedHashMap2.put("imwp", Float.valueOf(fC2.floatValue()));
                    }
                    String strE2 = bVarA.e();
                    if (strE2 != null) {
                        if (!j.isBlank(strE2)) {
                            linkedHashMap2.put("imagency", strE2);
                        }
                        List listEmptyList3 = b0.emptyList();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : listEmptyList3) {
                            if (obj3 instanceof g) {
                                arrayList3.add(obj3);
                            }
                        }
                    }
                }
                linkedHashMap.put(str, linkedHashMap2);
            }
        }
        return linkedHashMap;
    }

    public final Object a(String str) {
        return i.firstOrNull(i.mapNotNull(i.filterIsInstance(b0.asSequence(f55965c.values()), io.bidmachine.analytics.internal.h.a.class), new c(str)));
    }

    private final void a(String str, List list, Set set) {
        Object objM8231constructorimpl;
        m mVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String name = ((MonitorConfig) it.next()).getName();
            try {
                Result.a aVar = Result.f77513a;
                d dVar = (d) f55965c.get(name);
                if (dVar != null) {
                    if (dVar instanceof io.bidmachine.analytics.internal.i.a) {
                        ((io.bidmachine.analytics.internal.i.a) dVar).a(new a.C0799a(new a(name, str)));
                    }
                    mVar = m.f77947a;
                } else {
                    mVar = null;
                }
                objM8231constructorimpl = Result.m8231constructorimpl(mVar);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m8237isSuccessimpl(objM8231constructorimpl)) {
                set.add(name);
            }
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
            if (thM8234exceptionOrNullimpl != null) {
                f55963a.a(name, str, thM8234exceptionOrNullimpl);
            }
        }
    }

    private final void a(List list, Set set) {
        Object objM8231constructorimpl;
        m mVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ReaderConfig readerConfig = (ReaderConfig) it.next();
            String name = readerConfig.getName();
            try {
                Result.a aVar = Result.f77513a;
                d dVar = (d) f55965c.get(name);
                if (dVar != null) {
                    if (dVar instanceof io.bidmachine.analytics.internal.n.a) {
                        ((io.bidmachine.analytics.internal.n.a) dVar).a((Object) new a.C0805a(readerConfig.getInterval(), readerConfig.getRules(), new b(name)));
                    }
                    mVar = m.f77947a;
                } else {
                    mVar = null;
                }
                objM8231constructorimpl = Result.m8231constructorimpl(mVar);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m8237isSuccessimpl(objM8231constructorimpl)) {
                set.add(name);
            }
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
            if (thM8234exceptionOrNullimpl != null) {
                f55963a.a(name, thM8234exceptionOrNullimpl);
            }
        }
    }

    private final void a(Context context, String str, Set set) {
        Object objM8231constructorimpl;
        Context applicationContext = context.getApplicationContext();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            d dVar = (d) f55965c.get((String) it.next());
            if (dVar != null) {
                try {
                    Result.a aVar = Result.f77513a;
                    dVar.b(applicationContext);
                    objM8231constructorimpl = Result.m8231constructorimpl(m.f77947a);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.f77513a;
                    objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
                if (thM8234exceptionOrNullimpl != null) {
                    f55963a.a(dVar, str, thM8234exceptionOrNullimpl);
                }
            }
        }
    }

    private final void a(d dVar, String str, Throwable th) {
        if (dVar instanceof io.bidmachine.analytics.internal.i.a) {
            a(dVar.a(), str, th);
        } else if (dVar instanceof io.bidmachine.analytics.internal.n.a) {
            a(dVar.a(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, Throwable th) {
        io.bidmachine.analytics.internal.v.a.f56279a.a(new io.bidmachine.analytics.internal.g.b(null, str, str2, 0L, null, new io.bidmachine.analytics.internal.g.e(str, e.a.MONITOR_INVALID, io.bidmachine.analytics.internal.a.e.a(th)), 25, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, Throwable th) {
        io.bidmachine.analytics.internal.v.a.f56279a.a(new io.bidmachine.analytics.internal.g.c(null, str, 0L, "", new c.a.C0798a("", ""), new io.bidmachine.analytics.internal.g.e(str, e.a.READER_INVALID, io.bidmachine.analytics.internal.a.e.a(th)), false, 69, null));
    }
}
