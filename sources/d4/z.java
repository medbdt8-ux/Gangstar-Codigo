package d4;

/* JADX INFO: loaded from: classes7.dex */
public interface z {
    void onUiConfigChange(String str);

    void onUserAuthenticationFailure();

    void onWebchatClosed();

    void onWebchatError(String str);

    void onWebchatLoaded();

    void requestConversationMetadata(String str);

    void setHelpcenterData();

    void webchatJsFileLoaded();
}
