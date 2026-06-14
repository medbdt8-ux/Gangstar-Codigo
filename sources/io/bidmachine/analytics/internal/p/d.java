package io.bidmachine.analytics.internal.p;

import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.n.a;
import io.bidmachine.analytics.internal.p.b;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f56096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.a f56097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f56098c;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f56099a;

        public a(e eVar) {
            this.f56099a = eVar;
        }

        @Override // io.bidmachine.analytics.internal.p.b.a
        public b a() {
            return new b(this.f56099a, new f(), CoroutineScopeKt.CoroutineScope(ExecutorsKt.from(Executors.newSingleThreadExecutor())));
        }
    }

    public d(e eVar, b.a aVar) {
        this.f56096a = eVar;
        this.f56097b = aVar;
    }

    public final void a(a.C0805a c0805a) {
        List<ReaderConfig.Rule> listC = c0805a.c();
        ArrayList arrayList = new ArrayList();
        for (ReaderConfig.Rule rule : listC) {
            ReaderConfig.Rule.GeneralRule generalRule = rule instanceof ReaderConfig.Rule.GeneralRule ? (ReaderConfig.Rule.GeneralRule) rule : null;
            if (generalRule != null) {
                arrayList.add(generalRule);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ReaderConfig.Rule.GeneralRule) it.next()).getPath());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Object obj : arrayList2) {
            linkedHashMap.put(obj, this.f56097b.a());
        }
        this.f56098c = o0.toMutableMap(linkedHashMap);
    }

    public final void b() {
        Map map = this.f56098c;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                ((b) entry.getValue()).a((String) entry.getKey());
            }
        }
    }

    public /* synthetic */ d(e eVar, b.a aVar, int i10, l lVar) {
        this(eVar, (i10 & 2) != 0 ? new a(eVar) : aVar);
    }

    public final void a() {
        Map map = this.f56098c;
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                ((b) ((Map.Entry) it.next()).getValue()).a();
            }
        }
    }

    public final String a(ReaderConfig.Rule rule) throws FileNotFoundException {
        if (rule instanceof ReaderConfig.Rule.GeneralRule) {
            String strB = this.f56096a.b(((ReaderConfig.Rule.GeneralRule) rule).getPath());
            if (strB != null) {
                return strB;
            }
            throw new FileNotFoundException();
        }
        throw new IllegalStateException("Check failed.");
    }
}
