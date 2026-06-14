package na;

import io.ktor.http.Parameters;
import io.ktor.util.StringValues;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface h0 extends io.ktor.util.d0 {
    @Override // io.ktor.util.d0
    /* synthetic */ void append(@NotNull String str, @NotNull String str2);

    @Override // io.ktor.util.d0
    /* synthetic */ void appendAll(@NotNull StringValues stringValues);

    @Override // io.ktor.util.d0
    /* synthetic */ void appendAll(@NotNull String str, @NotNull Iterable iterable);

    @Override // io.ktor.util.d0
    /* synthetic */ void appendMissing(@NotNull StringValues stringValues);

    @Override // io.ktor.util.d0
    /* synthetic */ void appendMissing(@NotNull String str, @NotNull Iterable iterable);

    @Override // io.ktor.util.d0
    @NotNull
    Parameters build();

    @Override // io.ktor.util.d0
    @NotNull
    /* synthetic */ StringValues build();

    @Override // io.ktor.util.d0
    /* synthetic */ void clear();

    @Override // io.ktor.util.d0
    /* synthetic */ boolean contains(@NotNull String str);

    @Override // io.ktor.util.d0
    /* synthetic */ boolean contains(@NotNull String str, @NotNull String str2);

    @Override // io.ktor.util.d0
    @NotNull
    /* synthetic */ Set entries();

    @Override // io.ktor.util.d0
    @Nullable
    /* synthetic */ String get(@NotNull String str);

    @Override // io.ktor.util.d0
    @Nullable
    /* synthetic */ List getAll(@NotNull String str);

    @Override // io.ktor.util.d0
    /* synthetic */ boolean getCaseInsensitiveName();

    @Override // io.ktor.util.d0
    /* synthetic */ boolean isEmpty();

    @Override // io.ktor.util.d0
    @NotNull
    /* synthetic */ Set names();

    @Override // io.ktor.util.d0
    /* synthetic */ void remove(@NotNull String str);

    @Override // io.ktor.util.d0
    /* synthetic */ boolean remove(@NotNull String str, @NotNull String str2);

    @Override // io.ktor.util.d0
    /* synthetic */ void removeKeysWithNoEntries();

    @Override // io.ktor.util.d0
    /* synthetic */ void set(@NotNull String str, @NotNull String str2);
}
