package io.ktor.util.date;

import java.util.Iterator;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class WeekDay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f69884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeekDay f69885b = new WeekDay("MONDAY", 0, "Mon");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeekDay f69886c = new WeekDay("TUESDAY", 1, "Tue");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final WeekDay f69887e = new WeekDay("WEDNESDAY", 2, "Wed");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final WeekDay f69888f = new WeekDay("THURSDAY", 3, "Thu");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final WeekDay f69889g = new WeekDay("FRIDAY", 4, "Fri");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final WeekDay f69890h = new WeekDay("SATURDAY", 5, "Sat");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final WeekDay f69891i = new WeekDay("SUNDAY", 6, "Sun");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ WeekDay[] f69892j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ kc.a f69893k;

    @NotNull
    private final String value;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final WeekDay from(int i10) {
            return (WeekDay) WeekDay.getEntries().get(i10);
        }

        private a() {
        }

        @NotNull
        public final WeekDay from(@NotNull String value) {
            Object next;
            Intrinsics.checkNotNullParameter(value, "value");
            Iterator<E> it = WeekDay.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((WeekDay) next).getValue(), value)) {
                    break;
                }
            }
            WeekDay weekDay = (WeekDay) next;
            if (weekDay != null) {
                return weekDay;
            }
            throw new IllegalStateException(("Invalid day of week: " + value).toString());
        }
    }

    static {
        WeekDay[] weekDayArrD = d();
        f69892j = weekDayArrD;
        f69893k = EnumEntriesKt.enumEntries(weekDayArrD);
        f69884a = new a(null);
    }

    private WeekDay(String str, int i10, String str2) {
        this.value = str2;
    }

    private static final /* synthetic */ WeekDay[] d() {
        return new WeekDay[]{f69885b, f69886c, f69887e, f69888f, f69889g, f69890h, f69891i};
    }

    @NotNull
    public static kc.a getEntries() {
        return f69893k;
    }

    public static WeekDay valueOf(String str) {
        return (WeekDay) Enum.valueOf(WeekDay.class, str);
    }

    public static WeekDay[] values() {
        return (WeekDay[]) f69892j.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
