package io.bidmachine.util.download;

import java.io.File;
import java.util.List;
import java.util.Map;
import jc.c;
import kotlin.Result;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import kotlin.time.Duration;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface DownloadManager {

    public static final class CallData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f64892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f64893b;

        public /* synthetic */ CallData(long j10, Map map, l lVar) {
            this(j10, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: copy-VtjQ1oo$default, reason: not valid java name */
        public static /* synthetic */ CallData m8035copyVtjQ1oo$default(CallData callData, long j10, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = callData.f64892a;
            }
            if ((i10 & 2) != 0) {
                map = callData.f64893b;
            }
            return callData.m8037copyVtjQ1oo(j10, map);
        }

        public static /* synthetic */ Long optLongHeader$default(CallData callData, String str, Long l10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                l10 = null;
            }
            return callData.optLongHeader(str, l10);
        }

        public static /* synthetic */ String optStringHeader$default(CallData callData, String str, String str2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            return callData.optStringHeader(str, str2);
        }

        /* JADX INFO: renamed from: component1-UwyO8pc, reason: not valid java name */
        public final long m8036component1UwyO8pc() {
            return this.f64892a;
        }

        @NotNull
        public final Map<String, List<String>> component2() {
            return this.f64893b;
        }

        @Nullable
        public final Long contentLength() {
            return optLongHeader$default(this, "Content-Length", null, 2, null);
        }

        @Nullable
        public final String contentType() {
            return optStringHeader$default(this, "Content-Type", null, 2, null);
        }

        @NotNull
        /* JADX INFO: renamed from: copy-VtjQ1oo, reason: not valid java name */
        public final CallData m8037copyVtjQ1oo(long j10, @NotNull Map<String, ? extends List<String>> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new CallData(j10, headers, null);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CallData)) {
                return false;
            }
            CallData callData = (CallData) obj;
            return Duration.m8703equalsimpl0(this.f64892a, callData.f64892a) && Intrinsics.areEqual(this.f64893b, callData.f64893b);
        }

        /* JADX INFO: renamed from: getExecutionTime-UwyO8pc, reason: not valid java name */
        public final long m8038getExecutionTimeUwyO8pc() {
            return this.f64892a;
        }

        @NotNull
        public final Map<String, List<String>> getHeaders() {
            return this.f64893b;
        }

        public int hashCode() {
            return (Duration.m8716hashCodeimpl(this.f64892a) * 31) + this.f64893b.hashCode();
        }

        @Nullable
        public final Long optLongHeader(@NotNull String key, @Nullable Long l10) {
            String str;
            Long longOrNull;
            Intrinsics.checkNotNullParameter(key, "key");
            List list = (List) this.f64893b.get(key);
            return (list == null || (str = (String) b0.firstOrNull(list)) == null || (longOrNull = j.toLongOrNull(str)) == null) ? l10 : longOrNull;
        }

        @Nullable
        public final String optStringHeader(@NotNull String key, @Nullable String str) {
            String str2;
            Intrinsics.checkNotNullParameter(key, "key");
            List list = (List) this.f64893b.get(key);
            return (list == null || (str2 = (String) b0.firstOrNull(list)) == null) ? str : str2;
        }

        @NotNull
        public String toString() {
            return "CallData(executionTime=" + ((Object) Duration.m8733toStringimpl(this.f64892a)) + ", headers=" + this.f64893b + ')';
        }

        private CallData(long j10, Map map) {
            this.f64892a = j10;
            this.f64893b = map;
        }
    }

    public static final class DownloadData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f64894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final File f64895b;

        public /* synthetic */ DownloadData(long j10, File file, l lVar) {
            this(j10, file);
        }

        /* JADX INFO: renamed from: copy-VtjQ1oo$default, reason: not valid java name */
        public static /* synthetic */ DownloadData m8039copyVtjQ1oo$default(DownloadData downloadData, long j10, File file, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = downloadData.f64894a;
            }
            if ((i10 & 2) != 0) {
                file = downloadData.f64895b;
            }
            return downloadData.m8041copyVtjQ1oo(j10, file);
        }

        /* JADX INFO: renamed from: component1-UwyO8pc, reason: not valid java name */
        public final long m8040component1UwyO8pc() {
            return this.f64894a;
        }

        @NotNull
        public final File component2() {
            return this.f64895b;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-VtjQ1oo, reason: not valid java name */
        public final DownloadData m8041copyVtjQ1oo(long j10, @NotNull File output) {
            Intrinsics.checkNotNullParameter(output, "output");
            return new DownloadData(j10, output, null);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DownloadData)) {
                return false;
            }
            DownloadData downloadData = (DownloadData) obj;
            return Duration.m8703equalsimpl0(this.f64894a, downloadData.f64894a) && Intrinsics.areEqual(this.f64895b, downloadData.f64895b);
        }

        /* JADX INFO: renamed from: getExecutionTime-UwyO8pc, reason: not valid java name */
        public final long m8042getExecutionTimeUwyO8pc() {
            return this.f64894a;
        }

        @NotNull
        public final File getOutput() {
            return this.f64895b;
        }

        public int hashCode() {
            return (Duration.m8716hashCodeimpl(this.f64894a) * 31) + this.f64895b.hashCode();
        }

        @NotNull
        public String toString() {
            return "DownloadData(executionTime=" + ((Object) Duration.m8733toStringimpl(this.f64894a)) + ", output=" + this.f64895b + ')';
        }

        private DownloadData(long j10, File file) {
            this.f64894a = j10;
            this.f64895b = file;
        }
    }

    public static final class DownloadTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f64896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Deferred f64897b;

        public DownloadTask(@NotNull String url, @NotNull Deferred deferred) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(deferred, "deferred");
            this.f64896a = url;
            this.f64897b = deferred;
        }

        public static /* synthetic */ DownloadTask copy$default(DownloadTask downloadTask, String str, Deferred deferred, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = downloadTask.f64896a;
            }
            if ((i10 & 2) != 0) {
                deferred = downloadTask.f64897b;
            }
            return downloadTask.copy(str, deferred);
        }

        @NotNull
        public final String component1() {
            return this.f64896a;
        }

        @NotNull
        public final Deferred component2() {
            return this.f64897b;
        }

        @NotNull
        public final DownloadTask copy(@NotNull String url, @NotNull Deferred deferred) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(deferred, "deferred");
            return new DownloadTask(url, deferred);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DownloadTask)) {
                return false;
            }
            DownloadTask downloadTask = (DownloadTask) obj;
            return Intrinsics.areEqual(this.f64896a, downloadTask.f64896a) && Intrinsics.areEqual(this.f64897b, downloadTask.f64897b);
        }

        @NotNull
        public final Deferred getDeferred() {
            return this.f64897b;
        }

        @NotNull
        public final String getUrl() {
            return this.f64896a;
        }

        public int hashCode() {
            return (this.f64896a.hashCode() * 31) + this.f64897b.hashCode();
        }

        @NotNull
        public String toString() {
            return "DownloadTask(url=" + this.f64896a + ", deferred=" + this.f64897b + ')';
        }
    }

    /* JADX INFO: renamed from: download-moChb0s$default, reason: not valid java name */
    static /* synthetic */ DownloadTask m8031downloadmoChb0s$default(DownloadManager downloadManager, String str, File file, Duration duration, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: download-moChb0s");
        }
        if ((i10 & 4) != 0) {
            duration = null;
        }
        return downloadManager.mo8033downloadmoChb0s(str, file, duration);
    }

    /* JADX INFO: renamed from: getHeadCallData-2Ivn440$default, reason: not valid java name */
    static /* synthetic */ Object m8032getHeadCallData2Ivn440$default(DownloadManager downloadManager, String str, Duration duration, c cVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHeadCallData-2Ivn440");
        }
        if ((i10 & 2) != 0) {
            duration = null;
        }
        return downloadManager.mo8034getHeadCallData2Ivn440(str, duration, cVar);
    }

    @NotNull
    /* JADX INFO: renamed from: download-moChb0s, reason: not valid java name */
    DownloadTask mo8033downloadmoChb0s(@NotNull String str, @NotNull File file, @Nullable Duration duration);

    @Nullable
    DownloadTask getActiveDownloadTask(@NotNull String str, @NotNull File file);

    @Nullable
    /* JADX INFO: renamed from: getHeadCallData-2Ivn440, reason: not valid java name */
    Object mo8034getHeadCallData2Ivn440(@NotNull String str, @Nullable Duration duration, @NotNull c<? super Result<CallData>> cVar);
}
