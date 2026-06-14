package r;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: r.a$a, reason: collision with other inner class name */
    public interface InterfaceC1110a {
        @NonNull
        Bitmap obtain(int i10, int i11, @NonNull Bitmap.Config config);

        @NonNull
        byte[] obtainByteArray(int i10);

        @NonNull
        int[] obtainIntArray(int i10);

        void release(@NonNull Bitmap bitmap);

        void release(@NonNull byte[] bArr);

        void release(@NonNull int[] iArr);
    }

    void advance();

    void clear();

    int getByteSize();

    int getCurrentFrameIndex();

    @NonNull
    ByteBuffer getData();

    int getDelay(int i10);

    int getFrameCount();

    int getHeight();

    @Deprecated
    int getLoopCount();

    int getNetscapeLoopCount();

    int getNextDelay();

    @Nullable
    Bitmap getNextFrame();

    int getStatus();

    int getTotalIterationCount();

    int getWidth();

    int read(@Nullable InputStream inputStream, int i10);

    int read(@Nullable byte[] bArr);

    void resetFrameIndex();

    void setData(@NonNull c cVar, @NonNull ByteBuffer byteBuffer);

    void setData(@NonNull c cVar, @NonNull ByteBuffer byteBuffer, int i10);

    void setData(@NonNull c cVar, @NonNull byte[] bArr);

    void setDefaultBitmapConfig(@NonNull Bitmap.Config config);
}
