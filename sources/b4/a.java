package b4;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.helpshift.AndroidOSUtil;
import com.helpshift.log.HSLogger;
import com.helpshift.log.WebviewConsoleLogger;
import com.helpshift.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class a extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f4894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ValueCallback f4895c;

    public a(String str, d dVar) {
        this.f4893a = str;
        this.f4894b = dVar;
    }

    private String a(int i10, String str) {
        if (i10 != 2) {
            return i10 != 7 ? "" : str;
        }
        return "tel:" + str;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        WebviewConsoleLogger.log(consoleMessage.messageLevel(), this.f4893a, consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        if (!z11) {
            return false;
        }
        WebView.HitTestResult hitTestResult = webView.getHitTestResult();
        String strA = a(hitTestResult.getType(), hitTestResult.getExtra());
        if (Utils.isNotEmpty(strA)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(strA));
            this.f4894b.sendIntentToSystemApp(intent);
            return true;
        }
        WebView webView2 = new WebView(webView.getContext());
        this.f4894b.addWebviewToCurrentUI(webView2);
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        if (AndroidOSUtil.currentOSAPILevel() < 21) {
            this.f4895c.onReceiveValue(null);
            return false;
        }
        if (this.f4895c != null) {
            HSLogger.d(this.f4893a, "filePathCallback is not null, returning false.");
            this.f4895c.onReceiveValue(null);
            this.f4895c = null;
            return false;
        }
        this.f4895c = valueCallback;
        this.f4894b.setAttachmentFilePathCallback(valueCallback);
        try {
            Intent intentCreateIntent = fileChooserParams.createIntent();
            intentCreateIntent.setType("*/*");
            String[] acceptTypes = fileChooserParams.getAcceptTypes();
            if (acceptTypes.length != 0) {
                intentCreateIntent.putExtra("android.intent.extra.MIME_TYPES", acceptTypes);
            }
            intentCreateIntent.setAction("android.intent.action.OPEN_DOCUMENT");
            intentCreateIntent.addCategory("android.intent.category.OPENABLE");
            HSLogger.d(this.f4893a, "Starting open file chooser request.");
            this.f4894b.openFileChooser(intentCreateIntent, 1001);
            HSLogger.d(this.f4893a, "onShowFileChooser success, returning true");
            return true;
        } catch (ActivityNotFoundException e10) {
            HSLogger.e(this.f4893a, "ActivityNotFoundException error in opening the attachment file chooser.", e10);
            this.f4895c = null;
            return true;
        } catch (Exception e11) {
            HSLogger.e(this.f4893a, "error in opening the attachment in browser window, returning false", e11);
            this.f4895c = null;
            return false;
        }
    }

    public void setFilePathCallback(ValueCallback<Uri[]> valueCallback) {
        this.f4895c = valueCallback;
    }
}
