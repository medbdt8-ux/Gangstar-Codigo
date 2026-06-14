package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
public class SequencesKt__SequenceBuilderKt {

    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oc.p f78070a;

        public a(oc.p pVar) {
            this.f78070a = pVar;
        }

        @Override // kotlin.sequences.f
        public Iterator<T> iterator() {
            return i.iterator(this.f78070a);
        }
    }

    @NotNull
    public static <T> Iterator<T> iterator(@NotNull oc.p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        g gVar = new g();
        gVar.setNextStep(kotlin.coroutines.intrinsics.a.createCoroutineUnintercepted(block, gVar, gVar));
        return gVar;
    }

    @NotNull
    public static <T> f sequence(@NotNull oc.p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new a(block);
    }
}
