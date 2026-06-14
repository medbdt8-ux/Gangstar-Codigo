package d7;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import io.bidmachine.iab.mraid.MraidLog;
import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.iab.utils.Utils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes9.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e7.a f54304a = new e7.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ boolean f54305b = true;

    private static Pair a(String str) {
        String[] strArrSplit = str.split("/");
        return new Pair(strArrSplit[0], strArrSplit[1]);
    }

    private static void b(MraidWebView mraidWebView) {
        if (mraidWebView != null) {
            mraidWebView.injectJs("nativeStorage.fireErrorEvent('internal error');");
        }
    }

    static void c(MraidWebView mraidWebView, String str) {
        if (f(mraidWebView, str)) {
            return;
        }
        try {
            Pair pairA = a(f54304a.decode(URLDecoder.decode(str, "UTF-8")));
            if (f(mraidWebView, (String) pairA.first, (String) pairA.second)) {
                return;
            }
            boolean z10 = f54305b;
            if (!z10 && mraidWebView == null) {
                throw new AssertionError();
            }
            Object obj = mraidWebView.getContext().getApplicationContext().getSharedPreferences((String) pairA.first, 0).getAll().get(pairA.second);
            if (obj == null) {
                b(mraidWebView);
                return;
            }
            String strValueOf = String.valueOf(obj);
            if (f(mraidWebView, strValueOf)) {
                return;
            }
            if (!z10 && str == null) {
                throw new AssertionError();
            }
            e(mraidWebView, "fireReadDefaultsSuccessEvent", str, Base64.encodeToString(strValueOf.getBytes(), 2));
        } catch (Throwable th) {
            b(mraidWebView);
            MraidLog.e("NativeStorage", th);
        }
    }

    static void d(MraidWebView mraidWebView, String str, String str2) {
        if (f(mraidWebView, str, str2)) {
            return;
        }
        try {
            String strDecode = f54304a.decode(URLDecoder.decode(str, "UTF-8"));
            byte[] bArrDecode = Base64.decode(URLDecoder.decode(str2, "UTF-8"), 2);
            Pair pairA = a(strDecode);
            if (f(mraidWebView, (String) pairA.first, (String) pairA.second)) {
                return;
            }
            if (!f54305b && mraidWebView == null) {
                throw new AssertionError();
            }
            mraidWebView.getContext().getApplicationContext().getSharedPreferences((String) pairA.first, 0).edit().putString((String) pairA.second, new String(bArrDecode)).apply();
        } catch (Throwable th) {
            b(mraidWebView);
            MraidLog.e("NativeStorage", th);
        }
    }

    private static void e(MraidWebView mraidWebView, String str, String str2, String str3) {
        if (mraidWebView != null) {
            mraidWebView.injectJs(String.format("nativeStorage.%s(\"%s\", \"%s\");", str, str2, str3));
        }
    }

    private static boolean f(MraidWebView mraidWebView, String... strArr) {
        if (mraidWebView == null || mraidWebView.isDestroyed() || mraidWebView.getContext() == null) {
            b(mraidWebView);
            return true;
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (TextUtils.isEmpty(str)) {
                    b(mraidWebView);
                    return true;
                }
            }
        }
        return false;
    }

    static void g(MraidWebView mraidWebView, String str) {
        FileInputStream fileInputStreamOpenFileInput;
        ByteArrayOutputStream byteArrayOutputStream;
        if (f(mraidWebView, str)) {
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            String strDecode = f54304a.decode(URLDecoder.decode(str, "UTF-8"));
            if (!f54305b && mraidWebView == null) {
                throw new AssertionError();
            }
            Context applicationContext = mraidWebView.getContext().getApplicationContext();
            File file = strDecode.contains("/") ? new File(strDecode) : applicationContext.getFileStreamPath(strDecode);
            if (file != null && file.exists()) {
                fileInputStreamOpenFileInput = applicationContext.openFileInput(strDecode);
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    byte[] bArr = new byte[8192];
                    if (fileInputStreamOpenFileInput != null) {
                        while (true) {
                            int i10 = fileInputStreamOpenFileInput.read(bArr);
                            if (-1 == i10) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i10);
                            }
                        }
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (byteArray.length > 0) {
                        if (!f54305b && str == null) {
                            throw new AssertionError();
                        }
                        e(mraidWebView, "fireReadFileSuccessEvent", str, Base64.encodeToString(byteArray, 2));
                    } else {
                        b(mraidWebView);
                    }
                    Utils.close(fileInputStreamOpenFileInput);
                    Utils.close(byteArrayOutputStream);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    try {
                        b(mraidWebView);
                        MraidLog.e("NativeStorage", th);
                        return;
                    } finally {
                        Utils.close(fileInputStreamOpenFileInput);
                        Utils.close(byteArrayOutputStream2);
                    }
                }
            }
            b(mraidWebView);
            Utils.close(null);
            Utils.close(null);
        } catch (Throwable th3) {
            th = th3;
            fileInputStreamOpenFileInput = null;
        }
    }

    static void h(MraidWebView mraidWebView, String str, String str2) {
        if (f(mraidWebView, str, str2)) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            String strDecode = f54304a.decode(URLDecoder.decode(str, "UTF-8"));
            byte[] bArrDecode = Base64.decode(URLDecoder.decode(str2, "UTF-8"), 2);
            if (!f(mraidWebView, strDecode, new String(bArrDecode))) {
                if (!f54305b && mraidWebView == null) {
                    throw new AssertionError();
                }
                fileOutputStream = strDecode.contains("/") ? new FileOutputStream(strDecode) : mraidWebView.getContext().getApplicationContext().openFileOutput(strDecode, 0);
                fileOutputStream.write(bArrDecode);
            }
        } catch (Throwable th) {
            try {
                b(mraidWebView);
                MraidLog.e("NativeStorage", th);
            } finally {
                Utils.flush(null);
                Utils.close(null);
            }
        }
    }
}
