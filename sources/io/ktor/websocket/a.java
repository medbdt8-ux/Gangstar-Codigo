package io.ktor.websocket;

import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f70236a = new a();

    private a() {
    }

    @Override // kotlinx.coroutines.z
    public void dispose() {
    }

    public boolean equals(@Nullable Object obj) {
        return this == obj || (obj instanceof a);
    }

    public int hashCode() {
        return 207988788;
    }

    @NotNull
    public String toString() {
        return "NonDisposableHandle";
    }
}
