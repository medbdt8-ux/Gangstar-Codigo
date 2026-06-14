package androidx.compose.foundation.text;

import androidx.compose.runtime.internal.StabilityInferred;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class KeyboardActions {
    public static final int $stable = 0;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final KeyboardActions Default = new KeyboardActions(null, null, null, null, null, null, 63, null);

    @Nullable
    private final l onDone;

    @Nullable
    private final l onGo;

    @Nullable
    private final l onNext;

    @Nullable
    private final l onPrevious;

    @Nullable
    private final l onSearch;

    @Nullable
    private final l onSend;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final KeyboardActions getDefault() {
            return KeyboardActions.Default;
        }

        private Companion() {
        }
    }

    public KeyboardActions() {
        this(null, null, null, null, null, null, 63, null);
    }

    @Nullable
    public final l getOnDone() {
        return this.onDone;
    }

    @Nullable
    public final l getOnGo() {
        return this.onGo;
    }

    @Nullable
    public final l getOnNext() {
        return this.onNext;
    }

    @Nullable
    public final l getOnPrevious() {
        return this.onPrevious;
    }

    @Nullable
    public final l getOnSearch() {
        return this.onSearch;
    }

    @Nullable
    public final l getOnSend() {
        return this.onSend;
    }

    public KeyboardActions(@Nullable l lVar, @Nullable l lVar2, @Nullable l lVar3, @Nullable l lVar4, @Nullable l lVar5, @Nullable l lVar6) {
        this.onDone = lVar;
        this.onGo = lVar2;
        this.onNext = lVar3;
        this.onPrevious = lVar4;
        this.onSearch = lVar5;
        this.onSend = lVar6;
    }

    public /* synthetic */ KeyboardActions(l lVar, l lVar2, l lVar3, l lVar4, l lVar5, l lVar6, int i10, kotlin.jvm.internal.l lVar7) {
        this((i10 & 1) != 0 ? null : lVar, (i10 & 2) != 0 ? null : lVar2, (i10 & 4) != 0 ? null : lVar3, (i10 & 8) != 0 ? null : lVar4, (i10 & 16) != 0 ? null : lVar5, (i10 & 32) != 0 ? null : lVar6);
    }
}
