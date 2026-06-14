package io.bidmachine.util.cache;

import java.io.File;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MediaFileMetadata {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f64877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f64878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f64879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f64880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f64881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f64882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Date f64883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Date f64884h;

    public /* synthetic */ MediaFileMetadata(File file, String str, long j10, long j11, long j12, long j13, Date date, Date date2, l lVar) {
        this(file, str, j10, j11, j12, j13, date, date2);
    }

    @NotNull
    public final File component1() {
        return this.f64877a;
    }

    @NotNull
    public final String component2() {
        return this.f64878b;
    }

    public final long component3() {
        return this.f64879c;
    }

    public final long component4() {
        return this.f64880d;
    }

    /* JADX INFO: renamed from: component5-UwyO8pc, reason: not valid java name */
    public final long m8026component5UwyO8pc() {
        return this.f64881e;
    }

    /* JADX INFO: renamed from: component6-UwyO8pc, reason: not valid java name */
    public final long m8027component6UwyO8pc() {
        return this.f64882f;
    }

    @NotNull
    public final Date component7() {
        return this.f64883g;
    }

    @NotNull
    public final Date component8() {
        return this.f64884h;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-77cDFVw, reason: not valid java name */
    public final MediaFileMetadata m8028copy77cDFVw(@NotNull File file, @NotNull String mimeType, long j10, long j11, long j12, long j13, @NotNull Date lastUsedTime, @NotNull Date createdAt) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(lastUsedTime, "lastUsedTime");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new MediaFileMetadata(file, mimeType, j10, j11, j12, j13, lastUsedTime, createdAt, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaFileMetadata)) {
            return false;
        }
        MediaFileMetadata mediaFileMetadata = (MediaFileMetadata) obj;
        return Intrinsics.areEqual(this.f64877a, mediaFileMetadata.f64877a) && Intrinsics.areEqual(this.f64878b, mediaFileMetadata.f64878b) && this.f64879c == mediaFileMetadata.f64879c && this.f64880d == mediaFileMetadata.f64880d && Duration.m8703equalsimpl0(this.f64881e, mediaFileMetadata.f64881e) && Duration.m8703equalsimpl0(this.f64882f, mediaFileMetadata.f64882f) && Intrinsics.areEqual(this.f64883g, mediaFileMetadata.f64883g) && Intrinsics.areEqual(this.f64884h, mediaFileMetadata.f64884h);
    }

    @NotNull
    public final Date getCreatedAt() {
        return this.f64884h;
    }

    /* JADX INFO: renamed from: getDownloadTime-UwyO8pc, reason: not valid java name */
    public final long m8029getDownloadTimeUwyO8pc() {
        return this.f64882f;
    }

    @NotNull
    public final File getFile() {
        return this.f64877a;
    }

    @NotNull
    public final Date getLastUsedTime() {
        return this.f64883g;
    }

    @NotNull
    public final String getMimeType() {
        return this.f64878b;
    }

    /* JADX INFO: renamed from: getPingTime-UwyO8pc, reason: not valid java name */
    public final long m8030getPingTimeUwyO8pc() {
        return this.f64881e;
    }

    public final long getSizeBytes() {
        return this.f64879c;
    }

    public final long getUsageFrequency() {
        return this.f64880d;
    }

    public int hashCode() {
        return (((((((((((((this.f64877a.hashCode() * 31) + this.f64878b.hashCode()) * 31) + Long.hashCode(this.f64879c)) * 31) + Long.hashCode(this.f64880d)) * 31) + Duration.m8716hashCodeimpl(this.f64881e)) * 31) + Duration.m8716hashCodeimpl(this.f64882f)) * 31) + this.f64883g.hashCode()) * 31) + this.f64884h.hashCode();
    }

    @NotNull
    public String toString() {
        return "MediaFileMetadata(file=" + this.f64877a + ", mimeType=" + this.f64878b + ", sizeBytes=" + this.f64879c + ", usageFrequency=" + this.f64880d + ", pingTime=" + ((Object) Duration.m8733toStringimpl(this.f64881e)) + ", downloadTime=" + ((Object) Duration.m8733toStringimpl(this.f64882f)) + ", lastUsedTime=" + this.f64883g + ", createdAt=" + this.f64884h + ')';
    }

    private MediaFileMetadata(File file, String str, long j10, long j11, long j12, long j13, Date date, Date date2) {
        this.f64877a = file;
        this.f64878b = str;
        this.f64879c = j10;
        this.f64880d = j11;
        this.f64881e = j12;
        this.f64882f = j13;
        this.f64883g = date;
        this.f64884h = date2;
    }
}
