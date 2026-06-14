package coil.request;

import coil.util.Collections;
import java.util.Map;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Tags {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5772b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Tags f5773c = new Tags(o0.emptyMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f5774a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final Tags from(@NotNull Map<Class<?>, ? extends Object> map) {
            return new Tags(Collections.toImmutableMap(map), null);
        }

        private a() {
        }
    }

    public /* synthetic */ Tags(Map map, l lVar) {
        this(map);
    }

    @NotNull
    public static final Tags from(@NotNull Map<Class<?>, ? extends Object> map) {
        return f5772b.from(map);
    }

    @NotNull
    public final Map<Class<?>, Object> asMap() {
        return this.f5774a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Tags) && Intrinsics.areEqual(this.f5774a, ((Tags) obj).f5774a);
    }

    public int hashCode() {
        return this.f5774a.hashCode();
    }

    public final /* synthetic */ <T> T tag() {
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) tag(Object.class);
    }

    @NotNull
    public String toString() {
        return "Tags(tags=" + this.f5774a + ')';
    }

    private Tags(Map map) {
        this.f5774a = map;
    }

    @Nullable
    public final <T> T tag(@NotNull Class<? extends T> cls) {
        return cls.cast(this.f5774a.get(cls));
    }
}
