package kotlinx.coroutines.channels;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class TickerMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TickerMode f78530a = new TickerMode("FIXED_PERIOD", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TickerMode f78531b = new TickerMode("FIXED_DELAY", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ TickerMode[] f78532c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ kc.a f78533e;

    static {
        TickerMode[] tickerModeArrD = d();
        f78532c = tickerModeArrD;
        f78533e = EnumEntriesKt.enumEntries(tickerModeArrD);
    }

    private TickerMode(String str, int i10) {
    }

    private static final /* synthetic */ TickerMode[] d() {
        return new TickerMode[]{f78530a, f78531b};
    }

    @NotNull
    public static kc.a getEntries() {
        return f78533e;
    }

    public static TickerMode valueOf(String str) {
        return (TickerMode) Enum.valueOf(TickerMode.class, str);
    }

    public static TickerMode[] values() {
        return (TickerMode[]) f78532c.clone();
    }
}
