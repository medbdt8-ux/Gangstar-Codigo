package io.ktor.http.content;

import io.ktor.http.Headers;
import na.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface q {
    void appendHeadersTo(@NotNull x xVar);

    @NotNull
    VersionCheckResult check(@NotNull Headers headers);
}
