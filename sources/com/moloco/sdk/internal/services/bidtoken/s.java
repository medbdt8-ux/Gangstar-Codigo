package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.BidToken;
import com.moloco.sdk.service_locator.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f49241a = a.f49242a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f49242a = new a();

        @NotNull
        public final s a() {
            a.e eVar = a.e.f49592a;
            return new t(eVar.l(), eVar.m());
        }
    }

    @NotNull
    BidToken.ClientBidToken a(@NotNull byte[] bArr);

    @NotNull
    BidToken.ClientBidTokenComponents a(@NotNull com.moloco.sdk.internal.services.bidtoken.providers.k kVar, @NotNull f fVar);

    @NotNull
    byte[] a(@NotNull byte[] bArr, @NotNull byte[] bArr2);

    @NotNull
    BidToken.ClientBidTokenComponents b(@NotNull byte[] bArr);
}
