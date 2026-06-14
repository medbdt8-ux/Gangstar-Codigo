package io.didomi.sdk;

import io.didomi.sdk.models.CurrentUserStatus;
import io.didomi.sdk.models.b;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class o1 {
    public static final boolean a(@NotNull CurrentUserStatus currentUserStatus) {
        Intrinsics.checkNotNullParameter(currentUserStatus, "<this>");
        Map<String, CurrentUserStatus.PurposeStatus> purposes = currentUserStatus.getPurposes();
        if (!purposes.isEmpty()) {
            for (Map.Entry<String, CurrentUserStatus.PurposeStatus> entry : purposes.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), entry.getValue().getId())) {
                    return false;
                }
            }
        }
        Map<String, CurrentUserStatus.VendorStatus> vendors = currentUserStatus.getVendors();
        if (vendors.isEmpty()) {
            return true;
        }
        for (Map.Entry<String, CurrentUserStatus.VendorStatus> entry2 : vendors.entrySet()) {
            if (!Intrinsics.areEqual(entry2.getKey(), entry2.getValue().getId())) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static final io.didomi.sdk.models.a b(@NotNull CurrentUserStatus currentUserStatus) {
        Intrinsics.checkNotNullParameter(currentUserStatus, "<this>");
        return new io.didomi.sdk.models.a(currentUserStatus.getPurposes(), currentUserStatus.getVendors(), currentUserStatus.getConsentString());
    }

    @NotNull
    public static final io.didomi.sdk.models.b c(@NotNull CurrentUserStatus currentUserStatus) {
        Intrinsics.checkNotNullParameter(currentUserStatus, "<this>");
        return new io.didomi.sdk.models.b(new b.a(new b.a.C0904a(currentUserStatus.getPurposes(), currentUserStatus.getVendors())));
    }

    @NotNull
    public static final CurrentUserStatus b(@NotNull CurrentUserStatus currentUserStatus, @NotNull Map<String, CurrentUserStatus.VendorStatus> vendors) {
        Intrinsics.checkNotNullParameter(currentUserStatus, "<this>");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Iterator<T> it = vendors.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            CurrentUserStatus.VendorStatus vendorStatus = (CurrentUserStatus.VendorStatus) entry.getValue();
            if (Intrinsics.areEqual(str, vendorStatus.getId())) {
                CurrentUserStatus.VendorStatus vendorStatus2 = currentUserStatus.getVendors().get(str);
                if (vendorStatus2 != null) {
                    vendorStatus2.setEnabled(vendorStatus.getEnabled());
                }
            } else {
                Log.e$default("Vendor status not valid for key " + str, null, 2, null);
            }
        }
        return currentUserStatus;
    }

    @NotNull
    public static final CurrentUserStatus a(@NotNull CurrentUserStatus currentUserStatus, @NotNull Map<String, CurrentUserStatus.PurposeStatus> purposes) {
        Intrinsics.checkNotNullParameter(currentUserStatus, "<this>");
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Iterator<T> it = purposes.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            CurrentUserStatus.PurposeStatus purposeStatus = (CurrentUserStatus.PurposeStatus) entry.getValue();
            if (Intrinsics.areEqual(str, purposeStatus.getId())) {
                CurrentUserStatus.PurposeStatus purposeStatus2 = currentUserStatus.getPurposes().get(str);
                if (purposeStatus2 != null) {
                    purposeStatus2.setEnabled(purposeStatus.getEnabled());
                }
            } else {
                Log.e$default("Purpose status not valid for key " + str, null, 2, null);
            }
        }
        return currentUserStatus;
    }
}
