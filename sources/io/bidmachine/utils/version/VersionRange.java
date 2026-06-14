package io.bidmachine.utils.version;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ironsource.C3411b4;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public class VersionRange {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Version f65045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Version f65046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f65047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f65048d;

    public VersionRange(@Nullable Version version, @Nullable Version version2, boolean z10, boolean z11) {
        this.f65045a = version;
        this.f65046b = version2;
        this.f65047c = z10;
        this.f65048d = z11;
    }

    static boolean a(Version version, Version version2, boolean z10) {
        return (z10 && version2.isAfterOrEquals(version)) || (!z10 && version2.isAfter(version));
    }

    static boolean b(Version version, Version version2, boolean z10) {
        return (z10 && version2.isBeforeOrEquals(version)) || (!z10 && version2.isBefore(version));
    }

    @Nullable
    public static VersionRange parseVersionRange(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            boolean zStartsWith = str.startsWith(C3411b4.j.f36700d);
            boolean zStartsWith2 = str.startsWith("(");
            if (zStartsWith || zStartsWith2) {
                str = str.substring(1);
            } else {
                zStartsWith = true;
            }
            boolean zEndsWith = str.endsWith(C3411b4.j.f36702e);
            boolean zEndsWith2 = str.endsWith(")");
            if (zEndsWith || zEndsWith2) {
                str = str.substring(0, str.length() - 1);
            } else {
                zEndsWith = true;
            }
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length >= 2) {
                return new VersionRange(Version.parseVersion(strArrSplit[0]), Version.parseVersion(strArrSplit[1]), zStartsWith, zEndsWith);
            }
            Version version = Version.parseVersion(str);
            if (version != null) {
                return new VersionRange(version, version, zStartsWith, zEndsWith);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean contains(@NonNull Version version) {
        Version version2;
        Version version3 = this.f65045a;
        if (version3 != null && this.f65046b != null && a(version3, version, this.f65047c) && b(this.f65046b, version, this.f65048d)) {
            return true;
        }
        Version version4 = this.f65045a;
        if (version4 != null && this.f65046b == null && a(version4, version, this.f65047c)) {
            return true;
        }
        if (this.f65045a == null && (version2 = this.f65046b) != null && b(version2, version, this.f65048d)) {
            return true;
        }
        return this.f65045a == null && this.f65046b == null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VersionRange versionRange = (VersionRange) obj;
        return this.f65047c == versionRange.f65047c && this.f65048d == versionRange.f65048d && Objects.equals(this.f65045a, versionRange.f65045a) && Objects.equals(this.f65046b, versionRange.f65046b);
    }
}
