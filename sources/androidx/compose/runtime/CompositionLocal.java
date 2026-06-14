package androidx.compose.runtime;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Stable
public abstract class CompositionLocal<T> {
    public static final int $stable = 0;

    @NotNull
    private final ValueHolder<T> defaultValueHolder;

    public /* synthetic */ CompositionLocal(oc.a aVar, l lVar) {
        this(aVar);
    }

    public static /* synthetic */ void getCurrent$annotations() {
    }

    @Composable
    @ReadOnlyComposable
    public final T getCurrent(@Nullable Composer composer, int i10) {
        return (T) composer.consume(this);
    }

    @NotNull
    public ValueHolder<T> getDefaultValueHolder$runtime_release() {
        return this.defaultValueHolder;
    }

    @NotNull
    public abstract ValueHolder<T> updatedStateOf$runtime_release(@NotNull ProvidedValue<T> providedValue, @Nullable ValueHolder<T> valueHolder);

    private CompositionLocal(oc.a aVar) {
        this.defaultValueHolder = new LazyValueHolder(aVar);
    }
}
