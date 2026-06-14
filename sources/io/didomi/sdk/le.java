package io.didomi.sdk;

import io.didomi.sdk.config.app.SyncConfiguration;
import io.didomi.sdk.user.model.UserAuth;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class le {
    public static final boolean a(@NotNull SyncConfiguration syncConfiguration, @NotNull oe parameters) {
        Intrinsics.checkNotNullParameter(syncConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        if (!syncConfiguration.getEnabled()) {
            return true;
        }
        UserAuth userAuthU = parameters.u();
        String id2 = userAuthU != null ? userAuthU.getId() : null;
        return id2 == null || kotlin.text.j.isBlank(id2) || a(syncConfiguration, parameters.l());
    }

    private static final boolean a(SyncConfiguration syncConfiguration, Date date) {
        return date != null && d2.f65521a.b(date) <= syncConfiguration.getFrequency();
    }
}
