package io.bidmachine.iab.bridge;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ironsource.sdk.controller.f;
import d7.a;
import io.bidmachine.iab.mraid.MraidLog;
import io.bidmachine.iab.mraid.MraidUtils;
import io.bidmachine.iab.mraid.MraidWebView;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class JsBridgeHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f56525a = new CopyOnWriteArrayList();

    private static a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (a aVar : f56525a) {
            if (aVar.isHandled(str)) {
                return aVar;
            }
        }
        return null;
    }

    public static boolean addBridge(@NonNull a aVar) {
        List list = f56525a;
        return !list.contains(aVar) && list.add(aVar);
    }

    public static void handleJsCommand(@Nullable MraidWebView mraidWebView, @NonNull String str) {
        Map<String, String> commandUrl;
        MraidLog.d("JsBridgeHandler", "handleJsCommand - %s", str);
        try {
            a aVarA = a(str);
            if (aVarA == null || (commandUrl = MraidUtils.parseCommandUrl(str, aVarA.getJsValidator())) == null) {
                return;
            }
            String str2 = commandUrl.get(f.b.f39144g);
            if (str2 == null) {
                MraidLog.w("JsBridgeHandler", "handleJsCommand not found", new Object[0]);
            } else {
                aVarA.runJsCommand(mraidWebView, str2, commandUrl);
            }
        } catch (Throwable th) {
            MraidLog.e("JsBridgeHandler", th);
        }
    }

    public static boolean isHandled(@Nullable String str) {
        return a(str) != null;
    }

    @NonNull
    public static String obtainJs() {
        StringBuilder sb2 = new StringBuilder();
        for (a aVar : f56525a) {
            sb2.append("<script type='application/javascript'>");
            sb2.append(aVar.getJs());
            sb2.append("</script>");
        }
        return sb2.toString();
    }

    public static boolean removeBridge(@NonNull a aVar) {
        List list = f56525a;
        return list.contains(aVar) && list.remove(aVar);
    }
}
