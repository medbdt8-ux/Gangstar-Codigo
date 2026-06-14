package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface f extends u0 {

    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final oc.l f78618a;

        public a(@NotNull oc.l lVar) {
            this.f78618a = lVar;
        }

        @Override // kotlinx.coroutines.f
        public void invoke(@Nullable Throwable th) {
            this.f78618a.invoke(th);
        }

        @NotNull
        public String toString() {
            return "CancelHandler.UserSupplied[" + DebugStringsKt.getClassSimpleName(this.f78618a) + '@' + DebugStringsKt.getHexAddress(this) + ']';
        }
    }

    void invoke(@Nullable Throwable th);
}
