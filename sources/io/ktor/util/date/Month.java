package io.ktor.util.date;

import java.util.Iterator;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class Month {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f69869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Month f69870b = new Month("JANUARY", 0, "Jan");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Month f69871c = new Month("FEBRUARY", 1, "Feb");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Month f69872e = new Month("MARCH", 2, "Mar");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Month f69873f = new Month("APRIL", 3, "Apr");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Month f69874g = new Month("MAY", 4, "May");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Month f69875h = new Month("JUNE", 5, "Jun");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Month f69876i = new Month("JULY", 6, "Jul");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Month f69877j = new Month("AUGUST", 7, "Aug");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Month f69878k = new Month("SEPTEMBER", 8, "Sep");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Month f69879l = new Month("OCTOBER", 9, "Oct");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Month f69880m = new Month("NOVEMBER", 10, "Nov");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Month f69881n = new Month("DECEMBER", 11, "Dec");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ Month[] f69882o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ kc.a f69883p;

    @NotNull
    private final String value;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final Month from(int i10) {
            return (Month) Month.getEntries().get(i10);
        }

        private a() {
        }

        @NotNull
        public final Month from(@NotNull String value) {
            Object next;
            Intrinsics.checkNotNullParameter(value, "value");
            Iterator<E> it = Month.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((Month) next).getValue(), value)) {
                    break;
                }
            }
            Month month = (Month) next;
            if (month != null) {
                return month;
            }
            throw new IllegalStateException(("Invalid month: " + value).toString());
        }
    }

    static {
        Month[] monthArrD = d();
        f69882o = monthArrD;
        f69883p = EnumEntriesKt.enumEntries(monthArrD);
        f69869a = new a(null);
    }

    private Month(String str, int i10, String str2) {
        this.value = str2;
    }

    private static final /* synthetic */ Month[] d() {
        return new Month[]{f69870b, f69871c, f69872e, f69873f, f69874g, f69875h, f69876i, f69877j, f69878k, f69879l, f69880m, f69881n};
    }

    @NotNull
    public static kc.a getEntries() {
        return f69883p;
    }

    public static Month valueOf(String str) {
        return (Month) Enum.valueOf(Month.class, str);
    }

    public static Month[] values() {
        return (Month[]) f69882o.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
