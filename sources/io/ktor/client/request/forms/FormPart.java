package io.ktor.client.request.forms;

import io.ktor.http.Headers;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FormPart<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f69181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Headers f69182c;

    public FormPart(@NotNull String key, @NotNull T value, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f69180a = key;
        this.f69181b = value;
        this.f69182c = headers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FormPart copy$default(FormPart formPart, String str, Object obj, Headers headers, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = formPart.f69180a;
        }
        if ((i10 & 2) != 0) {
            obj = formPart.f69181b;
        }
        if ((i10 & 4) != 0) {
            headers = formPart.f69182c;
        }
        return formPart.copy(str, obj, headers);
    }

    @NotNull
    public final String component1() {
        return this.f69180a;
    }

    @NotNull
    public final T component2() {
        return (T) this.f69181b;
    }

    @NotNull
    public final Headers component3() {
        return this.f69182c;
    }

    @NotNull
    public final FormPart<T> copy(@NotNull String key, @NotNull T value, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new FormPart<>(key, value, headers);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FormPart)) {
            return false;
        }
        FormPart formPart = (FormPart) obj;
        return Intrinsics.areEqual(this.f69180a, formPart.f69180a) && Intrinsics.areEqual(this.f69181b, formPart.f69181b) && Intrinsics.areEqual(this.f69182c, formPart.f69182c);
    }

    @NotNull
    public final Headers getHeaders() {
        return this.f69182c;
    }

    @NotNull
    public final String getKey() {
        return this.f69180a;
    }

    @NotNull
    public final T getValue() {
        return (T) this.f69181b;
    }

    public int hashCode() {
        return (((this.f69180a.hashCode() * 31) + this.f69181b.hashCode()) * 31) + this.f69182c.hashCode();
    }

    @NotNull
    public String toString() {
        return "FormPart(key=" + this.f69180a + ", value=" + this.f69181b + ", headers=" + this.f69182c + ')';
    }

    public /* synthetic */ FormPart(String str, Object obj, Headers headers, int i10, kotlin.jvm.internal.l lVar) {
        this(str, obj, (i10 & 4) != 0 ? Headers.f69367a.getEmpty() : headers);
    }
}
