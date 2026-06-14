package io.didomi.sdk;

import io.didomi.sdk.consent.model.DcsUser;
import io.didomi.sdk.user.model.UserAuthParams;
import io.didomi.sdk.user.model.UserAuthWithEncryptionParams;
import io.didomi.sdk.user.model.UserAuthWithHashParams;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class zk {
    @NotNull
    public static final DcsUser a(@NotNull UserAuthParams userAuthParams) {
        Intrinsics.checkNotNullParameter(userAuthParams, "<this>");
        String id2 = userAuthParams.getId();
        String algorithm = userAuthParams.getAlgorithm();
        String secretId = userAuthParams.getSecretId();
        boolean z10 = userAuthParams instanceof UserAuthWithHashParams;
        UserAuthWithHashParams userAuthWithHashParams = z10 ? (UserAuthWithHashParams) userAuthParams : null;
        String digest = userAuthWithHashParams != null ? userAuthWithHashParams.getDigest() : null;
        UserAuthWithHashParams userAuthWithHashParams2 = z10 ? (UserAuthWithHashParams) userAuthParams : null;
        String salt = userAuthWithHashParams2 != null ? userAuthWithHashParams2.getSalt() : null;
        Long expiration = userAuthParams.getExpiration();
        UserAuthWithEncryptionParams userAuthWithEncryptionParams = userAuthParams instanceof UserAuthWithEncryptionParams ? (UserAuthWithEncryptionParams) userAuthParams : null;
        return new DcsUser(id2, algorithm, secretId, digest, salt, expiration, userAuthWithEncryptionParams != null ? userAuthWithEncryptionParams.getInitializationVector() : null);
    }
}
