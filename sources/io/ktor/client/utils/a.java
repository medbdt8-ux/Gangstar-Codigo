package io.ktor.client.utils;

import io.ktor.http.content.OutgoingContent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends OutgoingContent.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f69248b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f69249c = 0;

    private a() {
    }

    public boolean equals(@Nullable Object obj) {
        return this == obj || (obj instanceof a);
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public Long getContentLength() {
        return Long.valueOf(f69249c);
    }

    public int hashCode() {
        return 1450860306;
    }

    @NotNull
    public String toString() {
        return "EmptyContent";
    }
}
