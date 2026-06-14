package kotlin.text;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class CharCategory {
    private static final /* synthetic */ CharCategory[] G;
    private static final /* synthetic */ kc.a H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f78147a;

    @NotNull
    private final String code;
    private final int value;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CharCategory f78148b = new CharCategory("UNASSIGNED", 0, 0, "Cn");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CharCategory f78149c = new CharCategory("UPPERCASE_LETTER", 1, 1, "Lu");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CharCategory f78150e = new CharCategory("LOWERCASE_LETTER", 2, 2, "Ll");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CharCategory f78151f = new CharCategory("TITLECASE_LETTER", 3, 3, "Lt");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CharCategory f78152g = new CharCategory("MODIFIER_LETTER", 4, 4, "Lm");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final CharCategory f78153h = new CharCategory("OTHER_LETTER", 5, 5, "Lo");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CharCategory f78154i = new CharCategory("NON_SPACING_MARK", 6, 6, "Mn");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final CharCategory f78155j = new CharCategory("ENCLOSING_MARK", 7, 7, "Me");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final CharCategory f78156k = new CharCategory("COMBINING_SPACING_MARK", 8, 8, "Mc");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final CharCategory f78157l = new CharCategory("DECIMAL_DIGIT_NUMBER", 9, 9, "Nd");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final CharCategory f78158m = new CharCategory("LETTER_NUMBER", 10, 10, "Nl");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final CharCategory f78159n = new CharCategory("OTHER_NUMBER", 11, 11, "No");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final CharCategory f78160o = new CharCategory("SPACE_SEPARATOR", 12, 12, "Zs");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final CharCategory f78161p = new CharCategory("LINE_SEPARATOR", 13, 13, "Zl");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final CharCategory f78162q = new CharCategory("PARAGRAPH_SEPARATOR", 14, 14, "Zp");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final CharCategory f78163r = new CharCategory("CONTROL", 15, 15, "Cc");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final CharCategory f78164s = new CharCategory("FORMAT", 16, 16, "Cf");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final CharCategory f78165t = new CharCategory("PRIVATE_USE", 17, 18, "Co");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final CharCategory f78166u = new CharCategory("SURROGATE", 18, 19, "Cs");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final CharCategory f78167v = new CharCategory("DASH_PUNCTUATION", 19, 20, "Pd");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final CharCategory f78168w = new CharCategory("START_PUNCTUATION", 20, 21, "Ps");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final CharCategory f78169x = new CharCategory("END_PUNCTUATION", 21, 22, "Pe");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final CharCategory f78170y = new CharCategory("CONNECTOR_PUNCTUATION", 22, 23, "Pc");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final CharCategory f78171z = new CharCategory("OTHER_PUNCTUATION", 23, 24, "Po");
    public static final CharCategory A = new CharCategory("MATH_SYMBOL", 24, 25, "Sm");
    public static final CharCategory B = new CharCategory("CURRENCY_SYMBOL", 25, 26, "Sc");
    public static final CharCategory C = new CharCategory("MODIFIER_SYMBOL", 26, 27, "Sk");
    public static final CharCategory D = new CharCategory("OTHER_SYMBOL", 27, 28, "So");
    public static final CharCategory E = new CharCategory("INITIAL_QUOTE_PUNCTUATION", 28, 29, "Pi");
    public static final CharCategory F = new CharCategory("FINAL_QUOTE_PUNCTUATION", 29, 30, "Pf");

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final CharCategory valueOf(int i10) {
            if (i10 >= 0 && i10 < 17) {
                return (CharCategory) CharCategory.getEntries().get(i10);
            }
            if (18 <= i10 && i10 < 31) {
                return (CharCategory) CharCategory.getEntries().get(i10 - 1);
            }
            throw new IllegalArgumentException("Category #" + i10 + " is not defined.");
        }

        private a() {
        }
    }

    static {
        CharCategory[] charCategoryArrD = d();
        G = charCategoryArrD;
        H = EnumEntriesKt.enumEntries(charCategoryArrD);
        f78147a = new a(null);
    }

    private CharCategory(String str, int i10, int i11, String str2) {
        this.value = i11;
        this.code = str2;
    }

    private static final /* synthetic */ CharCategory[] d() {
        return new CharCategory[]{f78148b, f78149c, f78150e, f78151f, f78152g, f78153h, f78154i, f78155j, f78156k, f78157l, f78158m, f78159n, f78160o, f78161p, f78162q, f78163r, f78164s, f78165t, f78166u, f78167v, f78168w, f78169x, f78170y, f78171z, A, B, C, D, E, F};
    }

    @NotNull
    public static kc.a getEntries() {
        return H;
    }

    public static CharCategory valueOf(String str) {
        return (CharCategory) Enum.valueOf(CharCategory.class, str);
    }

    public static CharCategory[] values() {
        return (CharCategory[]) G.clone();
    }

    public final boolean contains(char c10) {
        return Character.getType(c10) == this.value;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    public final int getValue() {
        return this.value;
    }
}
