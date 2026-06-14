package coil.util;

import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import java.io.File;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f5854a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final File f5855b = new File("/proc/self/fd");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f5856c = 30;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f5857d = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f5858e = true;

    private c() {
    }

    private final boolean a() {
        int i10 = f5856c;
        f5856c = i10 + 1;
        return i10 >= 30 || SystemClock.uptimeMillis() > f5857d + ((long) 30000);
    }

    @WorkerThread
    public final synchronized boolean hasAvailableFileDescriptors(@Nullable g gVar) {
        try {
            if (a()) {
                f5856c = 0;
                f5857d = SystemClock.uptimeMillis();
                String[] list = f5855b.list();
                if (list == null) {
                    list = new String[0];
                }
                int length = list.length;
                boolean z10 = length < 800;
                f5858e = z10;
                if (!z10 && gVar != null && gVar.getLevel() <= 5) {
                    gVar.a("FileDescriptorCounter", 5, "Unable to allocate more hardware bitmaps. Number of used file descriptors: " + length, null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5858e;
    }
}
