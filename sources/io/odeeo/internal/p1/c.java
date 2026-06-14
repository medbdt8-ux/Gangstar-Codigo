package io.odeeo.internal.p1;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f73953a;

    public c(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f73953a = data;
    }

    public static /* synthetic */ c copy$default(c cVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.getData();
        }
        return cVar.copy(str);
    }

    @NotNull
    public final String component1() {
        return getData();
    }

    @NotNull
    public final c copy(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new c(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.areEqual(getData(), ((c) obj).getData());
    }

    @Override // io.odeeo.internal.p1.a
    @NotNull
    public String getData() {
        return this.f73953a;
    }

    public int hashCode() {
        return getData().hashCode();
    }

    @NotNull
    public String toString() {
        return "HtmlAdContent(data=" + getData() + ')';
    }
}
