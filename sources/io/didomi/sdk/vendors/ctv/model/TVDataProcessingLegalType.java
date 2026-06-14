package io.didomi.sdk.vendors.ctv.model;

import androidx.annotation.Keep;
import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class TVDataProcessingLegalType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ TVDataProcessingLegalType[] $VALUES;
    public static final TVDataProcessingLegalType CONSENT = new TVDataProcessingLegalType("CONSENT", 0);
    public static final TVDataProcessingLegalType LEGINT = new TVDataProcessingLegalType("LEGINT", 1);
    public static final TVDataProcessingLegalType ADDITIONAL = new TVDataProcessingLegalType("ADDITIONAL", 2);
    public static final TVDataProcessingLegalType REQUIRED = new TVDataProcessingLegalType("REQUIRED", 3);

    private static final /* synthetic */ TVDataProcessingLegalType[] $values() {
        return new TVDataProcessingLegalType[]{CONSENT, LEGINT, ADDITIONAL, REQUIRED};
    }

    static {
        TVDataProcessingLegalType[] tVDataProcessingLegalTypeArr$values = $values();
        $VALUES = tVDataProcessingLegalTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tVDataProcessingLegalTypeArr$values);
    }

    private TVDataProcessingLegalType(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static TVDataProcessingLegalType valueOf(String str) {
        return (TVDataProcessingLegalType) Enum.valueOf(TVDataProcessingLegalType.class, str);
    }

    public static TVDataProcessingLegalType[] values() {
        return (TVDataProcessingLegalType[]) $VALUES.clone();
    }
}
