package kotlin;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class LazyThreadSafetyMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LazyThreadSafetyMode f77504a = new LazyThreadSafetyMode("SYNCHRONIZED", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LazyThreadSafetyMode f77505b = new LazyThreadSafetyMode("PUBLICATION", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LazyThreadSafetyMode f77506c = new LazyThreadSafetyMode("NONE", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ LazyThreadSafetyMode[] f77507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f77508f;

    static {
        LazyThreadSafetyMode[] lazyThreadSafetyModeArrD = d();
        f77507e = lazyThreadSafetyModeArrD;
        f77508f = EnumEntriesKt.enumEntries(lazyThreadSafetyModeArrD);
    }

    private LazyThreadSafetyMode(String str, int i10) {
    }

    private static final /* synthetic */ LazyThreadSafetyMode[] d() {
        return new LazyThreadSafetyMode[]{f77504a, f77505b, f77506c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f77508f;
    }

    public static LazyThreadSafetyMode valueOf(String str) {
        return (LazyThreadSafetyMode) Enum.valueOf(LazyThreadSafetyMode.class, str);
    }

    public static LazyThreadSafetyMode[] values() {
        return (LazyThreadSafetyMode[]) f77507e.clone();
    }
}
