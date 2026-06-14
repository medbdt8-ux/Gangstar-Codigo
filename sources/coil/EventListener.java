package coil;

import android.graphics.Bitmap;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import coil.EventListener;
import coil.decode.DecodeResult;
import coil.decode.d;
import coil.fetch.g;
import coil.fetch.h;
import coil.request.ErrorResult;
import coil.request.ImageRequest;
import coil.request.Options;
import coil.request.SuccessResult;
import coil.size.Size;
import m.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface EventListener extends ImageRequest.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f5311a = b.f5316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EventListener f5312b = new a();

    public interface Factory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5313a = a.f5315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Factory f5314b = new Factory() { // from class: coil.a
            @Override // coil.EventListener.Factory
            public final EventListener create(ImageRequest imageRequest) {
                return EventListener.Factory.DefaultImpls.a(imageRequest);
            }
        };

        public static final class DefaultImpls {
            /* JADX INFO: Access modifiers changed from: private */
            public static EventListener a(ImageRequest imageRequest) {
                return EventListener.f5312b;
            }
        }

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f5315a = new a();

            private a() {
            }
        }

        @NotNull
        EventListener create(@NotNull ImageRequest imageRequest);
    }

    public static final class a implements EventListener {
        a() {
        }

        @Override // coil.EventListener
        @WorkerThread
        public void decodeEnd(@NotNull ImageRequest imageRequest, @NotNull d dVar, @NotNull Options options, @Nullable DecodeResult decodeResult) {
            DefaultImpls.decodeEnd(this, imageRequest, dVar, options, decodeResult);
        }

        @Override // coil.EventListener
        @WorkerThread
        public void decodeStart(@NotNull ImageRequest imageRequest, @NotNull d dVar, @NotNull Options options) {
            DefaultImpls.decodeStart(this, imageRequest, dVar, options);
        }

        @Override // coil.EventListener
        @WorkerThread
        public void fetchEnd(@NotNull ImageRequest imageRequest, @NotNull h hVar, @NotNull Options options, @Nullable g gVar) {
            DefaultImpls.fetchEnd(this, imageRequest, hVar, options, gVar);
        }

        @Override // coil.EventListener
        @WorkerThread
        public void fetchStart(@NotNull ImageRequest imageRequest, @NotNull h hVar, @NotNull Options options) {
            DefaultImpls.fetchStart(this, imageRequest, hVar, options);
        }

        @Override // coil.EventListener
        @MainThread
        public void keyEnd(@NotNull ImageRequest imageRequest, @Nullable String str) {
            DefaultImpls.keyEnd(this, imageRequest, str);
        }

        @Override // coil.EventListener
        @MainThread
        public void keyStart(@NotNull ImageRequest imageRequest, @NotNull Object obj) {
            DefaultImpls.keyStart(this, imageRequest, obj);
        }

        @Override // coil.EventListener
        @MainThread
        public void mapEnd(@NotNull ImageRequest imageRequest, @NotNull Object obj) {
            DefaultImpls.mapEnd(this, imageRequest, obj);
        }

        @Override // coil.EventListener
        @MainThread
        public void mapStart(@NotNull ImageRequest imageRequest, @NotNull Object obj) {
            DefaultImpls.mapStart(this, imageRequest, obj);
        }

        @Override // coil.EventListener, coil.request.ImageRequest.Listener
        @MainThread
        public void onCancel(@NotNull ImageRequest imageRequest) {
            DefaultImpls.onCancel(this, imageRequest);
        }

        @Override // coil.EventListener, coil.request.ImageRequest.Listener
        @MainThread
        public void onError(@NotNull ImageRequest imageRequest, @NotNull ErrorResult errorResult) {
            DefaultImpls.onError(this, imageRequest, errorResult);
        }

        @Override // coil.EventListener, coil.request.ImageRequest.Listener
        @MainThread
        public void onStart(@NotNull ImageRequest imageRequest) {
            DefaultImpls.onStart(this, imageRequest);
        }

        @Override // coil.EventListener, coil.request.ImageRequest.Listener
        @MainThread
        public void onSuccess(@NotNull ImageRequest imageRequest, @NotNull SuccessResult successResult) {
            DefaultImpls.onSuccess(this, imageRequest, successResult);
        }

        @Override // coil.EventListener
        @MainThread
        public void resolveSizeEnd(@NotNull ImageRequest imageRequest, @NotNull Size size) {
            DefaultImpls.resolveSizeEnd(this, imageRequest, size);
        }

        @Override // coil.EventListener
        @MainThread
        public void resolveSizeStart(@NotNull ImageRequest imageRequest) {
            DefaultImpls.resolveSizeStart(this, imageRequest);
        }

        @Override // coil.EventListener
        @WorkerThread
        public void transformEnd(@NotNull ImageRequest imageRequest, @NotNull Bitmap bitmap) {
            DefaultImpls.transformEnd(this, imageRequest, bitmap);
        }

        @Override // coil.EventListener
        @WorkerThread
        public void transformStart(@NotNull ImageRequest imageRequest, @NotNull Bitmap bitmap) {
            DefaultImpls.transformStart(this, imageRequest, bitmap);
        }

        @Override // coil.EventListener
        @MainThread
        public void transitionEnd(@NotNull ImageRequest imageRequest, @NotNull c cVar) {
            DefaultImpls.transitionEnd(this, imageRequest, cVar);
        }

        @Override // coil.EventListener
        @MainThread
        public void transitionStart(@NotNull ImageRequest imageRequest, @NotNull c cVar) {
            DefaultImpls.transitionStart(this, imageRequest, cVar);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f5316a = new b();

        private b() {
        }
    }

    @WorkerThread
    void decodeEnd(@NotNull ImageRequest imageRequest, @NotNull d dVar, @NotNull Options options, @Nullable DecodeResult decodeResult);

    @WorkerThread
    void decodeStart(@NotNull ImageRequest imageRequest, @NotNull d dVar, @NotNull Options options);

    @WorkerThread
    void fetchEnd(@NotNull ImageRequest imageRequest, @NotNull h hVar, @NotNull Options options, @Nullable g gVar);

    @WorkerThread
    void fetchStart(@NotNull ImageRequest imageRequest, @NotNull h hVar, @NotNull Options options);

    @MainThread
    void keyEnd(@NotNull ImageRequest imageRequest, @Nullable String str);

    @MainThread
    void keyStart(@NotNull ImageRequest imageRequest, @NotNull Object obj);

    @MainThread
    void mapEnd(@NotNull ImageRequest imageRequest, @NotNull Object obj);

    @MainThread
    void mapStart(@NotNull ImageRequest imageRequest, @NotNull Object obj);

    @Override // coil.request.ImageRequest.Listener
    @MainThread
    void onCancel(@NotNull ImageRequest imageRequest);

    @Override // coil.request.ImageRequest.Listener
    @MainThread
    void onError(@NotNull ImageRequest imageRequest, @NotNull ErrorResult errorResult);

    @Override // coil.request.ImageRequest.Listener
    @MainThread
    void onStart(@NotNull ImageRequest imageRequest);

    @Override // coil.request.ImageRequest.Listener
    @MainThread
    void onSuccess(@NotNull ImageRequest imageRequest, @NotNull SuccessResult successResult);

    @MainThread
    void resolveSizeEnd(@NotNull ImageRequest imageRequest, @NotNull Size size);

    @MainThread
    void resolveSizeStart(@NotNull ImageRequest imageRequest);

    @WorkerThread
    void transformEnd(@NotNull ImageRequest imageRequest, @NotNull Bitmap bitmap);

    @WorkerThread
    void transformStart(@NotNull ImageRequest imageRequest, @NotNull Bitmap bitmap);

    @MainThread
    void transitionEnd(@NotNull ImageRequest imageRequest, @NotNull c cVar);

    @MainThread
    void transitionStart(@NotNull ImageRequest imageRequest, @NotNull c cVar);

    public static final class DefaultImpls {
        @WorkerThread
        public static void decodeEnd(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull d dVar, @NotNull Options options, @Nullable DecodeResult decodeResult) {
        }

        @WorkerThread
        public static void decodeStart(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull d dVar, @NotNull Options options) {
        }

        @WorkerThread
        public static void fetchEnd(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull h hVar, @NotNull Options options, @Nullable g gVar) {
        }

        @WorkerThread
        public static void fetchStart(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull h hVar, @NotNull Options options) {
        }

        @MainThread
        public static void keyEnd(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @Nullable String str) {
        }

        @MainThread
        public static void keyStart(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull Object obj) {
        }

        @MainThread
        public static void mapEnd(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull Object obj) {
        }

        @MainThread
        public static void mapStart(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull Object obj) {
        }

        @MainThread
        public static void onCancel(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest) {
        }

        @MainThread
        public static void onError(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull ErrorResult errorResult) {
        }

        @MainThread
        public static void onStart(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest) {
        }

        @MainThread
        public static void onSuccess(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull SuccessResult successResult) {
        }

        @MainThread
        public static void resolveSizeEnd(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull Size size) {
        }

        @MainThread
        public static void resolveSizeStart(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest) {
        }

        @WorkerThread
        public static void transformEnd(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull Bitmap bitmap) {
        }

        @WorkerThread
        public static void transformStart(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull Bitmap bitmap) {
        }

        @MainThread
        public static void transitionEnd(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull c cVar) {
        }

        @MainThread
        public static void transitionStart(@NotNull EventListener eventListener, @NotNull ImageRequest imageRequest, @NotNull c cVar) {
        }
    }
}
