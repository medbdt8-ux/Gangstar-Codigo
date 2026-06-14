package io.didomi.sdk;

import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.SpecialFeature;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ee {
    @NotNull
    public static final InternalPurpose a(@NotNull SpecialFeature specialFeature) {
        Intrinsics.checkNotNullParameter(specialFeature, "<this>");
        String id2 = specialFeature.getId();
        String iabId = specialFeature.getIabId();
        String string = kotlin.text.j.trim(specialFeature.getName()).toString();
        String string2 = kotlin.text.j.trim(specialFeature.getDescription()).toString();
        String descriptionLegal = specialFeature.getDescriptionLegal();
        return new InternalPurpose(id2, iabId, string, string2, descriptionLegal != null ? kotlin.text.j.trim(descriptionLegal).toString() : null, null, false, false, false, true, null, null, false, false, false, false, 64992, null);
    }
}
