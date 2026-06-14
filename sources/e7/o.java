package e7;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f54562a;

    public o(@NonNull Context context) {
        this.f54562a = context.getApplicationContext();
    }

    public boolean hasTelephony() {
        return this.f54562a.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }
}
