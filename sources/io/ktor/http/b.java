package io.ktor.http;

import io.ktor.http.Parameters;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements Parameters {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f69513d = new b();

    private b() {
    }

    @Override // io.ktor.http.Parameters, io.ktor.util.StringValues
    public boolean contains(@NotNull String str) {
        return Parameters.DefaultImpls.contains(this, str);
    }

    @Override // io.ktor.http.Parameters, io.ktor.util.StringValues
    @NotNull
    public Set<Map.Entry<String, List<String>>> entries() {
        return s0.emptySet();
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof Parameters) && ((Parameters) obj).isEmpty();
    }

    @Override // io.ktor.http.Parameters, io.ktor.util.StringValues
    public void forEach(@NotNull p pVar) {
        Parameters.DefaultImpls.forEach(this, pVar);
    }

    @Override // io.ktor.http.Parameters, io.ktor.util.StringValues
    @Nullable
    public String get(@NotNull String str) {
        return Parameters.DefaultImpls.get(this, str);
    }

    @Override // io.ktor.http.Parameters, io.ktor.util.StringValues
    @Nullable
    public List<String> getAll(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }

    @Override // io.ktor.http.Parameters, io.ktor.util.StringValues
    public boolean getCaseInsensitiveName() {
        return true;
    }

    @Override // io.ktor.http.Parameters, io.ktor.util.StringValues
    public boolean isEmpty() {
        return true;
    }

    @Override // io.ktor.http.Parameters, io.ktor.util.StringValues
    @NotNull
    public Set<String> names() {
        return s0.emptySet();
    }

    @NotNull
    public String toString() {
        return "Parameters " + entries();
    }

    @Override // io.ktor.http.Parameters, io.ktor.util.StringValues
    public boolean contains(@NotNull String str, @NotNull String str2) {
        return Parameters.DefaultImpls.contains(this, str, str2);
    }
}
