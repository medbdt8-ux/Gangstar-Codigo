package androidx.work.impl;

import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface StartStopTokens {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static /* synthetic */ StartStopTokens create$default(Companion companion, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = true;
            }
            return companion.create(z10);
        }

        @NotNull
        public final StartStopTokens create() {
            return create$default(this, false, 1, null);
        }

        @NotNull
        public final StartStopTokens create(boolean z10) {
            StartStopTokensImpl startStopTokensImpl = new StartStopTokensImpl();
            return z10 ? new SynchronizedStartStopTokensImpl(startStopTokensImpl) : startStopTokensImpl;
        }
    }

    @NotNull
    static StartStopTokens create() {
        return Companion.create();
    }

    boolean contains(@NotNull WorkGenerationalId workGenerationalId);

    @Nullable
    StartStopToken remove(@NotNull WorkGenerationalId workGenerationalId);

    @Nullable
    default StartStopToken remove(@NotNull WorkSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return remove(WorkSpecKt.generationalId(spec));
    }

    @NotNull
    List<StartStopToken> remove(@NotNull String str);

    @NotNull
    StartStopToken tokenFor(@NotNull WorkGenerationalId workGenerationalId);

    @NotNull
    default StartStopToken tokenFor(@NotNull WorkSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return tokenFor(WorkSpecKt.generationalId(spec));
    }

    @NotNull
    static StartStopTokens create(boolean z10) {
        return Companion.create(z10);
    }
}
