package io.didomi.sdk;

import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import io.didomi.sdk.user.model.UserAuthWithEncryptionParams;
import io.didomi.sdk.user.model.UserAuthWithHashParams;
import io.didomi.sdk.user.sync.model.RequestSource;
import io.didomi.sdk.user.sync.model.RequestSynchronizedUser;
import io.didomi.sdk.user.sync.model.RequestToken;
import io.didomi.sdk.user.sync.model.RequestUser;
import io.didomi.sdk.user.sync.model.SyncRequest;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class pe {
    private static final RequestSource a(oe oeVar) {
        String strK = oeVar.k();
        String strB = oeVar.b();
        String strO = oeVar.o();
        String strP = oeVar.p();
        Boolean boolC = oeVar.c();
        if (Intrinsics.areEqual(boolC, Boolean.FALSE)) {
            boolC = null;
        }
        return new RequestSource(strK, strB, strO, strP, boolC);
    }

    @NotNull
    public static final SyncRequest b(@NotNull oe oeVar, @NotNull String regulation) {
        Intrinsics.checkNotNullParameter(oeVar, "<this>");
        Intrinsics.checkNotNullParameter(regulation, "regulation");
        return new SyncRequest(a(oeVar), a(oeVar, regulation));
    }

    private static final RequestToken c(oe oeVar) {
        d2 d2Var = d2.f65521a;
        String strD = d2Var.d(oeVar.f());
        if (strD == null) {
            strD = "";
        }
        String strD2 = d2Var.d(oeVar.t());
        return new RequestToken(strD, strD2 != null ? strD2 : "", oeVar.d(), oeVar.m(), oeVar.e(), oeVar.n());
    }

    private static final List<RequestSynchronizedUser> b(oe oeVar) {
        UserAuthParams[] userAuthParamsArrQ = oeVar.q();
        if (userAuthParamsArrQ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(userAuthParamsArrQ.length);
        for (UserAuthParams userAuthParams : userAuthParamsArrQ) {
            String id2 = userAuthParams.getId();
            String algorithm = userAuthParams.getAlgorithm();
            String secretId = userAuthParams.getSecretId();
            Long expiration = userAuthParams.getExpiration();
            boolean z10 = userAuthParams instanceof UserAuthWithHashParams;
            UserAuthWithHashParams userAuthWithHashParams = z10 ? (UserAuthWithHashParams) userAuthParams : null;
            String salt = userAuthWithHashParams != null ? userAuthWithHashParams.getSalt() : null;
            UserAuthWithHashParams userAuthWithHashParams2 = z10 ? (UserAuthWithHashParams) userAuthParams : null;
            String digest = userAuthWithHashParams2 != null ? userAuthWithHashParams2.getDigest() : null;
            UserAuthWithEncryptionParams userAuthWithEncryptionParams = userAuthParams instanceof UserAuthWithEncryptionParams ? (UserAuthWithEncryptionParams) userAuthParams : null;
            arrayList.add(new RequestSynchronizedUser(id2, algorithm, secretId, salt, digest, expiration, userAuthWithEncryptionParams != null ? userAuthWithEncryptionParams.getInitializationVector() : null));
        }
        return arrayList;
    }

    private static final RequestUser a(oe oeVar, String str) {
        String strJ = oeVar.j();
        UserAuth userAuthU = oeVar.u();
        String id2 = userAuthU != null ? userAuthU.getId() : null;
        if (id2 == null) {
            id2 = "";
        }
        String str2 = id2;
        UserAuth userAuthU2 = oeVar.u();
        UserAuthParams userAuthParams = userAuthU2 instanceof UserAuthParams ? (UserAuthParams) userAuthU2 : null;
        String algorithm = userAuthParams != null ? userAuthParams.getAlgorithm() : null;
        UserAuth userAuthU3 = oeVar.u();
        UserAuthParams userAuthParams2 = userAuthU3 instanceof UserAuthParams ? (UserAuthParams) userAuthU3 : null;
        String secretId = userAuthParams2 != null ? userAuthParams2.getSecretId() : null;
        UserAuth userAuthU4 = oeVar.u();
        UserAuthParams userAuthParams3 = userAuthU4 instanceof UserAuthParams ? (UserAuthParams) userAuthU4 : null;
        Long expiration = userAuthParams3 != null ? userAuthParams3.getExpiration() : null;
        UserAuth userAuthU5 = oeVar.u();
        UserAuthWithHashParams userAuthWithHashParams = userAuthU5 instanceof UserAuthWithHashParams ? (UserAuthWithHashParams) userAuthU5 : null;
        String salt = userAuthWithHashParams != null ? userAuthWithHashParams.getSalt() : null;
        UserAuth userAuthU6 = oeVar.u();
        UserAuthWithHashParams userAuthWithHashParams2 = userAuthU6 instanceof UserAuthWithHashParams ? (UserAuthWithHashParams) userAuthU6 : null;
        String digest = userAuthWithHashParams2 != null ? userAuthWithHashParams2.getDigest() : null;
        UserAuth userAuthU7 = oeVar.u();
        UserAuthWithEncryptionParams userAuthWithEncryptionParams = userAuthU7 instanceof UserAuthWithEncryptionParams ? (UserAuthWithEncryptionParams) userAuthU7 : null;
        return new RequestUser(strJ, str2, algorithm, secretId, salt, digest, expiration, userAuthWithEncryptionParams != null ? userAuthWithEncryptionParams.getInitializationVector() : null, b(oeVar), oeVar.a(), c(oeVar), oeVar.r(), oeVar.s(), d2.f65521a.d(oeVar.l()), kotlin.collections.s0.setOf(str));
    }
}
