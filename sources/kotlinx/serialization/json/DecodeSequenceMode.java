package kotlinx.serialization.json;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class DecodeSequenceMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DecodeSequenceMode f79444a = new DecodeSequenceMode("WHITESPACE_SEPARATED", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DecodeSequenceMode f79445b = new DecodeSequenceMode("ARRAY_WRAPPED", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DecodeSequenceMode f79446c = new DecodeSequenceMode("AUTO_DETECT", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ DecodeSequenceMode[] f79447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f79448f;

    static {
        DecodeSequenceMode[] decodeSequenceModeArrD = d();
        f79447e = decodeSequenceModeArrD;
        f79448f = EnumEntriesKt.enumEntries(decodeSequenceModeArrD);
    }

    private DecodeSequenceMode(String str, int i10) {
    }

    private static final /* synthetic */ DecodeSequenceMode[] d() {
        return new DecodeSequenceMode[]{f79444a, f79445b, f79446c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f79448f;
    }

    public static DecodeSequenceMode valueOf(String str) {
        return (DecodeSequenceMode) Enum.valueOf(DecodeSequenceMode.class, str);
    }

    public static DecodeSequenceMode[] values() {
        return (DecodeSequenceMode[]) f79447e.clone();
    }
}
