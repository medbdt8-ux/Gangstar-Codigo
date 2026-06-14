package kotlinx.coroutines.flow;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class SharingCommand {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SharingCommand f78806a = new SharingCommand("START", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SharingCommand f78807b = new SharingCommand("STOP", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SharingCommand f78808c = new SharingCommand("STOP_AND_RESET_REPLAY_CACHE", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ SharingCommand[] f78809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f78810f;

    static {
        SharingCommand[] sharingCommandArrD = d();
        f78809e = sharingCommandArrD;
        f78810f = EnumEntriesKt.enumEntries(sharingCommandArrD);
    }

    private SharingCommand(String str, int i10) {
    }

    private static final /* synthetic */ SharingCommand[] d() {
        return new SharingCommand[]{f78806a, f78807b, f78808c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f78810f;
    }

    public static SharingCommand valueOf(String str) {
        return (SharingCommand) Enum.valueOf(SharingCommand.class, str);
    }

    public static SharingCommand[] values() {
        return (SharingCommand[]) f78809e.clone();
    }
}
