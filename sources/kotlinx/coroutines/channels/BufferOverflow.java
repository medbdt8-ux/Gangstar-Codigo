package kotlinx.coroutines.channels;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class BufferOverflow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BufferOverflow f78471a = new BufferOverflow("SUSPEND", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BufferOverflow f78472b = new BufferOverflow("DROP_OLDEST", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BufferOverflow f78473c = new BufferOverflow("DROP_LATEST", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ BufferOverflow[] f78474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f78475f;

    static {
        BufferOverflow[] bufferOverflowArrD = d();
        f78474e = bufferOverflowArrD;
        f78475f = EnumEntriesKt.enumEntries(bufferOverflowArrD);
    }

    private BufferOverflow(String str, int i10) {
    }

    private static final /* synthetic */ BufferOverflow[] d() {
        return new BufferOverflow[]{f78471a, f78472b, f78473c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f78475f;
    }

    public static BufferOverflow valueOf(String str) {
        return (BufferOverflow) Enum.valueOf(BufferOverflow.class, str);
    }

    public static BufferOverflow[] values() {
        return (BufferOverflow[]) f78474e.clone();
    }
}
