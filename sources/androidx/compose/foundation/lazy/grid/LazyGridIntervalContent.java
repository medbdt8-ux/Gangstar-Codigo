package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.internal.Intrinsics;
import oc.l;
import oc.p;
import oc.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class LazyGridIntervalContent {

    @NotNull
    private final r item;

    @Nullable
    private final l key;

    @NotNull
    private final p span;

    @NotNull
    private final l type;

    public LazyGridIntervalContent(@Nullable l lVar, @NotNull p span, @NotNull l type, @NotNull r item) {
        Intrinsics.checkNotNullParameter(span, "span");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(item, "item");
        this.key = lVar;
        this.span = span;
        this.type = type;
        this.item = item;
    }

    @NotNull
    public final r getItem() {
        return this.item;
    }

    @Nullable
    public final l getKey() {
        return this.key;
    }

    @NotNull
    public final p getSpan() {
        return this.span;
    }

    @NotNull
    public final l getType() {
        return this.type;
    }
}
