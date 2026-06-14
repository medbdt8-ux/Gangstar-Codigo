package com.google.common.reflect;

import com.google.common.base.CharMatcher;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.base.StandardSystemProperty;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.z5;
import com.google.common.io.ByteSource;
import com.google.common.io.CharSource;
import com.google.common.io.Resources;
import com.google.common.reflect.ClassPath;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.Charset;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class ClassPath {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f28062b = Logger.getLogger(ClassPath.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Splitter f28063c = Splitter.on(" ").omitEmptyStrings();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableSet f28064a;

    public static final class a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f28065d;

        a(File file, String str, ClassLoader classLoader) {
            super(file, str, classLoader);
            this.f28065d = ClassPath.c(str);
        }

        public String getName() {
            return this.f28065d;
        }

        public String getPackageName() {
            return Reflection.getPackageName(this.f28065d);
        }

        public String getSimpleName() {
            int iLastIndexOf = this.f28065d.lastIndexOf(36);
            if (iLastIndexOf != -1) {
                return CharMatcher.inRange('0', '9').trimLeadingFrom(this.f28065d.substring(iLastIndexOf + 1));
            }
            String packageName = getPackageName();
            return packageName.isEmpty() ? this.f28065d : this.f28065d.substring(packageName.length() + 1);
        }

        public boolean isTopLevel() {
            return this.f28065d.indexOf(36) == -1;
        }

        public Class<?> load() {
            try {
                return this.f28070c.loadClass(this.f28065d);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException(e10);
            }
        }

        @Override // com.google.common.reflect.ClassPath.c
        public String toString() {
            return this.f28065d;
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final File f28066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ClassLoader f28067b;

        b(File file, ClassLoader classLoader) {
            this.f28066a = (File) Preconditions.checkNotNull(file);
            this.f28067b = (ClassLoader) Preconditions.checkNotNull(classLoader);
        }

        private void a(File file, Set set, ImmutableSet.a aVar) throws IOException {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        b(file, aVar);
                    } else {
                        d(file, set, aVar);
                    }
                }
            } catch (SecurityException e10) {
                ClassPath.f28062b.warning("Cannot access " + file + ": " + e10);
            }
        }

        private void b(File file, ImmutableSet.a aVar) throws IOException {
            HashSet hashSet = new HashSet();
            hashSet.add(file.getCanonicalFile());
            c(file, "", hashSet, aVar);
        }

        private void c(File file, String str, Set set, ImmutableSet.a aVar) throws IOException {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                ClassPath.f28062b.warning("Cannot read directory " + file);
                return;
            }
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if (file2.isDirectory()) {
                    File canonicalFile = file2.getCanonicalFile();
                    if (set.add(canonicalFile)) {
                        c(canonicalFile, str + name + "/", set, aVar);
                        set.remove(canonicalFile);
                    }
                } else {
                    String str2 = str + name;
                    if (!str2.equals("META-INF/MANIFEST.MF")) {
                        aVar.add((Object) c.a(file2, str2, this.f28067b));
                    }
                }
            }
        }

        private void d(File file, Set set, ImmutableSet.a aVar) {
            try {
                JarFile jarFile = new JarFile(file);
                try {
                    z5 it = ClassPath.f(file, jarFile.getManifest()).iterator();
                    while (it.hasNext()) {
                        File file2 = (File) it.next();
                        if (set.add(file2.getCanonicalFile())) {
                            a(file2, set, aVar);
                        }
                    }
                    e(jarFile, aVar);
                    try {
                        jarFile.close();
                    } catch (IOException unused) {
                    }
                } catch (Throwable th) {
                    try {
                        jarFile.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            } catch (IOException unused3) {
            }
        }

        private void e(JarFile jarFile, ImmutableSet.a aVar) {
            Enumeration<JarEntry> enumerationEntries = jarFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                if (!jarEntryNextElement.isDirectory() && !jarEntryNextElement.getName().equals("META-INF/MANIFEST.MF")) {
                    aVar.add((Object) c.a(new File(jarFile.getName()), jarEntryNextElement.getName(), this.f28067b));
                }
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f28066a.equals(bVar.f28066a) && this.f28067b.equals(bVar.f28067b);
        }

        public final File file() {
            return this.f28066a;
        }

        public int hashCode() {
            return this.f28066a.hashCode();
        }

        public ImmutableSet<c> scanResources() throws IOException {
            return scanResources(new HashSet());
        }

        public String toString() {
            return this.f28066a.toString();
        }

        public ImmutableSet<c> scanResources(Set<File> set) throws IOException {
            ImmutableSet.a aVarBuilder = ImmutableSet.builder();
            set.add(this.f28066a);
            a(this.f28066a, set, aVarBuilder);
            return aVarBuilder.build();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f28068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f28069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ClassLoader f28070c;

        c(File file, String str, ClassLoader classLoader) {
            this.f28068a = (File) Preconditions.checkNotNull(file);
            this.f28069b = (String) Preconditions.checkNotNull(str);
            this.f28070c = (ClassLoader) Preconditions.checkNotNull(classLoader);
        }

        static c a(File file, String str, ClassLoader classLoader) {
            return str.endsWith(".class") ? new a(file, str, classLoader) : new c(file, str, classLoader);
        }

        public final ByteSource asByteSource() {
            return Resources.asByteSource(url());
        }

        public final CharSource asCharSource(Charset charset) {
            return Resources.asCharSource(url(), charset);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f28069b.equals(cVar.f28069b) && this.f28070c == cVar.f28070c;
        }

        public final String getResourceName() {
            return this.f28069b;
        }

        public int hashCode() {
            return this.f28069b.hashCode();
        }

        public String toString() {
            return this.f28069b;
        }

        public final URL url() {
            URL resource = this.f28070c.getResource(this.f28069b);
            if (resource != null) {
                return resource;
            }
            throw new NoSuchElementException(this.f28069b);
        }
    }

    private ClassPath(ImmutableSet immutableSet) {
        this.f28064a = immutableSet;
    }

    private static ImmutableList b(ClassLoader classLoader) {
        return classLoader instanceof URLClassLoader ? ImmutableList.copyOf(((URLClassLoader) classLoader).getURLs()) : classLoader.equals(ClassLoader.getSystemClassLoader()) ? h() : ImmutableList.of();
    }

    static String c(String str) {
        return str.substring(0, str.length() - 6).replace('/', '.');
    }

    static ImmutableMap d(ClassLoader classLoader) {
        LinkedHashMap linkedHashMapNewLinkedHashMap = Maps.newLinkedHashMap();
        ClassLoader parent = classLoader.getParent();
        if (parent != null) {
            linkedHashMapNewLinkedHashMap.putAll(d(parent));
        }
        z5 it = b(classLoader).iterator();
        while (it.hasNext()) {
            URL url = (URL) it.next();
            if (url.getProtocol().equals("file")) {
                File fileI = i(url);
                if (!linkedHashMapNewLinkedHashMap.containsKey(fileI)) {
                    linkedHashMapNewLinkedHashMap.put(fileI, classLoader);
                }
            }
        }
        return ImmutableMap.copyOf((Map) linkedHashMapNewLinkedHashMap);
    }

    static URL e(File file, String str) {
        return new URL(file.toURI().toURL(), str);
    }

    static ImmutableSet f(File file, Manifest manifest) {
        if (manifest == null) {
            return ImmutableSet.of();
        }
        ImmutableSet.a aVarBuilder = ImmutableSet.builder();
        String value = manifest.getMainAttributes().getValue(Attributes.Name.CLASS_PATH.toString());
        if (value != null) {
            for (String str : f28063c.split(value)) {
                try {
                    URL urlE = e(file, str);
                    if (urlE.getProtocol().equals("file")) {
                        aVarBuilder.add((Object) i(urlE));
                    }
                } catch (MalformedURLException unused) {
                    f28062b.warning("Invalid Class-Path entry: " + str);
                }
            }
        }
        return aVarBuilder.build();
    }

    public static ClassPath from(ClassLoader classLoader) throws IOException {
        ImmutableSet immutableSetG = g(classLoader);
        HashSet hashSet = new HashSet();
        z5 it = immutableSetG.iterator();
        while (it.hasNext()) {
            hashSet.add(((b) it.next()).file());
        }
        ImmutableSet.a aVarBuilder = ImmutableSet.builder();
        z5 it2 = immutableSetG.iterator();
        while (it2.hasNext()) {
            aVarBuilder.addAll((Iterable<Object>) ((b) it2.next()).scanResources(hashSet));
        }
        return new ClassPath(aVarBuilder.build());
    }

    static ImmutableSet g(ClassLoader classLoader) {
        ImmutableSet.a aVarBuilder = ImmutableSet.builder();
        z5 it = d(classLoader).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVarBuilder.add((Object) new b((File) entry.getKey(), (ClassLoader) entry.getValue()));
        }
        return aVarBuilder.build();
    }

    static ImmutableList h() {
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (String str : Splitter.on(StandardSystemProperty.PATH_SEPARATOR.value()).split(StandardSystemProperty.JAVA_CLASS_PATH.value())) {
            try {
                try {
                    aVarBuilder.add((Object) new File(str).toURI().toURL());
                } catch (SecurityException unused) {
                    aVarBuilder.add((Object) new URL("file", (String) null, new File(str).getAbsolutePath()));
                }
            } catch (MalformedURLException e10) {
                f28062b.log(Level.WARNING, "malformed classpath entry: " + str, (Throwable) e10);
            }
        }
        return aVarBuilder.build();
    }

    static File i(URL url) {
        Preconditions.checkArgument(url.getProtocol().equals("file"));
        try {
            return new File(url.toURI());
        } catch (URISyntaxException unused) {
            return new File(url.getPath());
        }
    }

    public ImmutableSet<a> getAllClasses() {
        return FluentIterable.from(this.f28064a).filter(a.class).toSet();
    }

    public ImmutableSet<c> getResources() {
        return this.f28064a;
    }

    public ImmutableSet<a> getTopLevelClasses() {
        return FluentIterable.from(this.f28064a).filter(a.class).filter(new com.google.common.base.i() { // from class: com.google.common.reflect.a
            @Override // com.google.common.base.i
            public final boolean apply(Object obj) {
                return ((ClassPath.a) obj).isTopLevel();
            }
        }).toSet();
    }

    public ImmutableSet<a> getTopLevelClassesRecursive(String str) {
        Preconditions.checkNotNull(str);
        String str2 = str + '.';
        ImmutableSet.a aVarBuilder = ImmutableSet.builder();
        z5 it = getTopLevelClasses().iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.getName().startsWith(str2)) {
                aVarBuilder.add((Object) aVar);
            }
        }
        return aVarBuilder.build();
    }

    public ImmutableSet<a> getTopLevelClasses(String str) {
        Preconditions.checkNotNull(str);
        ImmutableSet.a aVarBuilder = ImmutableSet.builder();
        z5 it = getTopLevelClasses().iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.getPackageName().equals(str)) {
                aVarBuilder.add((Object) aVar);
            }
        }
        return aVarBuilder.build();
    }
}
