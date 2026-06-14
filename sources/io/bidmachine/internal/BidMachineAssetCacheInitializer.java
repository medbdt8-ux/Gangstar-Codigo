package io.bidmachine.internal;

import android.content.Context;
import ha.j;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.download.DownloadManagerImpl;
import io.bidmachine.util.file.StorageSpaceMonitor;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class BidMachineAssetCacheInitializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BidMachineAssetCacheInitializer f57073a = new BidMachineAssetCacheInitializer();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f57074b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f57075c = g.lazy(new oc.a() { // from class: io.bidmachine.internal.BidMachineAssetCacheInitializer$storageSpaceMonitor$2
        @Override // oc.a
        @NotNull
        public final StorageSpaceMonitor invoke() {
            return new StorageSpaceMonitor(0.0d, null, 0L, null, 15, null);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f57076d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile MediaFileCacheManager f57077e;

    public static final class a implements StorageSpaceMonitor.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaFileCacheManager f57078a;

        a(MediaFileCacheManager mediaFileCacheManager) {
            this.f57078a = mediaFileCacheManager;
        }

        @Override // io.bidmachine.util.file.StorageSpaceMonitor.a
        public void onLowSpace(@NotNull StorageSpaceMonitor.StorageSpaceStat storageSpaceStat) {
            Intrinsics.checkNotNullParameter(storageSpaceStat, "storageSpaceStat");
            this.f57078a.onLowDiskSpace();
        }
    }

    private BidMachineAssetCacheInitializer() {
    }

    private final StorageSpaceMonitor a() {
        return (StorageSpaceMonitor) f57075c.getValue();
    }

    @NotNull
    public static final MediaFileCacheManager getMediaFileCacheManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MediaFileCacheManager mediaFileCacheManager = f57077e;
        if (mediaFileCacheManager != null) {
            return mediaFileCacheManager;
        }
        synchronized (f57076d) {
            MediaFileCacheManager mediaFileCacheManager2 = f57077e;
            if (mediaFileCacheManager2 != null) {
                return mediaFileCacheManager2;
            }
            File file = new File(context.getNoBackupFilesDir(), "bm/renderer/cache");
            File file2 = new File(context.getCacheDir(), "bm/renderer/temp");
            j jVar = new j();
            SdkDispatchers sdkDispatchers = SdkDispatchers.f64802g.getDefault();
            MediaFileCacheManager mediaFileCacheManager3 = new MediaFileCacheManager(file, new DownloadManagerImpl(context, file2, null, sdkDispatchers, jVar, 4, null), f57073a.a(), sdkDispatchers, jVar);
            f57077e = mediaFileCacheManager3;
            return mediaFileCacheManager3;
        }
    }

    public final void configure(@NotNull Context context, @NotNull MediaFileCacheManager.c configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        getMediaFileCacheManager(context).configure(configuration);
    }

    public final void initialize(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f57074b.compareAndSet(false, true)) {
            a().addListener(new a(getMediaFileCacheManager(context)));
            a().start();
        }
    }

    public final void onSessionStarted(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getMediaFileCacheManager(context).onSessionStarted();
    }
}
