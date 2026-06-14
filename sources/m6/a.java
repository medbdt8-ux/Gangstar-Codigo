package m6;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Vibrator;
import android.provider.Settings;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final SparseArray f79934e = new SparseArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f79935f = "com.zui.dual.vibrator";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f79936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PackageManager f79937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Vibrator f79939d;

    public a(Context context) {
        this.f79938c = false;
        this.f79936a = context;
        PackageManager packageManager = context.getPackageManager();
        this.f79937b = packageManager;
        this.f79938c = packageManager.hasSystemFeature(f79935f);
        this.f79939d = (Vibrator) this.f79936a.getSystemService("vibrator");
    }

    private boolean a(long[] jArr, int i10, boolean z10) {
        if (!this.f79938c) {
            return false;
        }
        if (z10 && Settings.System.getInt(this.f79936a.getContentResolver(), "haptic_feedback_enabled", 0) == 0) {
            return false;
        }
        this.f79939d.vibrate(jArr, i10);
        return true;
    }

    public void cancelVibration() {
        this.f79939d.cancel();
    }

    public boolean hasDualVibrator() {
        return this.f79938c;
    }

    public boolean startVibrationOrFail(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10) {
        return a(new long[]{-1, i10, i11, i12, i13, i14}, i15, z10);
    }

    public boolean startVibrationOrFail(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10) {
        return a(new long[]{-1, i10, i11, i12, i13, i14, i15, i16}, i17, z10);
    }
}
