package io.bidmachine.util.version;

import java.util.List;
import java.util.ListIterator;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class Version implements Comparable<Version> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f65002e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f65003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f65005c;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final Version parseVersion(@Nullable String str) {
            List listEmptyList;
            if (str != null && str.length() != 0) {
                try {
                    List<String> listSplit = new Regex("\\.").split(str, 0);
                    if (listSplit.isEmpty()) {
                        listEmptyList = b0.emptyList();
                    } else {
                        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                        while (listIterator.hasPrevious()) {
                            if (listIterator.previous().length() != 0) {
                                listEmptyList = b0.take(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        listEmptyList = b0.emptyList();
                    }
                    String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
                    if (strArr.length == 0) {
                        return null;
                    }
                    int length = strArr.length;
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    while (i10 < length) {
                        if (i10 == 0) {
                            i11 = Integer.parseInt(strArr[0]);
                        } else if (i10 != 1) {
                            i13 = i10 != 2 ? (i13 * 100) + Integer.parseInt(strArr[i10]) : Integer.parseInt(strArr[2]);
                        } else {
                            i12 = Integer.parseInt(strArr[1]);
                        }
                        i10++;
                    }
                    return new Version(i11, i12, i13);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        private a() {
        }
    }

    public Version(int i10, int i11, int i12) {
        this.f65003a = i10;
        this.f65004b = i11;
        this.f65005c = i12;
    }

    public static /* synthetic */ Version copy$default(Version version, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = version.f65003a;
        }
        if ((i13 & 2) != 0) {
            i11 = version.f65004b;
        }
        if ((i13 & 4) != 0) {
            i12 = version.f65005c;
        }
        return version.copy(i10, i11, i12);
    }

    @Nullable
    public static final Version parseVersion(@Nullable String str) {
        return f65002e.parseVersion(str);
    }

    @NotNull
    public final Version copy(int i10, int i11, int i12) {
        return new Version(i10, i11, i12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Version)) {
            return false;
        }
        Version version = (Version) obj;
        return this.f65003a == version.f65003a && this.f65004b == version.f65004b && this.f65005c == version.f65005c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f65003a) * 31) + Integer.hashCode(this.f65004b)) * 31) + Integer.hashCode(this.f65005c);
    }

    public final boolean isAfter(@NotNull Version version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return compareTo(version) > 0;
    }

    public final boolean isAfterOrEquals(@NotNull Version version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return compareTo(version) >= 0;
    }

    public final boolean isBefore(@NotNull Version version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return compareTo(version) < 0;
    }

    public final boolean isBeforeOrEquals(@NotNull Version version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return compareTo(version) <= 0;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f65003a);
        sb2.append('.');
        sb2.append(this.f65004b);
        sb2.append('.');
        sb2.append(this.f65005c);
        return sb2.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Version other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iCompare = Intrinsics.compare(this.f65003a, other.f65003a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Intrinsics.compare(this.f65004b, other.f65004b);
        return iCompare2 != 0 ? iCompare2 : Intrinsics.compare(this.f65005c, other.f65005c);
    }
}
