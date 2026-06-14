package io.ktor.util;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import org.jetbrains.annotations.NotNull;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes10.dex */
public final class NonceKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f69820a = kotlin.collections.b0.listOf((Object[]) new String[]{"NativePRNGNonBlocking", "WINDOWS-PRNG", "DRBG"});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Channel f69821b = ChannelKt.Channel$default(1024, null, null, 6, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final CoroutineName f69822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Job f69823d;

    static {
        CoroutineName coroutineName = new CoroutineName("nonce-generator");
        f69822c = coroutineName;
        f69823d = BuildersKt.launch(kotlinx.coroutines.h0.f78910a, Dispatchers.getIO().plus(NonCancellable.f78451e).plus(coroutineName), CoroutineStart.f78396b, new NonceKt$nonceGeneratorJob$1(null));
    }

    private static final SecureRandom a(String str) {
        try {
            return str != null ? SecureRandom.getInstance(str) : new SecureRandom();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    static /* synthetic */ SecureRandom b(String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecureRandom c() {
        SecureRandom secureRandomA;
        String property = System.getProperty("io.ktor.random.secure.random.provider");
        if (property != null && (secureRandomA = a(property)) != null) {
            return secureRandomA;
        }
        Iterator it = f69820a.iterator();
        while (it.hasNext()) {
            SecureRandom secureRandomA2 = a((String) it.next());
            if (secureRandomA2 != null) {
                return secureRandomA2;
            }
        }
        LoggerFactory.getLogger("io.ktor.util.random").warn("None of the " + kotlin.collections.b0.joinToString$default(f69820a, ", ", null, null, 0, null, null, 62, null) + " found, fallback to default");
        SecureRandom secureRandomB = b(null, 1, null);
        if (secureRandomB != null) {
            return secureRandomB;
        }
        throw new IllegalStateException("No SecureRandom implementation found");
    }

    public static final void ensureNonceGeneratorRunning() {
        f69823d.start();
    }

    @NotNull
    public static final Channel getSeedChannel() {
        return f69821b;
    }
}
