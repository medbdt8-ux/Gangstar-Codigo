package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import io.ktor.http.ContentType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface m extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f52776a = a.f52777a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f52777a = new a();

        @NotNull
        public final m a(@NotNull o worker) {
            Intrinsics.checkNotNullParameter(worker, "worker");
            return new n(worker);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d
    /* synthetic */ void a(@NotNull String str);

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d
    /* synthetic */ void a(@NotNull String str, @NotNull byte[] bArr, @NotNull ContentType contentType, @Nullable String str2);
}
