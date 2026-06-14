package v5;

import android.util.Log;
import com.tiktok.TikTokBusinessSdk;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TikTokBusinessSdk.LogLevel f82859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f82860b;

    public b(String str, TikTokBusinessSdk.LogLevel logLevel) {
        this.f82860b = str;
        this.f82859a = logLevel;
    }

    private String a(String str, Object... objArr) {
        return str == null ? "null" : objArr.length == 0 ? str : String.format(str, objArr);
    }

    private boolean b(TikTokBusinessSdk.LogLevel logLevel) {
        return this.f82859a.ordinal() >= logLevel.ordinal();
    }

    public void debug(String str, Object... objArr) {
        if (b(TikTokBusinessSdk.LogLevel.DEBUG)) {
            String strA = a(str, objArr);
            if (strA.length() <= 1000) {
                Log.d(this.f82860b, strA);
            } else {
                Log.d(this.f82860b, strA.substring(0, 1000));
                debug(strA.substring(1000), new Object[0]);
            }
        }
    }

    public void error(Throwable th, String str, Object... objArr) {
        if (b(TikTokBusinessSdk.LogLevel.INFO)) {
            Log.e(this.f82860b, a(str, objArr), th);
        }
    }

    public void info(String str, Object... objArr) {
        if (b(TikTokBusinessSdk.LogLevel.INFO)) {
            String strA = a(str, objArr);
            if (strA.length() <= 1000) {
                Log.i(this.f82860b, strA);
            } else {
                Log.i(this.f82860b, strA.substring(0, 1000));
                info(strA.substring(1000), new Object[0]);
            }
        }
    }

    public void warn(String str, Object... objArr) {
        if (b(TikTokBusinessSdk.LogLevel.WARN)) {
            Log.w(this.f82860b, a(str, objArr));
        }
    }
}
