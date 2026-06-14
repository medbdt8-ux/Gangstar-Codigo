package d7;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.iab.mraid.g;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface a {
    @NonNull
    String getJs();

    @NonNull
    g getJsValidator();

    boolean isHandled(@NonNull String str);

    void runJsCommand(@Nullable MraidWebView mraidWebView, @NonNull String str, @NonNull Map<String, String> map);
}
