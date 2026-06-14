package u;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f82689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f82690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f82691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f82692d;

    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f82693i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f82694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f82695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        InterfaceC1120c f82696c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f82698e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f82697d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f82699f = 0.4f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f82700g = 0.33f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f82701h = 4194304;

        static {
            f82693i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f82698e = f82693i;
            this.f82694a = context;
            this.f82695b = (ActivityManager) context.getSystemService("activity");
            this.f82696c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !c.b(this.f82695b)) {
                return;
            }
            this.f82698e = 0.0f;
        }

        public c build() {
            return new c(this);
        }

        public a setArrayPoolSize(int i10) {
            this.f82701h = i10;
            return this;
        }

        public a setBitmapPoolScreens(float f10) {
            Preconditions.checkArgument(f10 >= 0.0f, "Bitmap pool screens must be greater than or equal to 0");
            this.f82698e = f10;
            return this;
        }

        public a setLowMemoryMaxSizeMultiplier(float f10) {
            Preconditions.checkArgument(f10 >= 0.0f && f10 <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
            this.f82700g = f10;
            return this;
        }

        public a setMaxSizeMultiplier(float f10) {
            Preconditions.checkArgument(f10 >= 0.0f && f10 <= 1.0f, "Size multiplier must be between 0 and 1");
            this.f82699f = f10;
            return this;
        }

        public a setMemoryCacheScreens(float f10) {
            Preconditions.checkArgument(f10 >= 0.0f, "Memory cache screens must be greater than or equal to 0");
            this.f82697d = f10;
            return this;
        }
    }

    private static final class b implements InterfaceC1120c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f82702a;

        b(DisplayMetrics displayMetrics) {
            this.f82702a = displayMetrics;
        }

        @Override // u.c.InterfaceC1120c
        public int getHeightPixels() {
            return this.f82702a.heightPixels;
        }

        @Override // u.c.InterfaceC1120c
        public int getWidthPixels() {
            return this.f82702a.widthPixels;
        }
    }

    /* JADX INFO: renamed from: u.c$c, reason: collision with other inner class name */
    interface InterfaceC1120c {
        int getHeightPixels();

        int getWidthPixels();
    }

    c(a aVar) {
        this.f82691c = aVar.f82694a;
        int i10 = b(aVar.f82695b) ? aVar.f82701h / 2 : aVar.f82701h;
        this.f82692d = i10;
        int iA = a(aVar.f82695b, aVar.f82699f, aVar.f82700g);
        float widthPixels = aVar.f82696c.getWidthPixels() * aVar.f82696c.getHeightPixels() * 4;
        int iRound = Math.round(aVar.f82698e * widthPixels);
        int iRound2 = Math.round(widthPixels * aVar.f82697d);
        int i11 = iA - i10;
        int i12 = iRound2 + iRound;
        if (i12 <= i11) {
            this.f82690b = iRound2;
            this.f82689a = iRound;
        } else {
            float f10 = i11;
            float f11 = aVar.f82698e;
            float f12 = aVar.f82697d;
            float f13 = f10 / (f11 + f12);
            this.f82690b = Math.round(f12 * f13);
            this.f82689a = Math.round(f13 * aVar.f82698e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculation complete, Calculated memory cache size: ");
            sb2.append(c(this.f82690b));
            sb2.append(", pool size: ");
            sb2.append(c(this.f82689a));
            sb2.append(", byte array size: ");
            sb2.append(c(i10));
            sb2.append(", memory class limited? ");
            sb2.append(i12 > iA);
            sb2.append(", max size: ");
            sb2.append(c(iA));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f82695b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(b(aVar.f82695b));
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }

    private static int a(ActivityManager activityManager, float f10, float f11) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (b(activityManager)) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    static boolean b(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String c(int i10) {
        return Formatter.formatFileSize(this.f82691c, i10);
    }

    public int getArrayPoolSizeInBytes() {
        return this.f82692d;
    }

    public int getBitmapPoolSize() {
        return this.f82689a;
    }

    public int getMemoryCacheSize() {
        return this.f82690b;
    }
}
