package kotlin.text;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class RegexOption implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RegexOption f78253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RegexOption f78254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RegexOption f78255c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final RegexOption f78256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final RegexOption f78257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final RegexOption f78258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RegexOption f78259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ RegexOption[] f78260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ kc.a f78261j;
    private final int mask;
    private final int value;

    static {
        int i10 = 2;
        f78253a = new RegexOption("IGNORE_CASE", 0, i10, 0, 2, null);
        int i11 = 2;
        kotlin.jvm.internal.l lVar = null;
        int i12 = 0;
        f78254b = new RegexOption("MULTILINE", 1, 8, i12, i11, lVar);
        int i13 = 2;
        kotlin.jvm.internal.l lVar2 = null;
        int i14 = 0;
        f78255c = new RegexOption("LITERAL", i10, 16, i14, i13, lVar2);
        f78256e = new RegexOption("UNIX_LINES", 3, 1, i12, i11, lVar);
        f78257f = new RegexOption("COMMENTS", 4, 4, i14, i13, lVar2);
        f78258g = new RegexOption("DOT_MATCHES_ALL", 5, 32, i12, i11, lVar);
        f78259h = new RegexOption("CANON_EQ", 6, 128, i14, i13, lVar2);
        RegexOption[] regexOptionArrD = d();
        f78260i = regexOptionArrD;
        f78261j = EnumEntriesKt.enumEntries(regexOptionArrD);
    }

    private RegexOption(String str, int i10, int i11, int i12) {
        this.value = i11;
        this.mask = i12;
    }

    private static final /* synthetic */ RegexOption[] d() {
        return new RegexOption[]{f78253a, f78254b, f78255c, f78256e, f78257f, f78258g, f78259h};
    }

    @NotNull
    public static kc.a getEntries() {
        return f78261j;
    }

    public static RegexOption valueOf(String str) {
        return (RegexOption) Enum.valueOf(RegexOption.class, str);
    }

    public static RegexOption[] values() {
        return (RegexOption[]) f78260i.clone();
    }

    @Override // kotlin.text.d
    public int getMask() {
        return this.mask;
    }

    @Override // kotlin.text.d
    public int getValue() {
        return this.value;
    }

    /* synthetic */ RegexOption(String str, int i10, int i11, int i12, int i13, kotlin.jvm.internal.l lVar) {
        this(str, i10, i11, (i13 & 2) != 0 ? i11 : i12);
    }
}
