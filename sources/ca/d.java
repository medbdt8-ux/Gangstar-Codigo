package ca;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface d {
    void cancel(@NotNull Runnable runnable);

    default void execute(@NotNull Runnable task) throws Throwable {
        Intrinsics.checkNotNullParameter(task, "task");
        schedule(task, 0L);
    }

    default boolean executeSafely(@NotNull Runnable task) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(task, "task");
        try {
            execute(task);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    void schedule(@NotNull Runnable runnable, long j10) throws Throwable;

    default void schedule(@NotNull Runnable task, long j10, @NotNull TimeUnit timeUnit) throws Throwable {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        schedule(task, timeUnit.toMillis(j10));
    }

    default boolean scheduleSafely(@NotNull Runnable task, long j10) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(task, "task");
        try {
            schedule(task, j10);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    default boolean scheduleSafely(@NotNull Runnable task, long j10, @NotNull TimeUnit timeUnit) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        try {
            schedule(task, j10, timeUnit);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }
}
