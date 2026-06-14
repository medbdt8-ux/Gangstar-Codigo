package coil.request;

import coil.util.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Parameters implements Iterable<Pair<? extends String, ? extends b>>, pc.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5759b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Parameters f5760c = new Parameters();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f5761a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f5762a;

        public Builder() {
            this.f5762a = new LinkedHashMap();
        }

        public static /* synthetic */ Builder set$default(Builder builder, String str, Object obj, String str2, int i10, Object obj2) {
            if ((i10 & 4) != 0) {
                str2 = obj != null ? obj.toString() : null;
            }
            return builder.set(str, obj, str2);
        }

        @NotNull
        public final Parameters build() {
            return new Parameters(Collections.toImmutableMap(this.f5762a), null);
        }

        @NotNull
        public final Builder remove(@NotNull String str) {
            this.f5762a.remove(str);
            return this;
        }

        @NotNull
        public final Builder set(@NotNull String str, @Nullable Object obj) {
            return set$default(this, str, obj, null, 4, null);
        }

        @NotNull
        public final Builder set(@NotNull String str, @Nullable Object obj, @Nullable String str2) {
            this.f5762a.put(str, new b(obj, str2));
            return this;
        }

        public Builder(@NotNull Parameters parameters) {
            this.f5762a = o0.toMutableMap(parameters.f5761a);
        }
    }

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f5763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5764b;

        public b(@Nullable Object obj, @Nullable String str) {
            this.f5763a = obj;
            this.f5764b = str;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Intrinsics.areEqual(this.f5763a, bVar.f5763a) && Intrinsics.areEqual(this.f5764b, bVar.f5764b)) {
                    return true;
                }
            }
            return false;
        }

        @Nullable
        public final String getMemoryCacheKey() {
            return this.f5764b;
        }

        @Nullable
        public final Object getValue() {
            return this.f5763a;
        }

        public int hashCode() {
            Object obj = this.f5763a;
            int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
            String str = this.f5764b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Entry(value=" + this.f5763a + ", memoryCacheKey=" + this.f5764b + ')';
        }
    }

    public /* synthetic */ Parameters(Map map, l lVar) {
        this(map);
    }

    @Nullable
    public final b entry(@NotNull String str) {
        return (b) this.f5761a.get(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Parameters) && Intrinsics.areEqual(this.f5761a, ((Parameters) obj).f5761a);
    }

    public int hashCode() {
        return this.f5761a.hashCode();
    }

    public final boolean isEmpty() {
        return this.f5761a.isEmpty();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Pair<? extends String, ? extends b>> iterator() {
        Map map = this.f5761a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(TuplesKt.to((String) entry.getKey(), (b) entry.getValue()));
        }
        return arrayList.iterator();
    }

    @Nullable
    public final String memoryCacheKey(@NotNull String str) {
        b bVar = (b) this.f5761a.get(str);
        if (bVar != null) {
            return bVar.getMemoryCacheKey();
        }
        return null;
    }

    @NotNull
    public final Map<String, String> memoryCacheKeys() {
        if (isEmpty()) {
            return o0.emptyMap();
        }
        Map map = this.f5761a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String memoryCacheKey = ((b) entry.getValue()).getMemoryCacheKey();
            if (memoryCacheKey != null) {
                linkedHashMap.put(entry.getKey(), memoryCacheKey);
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final Builder newBuilder() {
        return new Builder(this);
    }

    public final int size() {
        return this.f5761a.size();
    }

    @NotNull
    public String toString() {
        return "Parameters(entries=" + this.f5761a + ')';
    }

    @Nullable
    public final <T> T value(@NotNull String str) {
        b bVar = (b) this.f5761a.get(str);
        if (bVar != null) {
            return (T) bVar.getValue();
        }
        return null;
    }

    @NotNull
    public final Map<String, Object> values() {
        if (isEmpty()) {
            return o0.emptyMap();
        }
        Map map = this.f5761a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((b) entry.getValue()).getValue());
        }
        return linkedHashMap;
    }

    private Parameters(Map map) {
        this.f5761a = map;
    }

    public Parameters() {
        this(o0.emptyMap());
    }
}
