package okio;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Path implements Comparable<Path> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f81108b = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f81109c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteString f81110a;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        public static /* synthetic */ Path get$default(Companion companion, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return companion.get(str, z10);
        }

        @NotNull
        public final Path get(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "<this>");
            return get$default(this, file, false, 1, (Object) null);
        }

        private Companion() {
        }

        public static /* synthetic */ Path get$default(Companion companion, File file, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return companion.get(file, z10);
        }

        @NotNull
        public final Path get(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return get$default(this, str, false, 1, (Object) null);
        }

        public static /* synthetic */ Path get$default(Companion companion, java.nio.file.Path path, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return companion.get(path, z10);
        }

        @NotNull
        public final Path get(@NotNull java.nio.file.Path path) {
            Intrinsics.checkNotNullParameter(path, "<this>");
            return get$default(this, path, false, 1, (Object) null);
        }

        @NotNull
        public final Path get(@NotNull String str, boolean z10) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return okio.internal.Path.commonToPath(str, z10);
        }

        @NotNull
        public final Path get(@NotNull File file, boolean z10) {
            Intrinsics.checkNotNullParameter(file, "<this>");
            String string = file.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return get(string, z10);
        }

        @NotNull
        public final Path get(@NotNull java.nio.file.Path path, boolean z10) {
            Intrinsics.checkNotNullParameter(path, "<this>");
            return get(path.toString(), z10);
        }
    }

    static {
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        f81109c = separator;
    }

    public Path(@NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f81110a = bytes;
    }

    @NotNull
    public static final Path get(@NotNull File file) {
        return f81108b.get(file);
    }

    public static /* synthetic */ Path resolve$default(Path path, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return path.resolve(str, z10);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof Path) && Intrinsics.areEqual(((Path) obj).getBytes$okio(), getBytes$okio());
    }

    @NotNull
    public final ByteString getBytes$okio() {
        return this.f81110a;
    }

    @Nullable
    public final Path getRoot() {
        int iD = okio.internal.Path.d(this);
        if (iD == -1) {
            return null;
        }
        return new Path(getBytes$okio().substring(0, iD));
    }

    @NotNull
    public final List<String> getSegments() {
        ArrayList arrayList = new ArrayList();
        int iD = okio.internal.Path.d(this);
        if (iD == -1) {
            iD = 0;
        } else if (iD < getBytes$okio().size() && getBytes$okio().getByte(iD) == 92) {
            iD++;
        }
        int size = getBytes$okio().size();
        int i10 = iD;
        while (iD < size) {
            if (getBytes$okio().getByte(iD) == 47 || getBytes$okio().getByte(iD) == 92) {
                arrayList.add(getBytes$okio().substring(i10, iD));
                i10 = iD + 1;
            }
            iD++;
        }
        if (i10 < getBytes$okio().size()) {
            arrayList.add(getBytes$okio().substring(i10, getBytes$okio().size()));
        }
        ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ByteString) it.next()).utf8());
        }
        return arrayList2;
    }

    @NotNull
    public final List<ByteString> getSegmentsBytes() {
        ArrayList arrayList = new ArrayList();
        int iD = okio.internal.Path.d(this);
        if (iD == -1) {
            iD = 0;
        } else if (iD < getBytes$okio().size() && getBytes$okio().getByte(iD) == 92) {
            iD++;
        }
        int size = getBytes$okio().size();
        int i10 = iD;
        while (iD < size) {
            if (getBytes$okio().getByte(iD) == 47 || getBytes$okio().getByte(iD) == 92) {
                arrayList.add(getBytes$okio().substring(i10, iD));
                i10 = iD + 1;
            }
            iD++;
        }
        if (i10 < getBytes$okio().size()) {
            arrayList.add(getBytes$okio().substring(i10, getBytes$okio().size()));
        }
        return arrayList;
    }

    public int hashCode() {
        return getBytes$okio().hashCode();
    }

    public final boolean isAbsolute() {
        return okio.internal.Path.d(this) != -1;
    }

    public final boolean isRelative() {
        return okio.internal.Path.d(this) == -1;
    }

    public final boolean isRoot() {
        return okio.internal.Path.d(this) == getBytes$okio().size();
    }

    @NotNull
    public final String name() {
        return nameBytes().utf8();
    }

    @NotNull
    public final ByteString nameBytes() {
        int iA = okio.internal.Path.a(this);
        return iA != -1 ? ByteString.substring$default(getBytes$okio(), iA + 1, 0, 2, null) : (volumeLetter() == null || getBytes$okio().size() != 2) ? getBytes$okio() : ByteString.f81072e;
    }

    @NotNull
    public final Path normalized() {
        return f81108b.get(toString(), true);
    }

    @Nullable
    public final Path parent() {
        Path path;
        if (Intrinsics.areEqual(getBytes$okio(), okio.internal.Path.f81170d) || Intrinsics.areEqual(getBytes$okio(), okio.internal.Path.f81167a) || Intrinsics.areEqual(getBytes$okio(), okio.internal.Path.f81168b) || okio.internal.Path.c(this)) {
            return null;
        }
        int iA = okio.internal.Path.a(this);
        if (iA != 2 || volumeLetter() == null) {
            if (iA == 1 && getBytes$okio().startsWith(okio.internal.Path.f81168b)) {
                return null;
            }
            if (iA != -1 || volumeLetter() == null) {
                if (iA == -1) {
                    return new Path(okio.internal.Path.f81170d);
                }
                if (iA != 0) {
                    return new Path(ByteString.substring$default(getBytes$okio(), 0, iA, 1, null));
                }
                path = new Path(ByteString.substring$default(getBytes$okio(), 0, 1, 1, null));
            } else {
                if (getBytes$okio().size() == 2) {
                    return null;
                }
                path = new Path(ByteString.substring$default(getBytes$okio(), 0, 2, 1, null));
            }
        } else {
            if (getBytes$okio().size() == 3) {
                return null;
            }
            path = new Path(ByteString.substring$default(getBytes$okio(), 0, 3, 1, null));
        }
        return path;
    }

    @NotNull
    public final Path relativeTo(@NotNull Path other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.areEqual(getRoot(), other.getRoot())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        List<ByteString> segmentsBytes = getSegmentsBytes();
        List<ByteString> segmentsBytes2 = other.getSegmentsBytes();
        int iMin = Math.min(segmentsBytes.size(), segmentsBytes2.size());
        int i10 = 0;
        while (i10 < iMin && Intrinsics.areEqual(segmentsBytes.get(i10), segmentsBytes2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && getBytes$okio().size() == other.getBytes$okio().size()) {
            return Companion.get$default(f81108b, ".", false, 1, (Object) null);
        }
        if (segmentsBytes2.subList(i10, segmentsBytes2.size()).indexOf(okio.internal.Path.f81171e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        if (Intrinsics.areEqual(other.getBytes$okio(), okio.internal.Path.f81170d)) {
            return this;
        }
        Buffer buffer = new Buffer();
        ByteString byteStringB = okio.internal.Path.b(other);
        if (byteStringB == null && (byteStringB = okio.internal.Path.b(this)) == null) {
            byteStringB = okio.internal.Path.g(f81109c);
        }
        int size = segmentsBytes2.size();
        for (int i11 = i10; i11 < size; i11++) {
            buffer.write(okio.internal.Path.f81171e);
            buffer.write(byteStringB);
        }
        int size2 = segmentsBytes.size();
        while (i10 < size2) {
            buffer.write(segmentsBytes.get(i10));
            buffer.write(byteStringB);
            i10++;
        }
        return okio.internal.Path.toPath(buffer, false);
    }

    @NotNull
    public final Path resolve(@NotNull Path child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.Path.commonResolve(this, child, false);
    }

    @NotNull
    public final File toFile() {
        return new File(toString());
    }

    @NotNull
    public final java.nio.file.Path toNioPath() {
        java.nio.file.Path path = Paths.get(toString(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }

    @NotNull
    public String toString() {
        return getBytes$okio().utf8();
    }

    @Nullable
    public final Character volumeLetter() {
        if (ByteString.indexOf$default(getBytes$okio(), okio.internal.Path.f81167a, 0, 2, (Object) null) != -1 || getBytes$okio().size() < 2 || getBytes$okio().getByte(1) != 58) {
            return null;
        }
        char c10 = (char) getBytes$okio().getByte(0);
        if (('a' > c10 || c10 >= '{') && ('A' > c10 || c10 >= '[')) {
            return null;
        }
        return Character.valueOf(c10);
    }

    @NotNull
    public static final Path get(@NotNull File file, boolean z10) {
        return f81108b.get(file, z10);
    }

    public static /* synthetic */ Path resolve$default(Path path, ByteString byteString, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return path.resolve(byteString, z10);
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Path other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return getBytes$okio().compareTo(other.getBytes$okio());
    }

    @NotNull
    public final Path resolve(@NotNull Path child, boolean z10) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.Path.commonResolve(this, child, z10);
    }

    @NotNull
    public static final Path get(@NotNull String str) {
        return f81108b.get(str);
    }

    public static /* synthetic */ Path resolve$default(Path path, Path path2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return path.resolve(path2, z10);
    }

    @NotNull
    public final Path resolve(@NotNull String child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().writeUtf8(child), false), false);
    }

    @NotNull
    public static final Path get(@NotNull String str, boolean z10) {
        return f81108b.get(str, z10);
    }

    @NotNull
    public static final Path get(@NotNull java.nio.file.Path path) {
        return f81108b.get(path);
    }

    @NotNull
    public final Path resolve(@NotNull ByteString child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().write(child), false), false);
    }

    @NotNull
    public static final Path get(@NotNull java.nio.file.Path path, boolean z10) {
        return f81108b.get(path, z10);
    }

    @NotNull
    public final Path resolve(@NotNull String child, boolean z10) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().writeUtf8(child), false), z10);
    }

    @NotNull
    public final Path resolve(@NotNull ByteString child, boolean z10) {
        Intrinsics.checkNotNullParameter(child, "child");
        return okio.internal.Path.commonResolve(this, okio.internal.Path.toPath(new Buffer().write(child), false), z10);
    }
}
