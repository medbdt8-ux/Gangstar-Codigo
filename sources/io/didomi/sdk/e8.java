package io.didomi.sdk;

import io.didomi.sdk.models.InternalVendor;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e8 {
    public static final void a(@NotNull d8 d8Var, @NotNull qd sdkConfiguration) {
        Intrinsics.checkNotNullParameter(d8Var, "<this>");
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        d8Var.a(0);
        for (InternalVendor internalVendor : d8Var.a().values()) {
            internalVendor.setNamespace("iab");
            internalVendor.setPurposeIds(rd.a(sdkConfiguration, internalVendor.getPurposeIds()));
            internalVendor.setLegIntPurposeIds(rd.a(sdkConfiguration, internalVendor.getLegIntPurposeIds()));
            internalVendor.setFlexiblePurposeIds(rd.a(sdkConfiguration, internalVendor.getFlexiblePurposeIds()));
            int i10 = Integer.parseInt(internalVendor.getId());
            if (i10 > d8Var.f()) {
                d8Var.a(i10);
            }
        }
    }

    @Nullable
    public static final Date a(@NotNull d8 d8Var) {
        Intrinsics.checkNotNullParameter(d8Var, "<this>");
        String lastUpdated = d8Var.getLastUpdated();
        if (lastUpdated == null) {
            return null;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ENGLISH).parse(lastUpdated);
        } catch (ParseException e10) {
            Log.e("Error parsing date: " + d8Var.getLastUpdated(), e10);
            return null;
        }
    }
}
