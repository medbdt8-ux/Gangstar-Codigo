package io.bidmachine.nativead;

import android.content.Context;
import android.net.Uri;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ImageData;
import io.bidmachine.MediaAssetType;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.internal.BidMachineAssetCacheInitializer;
import io.bidmachine.nativead.tasks.DownloadImageTask;
import io.bidmachine.nativead.tasks.DownloadVastVideoTask;
import io.bidmachine.nativead.tasks.DownloadVideoTask;
import io.bidmachine.nativead.utils.NativeNetworkExecutor;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.util.file.FileUtilsKt;
import io.bidmachine.utils.BMError;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class AssetLoader {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f63356h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f63357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f63358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AdProcessCallback f63359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f63360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f63361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final kotlin.f f63362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f63363g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements DownloadImageTask.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oc.l f63364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AssetLoader f63365b;

        b(oc.l lVar, AssetLoader assetLoader) {
            this.f63364a = lVar;
            this.f63365b = assetLoader;
        }

        @Override // io.bidmachine.nativead.tasks.DownloadImageTask.a
        public void onFail(@NotNull DownloadImageTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            this.f63365b.m(task);
        }

        @Override // io.bidmachine.nativead.tasks.DownloadImageTask.a
        public void onPathSuccess(@NotNull DownloadImageTask task, @NotNull Uri imagePath) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
            this.f63364a.invoke(imagePath);
            this.f63365b.m(task);
        }
    }

    public static final class c implements DownloadVastVideoTask.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f63367b;

        c(Context context) {
            this.f63367b = context;
        }

        @Override // io.bidmachine.nativead.tasks.DownloadVastVideoTask.a
        public void onVideoLoaded(@NotNull DownloadVastVideoTask task, @NotNull Uri videoFileUri, @NotNull VastRequest vastRequest) throws Throwable {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(videoFileUri, "videoFileUri");
            Intrinsics.checkNotNullParameter(vastRequest, "vastRequest");
            AssetLoader.this.f63361e.setVastRequest(vastRequest);
            AssetLoader.this.f63361e.setVideoUri(videoFileUri);
            AssetLoader.this.n(this.f63367b, videoFileUri);
            AssetLoader.this.m(task);
        }

        @Override // io.bidmachine.nativead.tasks.DownloadVastVideoTask.a
        public void onVideoLoadingError(@NotNull DownloadVastVideoTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            AssetLoader.this.m(task);
        }
    }

    public static final class d implements DownloadVideoTask.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f63369b;

        d(Context context) {
            this.f63369b = context;
        }

        @Override // io.bidmachine.nativead.tasks.DownloadVideoTask.a
        public void onVideoLoaded(@NotNull DownloadVideoTask task, @NotNull Uri videoFileUri) throws Throwable {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(videoFileUri, "videoFileUri");
            AssetLoader.this.f63361e.setVideoUri(videoFileUri);
            AssetLoader.this.n(this.f63369b, videoFileUri);
            AssetLoader.this.m(task);
        }

        @Override // io.bidmachine.nativead.tasks.DownloadVideoTask.a
        public void onVideoLoadingError(@NotNull DownloadVideoTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            AssetLoader.this.m(task);
        }
    }

    public AssetLoader(@NotNull final Context context, @NotNull Object assetsHolder, @NotNull g adRequestParameters, @NotNull AdProcessCallback callback, @NotNull i nativeData, @NotNull l nativeMediaData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(adRequestParameters, "adRequestParameters");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(nativeData, "nativeData");
        Intrinsics.checkNotNullParameter(nativeMediaData, "nativeMediaData");
        this.f63357a = assetsHolder;
        this.f63358b = adRequestParameters;
        this.f63359c = callback;
        this.f63360d = nativeData;
        this.f63361e = nativeMediaData;
        this.f63362f = kotlin.g.lazy(new oc.a() { // from class: io.bidmachine.nativead.AssetLoader$repository$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final io.bidmachine.rendering.a invoke() {
                return Rendering.f63546a.createRepository(BidMachineAssetCacheInitializer.getMediaFileCacheManager(context));
            }
        });
        this.f63363g = new CopyOnWriteArrayList();
    }

    private final void a() {
        if (this.f63363g.isEmpty()) {
            l();
        }
    }

    private final void b(ImageData imageData) {
        d(imageData, new oc.l() { // from class: io.bidmachine.nativead.AssetLoader$createIconTask$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Uri) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull Uri imagePath) {
                Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                this.this$0.f63361e.setIconUri(imagePath);
            }
        });
    }

    private final void c(ImageData imageData) {
        d(imageData, new oc.l() { // from class: io.bidmachine.nativead.AssetLoader$createImageTask$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Uri) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull Uri imagePath) {
                Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                this.this$0.f63361e.setImageUri(imagePath);
            }
        });
    }

    private final void d(ImageData imageData, oc.l lVar) {
        String remoteUrl;
        if (imageData == null || imageData.getImage() != null || (remoteUrl = imageData.getRemoteUrl()) == null || remoteUrl.length() == 0) {
            return;
        }
        this.f63363g.add(new DownloadImageTask(this.f63357a, g(), new b(lVar, this), remoteUrl, null, 16, null));
    }

    private final void e(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        this.f63363g.add(new DownloadVastVideoTask(context, this.f63357a, g(), new c(context), str, null, 32, null));
    }

    private final void f(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        this.f63363g.add(new DownloadVideoTask(this.f63357a, g(), new d(context), str, null, 16, null));
    }

    private final io.bidmachine.rendering.a g() {
        return (io.bidmachine.rendering.a) this.f63362f.getValue();
    }

    private final boolean h() {
        try {
            if (i() && j()) {
                return k();
            }
            return false;
        } catch (Exception e10) {
            Logger.w(e10);
            return false;
        }
    }

    private final boolean i() {
        return (this.f63358b.containsAssetType(MediaAssetType.Icon) && this.f63361e.getIconUri() == null && this.f63361e.getIconDrawable() == null) ? false : true;
    }

    private final boolean j() {
        return (this.f63358b.containsAssetType(MediaAssetType.Image) && this.f63361e.getImageUri() == null && this.f63361e.getImageDrawable() == null) ? false : true;
    }

    private final boolean k() {
        if (this.f63358b.containsAssetType(MediaAssetType.Video)) {
            return this.f63360d.hasVideo();
        }
        return true;
    }

    private final synchronized void l() {
        try {
            if (!this.f63358b.isValidateAssets() || h()) {
                this.f63359c.processLoadSuccess();
            } else {
                this.f63359c.processLoadFail(BMError.internal("Native assets are invalid"));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(Runnable runnable) {
        this.f63363g.remove(runnable);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(Context context, Uri uri) throws Throwable {
        String path;
        ImageData mainImage = this.f63360d.getMainImage();
        String remoteUrl = mainImage != null ? mainImage.getRemoteUrl() : null;
        if (uri == null || (path = uri.getPath()) == null) {
            return;
        }
        if ((remoteUrl == null || remoteUrl.length() == 0) && new File(path).exists()) {
            File fileRetrieveAndSaveFrame = Utils.retrieveAndSaveFrame(context, uri, "native_video_thumb");
            this.f63361e.setImageUri(fileRetrieveAndSaveFrame != null ? FileUtilsKt.toUri(fileRetrieveAndSaveFrame) : null);
        }
    }

    private final void o(Context context) {
        String videoUrl = this.f63360d.getVideoUrl();
        String videoAdm = this.f63360d.getVideoAdm();
        if (this.f63358b.containsAssetType(MediaAssetType.Icon)) {
            b(this.f63360d.getIcon());
        }
        if (this.f63358b.containsAssetType(MediaAssetType.Image)) {
            c(this.f63360d.getMainImage());
        }
        if (this.f63358b.containsAssetType(MediaAssetType.Video)) {
            if (videoUrl != null && videoUrl.length() != 0) {
                f(context, videoUrl);
            } else if (videoAdm != null && videoAdm.length() != 0) {
                e(context, videoAdm);
            }
        }
        if (this.f63363g.isEmpty()) {
            a();
            return;
        }
        Iterator it = this.f63363g.iterator();
        while (it.hasNext()) {
            NativeNetworkExecutor.getInstance().execute((Runnable) it.next());
        }
    }

    public final void downloadNativeAdsImages(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        o(context);
        a();
    }
}
