package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.selects.SelectImplementation;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class k extends SelectImplementation {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f79100h;

    public k(@NotNull CoroutineContext coroutineContext) {
        super(coroutineContext);
        this.f79100h = new ArrayList();
    }

    static /* synthetic */ Object o(k kVar, jc.c cVar) {
        kVar.p();
        return super.doSelect(cVar);
    }

    private final void p() {
        try {
            Collections.shuffle(this.f79100h);
            Iterator it = this.f79100h.iterator();
            while (it.hasNext()) {
                SelectImplementation.register$default(this, (SelectImplementation.a) it.next(), false, 1, null);
            }
        } finally {
            this.f79100h.clear();
        }
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation
    @Nullable
    public Object doSelect(@NotNull jc.c<Object> cVar) {
        return o(this, cVar);
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.SelectBuilder
    public void invoke(@NotNull b bVar, @NotNull l lVar) {
        this.f79100h.add(new SelectImplementation.a(bVar.getClauseObject(), bVar.getRegFunc(), bVar.getProcessResFunc(), SelectKt.getPARAM_CLAUSE_0(), lVar, bVar.getOnCancellationConstructor()));
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.SelectBuilder
    public <Q> void invoke(@NotNull d dVar, @NotNull p pVar) {
        this.f79100h.add(new SelectImplementation.a(dVar.getClauseObject(), dVar.getRegFunc(), dVar.getProcessResFunc(), null, pVar, dVar.getOnCancellationConstructor()));
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.SelectBuilder
    public <P, Q> void invoke(@NotNull f fVar, P p10, @NotNull p pVar) {
        this.f79100h.add(new SelectImplementation.a(fVar.getClauseObject(), fVar.getRegFunc(), fVar.getProcessResFunc(), p10, pVar, fVar.getOnCancellationConstructor()));
    }
}
