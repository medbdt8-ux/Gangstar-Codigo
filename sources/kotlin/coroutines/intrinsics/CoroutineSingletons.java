package kotlin.coroutines.intrinsics;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class CoroutineSingletons {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CoroutineSingletons f77718a = new CoroutineSingletons("COROUTINE_SUSPENDED", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CoroutineSingletons f77719b = new CoroutineSingletons("UNDECIDED", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CoroutineSingletons f77720c = new CoroutineSingletons("RESUMED", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ CoroutineSingletons[] f77721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f77722f;

    static {
        CoroutineSingletons[] coroutineSingletonsArrD = d();
        f77721e = coroutineSingletonsArrD;
        f77722f = EnumEntriesKt.enumEntries(coroutineSingletonsArrD);
    }

    private CoroutineSingletons(String str, int i10) {
    }

    private static final /* synthetic */ CoroutineSingletons[] d() {
        return new CoroutineSingletons[]{f77718a, f77719b, f77720c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f77722f;
    }

    public static CoroutineSingletons valueOf(String str) {
        return (CoroutineSingletons) Enum.valueOf(CoroutineSingletons.class, str);
    }

    public static CoroutineSingletons[] values() {
        return (CoroutineSingletons[]) f77721e.clone();
    }
}
