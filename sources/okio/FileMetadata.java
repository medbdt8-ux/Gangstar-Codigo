package okio;

import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FileMetadata {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f81085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f81086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f81087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f81088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f81089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Long f81090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Long f81091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f81092h;

    public FileMetadata() {
        this(false, false, null, null, null, null, null, null, 255, null);
    }

    @NotNull
    public final FileMetadata copy(boolean z10, boolean z11, @Nullable Path path, @Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13, @NotNull Map<KClass<?>, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new FileMetadata(z10, z11, path, l10, l11, l12, l13, extras);
    }

    @Nullable
    public final <T> T extra(@NotNull KClass<? extends T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Object obj = this.f81092h.get(type);
        if (obj == null) {
            return null;
        }
        return (T) KClasses.cast(type, obj);
    }

    @Nullable
    public final Long getCreatedAtMillis() {
        return this.f81089e;
    }

    @NotNull
    public final Map<KClass<?>, Object> getExtras() {
        return this.f81092h;
    }

    @Nullable
    public final Long getLastAccessedAtMillis() {
        return this.f81091g;
    }

    @Nullable
    public final Long getLastModifiedAtMillis() {
        return this.f81090f;
    }

    @Nullable
    public final Long getSize() {
        return this.f81088d;
    }

    @Nullable
    public final Path getSymlinkTarget() {
        return this.f81087c;
    }

    public final boolean isDirectory() {
        return this.f81086b;
    }

    public final boolean isRegularFile() {
        return this.f81085a;
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f81085a) {
            arrayList.add("isRegularFile");
        }
        if (this.f81086b) {
            arrayList.add("isDirectory");
        }
        if (this.f81088d != null) {
            arrayList.add("byteCount=" + this.f81088d);
        }
        if (this.f81089e != null) {
            arrayList.add("createdAt=" + this.f81089e);
        }
        if (this.f81090f != null) {
            arrayList.add("lastModifiedAt=" + this.f81090f);
        }
        if (this.f81091g != null) {
            arrayList.add("lastAccessedAt=" + this.f81091g);
        }
        if (!this.f81092h.isEmpty()) {
            arrayList.add("extras=" + this.f81092h);
        }
        return b0.joinToString$default(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public FileMetadata(boolean z10, boolean z11, @Nullable Path path, @Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13, @NotNull Map<KClass<?>, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.f81085a = z10;
        this.f81086b = z11;
        this.f81087c = path;
        this.f81088d = l10;
        this.f81089e = l11;
        this.f81090f = l12;
        this.f81091g = l13;
        this.f81092h = o0.toMap(extras);
    }

    public /* synthetic */ FileMetadata(boolean z10, boolean z11, Path path, Long l10, Long l11, Long l12, Long l13, Map map, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) == 0 ? z11 : false, (i10 & 4) != 0 ? null : path, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : l11, (i10 & 32) != 0 ? null : l12, (i10 & 64) == 0 ? l13 : null, (i10 & 128) != 0 ? o0.emptyMap() : map);
    }
}
