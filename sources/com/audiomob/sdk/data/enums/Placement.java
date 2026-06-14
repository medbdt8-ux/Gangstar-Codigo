package com.audiomob.sdk.data.enums;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class Placement {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ Placement[] $VALUES;
    public static final Placement REWARDED = new Placement("REWARDED", 0);
    public static final Placement SKIPPABLE = new Placement("SKIPPABLE", 1);
    public static final Placement BACKGROUND = new Placement("BACKGROUND", 2);

    private static final /* synthetic */ Placement[] $values() {
        return new Placement[]{REWARDED, SKIPPABLE, BACKGROUND};
    }

    static {
        Placement[] placementArr$values = $values();
        $VALUES = placementArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(placementArr$values);
    }

    private Placement(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static Placement valueOf(String str) {
        return (Placement) Enum.valueOf(Placement.class, str);
    }

    public static Placement[] values() {
        return (Placement[]) $VALUES.clone();
    }
}
