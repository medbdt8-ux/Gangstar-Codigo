package io.bidmachine.util.file;

import android.os.Environment;
import android.os.StatFs;
import io.bidmachine.util.SdkDispatchers;
import java.io.File;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class StorageSpaceMonitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f64924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f64925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f64926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f64927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f64928e;

    public static final class StorageSpaceStat {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f64929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f64930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final double f64931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final double f64932d;

        public StorageSpaceStat(long j10, long j11) {
            this.f64929a = j10;
            this.f64930b = j11;
            double d10 = j10 == 0 ? 0.0d : j11 / j10;
            this.f64931c = d10;
            this.f64932d = ((double) 1) - d10;
        }

        public static /* synthetic */ StorageSpaceStat copy$default(StorageSpaceStat storageSpaceStat, long j10, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = storageSpaceStat.f64929a;
            }
            if ((i10 & 2) != 0) {
                j11 = storageSpaceStat.f64930b;
            }
            return storageSpaceStat.copy(j10, j11);
        }

        public final long component1() {
            return this.f64929a;
        }

        public final long component2() {
            return this.f64930b;
        }

        @NotNull
        public final StorageSpaceStat copy(long j10, long j11) {
            return new StorageSpaceStat(j10, j11);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StorageSpaceStat)) {
                return false;
            }
            StorageSpaceStat storageSpaceStat = (StorageSpaceStat) obj;
            return this.f64929a == storageSpaceStat.f64929a && this.f64930b == storageSpaceStat.f64930b;
        }

        public final long getAvailableBytes() {
            return this.f64930b;
        }

        public final double getAvailableStorageSpaceInPercent() {
            return this.f64931c;
        }

        public final long getTotalBytes() {
            return this.f64929a;
        }

        public final double getUsedStorageSpaceInPercent() {
            return this.f64932d;
        }

        public int hashCode() {
            return (Long.hashCode(this.f64929a) * 31) + Long.hashCode(this.f64930b);
        }

        @NotNull
        public String toString() {
            return "StorageSpaceStat(totalBytes=" + this.f64929a + ", availableBytes=" + this.f64930b + ')';
        }
    }

    public interface a {
        default void onLowSpace(@NotNull StorageSpaceStat storageSpaceStat) {
            Intrinsics.checkNotNullParameter(storageSpaceStat, "storageSpaceStat");
        }
    }

    public interface b {
        @Nullable
        StorageSpaceStat getStorageSpaceStat();
    }

    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f64933a;

        public c(@NotNull File targetDir) {
            Intrinsics.checkNotNullParameter(targetDir, "targetDir");
            this.f64933a = targetDir;
        }

        @Override // io.bidmachine.util.file.StorageSpaceMonitor.b
        @Nullable
        public StorageSpaceStat getStorageSpaceStat() {
            try {
                StatFs statFs = new StatFs(this.f64933a.getAbsolutePath());
                return new StorageSpaceStat(statFs.getTotalBytes(), statFs.getAvailableBytes());
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.file.StorageSpaceMonitor$start$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.bidmachine.util.file.StorageSpaceMonitor$start$1", f = "StorageSpaceMonitor.kt", i = {0}, l = {47}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = StorageSpaceMonitor.this.new AnonymousClass1(cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            s sVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                sVar = (s) this.L$0;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sVar = (s) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (CoroutineScopeKt.isActive(sVar)) {
                StorageSpaceMonitor storageSpaceMonitor = StorageSpaceMonitor.this;
                try {
                    Result.a aVar = Result.f77513a;
                    storageSpaceMonitor.a();
                    Result.m8231constructorimpl(m.f77947a);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.f77513a;
                    Result.m8231constructorimpl(ResultKt.createFailure(th));
                }
                long j10 = StorageSpaceMonitor.this.f64924a;
                this.L$0 = sVar;
                this.label = 1;
                if (DelayKt.m8805delayVtjQ1oo(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public /* synthetic */ StorageSpaceMonitor(double d10, SdkDispatchers sdkDispatchers, long j10, b bVar, l lVar) {
        this(d10, sdkDispatchers, j10, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        StorageSpaceStat storageSpaceStat = this.f64925b.getStorageSpaceStat();
        if (storageSpaceStat != null && storageSpaceStat.getAvailableStorageSpaceInPercent() < this.f64928e) {
            Iterator it = this.f64926c.iterator();
            while (it.hasNext()) {
                ((a) it.next()).onLowSpace(storageSpaceStat);
            }
        }
    }

    private final s b() {
        return (s) this.f64927d.getValue();
    }

    public final void addListener(@NotNull a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f64926c.add(listener);
    }

    @Nullable
    public final StorageSpaceStat getStorageSpaceStat() {
        return this.f64925b.getStorageSpaceStat();
    }

    public final void removeListener(@NotNull a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f64926c.remove(listener);
    }

    public final void start() {
        stop();
        BuildersKt__Builders_commonKt.launch$default(b(), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void stop() {
        JobKt__JobKt.cancelChildren$default(b().getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }

    private StorageSpaceMonitor(double d10, final SdkDispatchers sdkDispatchers, long j10, b bVar) {
        this.f64924a = j10;
        this.f64925b = bVar;
        this.f64926c = new CopyOnWriteArraySet();
        this.f64927d = g.lazy(new oc.a() { // from class: io.bidmachine.util.file.StorageSpaceMonitor$scope$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final s invoke() {
                return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(sdkDispatchers.getIo()));
            }
        });
        this.f64928e = kotlin.ranges.m.coerceIn(d10, 0.0d, 1.0d);
    }

    public /* synthetic */ StorageSpaceMonitor(double d10, SdkDispatchers sdkDispatchers, long j10, b bVar, int i10, l lVar) {
        long duration;
        b cVar;
        double d11 = (i10 & 1) != 0 ? 0.1d : d10;
        SdkDispatchers sdkDispatchers2 = (i10 & 2) != 0 ? SdkDispatchers.f64802g.getDefault() : sdkDispatchers;
        if ((i10 & 4) != 0) {
            Duration.Companion companion = Duration.f78311b;
            duration = DurationKt.toDuration(10, DurationUnit.f78321e);
        } else {
            duration = j10;
        }
        if ((i10 & 8) != 0) {
            File dataDirectory = Environment.getDataDirectory();
            Intrinsics.checkNotNullExpressionValue(dataDirectory, "getDataDirectory()");
            cVar = new c(dataDirectory);
        } else {
            cVar = bVar;
        }
        this(d11, sdkDispatchers2, duration, cVar, null);
    }
}
