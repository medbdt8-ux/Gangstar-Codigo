package io.bidmachine.util.cache;

import androidx.annotation.VisibleForTesting;
import androidx.media3.datasource.cache.CacheDataSink;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.download.DownloadManager;
import io.bidmachine.util.file.FileUtilsKt;
import io.bidmachine.util.file.StorageSpaceMonitor;
import io.bidmachine.util.log.EmptyLoggerInstance;
import io.bidmachine.util.log.LoggerInstance;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.text.j;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MediaFileCacheManager {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f64834l = new b(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final c f64835m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f64836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DownloadManager f64837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StorageSpaceMonitor f64838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SdkDispatchers f64839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LoggerInstance f64840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final kotlin.f f64841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile c f64842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final kotlin.f f64843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Mutex f64844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object f64845j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map f64846k;

    /* JADX INFO: Access modifiers changed from: private */
    static final class RemoteMediaFileInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f64847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f64848b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f64849c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f64850d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final double f64851e;

        public /* synthetic */ RemoteMediaFileInfo(String str, long j10, String str2, long j11, double d10, l lVar) {
            this(str, j10, str2, j11, d10);
        }

        @NotNull
        public final String component1() {
            return this.f64847a;
        }

        /* JADX INFO: renamed from: component2-UwyO8pc, reason: not valid java name */
        public final long m8020component2UwyO8pc() {
            return this.f64848b;
        }

        @NotNull
        public final String component3() {
            return this.f64849c;
        }

        public final long component4() {
            return this.f64850d;
        }

        public final double component5() {
            return this.f64851e;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-WPwdCS8, reason: not valid java name */
        public final RemoteMediaFileInfo m8021copyWPwdCS8(@NotNull String url, long j10, @NotNull String contentType, long j11, double d10) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new RemoteMediaFileInfo(url, j10, contentType, j11, d10, null);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoteMediaFileInfo)) {
                return false;
            }
            RemoteMediaFileInfo remoteMediaFileInfo = (RemoteMediaFileInfo) obj;
            return Intrinsics.areEqual(this.f64847a, remoteMediaFileInfo.f64847a) && Duration.m8703equalsimpl0(this.f64848b, remoteMediaFileInfo.f64848b) && Intrinsics.areEqual(this.f64849c, remoteMediaFileInfo.f64849c) && this.f64850d == remoteMediaFileInfo.f64850d && Double.compare(this.f64851e, remoteMediaFileInfo.f64851e) == 0;
        }

        @NotNull
        public final String getContentType() {
            return this.f64849c;
        }

        /* JADX INFO: renamed from: getPingTime-UwyO8pc, reason: not valid java name */
        public final long m8022getPingTimeUwyO8pc() {
            return this.f64848b;
        }

        public final double getScore() {
            return this.f64851e;
        }

        public final long getSize() {
            return this.f64850d;
        }

        @NotNull
        public final String getUrl() {
            return this.f64847a;
        }

        public int hashCode() {
            return (((((((this.f64847a.hashCode() * 31) + Duration.m8716hashCodeimpl(this.f64848b)) * 31) + this.f64849c.hashCode()) * 31) + Long.hashCode(this.f64850d)) * 31) + Double.hashCode(this.f64851e);
        }

        @NotNull
        public String toString() {
            return "RemoteMediaFileInfo(url=" + this.f64847a + ", pingTime=" + ((Object) Duration.m8733toStringimpl(this.f64848b)) + ", contentType=" + this.f64849c + ", size=" + this.f64850d + ", score=" + this.f64851e + ')';
        }

        private RemoteMediaFileInfo(String str, long j10, String str2, long j11, double d10) {
            this.f64847a = str;
            this.f64848b = j10;
            this.f64849c = str2;
            this.f64850d = j11;
            this.f64851e = d10;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ RemoteMediaFileInfo(String str, long j10, String str2, long j11, double d10, int i10, l lVar) {
            long duration;
            if ((i10 & 2) != 0) {
                Duration.Companion companion = Duration.f78311b;
                duration = DurationKt.toDuration(0, DurationUnit.f78320c);
            } else {
                duration = j10;
            }
            this(str, duration, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? Long.MAX_VALUE : j11, (i10 & 16) != 0 ? 0.0d : d10, null);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f64852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f64853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f64854c;

        public a(boolean z10, boolean z11, boolean z12) {
            this.f64852a = z10;
            this.f64853b = z11;
            this.f64854c = z12;
        }

        public final boolean getTriggerOnCaching() {
            return this.f64853b;
        }

        public final boolean getTriggerOnDiskIssue() {
            return this.f64854c;
        }

        public final boolean getTriggerOnStartup() {
            return this.f64852a;
        }
    }

    public static final class b {
        public /* synthetic */ b(l lVar) {
            this();
        }

        @NotNull
        public final c getDefaultConfiguration() {
            return MediaFileCacheManager.f64835m;
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f64855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f64856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f64857c;

        public c(@NotNull a cleanConfiguration, @NotNull d connectionConfiguration, @NotNull g policyConfiguration) {
            Intrinsics.checkNotNullParameter(cleanConfiguration, "cleanConfiguration");
            Intrinsics.checkNotNullParameter(connectionConfiguration, "connectionConfiguration");
            Intrinsics.checkNotNullParameter(policyConfiguration, "policyConfiguration");
            this.f64855a = cleanConfiguration;
            this.f64856b = connectionConfiguration;
            this.f64857c = policyConfiguration;
        }

        @NotNull
        public final a getCleanConfiguration() {
            return this.f64855a;
        }

        @NotNull
        public final d getConnectionConfiguration() {
            return this.f64856b;
        }

        @NotNull
        public final g getPolicyConfiguration() {
            return this.f64857c;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f64859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f64860b;

        public /* synthetic */ d(long j10, long j11, l lVar) {
            this(j10, j11);
        }

        /* JADX INFO: renamed from: getDownloadRequestTimeout-UwyO8pc, reason: not valid java name */
        public final long m8023getDownloadRequestTimeoutUwyO8pc() {
            return this.f64860b;
        }

        /* JADX INFO: renamed from: getHeadRequestTimeout-UwyO8pc, reason: not valid java name */
        public final long m8024getHeadRequestTimeoutUwyO8pc() {
            return this.f64859a;
        }

        private d(long j10, long j11) {
            this.f64859a = j10;
            this.f64860b = j11;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f64861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f64862b;

        public e(@NotNull h maxPingTimeMs, @NotNull h maxFileSizeBytes) {
            Intrinsics.checkNotNullParameter(maxPingTimeMs, "maxPingTimeMs");
            Intrinsics.checkNotNullParameter(maxFileSizeBytes, "maxFileSizeBytes");
            this.f64861a = maxPingTimeMs;
            this.f64862b = maxFileSizeBytes;
        }

        @NotNull
        public final h getMaxFileSizeBytes() {
            return this.f64862b;
        }

        @NotNull
        public final h getMaxPingTimeMs() {
            return this.f64861a;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f64863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final double f64864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final double f64865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final h f64866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final h f64867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final h f64868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final h f64869g;

        public f(double d10, double d11, double d12, @NotNull h maxTtlMs, @NotNull h minFrequency, @NotNull h maxImageSizeBytes, @NotNull h maxVideoSizeBytes) {
            Intrinsics.checkNotNullParameter(maxTtlMs, "maxTtlMs");
            Intrinsics.checkNotNullParameter(minFrequency, "minFrequency");
            Intrinsics.checkNotNullParameter(maxImageSizeBytes, "maxImageSizeBytes");
            Intrinsics.checkNotNullParameter(maxVideoSizeBytes, "maxVideoSizeBytes");
            this.f64863a = d10;
            this.f64864b = d11;
            this.f64865c = d12;
            this.f64866d = maxTtlMs;
            this.f64867e = minFrequency;
            this.f64868f = maxImageSizeBytes;
            this.f64869g = maxVideoSizeBytes;
        }

        public final double getMaxDiskAppliedPercent() {
            return this.f64865c;
        }

        @NotNull
        public final h getMaxImageSizeBytes() {
            return this.f64868f;
        }

        @NotNull
        public final h getMaxTtlMs() {
            return this.f64866d;
        }

        @NotNull
        public final h getMaxVideoSizeBytes() {
            return this.f64869g;
        }

        public final double getMinDiskAppliedPercent() {
            return this.f64864b;
        }

        @NotNull
        public final h getMinFrequency() {
            return this.f64867e;
        }

        public final double getScore() {
            return this.f64863a;
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f64870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f64871b;

        public g(@NotNull e downloadPolicy, @NotNull List<f> evictionPolicyList) {
            Intrinsics.checkNotNullParameter(downloadPolicy, "downloadPolicy");
            Intrinsics.checkNotNullParameter(evictionPolicyList, "evictionPolicyList");
            this.f64870a = downloadPolicy;
            this.f64871b = evictionPolicyList;
        }

        @NotNull
        public final e getDownloadPolicy() {
            return this.f64870a;
        }

        @NotNull
        public final List<f> getEvictionPolicyList() {
            return this.f64871b;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileMetadata$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileMetadata$2", f = "MediaFileCacheManager.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements p {
        final /* synthetic */ File $mediaFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(File file, jc.c cVar) {
            super(2, cVar);
            this.$mediaFile = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return MediaFileCacheManager.this.new AnonymousClass2(this.$mediaFile, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MediaFileMetadataManager mediaFileMetadataManagerE = MediaFileCacheManager.this.e();
                File file = this.$mediaFile;
                this.label = 1;
                obj = mediaFileMetadataManagerE.getMediaFileMetadata(file, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super MediaFileMetadata> cVar) {
            return ((AnonymousClass2) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileMetadata$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileMetadata$4", f = "MediaFileCacheManager.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements p {
        final /* synthetic */ String $mediaUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, jc.c cVar) {
            super(2, cVar);
            this.$mediaUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return MediaFileCacheManager.this.new AnonymousClass4(this.$mediaUrl, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MediaFileCacheManager mediaFileCacheManager = MediaFileCacheManager.this;
                File resourceCacheFile$bidmachine_android_sdk_ca_3_5_0 = mediaFileCacheManager.getResourceCacheFile$bidmachine_android_sdk_ca_3_5_0(this.$mediaUrl);
                if (resourceCacheFile$bidmachine_android_sdk_ca_3_5_0 == null) {
                    return null;
                }
                this.label = 1;
                obj = mediaFileCacheManager.getMediaFileMetadata(resourceCacheFile$bidmachine_android_sdk_ca_3_5_0, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super MediaFileMetadata> cVar) {
            return ((AnonymousClass4) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f64872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final double f64873b;

        public h(long j10, double d10) {
            this.f64872a = j10;
            this.f64873b = d10;
        }

        public final long getThreshold() {
            return this.f64872a;
        }

        public final double getWeight() {
            return this.f64873b;
        }

        public final double score(double d10) {
            long j10 = this.f64872a;
            if (j10 == 0) {
                return 0.0d;
            }
            return this.f64873b * kotlin.ranges.m.coerceIn(d10 / j10, 0.0d, 1.0d);
        }

        public final double scoreInverted(double d10) {
            long j10 = this.f64872a;
            if (j10 == 0) {
                return 0.0d;
            }
            return this.f64873b * kotlin.ranges.m.coerceIn(((double) 1) - (d10 / j10), 0.0d, 1.0d);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$onLowDiskSpace$2, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "io.bidmachine.util.cache.MediaFileCacheManager$onLowDiskSpace$2", f = "MediaFileCacheManager.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    static final class C40172 extends SuspendLambda implements p {
        final /* synthetic */ c $configuration;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C40172(c cVar, jc.c cVar2) {
            super(2, cVar2);
            this.$configuration = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return MediaFileCacheManager.this.new C40172(this.$configuration, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MediaFileCacheManager mediaFileCacheManager = MediaFileCacheManager.this;
                c cVar = this.$configuration;
                this.label = 1;
                if (mediaFileCacheManager.c(cVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((C40172) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$onSessionStarted$2, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "io.bidmachine.util.cache.MediaFileCacheManager$onSessionStarted$2", f = "MediaFileCacheManager.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    static final class C40192 extends SuspendLambda implements p {
        final /* synthetic */ c $configuration;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C40192(c cVar, jc.c cVar2) {
            super(2, cVar2);
            this.$configuration = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return MediaFileCacheManager.this.new C40192(this.$configuration, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MediaFileCacheManager mediaFileCacheManager = MediaFileCacheManager.this;
                c cVar = this.$configuration;
                this.label = 1;
                if (mediaFileCacheManager.c(cVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((C40192) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    static {
        a aVar = new a(true, true, true);
        Duration.Companion companion = Duration.f78311b;
        f64835m = new c(aVar, new d(DurationKt.toDuration(10, DurationUnit.f78321e), DurationKt.toDuration(10, DurationUnit.f78322f), null), new g(new e(new h(500L, 0.8d), new h(CacheDataSink.DEFAULT_FRAGMENT_SIZE, 0.4d)), b0.listOf(new f(0.1d, 0.0d, 1.0d, new h(Duration.m8709getInWholeMillisecondsimpl(DurationKt.toDuration(3, DurationUnit.f78324h)), 1.0d), new h(0L, 0.0d), new h(0L, 0.0d), new h(0L, 0.0d)))));
    }

    public MediaFileCacheManager(@NotNull File cacheDir, @NotNull DownloadManager downloadManager, @NotNull StorageSpaceMonitor storageSpaceMonitor, @NotNull SdkDispatchers dispatchers, @NotNull LoggerInstance logger) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(downloadManager, "downloadManager");
        Intrinsics.checkNotNullParameter(storageSpaceMonitor, "storageSpaceMonitor");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f64836a = cacheDir;
        this.f64837b = downloadManager;
        this.f64838c = storageSpaceMonitor;
        this.f64839d = dispatchers;
        this.f64840e = logger;
        this.f64841f = kotlin.g.lazy(new oc.a() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$scope$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final s invoke() {
                return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(this.this$0.f64839d.getIo()));
            }
        });
        this.f64842g = f64835m;
        this.f64843h = kotlin.g.lazy(new oc.a() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$mediaFileMetadataManager$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final MediaFileMetadataManager invoke() {
                return new MediaFileMetadataManager(this.this$0.f64839d, this.this$0.f64840e);
            }
        });
        this.f64844i = MutexKt.Mutex$default(false, 1, null);
        this.f64845j = new Object();
        this.f64846k = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.bidmachine.util.download.DownloadManager.DownloadTask r7, oc.p r8, jc.c r9) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.cache.MediaFileCacheManager.a(io.bidmachine.util.download.DownloadManager$DownloadTask, oc.p, jc.c):java.lang.Object");
    }

    static /* synthetic */ Object b(MediaFileCacheManager mediaFileCacheManager, DownloadManager.DownloadTask downloadTask, p pVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            pVar = null;
        }
        return mediaFileCacheManager.a(downloadTask, pVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object c(c cVar, jc.c cVar2) {
        Object objL = l(this.f64839d.getIo(), this.f64844i, new MediaFileCacheManager$cleanup$2(cVar, this, null), cVar2);
        return objL == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objL : m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.util.List r6, jc.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$1
            if (r0 == 0) goto L13
            r0 = r7
            io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$1 r0 = (io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$1 r0 = new io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            io.bidmachine.util.SdkDispatchers r7 = r5.f64839d
            kotlinx.coroutines.CoroutineDispatcher r7 = r7.getIo()
            io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2 r2 = new io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2
            r4 = 0
            r2.<init>(r6, r5, r4)
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r6 = r7.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.cache.MediaFileCacheManager.d(java.util.List, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaFileMetadataManager e() {
        return (MediaFileMetadataManager) this.f64843h.getValue();
    }

    private final s f() {
        return (s) this.f64841f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g(File file) {
        return j.isBlank(kotlin.io.b.getExtension(file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h(File file) {
        boolean z10;
        synchronized (this.f64845j) {
            z10 = this.f64846k.get(file.getPath()) != null;
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object i(jc.c cVar) {
        c cVar2 = this.f64842g;
        if (!cVar2.getCleanConfiguration().getTriggerOnCaching()) {
            return m.f77947a;
        }
        this.f64840e.d("MediaFileCacheManager", new oc.a() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$onCachingStart$2
            @Override // oc.a
            @NotNull
            public final String invoke() {
                return "Cleanup is triggered by cache started event";
            }
        });
        Object objC = c(cVar2, cVar);
        return objC == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objC : m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object j(c cVar, List list, jc.c cVar2) {
        return BuildersKt.withContext(this.f64839d.getIo(), new MediaFileCacheManager$pickRemoteMediaFile$2(this, cVar, list, null), cVar2);
    }

    private final void k() {
        this.f64840e.d("MediaFileCacheManager", new oc.a() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$printHolderStat$1
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final String invoke() {
                StringBuilder sb2 = new StringBuilder("Holder stat:");
                Object obj = this.this$0.f64845j;
                MediaFileCacheManager mediaFileCacheManager = this.this$0;
                synchronized (obj) {
                    try {
                        if (mediaFileCacheManager.f64846k.isEmpty()) {
                            sb2.append("\n No active holds");
                        } else {
                            for (Map.Entry entry : mediaFileCacheManager.f64846k.entrySet()) {
                                sb2.append("\nFile: " + ((String) entry.getKey()) + "\nHolders: [" + b0.joinToString$default((Iterable) entry.getValue(), ", ", null, null, 0, null, null, 62, null) + ']');
                            }
                            m mVar = m.f77947a;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
                return string;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object l(CoroutineContext coroutineContext, Mutex mutex, p pVar, jc.c cVar) {
        return BuildersKt.withContext(coroutineContext, new MediaFileCacheManager$withContextAndLock$2(mutex, pVar, null), cVar);
    }

    public final void configure(@NotNull c configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f64842g = configuration;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: getMediaFile-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m8017getMediaFilegIAlus(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.Result<? extends java.io.File>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$1
            if (r0 == 0) goto L13
            r0 = r7
            io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$1 r0 = (io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$1 r0 = new io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            io.bidmachine.util.SdkDispatchers r7 = r5.f64839d
            kotlinx.coroutines.CoroutineDispatcher r7 = r7.getIo()
            io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$2 r2 = new io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$2
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r6 = r7.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.cache.MediaFileCacheManager.m8017getMediaFilegIAlus(java.lang.String, jc.c):java.lang.Object");
    }

    @Nullable
    public final Object getMediaFileMetadata(@NotNull File file, @NotNull jc.c<? super MediaFileMetadata> cVar) {
        return BuildersKt.withContext(this.f64839d.getIo(), new AnonymousClass2(file, null), cVar);
    }

    @VisibleForTesting
    @Nullable
    public final File getResourceCacheFile$bidmachine_android_sdk_ca_3_5_0(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return FileUtilsKt.createFileByUrl(this.f64836a, url);
    }

    public final void holdMediaFile(@NotNull final File mediaFile, @NotNull final Object holder) {
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.f64840e.d("MediaFileCacheManager", new oc.a() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.holdMediaFile.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final String invoke() {
                return "Hold media file " + mediaFile.getName() + ", holder: " + holder;
            }
        });
        synchronized (this.f64845j) {
            try {
                Set linkedHashSet = (Set) this.f64846k.get(mediaFile.getPath());
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    Map map = this.f64846k;
                    String path = mediaFile.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "mediaFile.path");
                    map.put(path, linkedHashSet);
                }
                linkedHashSet.add(holder);
            } catch (Throwable th) {
                throw th;
            }
        }
        k();
    }

    public final void onLowDiskSpace() {
        c cVar = this.f64842g;
        if (cVar.getCleanConfiguration().getTriggerOnDiskIssue()) {
            this.f64840e.d("MediaFileCacheManager", new oc.a() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.onLowDiskSpace.1
                @Override // oc.a
                @NotNull
                public final String invoke() {
                    return "Cleanup is triggered by low disk space event";
                }
            });
            BuildersKt__Builders_commonKt.launch$default(f(), null, null, new C40172(cVar, null), 3, null);
        }
    }

    public final void onSessionStarted() {
        c cVar = this.f64842g;
        if (cVar.getCleanConfiguration().getTriggerOnStartup()) {
            this.f64840e.d("MediaFileCacheManager", new oc.a() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.onSessionStarted.1
                @Override // oc.a
                @NotNull
                public final String invoke() {
                    return "Cleanup is triggered by new session event";
                }
            });
            BuildersKt__Builders_commonKt.launch$default(f(), null, null, new C40192(cVar, null), 3, null);
        }
    }

    public final void unholdMediaFile(@NotNull final File mediaFile, @NotNull final Object holder) {
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.f64840e.d("MediaFileCacheManager", new oc.a() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.unholdMediaFile.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final String invoke() {
                return "Unhold media file " + mediaFile.getName() + ", holder: " + holder;
            }
        });
        synchronized (this.f64845j) {
            try {
                Set set = (Set) this.f64846k.get(mediaFile.getPath());
                if (set != null) {
                    set.remove(holder);
                }
                if (set != null && set.isEmpty()) {
                    this.f64846k.remove(mediaFile.getPath());
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        k();
    }

    public final void unholdMediaFiles(@NotNull final Object holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.f64840e.d("MediaFileCacheManager", new oc.a() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.unholdMediaFiles.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final String invoke() {
                return "Unhold holder's media files, holder: " + holder;
            }
        });
        synchronized (this.f64845j) {
            try {
                for (String str : b0.toList(this.f64846k.keySet())) {
                    Set set = (Set) this.f64846k.get(str);
                    if (set != null) {
                        set.remove(holder);
                    }
                    if (set != null && set.isEmpty()) {
                        this.f64846k.remove(str);
                    }
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        k();
    }

    @Nullable
    public final Object getMediaFileMetadata(@NotNull String str, @NotNull jc.c<? super MediaFileMetadata> cVar) {
        return BuildersKt.withContext(this.f64839d.getIo(), new AnonymousClass4(str, null), cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: getMediaFile-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m8018getMediaFilegIAlus(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r6, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.Result<? extends java.io.File>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$3
            if (r0 == 0) goto L13
            r0 = r7
            io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$3 r0 = (io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$3 r0 = new io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$3
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            io.bidmachine.util.SdkDispatchers r7 = r5.f64839d
            kotlinx.coroutines.CoroutineDispatcher r7 = r7.getIo()
            io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$4 r2 = new io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$4
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r6 = r7.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.cache.MediaFileCacheManager.m8018getMediaFilegIAlus(java.util.List, jc.c):java.lang.Object");
    }

    public /* synthetic */ MediaFileCacheManager(File file, DownloadManager downloadManager, StorageSpaceMonitor storageSpaceMonitor, SdkDispatchers sdkDispatchers, LoggerInstance loggerInstance, int i10, l lVar) {
        this(file, downloadManager, storageSpaceMonitor, (i10 & 8) != 0 ? SdkDispatchers.f64802g.getDefault() : sdkDispatchers, (i10 & 16) != 0 ? EmptyLoggerInstance.f64943a.getINSTANCE() : loggerInstance);
    }
}
