package b4;

import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import e4.e;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f4898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f4899b;

    public d(b bVar, e eVar) {
        this.f4898a = new WeakReference(bVar);
        this.f4899b = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(WebView webView) {
        b bVar = (b) this.f4898a.get();
        if (bVar != null) {
            bVar.addWebviewToCurrentUI(webView);
        }
    }

    public void addWebviewToCurrentUI(final WebView webView) {
        this.f4899b.runOnUIThread(new Runnable() { // from class: b4.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f4896a.b(webView);
            }
        });
    }

    public void openFileChooser(Intent intent, int i10) {
        b bVar = (b) this.f4898a.get();
        if (bVar != null) {
            bVar.openFileChooser(intent, i10);
        }
    }

    public void sendIntentToSystemApp(Intent intent) {
        b bVar = (b) this.f4898a.get();
        if (bVar != null) {
            bVar.sendIntentToSystemApp(intent);
        }
    }

    public void setAttachmentFilePathCallback(ValueCallback<Uri[]> valueCallback) {
        b bVar = (b) this.f4898a.get();
        if (bVar != null) {
            bVar.setAttachmentFilePathCallback(valueCallback);
        }
    }
}
