package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ChildHandle extends z {

    public static final class DefaultImpls {
        public static /* synthetic */ void getParent$annotations() {
        }
    }

    boolean childCancelled(@NotNull Throwable th);

    @Override // kotlinx.coroutines.z
    /* synthetic */ void dispose();

    @Nullable
    Job getParent();
}
