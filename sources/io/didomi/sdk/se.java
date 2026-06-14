package io.didomi.sdk;

import io.didomi.sdk.user.sync.model.ResponseConsents;
import io.didomi.sdk.user.sync.model.ResponseToken;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class se {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(@org.jetbrains.annotations.NotNull io.didomi.sdk.user.sync.model.ResponseConsents r3) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            io.didomi.sdk.consent.model.ConsentChoices r0 = r3.getConsentPurposes()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L19
            java.util.Collection r0 = r0.getDisabled()
            if (r0 == 0) goto L19
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r2
            goto L1a
        L19:
            r0 = r1
        L1a:
            if (r0 != 0) goto L31
            io.didomi.sdk.consent.model.ConsentChoices r0 = r3.getConsentVendors()
            if (r0 == 0) goto L2e
            java.util.Collection r0 = r0.getDisabled()
            if (r0 == 0) goto L2e
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r2
            goto L2f
        L2e:
            r0 = r1
        L2f:
            if (r0 == 0) goto L5a
        L31:
            io.didomi.sdk.consent.model.ConsentChoices r0 = r3.getConsentPurposes()
            if (r0 == 0) goto L42
            java.util.Collection r0 = r0.getEnabled()
            if (r0 == 0) goto L42
            boolean r0 = r0.isEmpty()
            goto L43
        L42:
            r0 = r2
        L43:
            if (r0 == 0) goto L5a
            io.didomi.sdk.consent.model.ConsentChoices r3 = r3.getConsentVendors()
            if (r3 == 0) goto L56
            java.util.Collection r3 = r3.getEnabled()
            if (r3 == 0) goto L56
            boolean r3 = r3.isEmpty()
            goto L57
        L56:
            r3 = r2
        L57:
            if (r3 == 0) goto L5a
            return r2
        L5a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.se.a(io.didomi.sdk.user.sync.model.ResponseConsents):boolean");
    }

    public static final boolean a(@Nullable ResponseToken responseToken, @NotNull n appConfiguration) {
        Date dateA;
        Intrinsics.checkNotNullParameter(appConfiguration, "appConfiguration");
        boolean z10 = false;
        if (responseToken == null || (dateA = d2.f65521a.a(responseToken.getUpdated())) == null) {
            return false;
        }
        c1 c1Var = c1.f65413a;
        ResponseConsents consents = responseToken.getConsents();
        if (consents != null && a(consents)) {
            z10 = true;
        }
        return c1Var.a(dateA, z10, appConfiguration);
    }
}
