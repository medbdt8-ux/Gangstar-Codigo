package ad;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f3442a;

    public c(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.f3442a = file;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return Intrinsics.areEqual(toString(), ((c) obj).toString());
        }
        return false;
    }

    @NotNull
    public final File getFile$kotlinx_io_core() {
        return this.f3442a;
    }

    @NotNull
    public final String getName() {
        String name = this.f3442a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Nullable
    public final c getParent() {
        File parentFile = this.f3442a.getParentFile();
        if (parentFile == null) {
            return null;
        }
        return new c(parentFile);
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public final boolean isAbsolute() {
        return this.f3442a.isAbsolute();
    }

    @NotNull
    public String toString() {
        String string = this.f3442a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
