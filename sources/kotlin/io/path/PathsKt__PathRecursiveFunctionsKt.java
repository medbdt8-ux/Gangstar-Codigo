package kotlin.io.path;

import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class PathsKt__PathRecursiveFunctionsKt extends PathsKt__PathReadWriteKt {

    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CopyActionResult.values().length];
            try {
                iArr[CopyActionResult.f77831a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CopyActionResult.f77833c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CopyActionResult.f77832b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OnErrorResult.values().length];
            try {
                iArr2[OnErrorResult.f77837b.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OnErrorResult.f77836a.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static final class b implements oc.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f77847a = new b();

        b() {
        }

        @Override // oc.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(com.applovin.shadow.okio.h.a(obj), com.applovin.shadow.okio.h.a(obj2), (Exception) obj3);
        }

        public final Void invoke(Path path, Path path2, Exception exception) throws Exception {
            Intrinsics.checkNotNullParameter(path, "<unused var>");
            Intrinsics.checkNotNullParameter(path2, "<unused var>");
            Intrinsics.checkNotNullParameter(exception, "exception");
            throw exception;
        }
    }

    static final class c implements oc.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f77848a = new c();

        c() {
        }

        @Override // oc.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(com.applovin.shadow.okio.h.a(obj), com.applovin.shadow.okio.h.a(obj2), (Exception) obj3);
        }

        public final Void invoke(Path path, Path path2, Exception exception) throws Exception {
            Intrinsics.checkNotNullParameter(path, "<unused var>");
            Intrinsics.checkNotNullParameter(path2, "<unused var>");
            Intrinsics.checkNotNullParameter(exception, "exception");
            throw exception;
        }
    }

    public static final void checkFileName(@NotNull Path path) throws IllegalFileNameException {
        Intrinsics.checkNotNullParameter(path, "<this>");
        String name = PathsKt__PathUtilsKt.getName(path);
        int iHashCode = name.hashCode();
        if (iHashCode != 46) {
            if (iHashCode != 1518) {
                if (iHashCode != 45679) {
                    if (iHashCode != 45724) {
                        if (iHashCode != 1472) {
                            if (iHashCode != 1473 || !name.equals("./")) {
                                return;
                            }
                        } else if (!name.equals("..")) {
                            return;
                        }
                    } else if (!name.equals("..\\")) {
                        return;
                    }
                } else if (!name.equals("../")) {
                    return;
                }
            } else if (!name.equals(".\\")) {
                return;
            }
        } else if (!name.equals(".")) {
            return;
        }
        throw new IllegalFileNameException(path);
    }

    @NotNull
    public static final Path copyToRecursively(@NotNull Path path, @NotNull Path target, @NotNull oc.q onError, final boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(path, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(onError, "onError");
        return z11 ? copyToRecursively(path, target, onError, z10, new oc.q() { // from class: kotlin.io.path.c1
            @Override // oc.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PathsKt__PathRecursiveFunctionsKt.j(z10, (a) obj, (Path) obj2, (Path) obj3);
            }
        }) : copyToRecursively$default(path, target, onError, z10, (oc.q) null, 8, (Object) null);
    }

    public static /* synthetic */ Path copyToRecursively$default(Path path, Path path2, oc.q qVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            qVar = b.f77847a;
        }
        return copyToRecursively(path, path2, qVar, z10, z11);
    }

    public static final void deleteRecursively(@NotNull Path path) throws FileSystemException {
        Intrinsics.checkNotNullParameter(path, "<this>");
        List listO = o(path);
        if (listO.isEmpty()) {
            return;
        }
        FileSystemException fileSystemExceptionA = i.a("Failed to delete one or more files. See suppressed exceptions for details.");
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            kotlin.c.addSuppressed(fileSystemExceptionA, (Exception) it.next());
        }
        throw fileSystemExceptionA;
    }

    private static final void f(Path path, Path path2) throws FileSystemLoopException {
        if (Files.isSymbolicLink(path) || !Files.isSameFile(path, path2)) {
            return;
        }
        b0.a();
        throw a0.a(path.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult g(ArrayList arrayList, oc.q qVar, Path path, Path path2, Path path3, oc.q qVar2, Path path4, BasicFileAttributes basicFileAttributes) {
        try {
            if (!arrayList.isEmpty()) {
                checkFileName(path4);
                Object objLast = kotlin.collections.b0.last((List<? extends Object>) arrayList);
                Intrinsics.checkNotNullExpressionValue(objLast, "last(...)");
                f(path4, com.applovin.shadow.okio.h.a(objLast));
            }
            return u((CopyActionResult) qVar.invoke(d.f77851a, path4, h(path, path2, path3, path4)));
        } catch (Exception e10) {
            return i(qVar2, path, path2, path3, path4, e10);
        }
    }

    private static final Path h(Path path, Path path2, Path path3, Path path4) throws IllegalFileNameException {
        Path pathResolve = path2.resolve(PathsKt__PathUtilsKt.relativeTo(path4, path).toString());
        if (!pathResolve.normalize().startsWith(path3)) {
            throw new IllegalFileNameException(path4, pathResolve, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
        }
        Intrinsics.checkNotNull(pathResolve);
        return pathResolve;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult i(oc.q qVar, Path path, Path path2, Path path3, Path path4, Exception exc) {
        return v((OnErrorResult) qVar.invoke(path4, h(path, path2, path3, path4), exc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CopyActionResult j(boolean z10, kotlin.io.path.a copyToRecursively, Path src, Path dst) throws FileSystemException {
        Intrinsics.checkNotNullParameter(copyToRecursively, "$this$copyToRecursively");
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(dst, "dst");
        LinkOption[] linkOptions = u.f77885a.toLinkOptions(z10);
        boolean zIsDirectory = Files.isDirectory(dst, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1));
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptions, linkOptions.length);
        if (!Files.isDirectory(src, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) || !zIsDirectory) {
            if (zIsDirectory) {
                deleteRecursively(dst);
            }
            kotlin.jvm.internal.q qVar = new kotlin.jvm.internal.q(2);
            qVar.addSpread(linkOptions);
            qVar.add(StandardCopyOption.REPLACE_EXISTING);
            CopyOption[] copyOptionArr = (CopyOption[]) qVar.toArray(new CopyOption[qVar.size()]);
            Intrinsics.checkNotNullExpressionValue(Files.copy(src, dst, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(...)");
        }
        return CopyActionResult.f77831a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CopyActionResult k(boolean z10, kotlin.io.path.a aVar, Path src, Path dst) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(dst, "dst");
        return aVar.copyToIgnoringExistingDirectory(src, dst, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m l(final ArrayList arrayList, final oc.q qVar, final Path path, final Path path2, final Path path3, final oc.q qVar2, p visitFileTree) {
        Intrinsics.checkNotNullParameter(visitFileTree, "$this$visitFileTree");
        visitFileTree.onPreVisitDirectory(new oc.p() { // from class: kotlin.io.path.e1
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return PathsKt__PathRecursiveFunctionsKt.m(arrayList, qVar, path, path2, path3, qVar2, (Path) obj, (BasicFileAttributes) obj2);
            }
        });
        visitFileTree.onVisitFile(new PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2(arrayList, qVar, path, path2, path3, qVar2));
        visitFileTree.onVisitFileFailed(new PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$3(qVar2, path, path2, path3));
        visitFileTree.onPostVisitDirectory(new oc.p() { // from class: kotlin.io.path.f1
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return PathsKt__PathRecursiveFunctionsKt.n(arrayList, qVar2, path, path2, path3, (Path) obj, (IOException) obj2);
            }
        });
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult m(ArrayList arrayList, oc.q qVar, Path path, Path path2, Path path3, oc.q qVar2, Path directory, BasicFileAttributes attributes) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        FileVisitResult fileVisitResultG = g(arrayList, qVar, path, path2, path3, qVar2, directory, attributes);
        if (fileVisitResultG == FileVisitResult.CONTINUE) {
            arrayList.add(directory);
        }
        return fileVisitResultG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult n(ArrayList arrayList, oc.q qVar, Path path, Path path2, Path path3, Path directory, IOException iOException) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        kotlin.collections.b0.removeLast(arrayList);
        return iOException == null ? FileVisitResult.CONTINUE : i(qVar, path, path2, path3, directory, iOException);
    }

    private static final List o(Path path) {
        DirectoryStream directoryStreamNewDirectoryStream;
        boolean z10 = false;
        boolean z11 = true;
        o oVar = new o(0, 1, null);
        Path fileName = path.getFileName();
        if (fileName != null) {
            Path parent = path.getParent();
            if (parent == null) {
                parent = path.getFileSystem().getPath("", new String[0]);
            }
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(parent);
            } catch (Throwable unused) {
                directoryStreamNewDirectoryStream = null;
            }
            if (directoryStreamNewDirectoryStream != null) {
                try {
                    DirectoryStream directoryStreamA = p0.a(directoryStreamNewDirectoryStream);
                    if (t0.a(directoryStreamA)) {
                        oVar.setPath(parent);
                        q(u0.a(directoryStreamA), fileName, null, oVar);
                    } else {
                        z10 = true;
                    }
                    kotlin.m mVar = kotlin.m.f77947a;
                    CloseableKt.closeFinally(directoryStreamNewDirectoryStream, null);
                    z11 = z10;
                } finally {
                }
            }
        }
        if (z11) {
            s(path, null, oVar);
        }
        return oVar.getCollectedExceptions();
    }

    private static final void p(SecureDirectoryStream secureDirectoryStream, Path path, o oVar) {
        SecureDirectoryStream secureDirectoryStreamNewDirectoryStream;
        try {
            try {
                secureDirectoryStreamNewDirectoryStream = secureDirectoryStream.newDirectoryStream(path, LinkOption.NOFOLLOW_LINKS);
            } catch (Exception e10) {
                oVar.collect(e10);
                return;
            }
        } catch (NoSuchFileException unused) {
            secureDirectoryStreamNewDirectoryStream = null;
        }
        if (secureDirectoryStreamNewDirectoryStream == null) {
            return;
        }
        try {
            SecureDirectoryStream secureDirectoryStreamA = u0.a(secureDirectoryStreamNewDirectoryStream);
            Iterator it = secureDirectoryStreamA.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Path fileName = com.applovin.shadow.okio.h.a(it.next()).getFileName();
                Intrinsics.checkNotNullExpressionValue(fileName, "getFileName(...)");
                q(secureDirectoryStreamA, fileName, oVar.getPath(), oVar);
            }
            kotlin.m mVar = kotlin.m.f77947a;
            CloseableKt.closeFinally(secureDirectoryStreamNewDirectoryStream, null);
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038 A[Catch: Exception -> 0x0013, NoSuchFileException -> 0x0041, TRY_LEAVE, TryCatch #0 {NoSuchFileException -> 0x0041, blocks: (B:11:0x0032, B:12:0x0038), top: B:19:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[Catch: Exception -> 0x0013, TRY_LEAVE, TryCatch #1 {Exception -> 0x0013, blocks: (B:4:0x0005, B:7:0x0015, B:9:0x0025, B:11:0x0032, B:12:0x0038), top: B:21:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void q(java.nio.file.SecureDirectoryStream r2, java.nio.file.Path r3, java.nio.file.Path r4, kotlin.io.path.o r5) {
        /*
            r5.enterEntry(r3)
            if (r4 == 0) goto L15
            java.nio.file.Path r0 = r5.getPath()     // Catch: java.lang.Exception -> L13
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L13
            checkFileName(r0)     // Catch: java.lang.Exception -> L13
            f(r0, r4)     // Catch: java.lang.Exception -> L13
            goto L15
        L13:
            r2 = move-exception
            goto L3e
        L15:
            r4 = 1
            java.nio.file.LinkOption[] r4 = new java.nio.file.LinkOption[r4]     // Catch: java.lang.Exception -> L13
            java.nio.file.LinkOption r0 = com.applovin.shadow.okio.x.a()     // Catch: java.lang.Exception -> L13
            r1 = 0
            r4[r1] = r0     // Catch: java.lang.Exception -> L13
            boolean r4 = t(r2, r3, r4)     // Catch: java.lang.Exception -> L13
            if (r4 == 0) goto L38
            int r4 = r5.getTotalExceptions()     // Catch: java.lang.Exception -> L13
            p(r2, r3, r5)     // Catch: java.lang.Exception -> L13
            int r0 = r5.getTotalExceptions()     // Catch: java.lang.Exception -> L13
            if (r4 != r0) goto L41
            kotlin.io.path.h0.a(r2, r3)     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L41
            kotlin.m r2 = kotlin.m.f77947a     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L41
            goto L41
        L38:
            kotlin.io.path.i0.a(r2, r3)     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L41
            kotlin.m r2 = kotlin.m.f77947a     // Catch: java.lang.Exception -> L13 java.nio.file.NoSuchFileException -> L41
            goto L41
        L3e:
            r5.collect(r2)
        L41:
            r5.exitEntry(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.q(java.nio.file.SecureDirectoryStream, java.nio.file.Path, java.nio.file.Path, kotlin.io.path.o):void");
    }

    private static final void r(Path path, o oVar) {
        DirectoryStream directoryStreamNewDirectoryStream;
        try {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            } catch (Exception e10) {
                oVar.collect(e10);
                return;
            }
        } catch (NoSuchFileException unused) {
            directoryStreamNewDirectoryStream = null;
        }
        if (directoryStreamNewDirectoryStream == null) {
            return;
        }
        try {
            Iterator it = p0.a(directoryStreamNewDirectoryStream).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Path pathA = com.applovin.shadow.okio.h.a(it.next());
                Intrinsics.checkNotNull(pathA);
                s(pathA, path, oVar);
            }
            kotlin.m mVar = kotlin.m.f77947a;
            CloseableKt.closeFinally(directoryStreamNewDirectoryStream, null);
        } finally {
        }
    }

    private static final void s(Path path, Path path2, o oVar) {
        if (path2 != null) {
            try {
                checkFileName(path);
                f(path, path2);
            } catch (Exception e10) {
                oVar.collect(e10);
                return;
            }
        }
        if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            Files.deleteIfExists(path);
            return;
        }
        int totalExceptions = oVar.getTotalExceptions();
        r(path, oVar);
        if (totalExceptions == oVar.getTotalExceptions()) {
            Files.deleteIfExists(path);
        }
    }

    private static final boolean t(SecureDirectoryStream secureDirectoryStream, Path path, LinkOption... linkOptionArr) {
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(n0.a(secureDirectoryStream.getFileAttributeView(path, l0.a(), (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))).readAttributes().isDirectory());
        } catch (NoSuchFileException unused) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    private static final FileVisitResult u(CopyActionResult copyActionResult) {
        int i10 = a.$EnumSwitchMapping$0[copyActionResult.ordinal()];
        if (i10 == 1) {
            return FileVisitResult.CONTINUE;
        }
        if (i10 == 2) {
            return FileVisitResult.TERMINATE;
        }
        if (i10 == 3) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final FileVisitResult v(OnErrorResult onErrorResult) {
        int i10 = a.$EnumSwitchMapping$1[onErrorResult.ordinal()];
        if (i10 == 1) {
            return FileVisitResult.TERMINATE;
        }
        if (i10 == 2) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final Path copyToRecursively(@NotNull final Path path, @NotNull final Path target, @NotNull final oc.q onError, boolean z10, @NotNull final oc.q copyAction) throws IOException {
        Intrinsics.checkNotNullParameter(path, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(copyAction, "copyAction");
        LinkOption[] linkOptions = u.f77885a.toLinkOptions(z10);
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptions, linkOptions.length);
        if (Files.exists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            boolean zStartsWith = false;
            if (Files.exists(path, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && (z10 || !Files.isSymbolicLink(path))) {
                boolean z11 = Files.exists(target, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && !Files.isSymbolicLink(target);
                if (!z11 || !Files.isSameFile(path, target)) {
                    if (Intrinsics.areEqual(path.getFileSystem(), target.getFileSystem())) {
                        if (z11) {
                            zStartsWith = target.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]));
                        } else {
                            Path parent = target.getParent();
                            if (parent != null && Files.exists(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && parent.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]))) {
                                zStartsWith = true;
                            }
                        }
                    }
                    if (zStartsWith) {
                        j.a();
                        throw f0.a(path.toString(), target.toString(), "Recursively copying a directory into its subdirectory is prohibited.");
                    }
                }
            }
            final Path pathNormalize = target.normalize();
            final ArrayList arrayList = new ArrayList();
            PathsKt__PathUtilsKt.visitFileTree$default(path, 0, z10, new oc.l() { // from class: kotlin.io.path.d1
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return PathsKt__PathRecursiveFunctionsKt.l(arrayList, copyAction, path, target, pathNormalize, onError, (p) obj);
                }
            }, 1, (Object) null);
            return target;
        }
        g0.a();
        throw a1.a(path.toString(), target.toString(), "The source file doesn't exist.");
    }

    public static /* synthetic */ Path copyToRecursively$default(Path path, Path path2, oc.q qVar, final boolean z10, oc.q qVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            qVar = c.f77848a;
        }
        if ((i10 & 8) != 0) {
            qVar2 = new oc.q() { // from class: kotlin.io.path.b1
                @Override // oc.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return PathsKt__PathRecursiveFunctionsKt.k(z10, (a) obj2, (Path) obj3, (Path) obj4);
                }
            };
        }
        return copyToRecursively(path, path2, qVar, z10, qVar2);
    }
}
