package io.ktor.http.content;

import io.ktor.http.DateUtilsKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.util.date.DateKt;
import io.ktor.util.date.GMTDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import na.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class LastModifiedVersion implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GMTDate f69602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GMTDate f69603b;

    public LastModifiedVersion(@NotNull GMTDate lastModified) {
        Intrinsics.checkNotNullParameter(lastModified, "lastModified");
        this.f69602a = lastModified;
        this.f69603b = DateKt.truncateToSeconds(lastModified);
    }

    private final List a(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!kotlin.text.j.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            GMTDate gMTDateFromHttpToGmtDate = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                gMTDateFromHttpToGmtDate = DateUtilsKt.fromHttpToGmtDate((String) it.next());
            } catch (Throwable unused) {
            }
            if (gMTDateFromHttpToGmtDate != null) {
                arrayList2.add(gMTDateFromHttpToGmtDate);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public static /* synthetic */ LastModifiedVersion copy$default(LastModifiedVersion lastModifiedVersion, GMTDate gMTDate, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gMTDate = lastModifiedVersion.f69602a;
        }
        return lastModifiedVersion.copy(gMTDate);
    }

    @Override // io.ktor.http.content.q
    public void appendHeadersTo(@NotNull x builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.set(HttpHeaders.f69372a.getLastModified(), DateUtilsKt.toHttpDate(this.f69602a));
    }

    @Override // io.ktor.http.content.q
    @NotNull
    public VersionCheckResult check(@NotNull Headers requestHeaders) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        List all = requestHeaders.getAll(httpHeaders.getIfModifiedSince());
        List<GMTDate> listA = all != null ? a(all) : null;
        if (listA != null && !ifModifiedSince(listA)) {
            return VersionCheckResult.f69612b;
        }
        List all2 = requestHeaders.getAll(httpHeaders.getIfUnmodifiedSince());
        List<GMTDate> listA2 = all2 != null ? a(all2) : null;
        return (listA2 == null || ifUnmodifiedSince(listA2)) ? VersionCheckResult.f69611a : VersionCheckResult.f69613c;
    }

    @NotNull
    public final GMTDate component1() {
        return this.f69602a;
    }

    @NotNull
    public final LastModifiedVersion copy(@NotNull GMTDate lastModified) {
        Intrinsics.checkNotNullParameter(lastModified, "lastModified");
        return new LastModifiedVersion(lastModified);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LastModifiedVersion) && Intrinsics.areEqual(this.f69602a, ((LastModifiedVersion) obj).f69602a);
    }

    @NotNull
    public final GMTDate getLastModified() {
        return this.f69602a;
    }

    public int hashCode() {
        return this.f69602a.hashCode();
    }

    public final boolean ifModifiedSince(@NotNull List<GMTDate> dates) {
        Intrinsics.checkNotNullParameter(dates, "dates");
        List<GMTDate> list = dates;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (this.f69603b.compareTo((GMTDate) it.next()) > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean ifUnmodifiedSince(@NotNull List<GMTDate> dates) {
        Intrinsics.checkNotNullParameter(dates, "dates");
        List<GMTDate> list = dates;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (this.f69603b.compareTo((GMTDate) it.next()) > 0) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public String toString() {
        return "LastModifiedVersion(lastModified=" + this.f69602a + ')';
    }
}
