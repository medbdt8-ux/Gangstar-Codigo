package io.ktor.util.pipeline;

import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.pipeline.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Attributes f69978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f69979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f69980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f69981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f69982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f69983f;

    @NotNull
    private volatile /* synthetic */ Object interceptors$delegate;

    public a(@NotNull c... phases) {
        Intrinsics.checkNotNullParameter(phases, "phases");
        this.f69978a = AttributesJvmKt.Attributes(true);
        this.f69980c = b0.mutableListOf(Arrays.copyOf(phases, phases.length));
        this.interceptors$delegate = null;
    }

    private final List a() {
        int lastIndex;
        int i10 = this.f69981d;
        if (i10 == 0) {
            j(b0.emptyList());
            return b0.emptyList();
        }
        List list = this.f69980c;
        int i11 = 0;
        if (i10 == 1 && (lastIndex = b0.getLastIndex(list)) >= 0) {
            int i12 = 0;
            while (true) {
                Object obj = list.get(i12);
                PhaseContent phaseContent = obj instanceof PhaseContent ? (PhaseContent) obj : null;
                if (phaseContent != null && !phaseContent.isEmpty()) {
                    List<q> listSharedInterceptors = phaseContent.sharedInterceptors();
                    n(phaseContent);
                    return listSharedInterceptors;
                }
                if (i12 == lastIndex) {
                    break;
                }
                i12++;
            }
        }
        ArrayList arrayList = new ArrayList();
        int lastIndex2 = b0.getLastIndex(list);
        if (lastIndex2 >= 0) {
            while (true) {
                Object obj2 = list.get(i11);
                PhaseContent phaseContent2 = obj2 instanceof PhaseContent ? (PhaseContent) obj2 : null;
                if (phaseContent2 != null) {
                    phaseContent2.addTo(arrayList);
                }
                if (i11 == lastIndex2) {
                    break;
                }
                i11++;
            }
        }
        j(arrayList);
        return arrayList;
    }

    private final b b(Object obj, Object obj2, CoroutineContext coroutineContext) {
        return PipelineContextKt.pipelineContextFor(obj, o(), obj2, coroutineContext, getDevelopmentMode());
    }

    private final boolean c(a aVar) {
        if (aVar.f69980c.isEmpty()) {
            return true;
        }
        int i10 = 0;
        if (!this.f69980c.isEmpty()) {
            return false;
        }
        List list = aVar.f69980c;
        int lastIndex = b0.getLastIndex(list);
        if (lastIndex >= 0) {
            while (true) {
                Object obj = list.get(i10);
                if (obj instanceof c) {
                    this.f69980c.add(obj);
                } else if (obj instanceof PhaseContent) {
                    PhaseContent phaseContent = (PhaseContent) obj;
                    this.f69980c.add(new PhaseContent(phaseContent.getPhase(), phaseContent.getRelation(), phaseContent.sharedInterceptors()));
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        this.f69981d += aVar.f69981d;
        m(aVar);
        return true;
    }

    private final PhaseContent d(c cVar) {
        List list = this.f69980c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj == cVar) {
                PhaseContent phaseContent = new PhaseContent(cVar, d.c.f69988a);
                list.set(i10, phaseContent);
                return phaseContent;
            }
            if (obj instanceof PhaseContent) {
                PhaseContent phaseContent2 = (PhaseContent) obj;
                if (phaseContent2.getPhase() == cVar) {
                    return phaseContent2;
                }
            }
        }
        return null;
    }

    private final int e(c cVar) {
        List list = this.f69980c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj == cVar || ((obj instanceof PhaseContent) && ((PhaseContent) obj).getPhase() == cVar)) {
                return i10;
            }
        }
        return -1;
    }

    private final List f() {
        return (List) this.interceptors$delegate;
    }

    private final boolean g(c cVar) {
        List list = this.f69980c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj == cVar) {
                return true;
            }
            if ((obj instanceof PhaseContent) && ((PhaseContent) obj).getPhase() == cVar) {
                return true;
            }
        }
        return false;
    }

    private final boolean h(Object obj, c cVar) throws InvalidPhaseException {
        d relation;
        if (obj == cVar) {
            relation = d.c.f69988a;
        } else {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.util.pipeline.PhaseContent<*, *>");
            relation = ((PhaseContent) obj).getRelation();
        }
        if (relation instanceof d.c) {
            addPhase(cVar);
            return true;
        }
        if (relation instanceof d.b) {
            d.b bVar = (d.b) relation;
            if (g(bVar.getRelativeTo())) {
                insertPhaseBefore(bVar.getRelativeTo(), cVar);
                return true;
            }
        }
        if (!(relation instanceof d.a)) {
            return false;
        }
        insertPhaseAfter(((d.a) relation).getRelativeTo(), cVar);
        return true;
    }

    private final void i(a aVar) {
        if (this.f69981d == 0) {
            m(aVar);
        } else {
            k();
        }
        for (Object obj : aVar.f69980c) {
            c phase = obj instanceof c ? (c) obj : null;
            if (phase == null) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.util.pipeline.PhaseContent<*, *>");
                phase = ((PhaseContent) obj).getPhase();
            }
            if (obj instanceof PhaseContent) {
                PhaseContent phaseContent = (PhaseContent) obj;
                if (!phaseContent.isEmpty()) {
                    PhaseContent phaseContentD = d(phase);
                    Intrinsics.checkNotNull(phaseContentD);
                    phaseContent.addTo(phaseContentD);
                    this.f69981d += phaseContent.getSize();
                }
            }
        }
    }

    private final void j(List list) {
        l(list);
        this.f69982e = false;
        this.f69983f = null;
    }

    private final void k() {
        l(null);
        this.f69982e = false;
        this.f69983f = null;
    }

    private final void l(List list) {
        this.interceptors$delegate = list;
    }

    private final void m(a aVar) {
        l(aVar.o());
        this.f69982e = true;
        this.f69983f = null;
    }

    private final void n(PhaseContent phaseContent) {
        l(phaseContent.sharedInterceptors());
        this.f69982e = false;
        this.f69983f = phaseContent.getPhase();
    }

    private final List o() {
        if (f() == null) {
            a();
        }
        this.f69982e = true;
        List listF = f();
        Intrinsics.checkNotNull(listF);
        return listF;
    }

    private final boolean p(c cVar, q qVar) {
        List listF = f();
        if (this.f69980c.isEmpty() || listF == null || this.f69982e || !TypeIntrinsics.isMutableList(listF)) {
            return false;
        }
        if (Intrinsics.areEqual(this.f69983f, cVar)) {
            listF.add(qVar);
            return true;
        }
        if (!Intrinsics.areEqual(cVar, b0.last(this.f69980c)) && e(cVar) != b0.getLastIndex(this.f69980c)) {
            return false;
        }
        PhaseContent phaseContentD = d(cVar);
        Intrinsics.checkNotNull(phaseContentD);
        phaseContentD.addInterceptor(qVar);
        listF.add(qVar);
        return true;
    }

    public final void addPhase(@NotNull c phase) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        if (g(phase)) {
            return;
        }
        this.f69980c.add(phase);
    }

    public void afterIntercepted() {
    }

    @Nullable
    public final Object execute(@NotNull Object obj, @NotNull Object obj2, @NotNull jc.c<Object> cVar) {
        return b(obj, obj2, cVar.getContext()).execute$ktor_utils(obj2, cVar);
    }

    @NotNull
    public final Attributes getAttributes() {
        return this.f69978a;
    }

    public boolean getDevelopmentMode() {
        return this.f69979b;
    }

    @NotNull
    public final List<c> getItems() {
        List list = this.f69980c;
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar == null) {
                PhaseContent phaseContent = obj instanceof PhaseContent ? (PhaseContent) obj : null;
                c phase = phaseContent != null ? phaseContent.getPhase() : null;
                Intrinsics.checkNotNull(phase);
                cVar = phase;
            }
            arrayList.add(cVar);
        }
        return arrayList;
    }

    public final void insertPhaseAfter(@NotNull c reference, @NotNull c phase) throws InvalidPhaseException {
        d relation;
        c relativeTo;
        Intrinsics.checkNotNullParameter(reference, "reference");
        Intrinsics.checkNotNullParameter(phase, "phase");
        if (g(phase)) {
            return;
        }
        int iE = e(reference);
        if (iE == -1) {
            throw new InvalidPhaseException("Phase " + reference + " was not registered for this pipeline");
        }
        int i10 = iE + 1;
        int lastIndex = b0.getLastIndex(this.f69980c);
        if (i10 <= lastIndex) {
            while (true) {
                Object obj = this.f69980c.get(i10);
                PhaseContent phaseContent = obj instanceof PhaseContent ? (PhaseContent) obj : null;
                if (phaseContent != null && (relation = phaseContent.getRelation()) != null) {
                    d.a aVar = relation instanceof d.a ? (d.a) relation : null;
                    if (aVar != null && (relativeTo = aVar.getRelativeTo()) != null && Intrinsics.areEqual(relativeTo, reference)) {
                        iE = i10;
                    }
                    if (i10 == lastIndex) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    break;
                }
            }
        }
        this.f69980c.add(iE + 1, new PhaseContent(phase, new d.a(reference)));
    }

    public final void insertPhaseBefore(@NotNull c reference, @NotNull c phase) throws InvalidPhaseException {
        Intrinsics.checkNotNullParameter(reference, "reference");
        Intrinsics.checkNotNullParameter(phase, "phase");
        if (g(phase)) {
            return;
        }
        int iE = e(reference);
        if (iE != -1) {
            this.f69980c.add(iE, new PhaseContent(phase, new d.b(reference)));
            return;
        }
        throw new InvalidPhaseException("Phase " + reference + " was not registered for this pipeline");
    }

    public final void intercept(@NotNull c phase, @NotNull q block) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(block, "block");
        PhaseContent phaseContentD = d(phase);
        if (phaseContentD == null) {
            throw new InvalidPhaseException("Phase " + phase + " was not registered for this pipeline");
        }
        if (p(phase, block)) {
            this.f69981d++;
            return;
        }
        phaseContentD.addInterceptor(block);
        this.f69981d++;
        k();
        afterIntercepted();
    }

    @NotNull
    public final List<q> interceptorsForPhase(@NotNull c phase) {
        Object next;
        Intrinsics.checkNotNullParameter(phase, "phase");
        List list = this.f69980c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof PhaseContent) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((PhaseContent) next).getPhase(), phase)) {
                break;
            }
        }
        PhaseContent phaseContent = (PhaseContent) next;
        List<q> listSharedInterceptors = phaseContent != null ? phaseContent.sharedInterceptors() : null;
        return listSharedInterceptors == null ? b0.emptyList() : listSharedInterceptors;
    }

    @NotNull
    public final List<q> interceptorsForTests$ktor_utils() {
        List<q> listF = f();
        return listF == null ? a() : listF;
    }

    public final boolean isEmpty() {
        return this.f69981d == 0;
    }

    public final void merge(@NotNull a from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (c(from)) {
            return;
        }
        mergePhases(from);
        i(from);
    }

    public final void mergePhases(@NotNull a from) {
        Intrinsics.checkNotNullParameter(from, "from");
        List mutableList = b0.toMutableList((Collection) from.f69980c);
        while (!mutableList.isEmpty()) {
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                c phase = next instanceof c ? (c) next : null;
                if (phase == null) {
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type io.ktor.util.pipeline.PhaseContent<*, *>");
                    phase = ((PhaseContent) next).getPhase();
                }
                if (g(phase)) {
                    it.remove();
                } else if (h(next, phase)) {
                    it.remove();
                }
            }
        }
    }

    @NotNull
    public final List<q> phaseInterceptors$ktor_utils(@NotNull c phase) {
        List<q> listSharedInterceptors;
        Intrinsics.checkNotNullParameter(phase, "phase");
        PhaseContent phaseContentD = d(phase);
        return (phaseContentD == null || (listSharedInterceptors = phaseContentD.sharedInterceptors()) == null) ? b0.emptyList() : listSharedInterceptors;
    }

    public final void resetFrom(@NotNull a from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.f69980c.clear();
        if (this.f69981d != 0) {
            throw new IllegalStateException("Check failed.");
        }
        c(from);
    }

    @NotNull
    public String toString() {
        return super.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull c phase, @NotNull List<? extends q> interceptors) {
        this(phase);
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Iterator<T> it = interceptors.iterator();
        while (it.hasNext()) {
            intercept(phase, (q) it.next());
        }
    }
}
