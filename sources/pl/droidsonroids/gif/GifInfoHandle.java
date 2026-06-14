package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import io.odeeo.internal.o2.h;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class GifInfoHandle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f81624a;

    static {
        h.b();
    }

    public GifInfoHandle(FileDescriptor fileDescriptor) throws io.odeeo.internal.o2.c {
        this.f81624a = a(fileDescriptor, 0L, true);
    }

    public static long a(FileDescriptor fileDescriptor, long j10, boolean z10) throws io.odeeo.internal.o2.c {
        int iA;
        if (Build.VERSION.SDK_INT > 27) {
            try {
                iA = a(fileDescriptor, z10);
            } catch (Exception e10) {
                throw new io.odeeo.internal.o2.c(io.odeeo.internal.o2.b.OPEN_FAILED.f73616b, e10.getMessage());
            }
        } else {
            iA = extractNativeFileDescriptor(fileDescriptor, z10);
        }
        return openNativeFileDescriptor(iA, j10);
    }

    public static native int createTempNativeFileDescriptor() throws io.odeeo.internal.o2.c;

    public static native int extractNativeFileDescriptor(FileDescriptor fileDescriptor, boolean z10) throws io.odeeo.internal.o2.c;

    private static native void free(long j10);

    private static native long getAllocationByteCount(long j10);

    private static native String getComment(long j10);

    private static native int getCurrentFrameIndex(long j10);

    private static native int getCurrentLoop(long j10);

    private static native int getCurrentPosition(long j10);

    private static native int getDuration(long j10);

    private static native int getFrameDuration(long j10, int i10);

    private static native int getHeight(long j10);

    private static native int getLoopCount(long j10);

    private static native long getMetadataByteCount(long j10);

    private static native int getNativeErrorCode(long j10);

    private static native int getNumberOfFrames(long j10);

    private static native long[] getSavedState(long j10);

    private static native long getSourceLength(long j10);

    private static native int getWidth(long j10);

    private static native boolean isAnimationCompleted(long j10);

    private static native boolean isOpaque(long j10);

    public static native long openByteArray(byte[] bArr) throws io.odeeo.internal.o2.c;

    public static native long openDirectByteBuffer(ByteBuffer byteBuffer) throws io.odeeo.internal.o2.c;

    public static native long openFile(String str) throws io.odeeo.internal.o2.c;

    public static native long openNativeFileDescriptor(int i10, long j10) throws io.odeeo.internal.o2.c;

    public static native long openStream(InputStream inputStream) throws io.odeeo.internal.o2.c;

    private static native long renderFrame(long j10, Bitmap bitmap);

    private static native boolean reset(long j10);

    private static native long restoreRemainder(long j10);

    private static native int restoreSavedState(long j10, long[] jArr, Bitmap bitmap);

    private static native void saveRemainder(long j10);

    private static native void seekToFrame(long j10, int i10, Bitmap bitmap);

    private static native void seekToTime(long j10, int i10, Bitmap bitmap);

    private static native void setLoopCount(long j10, char c10);

    private static native void setSpeedFactor(long j10, float f10);

    public synchronized String b() {
        return getComment(this.f81624a);
    }

    public synchronized int c() {
        return getCurrentFrameIndex(this.f81624a);
    }

    public synchronized int d() {
        return getCurrentLoop(this.f81624a);
    }

    public synchronized int e() {
        return getCurrentPosition(this.f81624a);
    }

    public synchronized int f() {
        return getDuration(this.f81624a);
    }

    public void finalize() throws Throwable {
        try {
            r();
        } finally {
            super.finalize();
        }
    }

    public synchronized int g() {
        return getHeight(this.f81624a);
    }

    public synchronized int h() {
        return getLoopCount(this.f81624a);
    }

    public synchronized long i() {
        return getMetadataByteCount(this.f81624a);
    }

    public synchronized int j() {
        return getNativeErrorCode(this.f81624a);
    }

    public synchronized int k() {
        return getNumberOfFrames(this.f81624a);
    }

    public synchronized long[] l() {
        return getSavedState(this.f81624a);
    }

    public synchronized long m() {
        return getSourceLength(this.f81624a);
    }

    public synchronized int n() {
        return getWidth(this.f81624a);
    }

    public synchronized boolean o() {
        return isAnimationCompleted(this.f81624a);
    }

    public synchronized boolean p() {
        return isOpaque(this.f81624a);
    }

    public synchronized boolean q() {
        return this.f81624a == 0;
    }

    public synchronized void r() {
        free(this.f81624a);
        this.f81624a = 0L;
    }

    public synchronized boolean s() {
        return reset(this.f81624a);
    }

    public synchronized long t() {
        return restoreRemainder(this.f81624a);
    }

    public synchronized void u() {
        saveRemainder(this.f81624a);
    }

    public void b(@IntRange(from = 0, to = WebSocketProtocol.PAYLOAD_SHORT_MAX) int i10) {
        if (i10 < 0 || i10 > 65535) {
            throw new IllegalArgumentException("Loop count of range <0, 65535>");
        }
        synchronized (this) {
            setLoopCount(this.f81624a, (char) i10);
        }
    }

    public final void c(@IntRange(from = 0) int i10) {
        int numberOfFrames = getNumberOfFrames(this.f81624a);
        if (i10 < 0 || i10 >= numberOfFrames) {
            throw new IndexOutOfBoundsException("Frame index is not in range <0;" + numberOfFrames + '>');
        }
    }

    public GifInfoHandle(byte[] bArr) throws io.odeeo.internal.o2.c {
        this.f81624a = openByteArray(bArr);
    }

    public GifInfoHandle(ByteBuffer byteBuffer) throws io.odeeo.internal.o2.c {
        this.f81624a = openDirectByteBuffer(byteBuffer);
    }

    public static int a(FileDescriptor fileDescriptor, boolean z10) throws io.odeeo.internal.o2.c, ErrnoException {
        try {
            int iCreateTempNativeFileDescriptor = createTempNativeFileDescriptor();
            Os.dup2(fileDescriptor, iCreateTempNativeFileDescriptor);
            return iCreateTempNativeFileDescriptor;
        } finally {
            if (z10) {
                Os.close(fileDescriptor);
            }
        }
    }

    public synchronized void b(@IntRange(from = 0, to = 2147483647L) int i10, Bitmap bitmap) {
        seekToTime(this.f81624a, i10, bitmap);
    }

    public GifInfoHandle(String str) throws io.odeeo.internal.o2.c {
        this.f81624a = openFile(str);
    }

    public GifInfoHandle(InputStream inputStream) throws io.odeeo.internal.o2.c {
        if (inputStream.markSupported()) {
            this.f81624a = openStream(inputStream);
            return;
        }
        throw new IllegalArgumentException("InputStream does not support marking");
    }

    public static GifInfoHandle a(ContentResolver contentResolver, Uri uri) throws IOException {
        if ("file".equals(uri.getScheme())) {
            return new GifInfoHandle(uri.getPath());
        }
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return new GifInfoHandle(assetFileDescriptorOpenAssetFileDescriptor);
        }
        throw new IOException("Could not open AssetFileDescriptor for " + uri);
    }

    public GifInfoHandle(AssetFileDescriptor assetFileDescriptor) throws IOException {
        try {
            this.f81624a = a(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), false);
        } finally {
            try {
                assetFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
    }

    public synchronized long a(Bitmap bitmap) {
        return renderFrame(this.f81624a, bitmap);
    }

    public void a(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        if (f10 > 0.0f && !Float.isNaN(f10)) {
            if (f10 < 4.656613E-10f) {
                f10 = 4.656613E-10f;
            }
            synchronized (this) {
                setSpeedFactor(this.f81624a, f10);
            }
            return;
        }
        throw new IllegalArgumentException("Speed factor is not positive");
    }

    public synchronized void a(@IntRange(from = 0, to = 2147483647L) int i10, Bitmap bitmap) {
        seekToFrame(this.f81624a, i10, bitmap);
    }

    public synchronized long a() {
        return getAllocationByteCount(this.f81624a);
    }

    public synchronized int a(long[] jArr, Bitmap bitmap) {
        return restoreSavedState(this.f81624a, jArr, bitmap);
    }

    public synchronized int a(@IntRange(from = 0) int i10) {
        c(i10);
        return getFrameDuration(this.f81624a, i10);
    }
}
