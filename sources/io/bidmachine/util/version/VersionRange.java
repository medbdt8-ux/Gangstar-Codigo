package io.bidmachine.util.version;

import com.ironsource.C3411b4;
import io.bidmachine.util.version.Version;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.Regex;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class VersionRange {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f65006e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Version f65007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Version f65008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f65009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f65010d;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public final boolean isAfter(@NotNull Version border, @NotNull Version version, boolean z10) {
            Intrinsics.checkNotNullParameter(border, "border");
            Intrinsics.checkNotNullParameter(version, "version");
            return (z10 && version.isAfterOrEquals(border)) || (!z10 && version.isAfter(border));
        }

        public final boolean isBefore(@NotNull Version border, @NotNull Version version, boolean z10) {
            Intrinsics.checkNotNullParameter(border, "border");
            Intrinsics.checkNotNullParameter(version, "version");
            return (z10 && version.isBeforeOrEquals(border)) || (!z10 && version.isBefore(border));
        }

        @Nullable
        public final VersionRange parseVersionRange(@Nullable String str) {
            List listEmptyList;
            if (str != null && str.length() != 0) {
                try {
                    boolean zStartsWith$default = j.startsWith$default(str, C3411b4.j.f36700d, false, 2, (Object) null);
                    boolean zStartsWith$default2 = j.startsWith$default(str, "(", false, 2, (Object) null);
                    if (zStartsWith$default || zStartsWith$default2) {
                        str = str.substring(1);
                        Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).substring(startIndex)");
                    } else {
                        zStartsWith$default = true;
                    }
                    boolean zEndsWith$default = j.endsWith$default(str, C3411b4.j.f36702e, false, 2, (Object) null);
                    boolean zEndsWith$default2 = j.endsWith$default(str, ")", false, 2, (Object) null);
                    if (zEndsWith$default || zEndsWith$default2) {
                        str = str.substring(0, str.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        zEndsWith$default = true;
                    }
                    List<String> listSplit = new Regex("-").split(str, 0);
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
                    if (strArr.length >= 2) {
                        Version.a aVar = Version.f65002e;
                        return new VersionRange(aVar.parseVersion(strArr[0]), aVar.parseVersion(strArr[1]), zStartsWith$default, zEndsWith$default);
                    }
                    Version version = Version.f65002e.parseVersion(str);
                    if (version != null) {
                        return new VersionRange(version, version, zStartsWith$default, zEndsWith$default);
                    }
                    return null;
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        private a() {
        }
    }

    public VersionRange(@Nullable Version version, @Nullable Version version2, boolean z10, boolean z11) {
        this.f65007a = version;
        this.f65008b = version2;
        this.f65009c = z10;
        this.f65010d = z11;
    }

    public static final boolean isAfter(@NotNull Version version, @NotNull Version version2, boolean z10) {
        return f65006e.isAfter(version, version2, z10);
    }

    public static final boolean isBefore(@NotNull Version version, @NotNull Version version2, boolean z10) {
        return f65006e.isBefore(version, version2, z10);
    }

    @Nullable
    public static final VersionRange parseVersionRange(@Nullable String str) {
        return f65006e.parseVersionRange(str);
    }

    public final boolean contains(@NotNull Version version) {
        Version version2;
        Intrinsics.checkNotNullParameter(version, "version");
        Version version3 = this.f65007a;
        if (version3 != null && this.f65008b != null) {
            a aVar = f65006e;
            if (aVar.isAfter(version3, version, this.f65009c) && aVar.isBefore(this.f65008b, version, this.f65010d)) {
                return true;
            }
        }
        Version version4 = this.f65007a;
        if (version4 != null && this.f65008b == null && f65006e.isAfter(version4, version, this.f65009c)) {
            return true;
        }
        if (this.f65007a == null && (version2 = this.f65008b) != null && f65006e.isBefore(version2, version, this.f65010d)) {
            return true;
        }
        return this.f65007a == null && this.f65008b == null;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(VersionRange.class, obj.getClass())) {
            return false;
        }
        VersionRange versionRange = (VersionRange) obj;
        return this.f65009c == versionRange.f65009c && this.f65010d == versionRange.f65010d && Intrinsics.areEqual(this.f65007a, versionRange.f65007a) && Intrinsics.areEqual(this.f65008b, versionRange.f65008b);
    }
}
