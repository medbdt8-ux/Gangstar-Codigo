package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class DurationUnit {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DurationUnit f78318a = new DurationUnit("NANOSECONDS", 0, TimeUnit.NANOSECONDS);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DurationUnit f78319b = new DurationUnit("MICROSECONDS", 1, TimeUnit.MICROSECONDS);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DurationUnit f78320c = new DurationUnit("MILLISECONDS", 2, TimeUnit.MILLISECONDS);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DurationUnit f78321e = new DurationUnit("SECONDS", 3, TimeUnit.SECONDS);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DurationUnit f78322f = new DurationUnit("MINUTES", 4, TimeUnit.MINUTES);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DurationUnit f78323g = new DurationUnit("HOURS", 5, TimeUnit.HOURS);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final DurationUnit f78324h = new DurationUnit("DAYS", 6, TimeUnit.DAYS);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ DurationUnit[] f78325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ kc.a f78326j;

    @NotNull
    private final TimeUnit timeUnit;

    static {
        DurationUnit[] durationUnitArrD = d();
        f78325i = durationUnitArrD;
        f78326j = EnumEntriesKt.enumEntries(durationUnitArrD);
    }

    private DurationUnit(String str, int i10, TimeUnit timeUnit) {
        this.timeUnit = timeUnit;
    }

    private static final /* synthetic */ DurationUnit[] d() {
        return new DurationUnit[]{f78318a, f78319b, f78320c, f78321e, f78322f, f78323g, f78324h};
    }

    @NotNull
    public static kc.a getEntries() {
        return f78326j;
    }

    public static DurationUnit valueOf(String str) {
        return (DurationUnit) Enum.valueOf(DurationUnit.class, str);
    }

    public static DurationUnit[] values() {
        return (DurationUnit[]) f78325i.clone();
    }

    @NotNull
    public final TimeUnit getTimeUnit$kotlin_stdlib() {
        return this.timeUnit;
    }
}
