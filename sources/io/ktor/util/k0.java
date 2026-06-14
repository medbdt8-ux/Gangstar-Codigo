package io.ktor.util;

import com.ironsource.D5;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class k0 implements StringValues {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f69949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f69950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f69951f;

    public static final class a implements Map.Entry, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f69952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f69953b;

        a(k0 k0Var) {
            this.f69952a = k0Var.getName();
            this.f69953b = k0Var.getValues();
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (Intrinsics.areEqual(entry.getKey(), getKey()) && Intrinsics.areEqual(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return getKey().hashCode() ^ getValue().hashCode();
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object setValue(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public String toString() {
            return getKey() + D5.T + getValue();
        }

        @Override // java.util.Map.Entry
        public String getKey() {
            return this.f69952a;
        }

        @Override // java.util.Map.Entry
        public List<String> getValue() {
            return this.f69953b;
        }

        public List<String> setValue(List<String> list) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public k0(boolean z10, @NotNull String name, @NotNull List<String> values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        this.f69949d = z10;
        this.f69950e = name;
        this.f69951f = values;
    }

    @Override // io.ktor.util.StringValues
    public boolean contains(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return kotlin.text.j.equals(name, this.f69950e, getCaseInsensitiveName());
    }

    @Override // io.ktor.util.StringValues
    @NotNull
    public Set<Map.Entry<String, List<String>>> entries() {
        return s0.setOf(new a(this));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StringValues)) {
            return false;
        }
        StringValues stringValues = (StringValues) obj;
        if (getCaseInsensitiveName() != stringValues.getCaseInsensitiveName()) {
            return false;
        }
        return StringValuesKt.d(entries(), stringValues.entries());
    }

    @Override // io.ktor.util.StringValues
    public void forEach(@NotNull oc.p body) {
        Intrinsics.checkNotNullParameter(body, "body");
        body.invoke(this.f69950e, this.f69951f);
    }

    @Override // io.ktor.util.StringValues
    @Nullable
    public String get(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (kotlin.text.j.equals(name, this.f69950e, getCaseInsensitiveName())) {
            return (String) kotlin.collections.b0.firstOrNull(this.f69951f);
        }
        return null;
    }

    @Override // io.ktor.util.StringValues
    @Nullable
    public List<String> getAll(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (kotlin.text.j.equals(this.f69950e, name, getCaseInsensitiveName())) {
            return this.f69951f;
        }
        return null;
    }

    @Override // io.ktor.util.StringValues
    public boolean getCaseInsensitiveName() {
        return this.f69949d;
    }

    @NotNull
    public final String getName() {
        return this.f69950e;
    }

    @NotNull
    public final List<String> getValues() {
        return this.f69951f;
    }

    public int hashCode() {
        return StringValuesKt.e(entries(), Boolean.hashCode(getCaseInsensitiveName()) * 31);
    }

    @Override // io.ktor.util.StringValues
    public boolean isEmpty() {
        return false;
    }

    @Override // io.ktor.util.StringValues
    @NotNull
    public Set<String> names() {
        return s0.setOf(this.f69950e);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("StringValues(case=");
        sb2.append(!getCaseInsensitiveName());
        sb2.append(") ");
        sb2.append(entries());
        return sb2.toString();
    }

    @Override // io.ktor.util.StringValues
    public boolean contains(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return kotlin.text.j.equals(name, this.f69950e, getCaseInsensitiveName()) && this.f69951f.contains(value);
    }
}
