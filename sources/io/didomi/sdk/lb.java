package io.didomi.sdk;

import io.didomi.sdk.purpose.common.model.PurposeCategory;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class lb {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66479a;

        static {
            int[] iArr = new int[PurposeCategory.Type.values().length];
            try {
                iArr[PurposeCategory.Type.Purpose.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PurposeCategory.Type.Category.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PurposeCategory.Type.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f66479a = iArr;
        }
    }

    @NotNull
    public static final List<PurposeCategory> a(@NotNull List<PurposeCategory> list, @NotNull Set<String> availablePurposeIds) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(availablePurposeIds, "availablePurposeIds");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        for (PurposeCategory purposeCategory : list) {
            PurposeCategory.Type typeA = a(purposeCategory);
            if (a(purposeCategory, linkedHashSet2, linkedHashSet, availablePurposeIds)) {
                linkedHashSet3.add(purposeCategory);
            } else if (typeA == PurposeCategory.Type.Purpose) {
                linkedHashSet.add(purposeCategory.getPurposeId());
                if (!purposeCategory.getChildren().isEmpty()) {
                    purposeCategory.getChildren().clear();
                }
            } else {
                if (typeA == PurposeCategory.Type.Category) {
                    linkedHashSet2.add(purposeCategory.getId());
                }
                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                List<PurposeCategory> children = purposeCategory.getChildren();
                for (PurposeCategory purposeCategory2 : children) {
                    if (a(purposeCategory2, linkedHashSet, availablePurposeIds)) {
                        linkedHashSet4.add(purposeCategory2);
                    } else {
                        linkedHashSet.add(purposeCategory2.getPurposeId());
                    }
                }
                children.removeAll(linkedHashSet4);
                if (children.isEmpty()) {
                    linkedHashSet3.add(purposeCategory);
                }
            }
        }
        list.removeAll(linkedHashSet3);
        return kotlin.collections.b0.toList(list);
    }

    private static final boolean b(PurposeCategory purposeCategory, Set<String> set, Set<String> set2) {
        return purposeCategory.getId().length() > 0 || purposeCategory.getPurposeId().length() == 0 || set.contains(purposeCategory.getPurposeId()) || !set2.contains(purposeCategory.getPurposeId());
    }

    @NotNull
    public static final PurposeCategory.Type a(@NotNull PurposeCategory purposeCategory) {
        Intrinsics.checkNotNullParameter(purposeCategory, "<this>");
        return PurposeCategory.Type.Companion.a(purposeCategory.getTypeAsString$android_release());
    }

    private static final boolean a(PurposeCategory purposeCategory, Set<String> set, Set<String> set2, Set<String> set3) {
        int i10 = a.f66479a[a(purposeCategory).ordinal()];
        if (i10 == 1) {
            return b(purposeCategory, set2, set3);
        }
        if (i10 == 2) {
            return purposeCategory.getId().length() == 0 || purposeCategory.getPurposeId().length() > 0 || set.contains(purposeCategory.getId());
        }
        if (i10 == 3) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final boolean a(PurposeCategory purposeCategory, Set<String> set, Set<String> set2) {
        int i10 = a.f66479a[a(purposeCategory).ordinal()];
        if (i10 == 1) {
            return b(purposeCategory, set, set2);
        }
        if (i10 == 2 || i10 == 3) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }
}
