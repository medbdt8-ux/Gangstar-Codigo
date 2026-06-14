package io.ktor.network.selector;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.b0;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class SelectInterest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f69688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SelectInterest[] f69689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f69690c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f69691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SelectInterest f69692f = new SelectInterest("READ", 0, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final SelectInterest f69693g = new SelectInterest("WRITE", 1, 4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SelectInterest f69694h = new SelectInterest("ACCEPT", 2, 16);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SelectInterest f69695i = new SelectInterest("CONNECT", 3, 8);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ SelectInterest[] f69696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ kc.a f69697k;
    private final int flag;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final SelectInterest[] getAllInterests() {
            return SelectInterest.f69689b;
        }

        @NotNull
        public final int[] getFlags() {
            return SelectInterest.f69690c;
        }

        public final int getSize() {
            return SelectInterest.f69691e;
        }

        private a() {
        }
    }

    static {
        SelectInterest[] selectInterestArrD = d();
        f69696j = selectInterestArrD;
        f69697k = EnumEntriesKt.enumEntries(selectInterestArrD);
        f69688a = new a(null);
        f69689b = (SelectInterest[]) getEntries().toArray(new SelectInterest[0]);
        kc.a entries = getEntries();
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(entries, 10));
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((SelectInterest) it.next()).flag));
        }
        f69690c = b0.toIntArray(arrayList);
        f69691e = getEntries().size();
    }

    private SelectInterest(String str, int i10, int i11) {
        this.flag = i11;
    }

    private static final /* synthetic */ SelectInterest[] d() {
        return new SelectInterest[]{f69692f, f69693g, f69694h, f69695i};
    }

    @NotNull
    public static kc.a getEntries() {
        return f69697k;
    }

    public static SelectInterest valueOf(String str) {
        return (SelectInterest) Enum.valueOf(SelectInterest.class, str);
    }

    public static SelectInterest[] values() {
        return (SelectInterest[]) f69696j.clone();
    }

    public final int getFlag() {
        return this.flag;
    }
}
