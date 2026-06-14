package sd;

import android.util.Log;
import java.util.logging.Level;
import org.greenrobot.eventbus.Logger;

/* JADX INFO: loaded from: classes10.dex */
public class a implements Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82545a;

    public a(String str) {
        this.f82545a = str;
    }

    private int a(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            return iIntValue < 500 ? 2 : 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        return iIntValue < 1000 ? 5 : 6;
    }

    @Override // org.greenrobot.eventbus.Logger
    public void log(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(a(level), this.f82545a, str);
        }
    }

    @Override // org.greenrobot.eventbus.Logger
    public void log(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            Log.println(a(level), this.f82545a, str + "\n" + Log.getStackTraceString(th));
        }
    }
}
