package androidx.compose.ui.platform;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.ExperimentalComposeUiApi;

/* JADX INFO: loaded from: classes.dex */
@Stable
@ExperimentalComposeUiApi
public interface SoftwareKeyboardController {
    void hide();

    default void hideSoftwareKeyboard() {
        hide();
    }

    void show();

    default void showSoftwareKeyboard() {
        show();
    }
}
