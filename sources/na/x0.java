package na;

import io.ktor.http.CodecsKt;
import io.ktor.http.Parameters;
import io.ktor.http.UrlDecodedParametersBuilderKt;
import io.ktor.util.StringValues;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class x0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f80069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f80070b;

    public x0(@NotNull h0 encodedParametersBuilder) {
        Intrinsics.checkNotNullParameter(encodedParametersBuilder, "encodedParametersBuilder");
        this.f80069a = encodedParametersBuilder;
        this.f80070b = encodedParametersBuilder.getCaseInsensitiveName();
    }

    @Override // na.h0, io.ktor.util.d0
    public void append(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f80069a.append(CodecsKt.encodeURLParameter$default(name, false, 1, null), CodecsKt.encodeURLParameterValue(value));
    }

    @Override // na.h0, io.ktor.util.d0
    public void appendAll(@NotNull StringValues stringValues) {
        Intrinsics.checkNotNullParameter(stringValues, "stringValues");
        UrlDecodedParametersBuilderKt.b(this.f80069a, stringValues);
    }

    @Override // na.h0, io.ktor.util.d0
    public void appendMissing(@NotNull StringValues stringValues) {
        Intrinsics.checkNotNullParameter(stringValues, "stringValues");
        this.f80069a.appendMissing(UrlDecodedParametersBuilderKt.encodeParameters(stringValues).build());
    }

    @Override // na.h0, io.ktor.util.d0
    public void clear() {
        this.f80069a.clear();
    }

    @Override // na.h0, io.ktor.util.d0
    public boolean contains(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f80069a.contains(CodecsKt.encodeURLParameter$default(name, false, 1, null));
    }

    @Override // na.h0, io.ktor.util.d0
    @NotNull
    public Set<Map.Entry<String, List<String>>> entries() {
        return UrlDecodedParametersBuilderKt.decodeParameters(this.f80069a).entries();
    }

    @Override // na.h0, io.ktor.util.d0
    @Nullable
    public String get(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str = this.f80069a.get(CodecsKt.encodeURLParameter$default(name, false, 1, null));
        if (str != null) {
            return CodecsKt.decodeURLQueryComponent$default(str, 0, 0, true, null, 11, null);
        }
        return null;
    }

    @Override // na.h0, io.ktor.util.d0
    @Nullable
    public List<String> getAll(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ArrayList arrayList = null;
        List all = this.f80069a.getAll(CodecsKt.encodeURLParameter$default(name, false, 1, null));
        if (all != null) {
            List list = all;
            arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(CodecsKt.decodeURLQueryComponent$default((String) it.next(), 0, 0, true, null, 11, null));
            }
        }
        return arrayList;
    }

    @Override // na.h0, io.ktor.util.d0
    public boolean getCaseInsensitiveName() {
        return this.f80070b;
    }

    @Override // na.h0, io.ktor.util.d0
    public boolean isEmpty() {
        return this.f80069a.isEmpty();
    }

    @Override // na.h0, io.ktor.util.d0
    @NotNull
    public Set<String> names() {
        Set setNames = this.f80069a.names();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(setNames, 10));
        Iterator it = setNames.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.decodeURLQueryComponent$default((String) it.next(), 0, 0, false, null, 15, null));
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @Override // na.h0, io.ktor.util.d0
    public void remove(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f80069a.remove(CodecsKt.encodeURLParameter$default(name, false, 1, null));
    }

    @Override // na.h0, io.ktor.util.d0
    public void removeKeysWithNoEntries() {
        this.f80069a.removeKeysWithNoEntries();
    }

    @Override // na.h0, io.ktor.util.d0
    public void set(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f80069a.set(CodecsKt.encodeURLParameter$default(name, false, 1, null), CodecsKt.encodeURLParameterValue(value));
    }

    @Override // na.h0, io.ktor.util.d0
    public void appendAll(@NotNull String name, @NotNull Iterable<String> values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        h0 h0Var = this.f80069a;
        String strEncodeURLParameter$default = CodecsKt.encodeURLParameter$default(name, false, 1, null);
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(values, 10));
        Iterator<String> it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.encodeURLParameterValue(it.next()));
        }
        h0Var.appendAll(strEncodeURLParameter$default, arrayList);
    }

    @Override // na.h0, io.ktor.util.d0
    public void appendMissing(@NotNull String name, @NotNull Iterable<String> values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        h0 h0Var = this.f80069a;
        String strEncodeURLParameter$default = CodecsKt.encodeURLParameter$default(name, false, 1, null);
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(values, 10));
        Iterator<String> it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.encodeURLParameterValue(it.next()));
        }
        h0Var.appendMissing(strEncodeURLParameter$default, arrayList);
    }

    @Override // na.h0, io.ktor.util.d0
    @NotNull
    public Parameters build() {
        return UrlDecodedParametersBuilderKt.decodeParameters(this.f80069a);
    }

    @Override // na.h0, io.ktor.util.d0
    public boolean contains(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.f80069a.contains(CodecsKt.encodeURLParameter$default(name, false, 1, null), CodecsKt.encodeURLParameterValue(value));
    }

    @Override // na.h0, io.ktor.util.d0
    public boolean remove(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.f80069a.remove(CodecsKt.encodeURLParameter$default(name, false, 1, null), CodecsKt.encodeURLParameterValue(value));
    }
}
