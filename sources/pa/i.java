package pa;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class i extends d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f81611a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull List<? extends d> sourceGrammars) {
        super(null);
        Intrinsics.checkNotNullParameter(sourceGrammars, "sourceGrammars");
        ArrayList arrayList = new ArrayList();
        for (Object obj : sourceGrammars) {
            if (obj instanceof i) {
                b0.addAll(arrayList, ((c) obj).getGrammars());
            } else {
                arrayList.add(obj);
            }
        }
        this.f81611a = arrayList;
    }

    @Override // pa.c
    @NotNull
    public List<d> getGrammars() {
        return this.f81611a;
    }
}
