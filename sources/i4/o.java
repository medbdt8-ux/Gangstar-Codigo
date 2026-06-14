package i4;

import android.webkit.JavascriptInterface;
import com.helpshift.log.HSLogger;

/* JADX INFO: loaded from: classes7.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f55274a;

    public o(l lVar) {
        this.f55274a = lVar;
    }

    @JavascriptInterface
    public void closeHelpcenter() {
        HSLogger.d("HelpcnterToNatve", "Received event to close Helpcenter");
        this.f55274a.closeHelpcenter();
    }

    @JavascriptInterface
    public void getWebchatData() {
        HSLogger.d("HelpcnterToNatve", "Received event to getWCLocalStorageData from HC WebView.");
        this.f55274a.getWebchatData();
    }

    @JavascriptInterface
    public void hcActionSync(String str) {
        HSLogger.d("HelpcnterToNatve", "Received event to ActionSync from HC WebView.");
        this.f55274a.hcActionSync(str);
    }

    @JavascriptInterface
    public void helpcenterLoaded(String str) {
        HSLogger.d("HelpcnterToNatve", "Received event helpcenter loaded");
        this.f55274a.onHelpcenterLoaded(str);
    }

    @JavascriptInterface
    public void onHelpcenterError() {
        HSLogger.d("HelpcnterToNatve", "Received event helpcenter error");
        this.f55274a.onHelpcenterError();
    }

    @JavascriptInterface
    public void openWebchat() {
        HSLogger.d("HelpcnterToNatve", "Received event to open Webchat");
        this.f55274a.openWebchat();
    }

    @JavascriptInterface
    public void removeAdditionalInfo(String str) {
        HSLogger.d("HelpcnterToNatve", "Received event to remove additional Helpcenter data from HC WebView.");
        this.f55274a.onRemoveAdditionalHelpcenterData(str);
    }

    @JavascriptInterface
    public void setAdditionalInfo(String str) {
        HSLogger.d("HelpcnterToNatve", "Received event to set additional Helpcenter data from HC WebView.");
        this.f55274a.onSetAdditionalHelpcenterData(str);
    }
}
