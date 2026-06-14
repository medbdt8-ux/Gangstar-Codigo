package io.didomi.sdk.consent;

import androidx.annotation.Keep;
import com.ironsource.A1;
import io.didomi.sdk.Log;
import io.didomi.sdk.b1;
import io.didomi.sdk.ll;
import io.didomi.sdk.models.CurrentUserStatus;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.o1;
import io.didomi.sdk.ol;
import io.didomi.sdk.wl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class CurrentUserStatusTransaction {

    @NotNull
    private final b1 consentRepository;

    @NotNull
    private final Map<String, CurrentUserStatus.PurposeStatus> purposes;

    @NotNull
    private final Set<String> requiredPurposeIds;

    @NotNull
    private final List<String> requiredVendorDidomiIds;

    @NotNull
    private final ll userStatusRepository;

    @NotNull
    private final Map<String, CurrentUserStatus.VendorStatus> vendors;

    public CurrentUserStatusTransaction(@NotNull b1 consentRepository, @NotNull ll userStatusRepository, @NotNull wl vendorRepository) {
        Intrinsics.checkNotNullParameter(consentRepository, "consentRepository");
        Intrinsics.checkNotNullParameter(userStatusRepository, "userStatusRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        this.consentRepository = consentRepository;
        this.userStatusRepository = userStatusRepository;
        this.purposes = new LinkedHashMap();
        this.vendors = new LinkedHashMap();
        this.requiredPurposeIds = vendorRepository.i();
        Set<InternalVendor> setA = wl.a(vendorRepository, false, 1, null);
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(setA, 10));
        for (InternalVendor internalVendor : setA) {
            String didomiId = internalVendor.getDidomiId();
            if (didomiId == null) {
                didomiId = internalVendor.getId();
            }
            arrayList.add(didomiId);
        }
        this.requiredVendorDidomiIds = arrayList;
    }

    private final void logInvalidItem(String str, String str2, String str3) {
        Log.e$default("Ignored " + str + " update for " + str2 + " id \"" + str3 + "\", as it is not part of the required " + str2 + "s of the Notice Config.", null, 2, null);
    }

    public final boolean commit() {
        CurrentUserStatus currentUserStatusD = this.userStatusRepository.d();
        o1.b(o1.a(currentUserStatusD, this.purposes), this.vendors);
        ol olVarA = this.userStatusRepository.a(currentUserStatusD);
        if (olVarA == null) {
            return false;
        }
        return this.consentRepository.a(olVarA.e(), olVarA.a(), olVarA.g(), olVarA.c(), olVarA.f(), olVarA.b(), olVarA.h(), olVarA.d(), null, true, A1.f34184e);
    }

    @NotNull
    public final CurrentUserStatusTransaction disablePurpose(@NotNull String purposeId) {
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        if (this.requiredPurposeIds.contains(purposeId)) {
            this.purposes.put(purposeId, new CurrentUserStatus.PurposeStatus(purposeId, false));
            return this;
        }
        logInvalidItem("disablePurpose", "purpose", purposeId);
        return this;
    }

    @NotNull
    public final CurrentUserStatusTransaction disablePurposes(@NotNull String... purposeIds) {
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        for (String str : purposeIds) {
            disablePurpose(str);
        }
        return this;
    }

    @NotNull
    public final CurrentUserStatusTransaction disableVendor(@NotNull String vendorId) {
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        if (this.requiredVendorDidomiIds.contains(vendorId)) {
            this.vendors.put(vendorId, new CurrentUserStatus.VendorStatus(vendorId, false));
            return this;
        }
        logInvalidItem("disableVendor", "vendor", vendorId);
        return this;
    }

    @NotNull
    public final CurrentUserStatusTransaction disableVendors(@NotNull String... vendorIds) {
        Intrinsics.checkNotNullParameter(vendorIds, "vendorIds");
        for (String str : vendorIds) {
            disableVendor(str);
        }
        return this;
    }

    @NotNull
    public final CurrentUserStatusTransaction enablePurpose(@NotNull String purposeId) {
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        if (this.requiredPurposeIds.contains(purposeId)) {
            this.purposes.put(purposeId, new CurrentUserStatus.PurposeStatus(purposeId, true));
            return this;
        }
        logInvalidItem("enablePurpose", "purpose", purposeId);
        return this;
    }

    @NotNull
    public final CurrentUserStatusTransaction enablePurposes(@NotNull String... purposeIds) {
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        for (String str : purposeIds) {
            enablePurpose(str);
        }
        return this;
    }

    @NotNull
    public final CurrentUserStatusTransaction enableVendor(@NotNull String vendorId) {
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        if (this.requiredVendorDidomiIds.contains(vendorId)) {
            this.vendors.put(vendorId, new CurrentUserStatus.VendorStatus(vendorId, true));
            return this;
        }
        logInvalidItem("enableVendor", "vendor", vendorId);
        return this;
    }

    @NotNull
    public final CurrentUserStatusTransaction enableVendors(@NotNull String... vendorIds) {
        Intrinsics.checkNotNullParameter(vendorIds, "vendorIds");
        for (String str : vendorIds) {
            enableVendor(str);
        }
        return this;
    }
}
