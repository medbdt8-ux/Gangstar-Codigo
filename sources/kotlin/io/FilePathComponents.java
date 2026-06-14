package kotlin.io;

import java.io.File;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FilePathComponents {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f77749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f77750b;

    public FilePathComponents(@NotNull File root, @NotNull List<? extends File> segments) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(segments, "segments");
        this.f77749a = root;
        this.f77750b = segments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilePathComponents copy$kotlin_stdlib$default(FilePathComponents filePathComponents, File file, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            file = filePathComponents.f77749a;
        }
        if ((i10 & 2) != 0) {
            list = filePathComponents.f77750b;
        }
        return filePathComponents.copy$kotlin_stdlib(file, list);
    }

    @NotNull
    public final File component1() {
        return this.f77749a;
    }

    @NotNull
    public final List<File> component2() {
        return this.f77750b;
    }

    @NotNull
    public final FilePathComponents copy$kotlin_stdlib(@NotNull File root, @NotNull List<? extends File> segments) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(segments, "segments");
        return new FilePathComponents(root, segments);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilePathComponents)) {
            return false;
        }
        FilePathComponents filePathComponents = (FilePathComponents) obj;
        return Intrinsics.areEqual(this.f77749a, filePathComponents.f77749a) && Intrinsics.areEqual(this.f77750b, filePathComponents.f77750b);
    }

    @NotNull
    public final File getRoot() {
        return this.f77749a;
    }

    @NotNull
    public final String getRootName() {
        String path = this.f77749a.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    @NotNull
    public final List<File> getSegments() {
        return this.f77750b;
    }

    public final int getSize() {
        return this.f77750b.size();
    }

    public int hashCode() {
        return (this.f77749a.hashCode() * 31) + this.f77750b.hashCode();
    }

    public final boolean isRooted() {
        String path = this.f77749a.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path.length() > 0;
    }

    @NotNull
    public final File subPath(int i10, int i11) {
        if (i10 < 0 || i10 > i11 || i11 > getSize()) {
            throw new IllegalArgumentException();
        }
        List listSubList = this.f77750b.subList(i10, i11);
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        return new File(b0.joinToString$default(listSubList, separator, null, null, 0, null, null, 62, null));
    }

    @NotNull
    public String toString() {
        return "FilePathComponents(root=" + this.f77749a + ", segments=" + this.f77750b + ')';
    }
}
