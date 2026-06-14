package kotlin;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
public class LazyKt__LazyKt extends LazyKt__LazyJVMKt {
    @NotNull
    public static <T> f lazyOf(T t10) {
        return new InitializedLazyImpl(t10);
    }
}
