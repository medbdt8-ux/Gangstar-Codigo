package kotlinx.serialization.json.internal;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class WriteMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WriteMode f79530a = new WriteMode("OBJ", 0, '{', '}');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WriteMode f79531b = new WriteMode("LIST", 1, '[', ']');

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WriteMode f79532c = new WriteMode("MAP", 2, '{', '}');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final WriteMode f79533e = new WriteMode("POLY_OBJ", 3, '[', ']');

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ WriteMode[] f79534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ kc.a f79535g;
    public final char begin;
    public final char end;

    static {
        WriteMode[] writeModeArrD = d();
        f79534f = writeModeArrD;
        f79535g = EnumEntriesKt.enumEntries(writeModeArrD);
    }

    private WriteMode(String str, int i10, char c10, char c11) {
        this.begin = c10;
        this.end = c11;
    }

    private static final /* synthetic */ WriteMode[] d() {
        return new WriteMode[]{f79530a, f79531b, f79532c, f79533e};
    }

    @NotNull
    public static kc.a getEntries() {
        return f79535g;
    }

    public static WriteMode valueOf(String str) {
        return (WriteMode) Enum.valueOf(WriteMode.class, str);
    }

    public static WriteMode[] values() {
        return (WriteMode[]) f79534f.clone();
    }
}
