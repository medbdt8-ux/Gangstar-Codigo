package io.ktor.http.cio;

import io.ktor.http.Headers;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CIOHeaders implements Headers {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HttpHeadersMap f69517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.f f69518e;

    /* JADX INFO: Access modifiers changed from: private */
    final class a implements Map.Entry, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f69519a;

        public a(int i10) {
            this.f69519a = i10;
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object setValue(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map.Entry
        @NotNull
        public String getKey() {
            return CIOHeaders.this.f69517d.nameAtOffset(this.f69519a).toString();
        }

        @Override // java.util.Map.Entry
        @NotNull
        public List<String> getValue() {
            return b0.listOf(CIOHeaders.this.f69517d.valueAtOffset(this.f69519a).toString());
        }

        public List<String> setValue(List<String> list) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public CIOHeaders(@NotNull HttpHeadersMap headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f69517d = headers;
        this.f69518e = kotlin.g.lazy(LazyThreadSafetyMode.f77506c, new oc.a() { // from class: io.ktor.http.cio.a
            @Override // oc.a
            public final Object invoke() {
                return CIOHeaders.g(this.f69549a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a d(CIOHeaders cIOHeaders, int i10) {
        return cIOHeaders.new a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e(CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    private final Set f() {
        return (Set) this.f69518e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkedHashSet g(CIOHeaders cIOHeaders) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(cIOHeaders.f69517d.getSize());
        Iterator<Object> it = cIOHeaders.f69517d.offsets().iterator();
        while (it.hasNext()) {
            linkedHashSet.add(cIOHeaders.f69517d.nameAtOffset(((Number) it.next()).intValue()).toString());
        }
        return linkedHashSet;
    }

    @Override // io.ktor.http.Headers, io.ktor.util.StringValues
    public boolean contains(@NotNull String str) {
        return Headers.DefaultImpls.contains(this, str);
    }

    @Override // io.ktor.http.Headers, io.ktor.util.StringValues
    @NotNull
    public Set<Map.Entry<String, List<String>>> entries() {
        return kotlin.sequences.i.toSet(kotlin.sequences.i.map(this.f69517d.offsets(), new oc.l() { // from class: io.ktor.http.cio.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return CIOHeaders.d(this.f69550a, ((Integer) obj).intValue());
            }
        }));
    }

    @Override // io.ktor.http.Headers, io.ktor.util.StringValues
    public void forEach(@NotNull oc.p pVar) {
        Headers.DefaultImpls.forEach(this, pVar);
    }

    @Override // io.ktor.http.Headers, io.ktor.util.StringValues
    @Nullable
    public String get(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        CharSequence charSequence = this.f69517d.get(name);
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // io.ktor.http.Headers, io.ktor.util.StringValues
    @Nullable
    public List<String> getAll(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List<String> list = kotlin.sequences.i.toList(kotlin.sequences.i.map(this.f69517d.getAll(name), new oc.l() { // from class: io.ktor.http.cio.c
            @Override // oc.l
            public final Object invoke(Object obj) {
                return CIOHeaders.e((CharSequence) obj);
            }
        }));
        if (list.isEmpty()) {
            return null;
        }
        return list;
    }

    @Override // io.ktor.http.Headers, io.ktor.util.StringValues
    public boolean getCaseInsensitiveName() {
        return true;
    }

    @Override // io.ktor.http.Headers, io.ktor.util.StringValues
    public boolean isEmpty() {
        return this.f69517d.getSize() == 0;
    }

    @Override // io.ktor.http.Headers, io.ktor.util.StringValues
    @NotNull
    public Set<String> names() {
        return f();
    }

    @Override // io.ktor.http.Headers, io.ktor.util.StringValues
    public boolean contains(@NotNull String str, @NotNull String str2) {
        return Headers.DefaultImpls.contains(this, str, str2);
    }
}
