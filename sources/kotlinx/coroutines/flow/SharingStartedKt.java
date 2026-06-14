package kotlinx.coroutines.flow;

import kotlin.time.Duration;
import kotlinx.coroutines.flow.SharingStarted;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SharingStartedKt {
    @NotNull
    /* JADX INFO: renamed from: WhileSubscribed-5qebJ5I, reason: not valid java name */
    public static final SharingStarted m8851WhileSubscribed5qebJ5I(@NotNull SharingStarted.Companion companion, long j10, long j11) {
        return new StartedWhileSubscribed(Duration.m8709getInWholeMillisecondsimpl(j10), Duration.m8709getInWholeMillisecondsimpl(j11));
    }

    /* JADX INFO: renamed from: WhileSubscribed-5qebJ5I$default, reason: not valid java name */
    public static /* synthetic */ SharingStarted m8852WhileSubscribed5qebJ5I$default(SharingStarted.Companion companion, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = Duration.f78311b.m8763getZEROUwyO8pc();
        }
        if ((i10 & 2) != 0) {
            j11 = Duration.f78311b.m8761getINFINITEUwyO8pc();
        }
        return m8851WhileSubscribed5qebJ5I(companion, j10, j11);
    }
}
