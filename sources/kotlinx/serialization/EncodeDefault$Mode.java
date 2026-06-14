package kotlinx.serialization;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class EncodeDefault$Mode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EncodeDefault$Mode f79211a = new EncodeDefault$Mode("ALWAYS", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EncodeDefault$Mode f79212b = new EncodeDefault$Mode("NEVER", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ EncodeDefault$Mode[] f79213c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ kc.a f79214e;

    static {
        EncodeDefault$Mode[] encodeDefault$ModeArrD = d();
        f79213c = encodeDefault$ModeArrD;
        f79214e = EnumEntriesKt.enumEntries(encodeDefault$ModeArrD);
    }

    private EncodeDefault$Mode(String str, int i10) {
    }

    private static final /* synthetic */ EncodeDefault$Mode[] d() {
        return new EncodeDefault$Mode[]{f79211a, f79212b};
    }

    @NotNull
    public static kc.a getEntries() {
        return f79214e;
    }

    public static EncodeDefault$Mode valueOf(String str) {
        return (EncodeDefault$Mode) Enum.valueOf(EncodeDefault$Mode.class, str);
    }

    public static EncodeDefault$Mode[] values() {
        return (EncodeDefault$Mode[]) f79213c.clone();
    }
}
