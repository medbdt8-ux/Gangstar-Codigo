package okio;

import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;
import okio.internal.ResourceFileSystem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class FileSystem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f81093a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FileSystem f81094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Path f81095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FileSystem f81096d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final FileSystem get(@NotNull java.nio.file.FileSystem fileSystem) {
            Intrinsics.checkNotNullParameter(fileSystem, "<this>");
            return new s(fileSystem);
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, oc.l] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX INFO: renamed from: -write$default, reason: not valid java name */
    public static /* synthetic */ Object m9061write$default(FileSystem fileSystem, Path file, boolean z10, oc.l writerAction, int i10, Object obj) throws IOException {
        ?? r42;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(writerAction, "writerAction");
        d dVarBuffer = Okio.buffer(fileSystem.sink(file, z10));
        Object th = null;
        try {
            Object objInvoke = writerAction.invoke(dVarBuffer);
            InlineMarker.finallyStart(1);
            if (dVarBuffer != null) {
                try {
                    dVarBuffer.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            InlineMarker.finallyEnd(1);
            r42 = th;
            th = objInvoke;
        } catch (Throwable th3) {
            InlineMarker.finallyStart(1);
            if (dVarBuffer != null) {
                try {
                    dVarBuffer.close();
                } catch (Throwable th4) {
                    kotlin.c.addSuppressed(th3, th4);
                }
            }
            InlineMarker.finallyEnd(1);
            r42 = th3;
        }
        if (r42 == 0) {
            return th;
        }
        throw r42;
    }

    static {
        FileSystem qVar;
        try {
            Class.forName("java.nio.file.Files");
            qVar = new t();
        } catch (ClassNotFoundException unused) {
            qVar = new q();
        }
        f81094b = qVar;
        Path.Companion companion = Path.f81108b;
        String property = System.getProperty("java.io.tmpdir");
        Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
        f81095c = Path.Companion.get$default(companion, property, false, 1, (Object) null);
        ClassLoader classLoader = ResourceFileSystem.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
        f81096d = new ResourceFileSystem(classLoader, false, null, 4, null);
    }

    public static /* synthetic */ x appendingSink$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendingSink");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fileSystem.appendingSink(path, z10);
    }

    public static /* synthetic */ void createDirectories$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        fileSystem.createDirectories(path, z10);
    }

    public static /* synthetic */ void createDirectory$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        fileSystem.createDirectory(path, z10);
    }

    public static /* synthetic */ void delete$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        fileSystem.delete(path, z10);
    }

    public static /* synthetic */ void deleteRecursively$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRecursively");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        fileSystem.deleteRecursively(path, z10);
    }

    @NotNull
    public static final FileSystem get(@NotNull java.nio.file.FileSystem fileSystem) {
        return f81093a.get(fileSystem);
    }

    public static /* synthetic */ kotlin.sequences.f listRecursively$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRecursively");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fileSystem.listRecursively(path, z10);
    }

    public static /* synthetic */ FileHandle openReadWrite$default(FileSystem fileSystem, Path path, boolean z10, boolean z11, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openReadWrite");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return fileSystem.openReadWrite(path, z10, z11);
    }

    public static /* synthetic */ x sink$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fileSystem.sink(path, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, oc.l] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX INFO: renamed from: -read, reason: not valid java name */
    public final <T> T m9062read(@NotNull Path file, @NotNull oc.l readerAction) throws IOException {
        ?? r52;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(readerAction, "readerAction");
        e eVarBuffer = Okio.buffer(source(file));
        T t10 = null;
        try {
            Object objInvoke = readerAction.invoke(eVarBuffer);
            InlineMarker.finallyStart(1);
            if (eVarBuffer != null) {
                try {
                    eVarBuffer.close();
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    */
                /*
                    this = this;
                    java.lang.String r0 = "file"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.String r0 = "readerAction"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    okio.z r4 = r3.source(r4)
                    okio.e r4 = okio.Okio.buffer(r4)
                    r0 = 1
                    r1 = 0
                    java.lang.Object r5 = r5.invoke(r4)     // Catch: java.lang.Throwable -> L29
                    kotlin.jvm.internal.InlineMarker.finallyStart(r0)
                    if (r4 == 0) goto L22
                    r4.close()     // Catch: java.lang.Throwable -> L21
                    goto L22
                L21:
                    r1 = move-exception
                L22:
                    kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
                    r2 = r1
                    r1 = r5
                    r5 = r2
                    goto L3a
                L29:
                    r5 = move-exception
                    kotlin.jvm.internal.InlineMarker.finallyStart(r0)
                    if (r4 == 0) goto L37
                    r4.close()     // Catch: java.lang.Throwable -> L33
                    goto L37
                L33:
                    r4 = move-exception
                    kotlin.c.addSuppressed(r5, r4)
                L37:
                    kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
                L3a:
                    if (r5 != 0) goto L3d
                    return r1
                L3d:
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: okio.FileSystem.m9062read(okio.Path, oc.l):java.lang.Object");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, oc.l] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference failed for: r5v5 */
            /* JADX INFO: renamed from: -write, reason: not valid java name */
            public final <T> T m9063write(@NotNull Path file, boolean z10, @NotNull oc.l writerAction) throws IOException {
                ?? r52;
                Intrinsics.checkNotNullParameter(file, "file");
                Intrinsics.checkNotNullParameter(writerAction, "writerAction");
                d dVarBuffer = Okio.buffer(sink(file, z10));
                T t10 = null;
                try {
                    Object objInvoke = writerAction.invoke(dVarBuffer);
                    InlineMarker.finallyStart(1);
                    if (dVarBuffer != null) {
                        try {
                            dVarBuffer.close();
                        } catch (Throwable 
                        /*  JADX ERROR: Method code generation error
                            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                            	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            */
                        /*
                            this = this;
                            java.lang.String r0 = "file"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                            java.lang.String r0 = "writerAction"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            okio.x r3 = r2.sink(r3, r4)
                            okio.d r3 = okio.Okio.buffer(r3)
                            r4 = 1
                            r0 = 0
                            java.lang.Object r5 = r5.invoke(r3)     // Catch: java.lang.Throwable -> L29
                            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
                            if (r3 == 0) goto L22
                            r3.close()     // Catch: java.lang.Throwable -> L21
                            goto L22
                        L21:
                            r0 = move-exception
                        L22:
                            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
                            r1 = r0
                            r0 = r5
                            r5 = r1
                            goto L3a
                        L29:
                            r5 = move-exception
                            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
                            if (r3 == 0) goto L37
                            r3.close()     // Catch: java.lang.Throwable -> L33
                            goto L37
                        L33:
                            r3 = move-exception
                            kotlin.c.addSuppressed(r5, r3)
                        L37:
                            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
                        L3a:
                            if (r5 != 0) goto L3d
                            return r0
                        L3d:
                            throw r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: okio.FileSystem.m9063write(okio.Path, boolean, oc.l):java.lang.Object");
                    }

                    @NotNull
                    public final x appendingSink(@NotNull Path file) throws IOException {
                        Intrinsics.checkNotNullParameter(file, "file");
                        return appendingSink(file, false);
                    }

                    @NotNull
                    public abstract x appendingSink(@NotNull Path path, boolean z10) throws IOException;

                    public abstract void atomicMove(@NotNull Path path, @NotNull Path path2) throws IOException;

                    @NotNull
                    public abstract Path canonicalize(@NotNull Path path) throws IOException;

                    public void copy(@NotNull Path source, @NotNull Path target) throws IOException {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(target, "target");
                        okio.internal.FileSystem.commonCopy(this, source, target);
                    }

                    public final void createDirectories(@NotNull Path dir, boolean z10) throws IOException {
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        okio.internal.FileSystem.commonCreateDirectories(this, dir, z10);
                    }

                    public final void createDirectory(@NotNull Path dir) throws IOException {
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        createDirectory(dir, false);
                    }

                    public abstract void createDirectory(@NotNull Path path, boolean z10) throws IOException;

                    public abstract void createSymlink(@NotNull Path path, @NotNull Path path2) throws IOException;

                    public final void delete(@NotNull Path path) throws IOException {
                        Intrinsics.checkNotNullParameter(path, "path");
                        delete(path, false);
                    }

                    public abstract void delete(@NotNull Path path, boolean z10) throws IOException;

                    public void deleteRecursively(@NotNull Path fileOrDirectory, boolean z10) throws IOException {
                        Intrinsics.checkNotNullParameter(fileOrDirectory, "fileOrDirectory");
                        okio.internal.FileSystem.commonDeleteRecursively(this, fileOrDirectory, z10);
                    }

                    public final boolean exists(@NotNull Path path) throws IOException {
                        Intrinsics.checkNotNullParameter(path, "path");
                        return okio.internal.FileSystem.commonExists(this, path);
                    }

                    @NotNull
                    public abstract List<Path> list(@NotNull Path path) throws IOException;

                    @Nullable
                    public abstract List<Path> listOrNull(@NotNull Path path);

                    @NotNull
                    public kotlin.sequences.f listRecursively(@NotNull Path dir, boolean z10) {
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        return okio.internal.FileSystem.commonListRecursively(this, dir, z10);
                    }

                    @NotNull
                    public final FileMetadata metadata(@NotNull Path path) throws IOException {
                        Intrinsics.checkNotNullParameter(path, "path");
                        return okio.internal.FileSystem.commonMetadata(this, path);
                    }

                    @Nullable
                    public abstract FileMetadata metadataOrNull(@NotNull Path path) throws IOException;

                    @NotNull
                    public abstract FileHandle openReadOnly(@NotNull Path path) throws IOException;

                    @NotNull
                    public final FileHandle openReadWrite(@NotNull Path file) throws IOException {
                        Intrinsics.checkNotNullParameter(file, "file");
                        return openReadWrite(file, false, false);
                    }

                    @NotNull
                    public abstract FileHandle openReadWrite(@NotNull Path path, boolean z10, boolean z11) throws IOException;

                    @NotNull
                    public final x sink(@NotNull Path file) throws IOException {
                        Intrinsics.checkNotNullParameter(file, "file");
                        return sink(file, false);
                    }

                    @NotNull
                    public abstract x sink(@NotNull Path path, boolean z10) throws IOException;

                    @NotNull
                    public abstract z source(@NotNull Path path) throws IOException;

                    public final void createDirectories(@NotNull Path dir) throws IOException {
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        createDirectories(dir, false);
                    }

                    public final void deleteRecursively(@NotNull Path fileOrDirectory) throws IOException {
                        Intrinsics.checkNotNullParameter(fileOrDirectory, "fileOrDirectory");
                        deleteRecursively(fileOrDirectory, false);
                    }

                    @NotNull
                    public final kotlin.sequences.f listRecursively(@NotNull Path dir) {
                        Intrinsics.checkNotNullParameter(dir, "dir");
                        return listRecursively(dir, false);
                    }
                }
