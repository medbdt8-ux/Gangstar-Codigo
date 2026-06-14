package io.bidmachine.rendering;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.MainThread;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.MediaSource;
import io.bidmachine.rendering.model.UrlMediaSource;
import io.bidmachine.util.l;
import jc.c;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    /* JADX INFO: renamed from: io.bidmachine.rendering.a$a, reason: collision with other inner class name */
    public interface InterfaceC0862a extends l {
        @MainThread
        void onError(@NotNull Error error);

        @Override // io.bidmachine.util.l
        /* synthetic */ void onError(Object obj);

        @Override // io.bidmachine.util.l
        @MainThread
        void onSuccess(Object obj);
    }

    void getImage(@NotNull MediaSource mediaSource, @NotNull Object obj, @NotNull InterfaceC0862a interfaceC0862a);

    @Nullable
    /* JADX INFO: renamed from: getImage-0E7RQCE, reason: not valid java name */
    Object mo8012getImage0E7RQCE(@NotNull MediaSource mediaSource, @NotNull Object obj, @NotNull c<? super Result<Bitmap>> cVar);

    void getImageUri(@NotNull UrlMediaSource urlMediaSource, @NotNull Object obj, @NotNull InterfaceC0862a interfaceC0862a);

    @Nullable
    /* JADX INFO: renamed from: getImageUri-0E7RQCE, reason: not valid java name */
    Object mo8013getImageUri0E7RQCE(@NotNull UrlMediaSource urlMediaSource, @NotNull Object obj, @NotNull c<? super Result<? extends Uri>> cVar);

    void getString(@NotNull MediaSource mediaSource, @NotNull Object obj, @NotNull InterfaceC0862a interfaceC0862a);

    void getVideo(@NotNull MediaSource mediaSource, @NotNull Object obj, @NotNull InterfaceC0862a interfaceC0862a);

    @Nullable
    /* JADX INFO: renamed from: getVideo-0E7RQCE, reason: not valid java name */
    Object mo8014getVideo0E7RQCE(@NotNull MediaSource mediaSource, @NotNull Object obj, @NotNull c<? super Result<? extends Uri>> cVar);

    void unholdMediaFiles(@NotNull Object obj);
}
