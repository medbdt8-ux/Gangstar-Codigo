package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class HardwareConfigState {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f10967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f10968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final File f10969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile HardwareConfigState f10970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile int f10971k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10976e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f10977f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f10972a = d();

    static {
        int i10 = Build.VERSION.SDK_INT;
        f10967g = i10 < 29;
        f10968h = i10 >= 26;
        f10969i = new File("/proc/self/fd");
        f10971k = -1;
    }

    HardwareConfigState() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f10973b = 20000;
            this.f10974c = 0;
        } else {
            this.f10973b = 700;
            this.f10974c = 128;
        }
    }

    private boolean a() {
        return f10967g && !this.f10977f.get();
    }

    private int b() {
        return f10971k != -1 ? f10971k : this.f10973b;
    }

    private synchronized boolean c() {
        try {
            boolean z10 = true;
            int i10 = this.f10975d + 1;
            this.f10975d = i10;
            if (i10 >= 50) {
                this.f10975d = 0;
                int length = f10969i.list().length;
                long jB = b();
                if (length >= jB) {
                    z10 = false;
                }
                this.f10976e = z10;
                if (!z10 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jB);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f10976e;
    }

    private static boolean d() {
        return (e() || f()) ? false : true;
    }

    private static boolean e() {
        if (Build.VERSION.SDK_INT != 26) {
            return false;
        }
        Iterator it = Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean f() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    public static HardwareConfigState getInstance() {
        if (f10970j == null) {
            synchronized (HardwareConfigState.class) {
                try {
                    if (f10970j == null) {
                        f10970j = new HardwareConfigState();
                    }
                } finally {
                }
            }
        }
        return f10970j;
    }

    public boolean areHardwareBitmapsBlocked() {
        Util.assertMainThread();
        return !this.f10977f.get();
    }

    public void blockHardwareBitmaps() {
        Util.assertMainThread();
        this.f10977f.set(false);
    }

    boolean g(int i10, int i11, BitmapFactory.Options options, boolean z10, boolean z11) {
        boolean zIsHardwareConfigAllowed = isHardwareConfigAllowed(i10, i11, z10, z11);
        if (zIsHardwareConfigAllowed) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zIsHardwareConfigAllowed;
    }

    public boolean isHardwareConfigAllowed(int i10, int i11, boolean z10, boolean z11) {
        if (!z10) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!this.f10972a) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        }
        if (!f10968h) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z11) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        int i12 = this.f10974c;
        if (i10 < i12) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
            }
            return false;
        }
        if (i11 < i12) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
            }
            return false;
        }
        if (c()) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    public void unblockHardwareBitmaps() {
        Util.assertMainThread();
        this.f10977f.set(true);
    }
}
