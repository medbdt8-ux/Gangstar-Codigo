package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface SharingStarted {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f78811a = Companion.f78812a;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f78812a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SharingStarted f78813b = new t();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final SharingStarted f78814c = new StartedLazily();

        private Companion() {
        }

        public static /* synthetic */ SharingStarted WhileSubscribed$default(Companion companion, long j10, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = 0;
            }
            if ((i10 & 2) != 0) {
                j11 = Long.MAX_VALUE;
            }
            return companion.WhileSubscribed(j10, j11);
        }

        @NotNull
        public final SharingStarted WhileSubscribed(long j10, long j11) {
            return new StartedWhileSubscribed(j10, j11);
        }

        @NotNull
        public final SharingStarted getEagerly() {
            return f78813b;
        }

        @NotNull
        public final SharingStarted getLazily() {
            return f78814c;
        }
    }

    @NotNull
    e command(@NotNull u uVar);
}
