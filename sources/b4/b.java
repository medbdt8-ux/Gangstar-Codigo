package b4;

import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    void addWebviewToCurrentUI(WebView webView);

    void openFileChooser(Intent intent, int i10);

    void sendIntentToSystemApp(Intent intent);

    void setAttachmentFilePathCallback(ValueCallback<Uri[]> valueCallback);
}
