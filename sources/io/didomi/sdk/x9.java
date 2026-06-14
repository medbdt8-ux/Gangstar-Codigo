package io.didomi.sdk;

import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import io.didomi.sdk.user.model.UserAuthWithEncryptionParams;
import io.didomi.sdk.user.model.UserAuthWithHashParams;
import io.didomi.sdk.user.sync.model.BatchRequestUser;
import io.didomi.sdk.user.sync.model.BatchSyncRequest;
import io.didomi.sdk.user.sync.model.RequestSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class x9 {
    @NotNull
    public static final BatchSyncRequest a(@NotNull w9 w9Var, @NotNull String regulation) {
        Intrinsics.checkNotNullParameter(w9Var, "<this>");
        Intrinsics.checkNotNullParameter(regulation, "regulation");
        return new BatchSyncRequest(a(w9Var), regulation, b(w9Var));
    }

    private static final List<BatchRequestUser> b(w9 w9Var) {
        DidomiUserParameters[] didomiUserParametersArrF = w9Var.f();
        ArrayList arrayList = new ArrayList(didomiUserParametersArrF.length);
        for (DidomiUserParameters didomiUserParameters : didomiUserParametersArrF) {
            UserAuth userAuth = didomiUserParameters.getUserAuth();
            String id2 = didomiUserParameters.getUserAuth().getId();
            boolean z10 = userAuth instanceof UserAuthParams;
            UserAuthParams userAuthParams = z10 ? (UserAuthParams) userAuth : null;
            String algorithm = userAuthParams != null ? userAuthParams.getAlgorithm() : null;
            UserAuthParams userAuthParams2 = z10 ? (UserAuthParams) userAuth : null;
            String secretId = userAuthParams2 != null ? userAuthParams2.getSecretId() : null;
            UserAuthParams userAuthParams3 = z10 ? (UserAuthParams) userAuth : null;
            Long expiration = userAuthParams3 != null ? userAuthParams3.getExpiration() : null;
            boolean z11 = userAuth instanceof UserAuthWithHashParams;
            UserAuthWithHashParams userAuthWithHashParams = z11 ? (UserAuthWithHashParams) userAuth : null;
            String salt = userAuthWithHashParams != null ? userAuthWithHashParams.getSalt() : null;
            UserAuthWithHashParams userAuthWithHashParams2 = z11 ? (UserAuthWithHashParams) userAuth : null;
            String digest = userAuthWithHashParams2 != null ? userAuthWithHashParams2.getDigest() : null;
            UserAuthWithEncryptionParams userAuthWithEncryptionParams = userAuth instanceof UserAuthWithEncryptionParams ? (UserAuthWithEncryptionParams) userAuth : null;
            arrayList.add(new BatchRequestUser(id2, algorithm, secretId, salt, digest, expiration, userAuthWithEncryptionParams != null ? userAuthWithEncryptionParams.getInitializationVector() : null));
        }
        return arrayList;
    }

    private static final RequestSource a(w9 w9Var) {
        return new RequestSource(w9Var.c(), w9Var.a(), w9Var.d(), w9Var.e(), null);
    }
}
