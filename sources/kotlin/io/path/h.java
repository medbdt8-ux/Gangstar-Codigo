package kotlin.io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class h extends SimpleFileVisitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f77869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v f77870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private kotlin.collections.m f77871c = new kotlin.collections.m();

    public h(boolean z10) {
        this.f77869a = z10;
    }

    public final boolean getFollowLinks() {
        return this.f77869a;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
        return preVisitDirectory(com.applovin.shadow.okio.h.a(obj), basicFileAttributes);
    }

    @NotNull
    public final List<v> readEntries(@NotNull v directoryNode) throws IOException {
        Intrinsics.checkNotNullParameter(directoryNode, "directoryNode");
        this.f77870b = directoryNode;
        Files.walkFileTree(directoryNode.getPath(), u.f77885a.toVisitOptions(this.f77869a), 1, f.a(this));
        this.f77871c.removeFirst();
        kotlin.collections.m mVar = this.f77871c;
        this.f77871c = new kotlin.collections.m();
        return mVar;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        return visitFile(com.applovin.shadow.okio.h.a(obj), basicFileAttributes);
    }

    @NotNull
    public FileVisitResult preVisitDirectory(@NotNull Path dir, @NotNull BasicFileAttributes attrs) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.f77871c.add(new v(dir, attrs.fileKey(), this.f77870b));
        FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory(dir, attrs);
        Intrinsics.checkNotNullExpressionValue(fileVisitResultPreVisitDirectory, "preVisitDirectory(...)");
        return fileVisitResultPreVisitDirectory;
    }

    @NotNull
    public FileVisitResult visitFile(@NotNull Path file, @NotNull BasicFileAttributes attrs) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.f77871c.add(new v(file, null, this.f77870b));
        FileVisitResult fileVisitResultVisitFile = super.visitFile(file, attrs);
        Intrinsics.checkNotNullExpressionValue(fileVisitResultVisitFile, "visitFile(...)");
        return fileVisitResultVisitFile;
    }
}
