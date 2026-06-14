package com.moloco.sdk.internal.services.encryption;

import androidx.annotation.VisibleForTesting;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0617a f49299a = C0617a.f49300a;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.services.encryption.a$a, reason: collision with other inner class name */
    public static final class C0617a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ C0617a f49300a = new C0617a();

        @NotNull
        public final a a() {
            return new com.moloco.sdk.internal.services.encryption.b();
        }
    }

    public static final class b {
        @VisibleForTesting(otherwise = 2)
        public static /* synthetic */ void a() {
        }

        @VisibleForTesting(otherwise = 2)
        public static /* synthetic */ void b() {
        }
    }

    @NotNull
    String a(@NotNull byte[] bArr, @NotNull byte[] bArr2);

    @NotNull
    IvParameterSpec a();

    @NotNull
    byte[] a(@NotNull String str);

    @NotNull
    byte[] a(@NotNull byte[] bArr);

    @NotNull
    byte[] a(@NotNull byte[] bArr, @NotNull String str);

    @NotNull
    String b(@NotNull byte[] bArr);

    @NotNull
    SecretKeySpec b();

    @NotNull
    byte[] b(@NotNull byte[] bArr, @NotNull String str);
}
