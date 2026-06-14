package com.google.common.io;

import com.google.common.base.StandardSystemProperty;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.common.io.p;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.FileSystems;
import java.nio.file.Paths;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryFlag;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final p f27847a = b();

    private static final class b extends p {
        private b() {
            super();
        }

        @Override // com.google.common.io.p
        File a() {
            File file = new File(StandardSystemProperty.JAVA_IO_TMPDIR.value());
            String str = System.currentTimeMillis() + "-";
            for (int i10 = 0; i10 < 10000; i10++) {
                File file2 = new File(file, str + i10);
                if (file2.mkdir()) {
                    return file2;
                }
            }
            throw new IllegalStateException("Failed to create directory within 10000 attempts (tried " + str + "0 to " + str + "9999)");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final b f27848b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f27849c;

        class a implements FileAttribute {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ImmutableList f27850a;

            a(ImmutableList immutableList) {
                this.f27850a = immutableList;
            }

            @Override // java.nio.file.attribute.FileAttribute
            public String name() {
                return "acl:acl";
            }

            @Override // java.nio.file.attribute.FileAttribute
            public ImmutableList<AclEntry> value() {
                return this.f27850a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        interface b {
            FileAttribute<?> get() throws IOException;
        }

        static {
            Set setSupportedFileAttributeViews = FileSystems.getDefault().supportedFileAttributeViews();
            if (setSupportedFileAttributeViews.contains("posix")) {
                f27848b = new b() { // from class: com.google.common.io.i0
                    @Override // com.google.common.io.p.c.b
                    public final FileAttribute get() {
                        return p.c.i();
                    }
                };
                f27849c = new b() { // from class: com.google.common.io.j0
                    @Override // com.google.common.io.p.c.b
                    public final FileAttribute get() {
                        return p.c.j();
                    }
                };
            } else if (setSupportedFileAttributeViews.contains("acl")) {
                b bVarN = n();
                f27849c = bVarN;
                f27848b = bVarN;
            } else {
                b bVar = new b() { // from class: com.google.common.io.k0
                    @Override // com.google.common.io.p.c.b
                    public final FileAttribute get() {
                        return p.c.k();
                    }
                };
                f27849c = bVar;
                f27848b = bVar;
            }
        }

        private c() {
            super();
        }

        private static String h() {
            String strValue = StandardSystemProperty.USER_NAME.value();
            Objects.requireNonNull(strValue);
            try {
                Class<?> cls = Class.forName("java.lang.ProcessHandle");
                Class<?> cls2 = Class.forName("java.lang.ProcessHandle$Info");
                Class<?> cls3 = Class.forName("java.util.Optional");
                Method method = cls.getMethod("current", null);
                Method method2 = cls.getMethod("info", null);
                Object objInvoke = cls3.getMethod("orElse", Object.class).invoke(cls2.getMethod("user", null).invoke(method2.invoke(method.invoke(null, null), null), null), strValue);
                Objects.requireNonNull(objInvoke);
                return (String) objInvoke;
            } catch (ClassNotFoundException unused) {
                return strValue;
            } catch (IllegalAccessException | NoSuchMethodException unused2) {
                return strValue;
            } catch (InvocationTargetException e10) {
                Throwables.throwIfUnchecked(e10.getCause());
                return strValue;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute i() {
            return PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute j() {
            return PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute k() throws IOException {
            throw new IOException("unrecognized FileSystem type " + FileSystems.getDefault());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute l(FileAttribute fileAttribute) {
            return fileAttribute;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute m(IOException iOException) throws IOException {
            throw new IOException("Could not find user", iOException);
        }

        private static b n() {
            try {
                final a aVar = new a(ImmutableList.of(AclEntry.newBuilder().setType(AclEntryType.ALLOW).setPrincipal(FileSystems.getDefault().getUserPrincipalLookupService().lookupPrincipalByName(h())).setPermissions((Set<AclEntryPermission>) EnumSet.allOf(w.a())).setFlags(AclEntryFlag.DIRECTORY_INHERIT, AclEntryFlag.FILE_INHERIT).build()));
                return new b() { // from class: com.google.common.io.l0
                    @Override // com.google.common.io.p.c.b
                    public final FileAttribute get() {
                        return p.c.l(aVar);
                    }
                };
            } catch (IOException e10) {
                return new b() { // from class: com.google.common.io.m0
                    @Override // com.google.common.io.p.c.b
                    public final FileAttribute get() {
                        return p.c.m(e10);
                    }
                };
            }
        }

        @Override // com.google.common.io.p
        File a() {
            try {
                return java.nio.file.Files.createTempDirectory(Paths.get(StandardSystemProperty.JAVA_IO_TMPDIR.value(), new String[0]), null, f27849c.get()).toFile();
            } catch (IOException e10) {
                throw new IllegalStateException("Failed to create directory", e10);
            }
        }
    }

    private static final class d extends p {
        private d() {
            super();
        }

        @Override // com.google.common.io.p
        File a() {
            throw new IllegalStateException("Guava cannot securely create temporary files or directories under SDK versions before Jelly Bean. You can create one yourself, either in the insecure default directory or in a more secure directory, such as context.getCacheDir(). For more information, see the Javadoc for Files.createTempDir().");
        }
    }

    private static p b() {
        try {
            try {
                Class.forName("java.nio.file.Path");
                return new c();
            } catch (ClassNotFoundException unused) {
                return ((Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue() < ((Integer) Class.forName("android.os.Build$VERSION_CODES").getField("JELLY_BEAN").get(null)).intValue() ? new d() : new b();
            }
        } catch (ClassNotFoundException unused2) {
            return new d();
        } catch (IllegalAccessException unused3) {
            return new d();
        } catch (NoSuchFieldException unused4) {
            return new d();
        }
    }

    abstract File a();

    private p() {
    }
}
