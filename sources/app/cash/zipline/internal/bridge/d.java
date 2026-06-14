package app.cash.zipline.internal.bridge;

import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f4809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f4811c;

    public d(@NotNull x value, @NotNull String json, @NotNull List<String> serviceNames) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(serviceNames, "serviceNames");
        this.f4809a = value;
        this.f4810b = json;
        this.f4811c = kotlin.collections.b0.toList(serviceNames);
    }

    @Nullable
    public final g.b getCallResult() {
        Result<Object> resultM4397getResultxLWZpok = this.f4809a.m4397getResultxLWZpok();
        if (resultM4397getResultxLWZpok != null) {
            return new g.b(resultM4397getResultxLWZpok.m8239unboximpl(), this.f4810b, this.f4811c);
        }
        return null;
    }

    @NotNull
    public final String getJson() {
        return this.f4810b;
    }

    @NotNull
    public final List<String> getServiceNames() {
        return this.f4811c;
    }

    @NotNull
    public final x getValue() {
        return this.f4809a;
    }
}
