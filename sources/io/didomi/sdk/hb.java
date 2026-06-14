package io.didomi.sdk;

import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class hb implements Comparator<InternalPurpose> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<PurposeCategory> f65974a;

    public hb(@NotNull List<PurposeCategory> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.f65974a = categories;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(@NotNull InternalPurpose purpose1, @NotNull InternalPurpose purpose2) {
        Intrinsics.checkNotNullParameter(purpose1, "purpose1");
        Intrinsics.checkNotNullParameter(purpose2, "purpose2");
        int i10 = Integer.MAX_VALUE;
        int i11 = 0;
        int i12 = Integer.MAX_VALUE;
        for (Object obj : this.f65974a) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            PurposeCategory purposeCategory = (PurposeCategory) obj;
            if (Intrinsics.areEqual(purpose1.getId(), purposeCategory.getPurposeId())) {
                i10 = i11;
            } else if (Intrinsics.areEqual(purpose2.getId(), purposeCategory.getPurposeId())) {
                i12 = i11;
            }
            i11 = i13;
        }
        return Intrinsics.compare(i10, i12);
    }
}
