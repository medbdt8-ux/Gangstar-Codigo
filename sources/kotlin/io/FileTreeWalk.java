package kotlin.io;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FileTreeWalk implements kotlin.sequences.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f77751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileWalkDirection f77752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f77753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f77754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p f77755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f77756f;

    private static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull File rootDir) {
            super(rootDir);
            Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        }
    }

    private final class b extends kotlin.collections.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayDeque f77757c;

        private final class a extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f77759b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private File[] f77760c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f77761d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f77762e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ b f77763f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull b bVar, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.f77763f = bVar;
            }

            @Override // kotlin.io.FileTreeWalk.c
            @Nullable
            public File step() {
                if (!this.f77762e && this.f77760c == null) {
                    l lVar = FileTreeWalk.this.f77753c;
                    if (lVar != null && !((Boolean) lVar.invoke(getRoot())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = getRoot().listFiles();
                    this.f77760c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        p pVar = FileTreeWalk.this.f77755e;
                        if (pVar != null) {
                            pVar.invoke(getRoot(), new AccessDeniedException(getRoot(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f77762e = true;
                    }
                }
                File[] fileArr = this.f77760c;
                if (fileArr != null) {
                    int i10 = this.f77761d;
                    Intrinsics.checkNotNull(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f77760c;
                        Intrinsics.checkNotNull(fileArr2);
                        int i11 = this.f77761d;
                        this.f77761d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.f77759b) {
                    this.f77759b = true;
                    return getRoot();
                }
                l lVar2 = FileTreeWalk.this.f77754d;
                if (lVar2 != null) {
                    lVar2.invoke(getRoot());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: kotlin.io.FileTreeWalk$b$b, reason: collision with other inner class name */
        private final class C1065b extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f77764b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f77765c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1065b(@NotNull b bVar, File rootFile) {
                super(rootFile);
                Intrinsics.checkNotNullParameter(rootFile, "rootFile");
                this.f77765c = bVar;
            }

            @Override // kotlin.io.FileTreeWalk.c
            @Nullable
            public File step() {
                if (this.f77764b) {
                    return null;
                }
                this.f77764b = true;
                return getRoot();
            }
        }

        private final class c extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f77766b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private File[] f77767c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f77768d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f77769e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull b bVar, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.f77769e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // kotlin.io.FileTreeWalk.c
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.io.File step() {
                /*
                    r10 = this;
                    boolean r0 = r10.f77766b
                    r1 = 0
                    if (r0 != 0) goto L28
                    kotlin.io.FileTreeWalk$b r0 = r10.f77769e
                    kotlin.io.FileTreeWalk r0 = kotlin.io.FileTreeWalk.this
                    oc.l r0 = kotlin.io.FileTreeWalk.access$getOnEnter$p(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r10.getRoot()
                    java.lang.Object r0 = r0.invoke(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r10.f77766b = r0
                    java.io.File r0 = r10.getRoot()
                    return r0
                L28:
                    java.io.File[] r0 = r10.f77767c
                    if (r0 == 0) goto L47
                    int r2 = r10.f77768d
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L47
                L35:
                    kotlin.io.FileTreeWalk$b r0 = r10.f77769e
                    kotlin.io.FileTreeWalk r0 = kotlin.io.FileTreeWalk.this
                    oc.l r0 = kotlin.io.FileTreeWalk.access$getOnLeave$p(r0)
                    if (r0 == 0) goto L46
                    java.io.File r2 = r10.getRoot()
                    r0.invoke(r2)
                L46:
                    return r1
                L47:
                    java.io.File[] r0 = r10.f77767c
                    if (r0 != 0) goto L93
                    java.io.File r0 = r10.getRoot()
                    java.io.File[] r0 = r0.listFiles()
                    r10.f77767c = r0
                    if (r0 != 0) goto L77
                    kotlin.io.FileTreeWalk$b r0 = r10.f77769e
                    kotlin.io.FileTreeWalk r0 = kotlin.io.FileTreeWalk.this
                    oc.p r0 = kotlin.io.FileTreeWalk.access$getOnFail$p(r0)
                    if (r0 == 0) goto L77
                    java.io.File r2 = r10.getRoot()
                    kotlin.io.AccessDeniedException r9 = new kotlin.io.AccessDeniedException
                    java.io.File r4 = r10.getRoot()
                    r7 = 2
                    r8 = 0
                    r5 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r3 = r9
                    r3.<init>(r4, r5, r6, r7, r8)
                    r0.invoke(r2, r9)
                L77:
                    java.io.File[] r0 = r10.f77767c
                    if (r0 == 0) goto L81
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L93
                L81:
                    kotlin.io.FileTreeWalk$b r0 = r10.f77769e
                    kotlin.io.FileTreeWalk r0 = kotlin.io.FileTreeWalk.this
                    oc.l r0 = kotlin.io.FileTreeWalk.access$getOnLeave$p(r0)
                    if (r0 == 0) goto L92
                    java.io.File r2 = r10.getRoot()
                    r0.invoke(r2)
                L92:
                    return r1
                L93:
                    java.io.File[] r0 = r10.f77767c
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r1 = r10.f77768d
                    int r2 = r1 + 1
                    r10.f77768d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FileTreeWalk.b.c.step():java.io.File");
            }
        }

        public static final /* synthetic */ class d {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FileWalkDirection.values().length];
                try {
                    iArr[FileWalkDirection.f77771a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FileWalkDirection.f77772b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public b() {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f77757c = arrayDeque;
            if (FileTreeWalk.this.f77751a.isDirectory()) {
                arrayDeque.push(e(FileTreeWalk.this.f77751a));
            } else if (FileTreeWalk.this.f77751a.isFile()) {
                arrayDeque.push(new C1065b(this, FileTreeWalk.this.f77751a));
            } else {
                b();
            }
        }

        private final a e(File file) {
            int i10 = d.$EnumSwitchMapping$0[FileTreeWalk.this.f77752b.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new a(this, file);
            }
            throw new NoWhenBranchMatchedException();
        }

        private final File f() {
            File fileStep;
            while (true) {
                c cVar = (c) this.f77757c.peek();
                if (cVar == null) {
                    return null;
                }
                fileStep = cVar.step();
                if (fileStep == null) {
                    this.f77757c.pop();
                } else {
                    if (Intrinsics.areEqual(fileStep, cVar.getRoot()) || !fileStep.isDirectory() || this.f77757c.size() >= FileTreeWalk.this.f77756f) {
                        break;
                    }
                    this.f77757c.push(e(fileStep));
                }
            }
            return fileStep;
        }

        @Override // kotlin.collections.c
        protected void a() {
            File fileF = f();
            if (fileF != null) {
                c(fileF);
            } else {
                b();
            }
        }
    }

    private static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f77770a;

        public c(@NotNull File root) {
            Intrinsics.checkNotNullParameter(root, "root");
            this.f77770a = root;
        }

        @NotNull
        public final File getRoot() {
            return this.f77770a;
        }

        @Nullable
        public abstract File step();
    }

    private FileTreeWalk(File file, FileWalkDirection fileWalkDirection, l lVar, l lVar2, p pVar, int i10) {
        this.f77751a = file;
        this.f77752b = fileWalkDirection;
        this.f77753c = lVar;
        this.f77754d = lVar2;
        this.f77755e = pVar;
        this.f77756f = i10;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<File> iterator() {
        return new b();
    }

    @NotNull
    public final FileTreeWalk maxDepth(int i10) {
        if (i10 > 0) {
            return new FileTreeWalk(this.f77751a, this.f77752b, this.f77753c, this.f77754d, this.f77755e, i10);
        }
        throw new IllegalArgumentException("depth must be positive, but was " + i10 + '.');
    }

    @NotNull
    public final FileTreeWalk onEnter(@NotNull l function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return new FileTreeWalk(this.f77751a, this.f77752b, function, this.f77754d, this.f77755e, this.f77756f);
    }

    @NotNull
    public final FileTreeWalk onFail(@NotNull p function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return new FileTreeWalk(this.f77751a, this.f77752b, this.f77753c, this.f77754d, function, this.f77756f);
    }

    @NotNull
    public final FileTreeWalk onLeave(@NotNull l function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return new FileTreeWalk(this.f77751a, this.f77752b, this.f77753c, function, this.f77755e, this.f77756f);
    }

    /* synthetic */ FileTreeWalk(File file, FileWalkDirection fileWalkDirection, l lVar, l lVar2, p pVar, int i10, int i11, kotlin.jvm.internal.l lVar3) {
        this(file, (i11 & 2) != 0 ? FileWalkDirection.f77771a : fileWalkDirection, lVar, lVar2, pVar, (i11 & 32) != 0 ? Integer.MAX_VALUE : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FileTreeWalk(@NotNull File start, @NotNull FileWalkDirection direction) {
        this(start, direction, null, null, null, 0, 32, null);
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(direction, "direction");
    }

    public /* synthetic */ FileTreeWalk(File file, FileWalkDirection fileWalkDirection, int i10, kotlin.jvm.internal.l lVar) {
        this(file, (i10 & 2) != 0 ? FileWalkDirection.f77771a : fileWalkDirection);
    }
}
