package io.ktor.client.request.forms;

import com.applovin.shadow.okhttp3.HttpUrl;
import io.ktor.http.Headers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FormBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f69171a = new ArrayList();

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, Object obj, Headers headers, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        formBuilder.append(str, obj, headers);
    }

    public static /* synthetic */ void appendInput$default(FormBuilder formBuilder, String str, Headers headers, Long l10, oc.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        if ((i10 & 4) != 0) {
            l10 = null;
        }
        formBuilder.appendInput(str, headers, l10, aVar);
    }

    public final <T> void append(@NotNull String key, @NotNull T value, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f69171a.add(new FormPart(key, value, headers));
    }

    public final void appendInput(@NotNull String key, @NotNull Headers headers, @Nullable Long l10, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(block, "block");
        this.f69171a.add(new FormPart(key, new m(l10, block), headers));
    }

    @NotNull
    public final List<FormPart<?>> build$ktor_client_core() {
        return this.f69171a;
    }

    public final void append(@NotNull String key, @NotNull String value, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f69171a.add(new FormPart(key, value, headers));
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, String str2, Headers headers, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        formBuilder.append(str, str2, headers);
    }

    public final void append(@NotNull String key, @NotNull Number value, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f69171a.add(new FormPart(key, value, headers));
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, Number number, Headers headers, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        formBuilder.append(str, number, headers);
    }

    public final void append(@NotNull String key, boolean z10, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f69171a.add(new FormPart(key, Boolean.valueOf(z10), headers));
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, boolean z10, Headers headers, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        formBuilder.append(str, z10, headers);
    }

    public final void append(@NotNull String key, @NotNull byte[] value, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f69171a.add(new FormPart(key, value, headers));
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, byte[] bArr, Headers headers, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        formBuilder.append(str, bArr, headers);
    }

    public final void append(@NotNull String key, @NotNull m value, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f69171a.add(new FormPart(key, value, headers));
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, m mVar, Headers headers, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        formBuilder.append(str, mVar, headers);
    }

    public final void append(@NotNull String key, @NotNull Source value, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f69171a.add(new FormPart(key, value, headers));
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, Source source, Headers headers, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        formBuilder.append(str, source, headers);
    }

    public final void append(@NotNull String key, @NotNull Iterable<String> values, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (kotlin.text.j.endsWith$default(key, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, false, 2, (Object) null)) {
            Iterator<String> it = values.iterator();
            while (it.hasNext()) {
                this.f69171a.add(new FormPart(key, it.next(), headers));
            }
            return;
        }
        throw new IllegalArgumentException(("Array parameter must be suffixed with square brackets ie `" + key + "[]`").toString());
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, Iterable iterable, Headers headers, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        formBuilder.append(str, (Iterable<String>) iterable, headers);
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, String[] strArr, Headers headers, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        formBuilder.append(str, strArr, headers);
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, a aVar, Headers headers, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        formBuilder.append(str, aVar, headers);
    }

    public final void append(@NotNull String key, @NotNull String[] values, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(headers, "headers");
        append(key, kotlin.collections.n.asIterable(values), headers);
    }

    public final void append(@NotNull String key, @NotNull a value, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f69171a.add(new FormPart(key, value, headers));
    }

    public final <T> void append(@NotNull FormPart<T> part) {
        Intrinsics.checkNotNullParameter(part, "part");
        this.f69171a.add(part);
    }
}
