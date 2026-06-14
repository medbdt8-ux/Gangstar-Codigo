package com.google.common.io;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class Resources {

    class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f27815a = Lists.newArrayList();

        a() {
        }

        @Override // com.google.common.io.k
        public boolean processLine(String str) {
            this.f27815a.add(str);
            return true;
        }

        @Override // com.google.common.io.k
        public List<String> getResult() {
            return this.f27815a;
        }
    }

    private static final class b extends ByteSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final URL f27816a;

        /* synthetic */ b(URL url, a aVar) {
            this(url);
        }

        @Override // com.google.common.io.ByteSource
        public InputStream openStream() throws IOException {
            return this.f27816a.openStream();
        }

        public String toString() {
            return "Resources.asByteSource(" + this.f27816a + ")";
        }

        private b(URL url) {
            this.f27816a = (URL) Preconditions.checkNotNull(url);
        }
    }

    public static ByteSource asByteSource(URL url) {
        return new b(url, null);
    }

    public static CharSource asCharSource(URL url, Charset charset) {
        return asByteSource(url).asCharSource(charset);
    }

    public static void copy(URL url, OutputStream outputStream) throws Throwable {
        asByteSource(url).copyTo(outputStream);
    }

    public static URL getResource(String str) {
        URL resource = ((ClassLoader) MoreObjects.firstNonNull(Thread.currentThread().getContextClassLoader(), Resources.class.getClassLoader())).getResource(str);
        Preconditions.checkArgument(resource != null, "resource %s not found.", str);
        return resource;
    }

    public static <T> T readLines(URL url, Charset charset, k kVar) throws IOException {
        return (T) asCharSource(url, charset).readLines(kVar);
    }

    public static byte[] toByteArray(URL url) throws IOException {
        return asByteSource(url).read();
    }

    public static String toString(URL url, Charset charset) throws IOException {
        return asCharSource(url, charset).read();
    }

    public static List<String> readLines(URL url, Charset charset) throws IOException {
        return (List) readLines(url, charset, new a());
    }

    public static URL getResource(Class<?> cls, String str) {
        URL resource = cls.getResource(str);
        Preconditions.checkArgument(resource != null, "resource %s relative to %s not found.", str, cls.getName());
        return resource;
    }
}
