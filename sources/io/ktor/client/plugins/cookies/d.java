package io.ktor.client.plugins.cookies;

import io.ktor.http.Cookie;
import io.ktor.http.Url;
import java.io.Closeable;
import java.util.List;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface d extends Closeable {
    @Nullable
    Object addCookie(@NotNull Url url, @NotNull Cookie cookie, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object get(@NotNull Url url, @NotNull jc.c<? super List<Cookie>> cVar);
}
