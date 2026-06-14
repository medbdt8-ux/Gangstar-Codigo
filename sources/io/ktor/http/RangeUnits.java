package io.ktor.http;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class RangeUnits {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RangeUnits f69483a = new RangeUnits("Bytes", 0, "bytes");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RangeUnits f69484b = new RangeUnits("None", 1, "none");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ RangeUnits[] f69485c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ kc.a f69486e;

    @NotNull
    private final String unitToken;

    static {
        RangeUnits[] rangeUnitsArrD = d();
        f69485c = rangeUnitsArrD;
        f69486e = EnumEntriesKt.enumEntries(rangeUnitsArrD);
    }

    private RangeUnits(String str, int i10, String str2) {
        this.unitToken = str2;
    }

    private static final /* synthetic */ RangeUnits[] d() {
        return new RangeUnits[]{f69483a, f69484b};
    }

    @NotNull
    public static kc.a getEntries() {
        return f69486e;
    }

    public static RangeUnits valueOf(String str) {
        return (RangeUnits) Enum.valueOf(RangeUnits.class, str);
    }

    public static RangeUnits[] values() {
        return (RangeUnits[]) f69485c.clone();
    }

    @NotNull
    public final String getUnitToken() {
        return this.unitToken;
    }
}
