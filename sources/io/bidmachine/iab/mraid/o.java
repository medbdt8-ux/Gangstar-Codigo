package io.bidmachine.iab.mraid;

import android.annotation.SuppressLint;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class o extends WebChromeClient {
    private final boolean a(JsResult jsResult) {
        jsResult.confirm();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    @SuppressLint({"DefaultLocale"})
    public boolean onConsoleMessage(@Nullable ConsoleMessage consoleMessage) {
        String str;
        if (consoleMessage == null || consoleMessage.message() == null) {
            return false;
        }
        if (MraidLog.canSendDLog()) {
            String strMessage = consoleMessage.message();
            Intrinsics.checkNotNullExpressionValue(strMessage, "consoleMessage.message()");
            if (!kotlin.text.j.contains$default((CharSequence) strMessage, (CharSequence) "Uncaught ReferenceError", false, 2, (Object) null)) {
                String strSourceId = consoleMessage.sourceId();
                kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
                String strMessage2 = consoleMessage.message();
                if (strSourceId == null || strSourceId.length() == 0) {
                    str = "";
                } else {
                    str = " at " + strSourceId;
                }
                String str2 = String.format("%s%s:%d", Arrays.copyOf(new Object[]{strMessage2, str, Integer.valueOf(consoleMessage.lineNumber())}, 3));
                Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                MraidLog.d("JS console", str2, new Object[0]);
            }
        }
        if (!MraidLog.canSendELog()) {
            return true;
        }
        String strMessage3 = consoleMessage.message();
        Intrinsics.checkNotNullExpressionValue(strMessage3, "consoleMessage.message()");
        if (!kotlin.text.j.contains$default((CharSequence) strMessage3, (CharSequence) "AppodealAlert", false, 2, (Object) null)) {
            return true;
        }
        String strMessage4 = consoleMessage.message();
        Intrinsics.checkNotNullExpressionValue(strMessage4, "consoleMessage.message()");
        MraidLog.e("Appodeal", kotlin.text.j.replace$default(strMessage4, "AppodealAlert:", "", false, 4, (Object) null), new Object[0]);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(@Nullable WebView webView, @Nullable String str, @Nullable String str2, @NotNull JsResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        MraidLog.d("JS alert", str2, new Object[0]);
        return a(result);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(@Nullable WebView webView, @Nullable String str, @Nullable String str2, @NotNull JsResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        MraidLog.d("JS confirm", str2, new Object[0]);
        return a(result);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(@Nullable WebView webView, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull JsPromptResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        MraidLog.d("JS prompt", str2, new Object[0]);
        return a(result);
    }
}
