package kotlin.text;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class CharDirectionality {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f78172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final kotlin.f f78173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CharDirectionality f78174c = new CharDirectionality("UNDEFINED", 0, -1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CharDirectionality f78175e = new CharDirectionality("LEFT_TO_RIGHT", 1, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CharDirectionality f78176f = new CharDirectionality("RIGHT_TO_LEFT", 2, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CharDirectionality f78177g = new CharDirectionality("RIGHT_TO_LEFT_ARABIC", 3, 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final CharDirectionality f78178h = new CharDirectionality("EUROPEAN_NUMBER", 4, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CharDirectionality f78179i = new CharDirectionality("EUROPEAN_NUMBER_SEPARATOR", 5, 4);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final CharDirectionality f78180j = new CharDirectionality("EUROPEAN_NUMBER_TERMINATOR", 6, 5);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final CharDirectionality f78181k = new CharDirectionality("ARABIC_NUMBER", 7, 6);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final CharDirectionality f78182l = new CharDirectionality("COMMON_NUMBER_SEPARATOR", 8, 7);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final CharDirectionality f78183m = new CharDirectionality("NONSPACING_MARK", 9, 8);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final CharDirectionality f78184n = new CharDirectionality("BOUNDARY_NEUTRAL", 10, 9);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final CharDirectionality f78185o = new CharDirectionality("PARAGRAPH_SEPARATOR", 11, 10);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final CharDirectionality f78186p = new CharDirectionality("SEGMENT_SEPARATOR", 12, 11);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final CharDirectionality f78187q = new CharDirectionality("WHITESPACE", 13, 12);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final CharDirectionality f78188r = new CharDirectionality("OTHER_NEUTRALS", 14, 13);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final CharDirectionality f78189s = new CharDirectionality("LEFT_TO_RIGHT_EMBEDDING", 15, 14);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final CharDirectionality f78190t = new CharDirectionality("LEFT_TO_RIGHT_OVERRIDE", 16, 15);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final CharDirectionality f78191u = new CharDirectionality("RIGHT_TO_LEFT_EMBEDDING", 17, 16);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final CharDirectionality f78192v = new CharDirectionality("RIGHT_TO_LEFT_OVERRIDE", 18, 17);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final CharDirectionality f78193w = new CharDirectionality("POP_DIRECTIONAL_FORMAT", 19, 18);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ CharDirectionality[] f78194x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ kc.a f78195y;
    private final int value;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private final Map a() {
            return (Map) CharDirectionality.f78173b.getValue();
        }

        @NotNull
        public final CharDirectionality valueOf(int i10) {
            CharDirectionality charDirectionality = (CharDirectionality) a().get(Integer.valueOf(i10));
            if (charDirectionality != null) {
                return charDirectionality;
            }
            throw new IllegalArgumentException("Directionality #" + i10 + " is not defined.");
        }

        private a() {
        }
    }

    static {
        CharDirectionality[] charDirectionalityArrG = g();
        f78194x = charDirectionalityArrG;
        f78195y = EnumEntriesKt.enumEntries(charDirectionalityArrG);
        f78172a = new a(null);
        f78173b = kotlin.g.lazy(new oc.a() { // from class: kotlin.text.a
            @Override // oc.a
            public final Object invoke() {
                return CharDirectionality.h();
            }
        });
    }

    private CharDirectionality(String str, int i10, int i11) {
        this.value = i11;
    }

    private static final /* synthetic */ CharDirectionality[] g() {
        return new CharDirectionality[]{f78174c, f78175e, f78176f, f78177g, f78178h, f78179i, f78180j, f78181k, f78182l, f78183m, f78184n, f78185o, f78186p, f78187q, f78188r, f78189s, f78190t, f78191u, f78192v, f78193w};
    }

    @NotNull
    public static kc.a getEntries() {
        return f78195y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map h() {
        kc.a entries = getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(entries, 10)), 16));
        for (Object obj : entries) {
            linkedHashMap.put(Integer.valueOf(((CharDirectionality) obj).value), obj);
        }
        return linkedHashMap;
    }

    public static CharDirectionality valueOf(String str) {
        return (CharDirectionality) Enum.valueOf(CharDirectionality.class, str);
    }

    public static CharDirectionality[] values() {
        return (CharDirectionality[]) f78194x.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
