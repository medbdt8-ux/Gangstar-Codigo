package okio;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class Okio {
    @NotNull
    public static final x appendingSink(@NotNull File file) throws FileNotFoundException {
        return Okio__JvmOkioKt.appendingSink(file);
    }

    @NotNull
    public static final FileSystem asResourceFileSystem(@NotNull ClassLoader classLoader) {
        return Okio__JvmOkioKt.asResourceFileSystem(classLoader);
    }

    @NotNull
    public static final x blackhole() {
        return Okio__OkioKt.blackhole();
    }

    @NotNull
    public static final d buffer(@NotNull x xVar) {
        return Okio__OkioKt.buffer(xVar);
    }

    @NotNull
    public static final f cipherSink(@NotNull x xVar, @NotNull Cipher cipher) {
        return Okio__JvmOkioKt.cipherSink(xVar, cipher);
    }

    @NotNull
    public static final g cipherSource(@NotNull z zVar, @NotNull Cipher cipher) {
        return Okio__JvmOkioKt.cipherSource(zVar, cipher);
    }

    @NotNull
    public static final HashingSink hashingSink(@NotNull x xVar, @NotNull MessageDigest messageDigest) {
        return Okio__JvmOkioKt.hashingSink(xVar, messageDigest);
    }

    @NotNull
    public static final HashingSource hashingSource(@NotNull z zVar, @NotNull MessageDigest messageDigest) {
        return Okio__JvmOkioKt.hashingSource(zVar, messageDigest);
    }

    public static final boolean isAndroidGetsocknameError(@NotNull AssertionError assertionError) {
        return Okio__JvmOkioKt.isAndroidGetsocknameError(assertionError);
    }

    @NotNull
    public static final FileSystem openZip(@NotNull FileSystem fileSystem, @NotNull Path path) throws IOException {
        return Okio__ZlibOkioKt.openZip(fileSystem, path);
    }

    @NotNull
    public static final x sink(@NotNull File file) throws FileNotFoundException {
        return Okio__JvmOkioKt.sink(file);
    }

    @NotNull
    public static final z source(@NotNull File file) throws FileNotFoundException {
        return Okio__JvmOkioKt.source(file);
    }

    public static final <T extends Closeable, R> R use(T t10, @NotNull oc.l lVar) {
        return (R) Okio__OkioKt.use(t10, lVar);
    }

    @NotNull
    public static final e buffer(@NotNull z zVar) {
        return Okio__OkioKt.buffer(zVar);
    }

    @NotNull
    public static final HashingSink hashingSink(@NotNull x xVar, @NotNull Mac mac) {
        return Okio__JvmOkioKt.hashingSink(xVar, mac);
    }

    @NotNull
    public static final HashingSource hashingSource(@NotNull z zVar, @NotNull Mac mac) {
        return Okio__JvmOkioKt.hashingSource(zVar, mac);
    }

    @NotNull
    public static final x sink(@NotNull File file, boolean z10) throws FileNotFoundException {
        return Okio__JvmOkioKt.sink(file, z10);
    }

    @NotNull
    public static final z source(@NotNull InputStream inputStream) {
        return Okio__JvmOkioKt.source(inputStream);
    }

    @NotNull
    public static final x sink(@NotNull OutputStream outputStream) {
        return Okio__JvmOkioKt.sink(outputStream);
    }

    @NotNull
    public static final z source(@NotNull Socket socket) throws IOException {
        return Okio__JvmOkioKt.source(socket);
    }

    @NotNull
    public static final x sink(@NotNull Socket socket) throws IOException {
        return Okio__JvmOkioKt.sink(socket);
    }

    @NotNull
    public static final z source(@NotNull java.nio.file.Path path, @NotNull OpenOption... openOptionArr) throws IOException {
        return Okio__JvmOkioKt.source(path, openOptionArr);
    }

    @NotNull
    public static final x sink(@NotNull java.nio.file.Path path, @NotNull OpenOption... openOptionArr) throws IOException {
        return Okio__JvmOkioKt.sink(path, openOptionArr);
    }
}
