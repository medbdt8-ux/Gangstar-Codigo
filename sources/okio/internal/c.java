package okio.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f81186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f81187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f81189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f81190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f81191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f81192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f81193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f81194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f81195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Long f81196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Long f81197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Long f81198m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Integer f81199n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Integer f81200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Integer f81201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f81202q;

    public c(@NotNull Path canonicalPath, boolean z10, @NotNull String comment, long j10, long j11, long j12, int i10, long j13, int i11, int i12, @Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        Intrinsics.checkNotNullParameter(canonicalPath, "canonicalPath");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.f81186a = canonicalPath;
        this.f81187b = z10;
        this.f81188c = comment;
        this.f81189d = j10;
        this.f81190e = j11;
        this.f81191f = j12;
        this.f81192g = i10;
        this.f81193h = j13;
        this.f81194i = i11;
        this.f81195j = i12;
        this.f81196k = l10;
        this.f81197l = l11;
        this.f81198m = l12;
        this.f81199n = num;
        this.f81200o = num2;
        this.f81201p = num3;
        this.f81202q = new ArrayList();
    }

    @NotNull
    public final c copy$okio(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        return new c(this.f81186a, this.f81187b, this.f81188c, this.f81189d, this.f81190e, this.f81191f, this.f81192g, this.f81193h, this.f81194i, this.f81195j, this.f81196k, this.f81197l, this.f81198m, num, num2, num3);
    }

    @NotNull
    public final Path getCanonicalPath() {
        return this.f81186a;
    }

    @NotNull
    public final List<Path> getChildren() {
        return this.f81202q;
    }

    @NotNull
    public final String getComment() {
        return this.f81188c;
    }

    public final long getCompressedSize() {
        return this.f81190e;
    }

    public final int getCompressionMethod() {
        return this.f81192g;
    }

    public final long getCrc() {
        return this.f81189d;
    }

    @Nullable
    public final Long getCreatedAtMillis$okio() {
        Long l10 = this.f81198m;
        if (l10 != null) {
            return Long.valueOf(ZipFilesKt.filetimeToEpochMillis(l10.longValue()));
        }
        Integer num = this.f81201p;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    public final int getDosLastModifiedAtDate() {
        return this.f81194i;
    }

    public final int getDosLastModifiedAtTime() {
        return this.f81195j;
    }

    @Nullable
    public final Integer getExtendedCreatedAtSeconds() {
        return this.f81201p;
    }

    @Nullable
    public final Integer getExtendedLastAccessedAtSeconds() {
        return this.f81200o;
    }

    @Nullable
    public final Integer getExtendedLastModifiedAtSeconds() {
        return this.f81199n;
    }

    @Nullable
    public final Long getLastAccessedAtMillis$okio() {
        Long l10 = this.f81197l;
        if (l10 != null) {
            return Long.valueOf(ZipFilesKt.filetimeToEpochMillis(l10.longValue()));
        }
        Integer num = this.f81200o;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    @Nullable
    public final Long getLastModifiedAtMillis$okio() {
        Long l10 = this.f81196k;
        if (l10 != null) {
            return Long.valueOf(ZipFilesKt.filetimeToEpochMillis(l10.longValue()));
        }
        Integer num = this.f81199n;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        int i10 = this.f81195j;
        if (i10 != -1) {
            return ZipFilesKt.dosDateTimeToEpochMillis(this.f81194i, i10);
        }
        return null;
    }

    @Nullable
    public final Long getNtfsCreatedAtFiletime() {
        return this.f81198m;
    }

    @Nullable
    public final Long getNtfsLastAccessedAtFiletime() {
        return this.f81197l;
    }

    @Nullable
    public final Long getNtfsLastModifiedAtFiletime() {
        return this.f81196k;
    }

    public final long getOffset() {
        return this.f81193h;
    }

    public final long getSize() {
        return this.f81191f;
    }

    public final boolean isDirectory() {
        return this.f81187b;
    }

    public /* synthetic */ c(Path path, boolean z10, String str, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3, int i13, l lVar) {
        this(path, (i13 & 2) != 0 ? false : z10, (i13 & 4) != 0 ? "" : str, (i13 & 8) != 0 ? -1L : j10, (i13 & 16) != 0 ? -1L : j11, (i13 & 32) != 0 ? -1L : j12, (i13 & 64) != 0 ? -1 : i10, (i13 & 128) == 0 ? j13 : -1L, (i13 & 256) != 0 ? -1 : i11, (i13 & 512) == 0 ? i12 : -1, (i13 & 1024) != 0 ? null : l10, (i13 & 2048) != 0 ? null : l11, (i13 & 4096) != 0 ? null : l12, (i13 & 8192) != 0 ? null : num, (i13 & 16384) != 0 ? null : num2, (i13 & 32768) != 0 ? null : num3);
    }
}
