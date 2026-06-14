package coil;

import android.content.Context;
import android.widget.ImageView;
import coil.request.ImageRequest;
import coil.request.d;
import coil.util.CoilUtils;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: coil.-SingletonExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class SingletonExtensions {
    public static final void clear(@NotNull ImageView imageView) {
        CoilUtils.dispose(imageView);
    }

    public static final void dispose(@NotNull ImageView imageView) {
        CoilUtils.dispose(imageView);
    }

    @NotNull
    public static final ImageLoader getImageLoader(@NotNull Context context) {
        return Coil.imageLoader(context);
    }

    @Nullable
    public static final d getMetadata(@NotNull ImageView imageView) {
        return CoilUtils.result(imageView);
    }

    public static /* synthetic */ void getMetadata$annotations(ImageView imageView) {
    }

    @Nullable
    public static final d getResult(@NotNull ImageView imageView) {
        return CoilUtils.result(imageView);
    }

    @NotNull
    public static final coil.request.a load(@NotNull ImageView imageView, @Nullable Object obj, @NotNull ImageLoader imageLoader, @NotNull l lVar) {
        ImageRequest.Builder builderTarget = new ImageRequest.Builder(imageView.getContext()).data(obj).target(imageView);
        lVar.invoke(builderTarget);
        return imageLoader.enqueue(builderTarget.build());
    }

    public static /* synthetic */ coil.request.a load$default(ImageView imageView, Object obj, ImageLoader imageLoader, l lVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            imageLoader = Coil.imageLoader(imageView.getContext());
        }
        if ((i10 & 4) != 0) {
            lVar = new l() { // from class: coil.-SingletonExtensions.load.1
                public final void invoke(@NotNull ImageRequest.Builder builder) {
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                    invoke((ImageRequest.Builder) obj3);
                    return m.f77947a;
                }
            };
        }
        ImageRequest.Builder builderTarget = new ImageRequest.Builder(imageView.getContext()).data(obj).target(imageView);
        lVar.invoke(builderTarget);
        return imageLoader.enqueue(builderTarget.build());
    }

    @NotNull
    public static final coil.request.a loadAny(@NotNull ImageView imageView, @Nullable Object obj, @NotNull ImageLoader imageLoader, @NotNull l lVar) {
        ImageRequest.Builder builderTarget = new ImageRequest.Builder(imageView.getContext()).data(obj).target(imageView);
        lVar.invoke(builderTarget);
        return imageLoader.enqueue(builderTarget.build());
    }

    public static /* synthetic */ coil.request.a loadAny$default(ImageView imageView, Object obj, ImageLoader imageLoader, l lVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            imageLoader = Coil.imageLoader(imageView.getContext());
        }
        if ((i10 & 4) != 0) {
            lVar = new l() { // from class: coil.-SingletonExtensions.loadAny.1
                public final void invoke(@NotNull ImageRequest.Builder builder) {
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                    invoke((ImageRequest.Builder) obj3);
                    return m.f77947a;
                }
            };
        }
        ImageRequest.Builder builderTarget = new ImageRequest.Builder(imageView.getContext()).data(obj).target(imageView);
        lVar.invoke(builderTarget);
        return imageLoader.enqueue(builderTarget.build());
    }
}
