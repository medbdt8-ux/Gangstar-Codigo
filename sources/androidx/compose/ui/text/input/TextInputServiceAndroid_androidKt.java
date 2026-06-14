package androidx.compose.ui.text.input;

import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.core.view.inputmethod.EditorInfoCompat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TextInputServiceAndroid_androidKt {

    @NotNull
    private static final String DEBUG_CLASS = "TextInputServiceAndroid";

    private static final boolean hasFlag(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    public static final void update(@NotNull EditorInfo editorInfo, @NotNull ImeOptions imeOptions, @NotNull TextFieldValue textFieldValue) {
        Intrinsics.checkNotNullParameter(editorInfo, "<this>");
        Intrinsics.checkNotNullParameter(imeOptions, "imeOptions");
        Intrinsics.checkNotNullParameter(textFieldValue, "textFieldValue");
        int iM3854getImeActioneUduSuo = imeOptions.m3854getImeActioneUduSuo();
        ImeAction.Companion companion = ImeAction.Companion;
        int i10 = 6;
        if (ImeAction.m3839equalsimpl0(iM3854getImeActioneUduSuo, companion.m3843getDefaulteUduSuo())) {
            if (!imeOptions.getSingleLine()) {
                i10 = 0;
            }
        } else if (ImeAction.m3839equalsimpl0(iM3854getImeActioneUduSuo, companion.m3847getNoneeUduSuo())) {
            i10 = 1;
        } else if (ImeAction.m3839equalsimpl0(iM3854getImeActioneUduSuo, companion.m3845getGoeUduSuo())) {
            i10 = 2;
        } else if (ImeAction.m3839equalsimpl0(iM3854getImeActioneUduSuo, companion.m3846getNexteUduSuo())) {
            i10 = 5;
        } else if (ImeAction.m3839equalsimpl0(iM3854getImeActioneUduSuo, companion.m3848getPreviouseUduSuo())) {
            i10 = 7;
        } else if (ImeAction.m3839equalsimpl0(iM3854getImeActioneUduSuo, companion.m3849getSearcheUduSuo())) {
            i10 = 3;
        } else if (ImeAction.m3839equalsimpl0(iM3854getImeActioneUduSuo, companion.m3850getSendeUduSuo())) {
            i10 = 4;
        } else if (!ImeAction.m3839equalsimpl0(iM3854getImeActioneUduSuo, companion.m3844getDoneeUduSuo())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i10;
        int iM3855getKeyboardTypePjHm6EE = imeOptions.m3855getKeyboardTypePjHm6EE();
        KeyboardType.Companion companion2 = KeyboardType.Companion;
        if (KeyboardType.m3872equalsimpl0(iM3855getKeyboardTypePjHm6EE, companion2.m3883getTextPjHm6EE())) {
            editorInfo.inputType = 1;
        } else if (KeyboardType.m3872equalsimpl0(iM3855getKeyboardTypePjHm6EE, companion2.m3876getAsciiPjHm6EE())) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (KeyboardType.m3872equalsimpl0(iM3855getKeyboardTypePjHm6EE, companion2.m3879getNumberPjHm6EE())) {
            editorInfo.inputType = 2;
        } else if (KeyboardType.m3872equalsimpl0(iM3855getKeyboardTypePjHm6EE, companion2.m3882getPhonePjHm6EE())) {
            editorInfo.inputType = 3;
        } else if (KeyboardType.m3872equalsimpl0(iM3855getKeyboardTypePjHm6EE, companion2.m3884getUriPjHm6EE())) {
            editorInfo.inputType = 17;
        } else if (KeyboardType.m3872equalsimpl0(iM3855getKeyboardTypePjHm6EE, companion2.m3878getEmailPjHm6EE())) {
            editorInfo.inputType = 33;
        } else if (KeyboardType.m3872equalsimpl0(iM3855getKeyboardTypePjHm6EE, companion2.m3881getPasswordPjHm6EE())) {
            editorInfo.inputType = 129;
        } else if (KeyboardType.m3872equalsimpl0(iM3855getKeyboardTypePjHm6EE, companion2.m3880getNumberPasswordPjHm6EE())) {
            editorInfo.inputType = 18;
        } else {
            if (!KeyboardType.m3872equalsimpl0(iM3855getKeyboardTypePjHm6EE, companion2.m3877getDecimalPjHm6EE())) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            editorInfo.inputType = 8194;
        }
        if (!imeOptions.getSingleLine() && hasFlag(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (ImeAction.m3839equalsimpl0(imeOptions.m3854getImeActioneUduSuo(), companion.m3843getDefaulteUduSuo())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (hasFlag(editorInfo.inputType, 1)) {
            int iM3853getCapitalizationIUNYP9k = imeOptions.m3853getCapitalizationIUNYP9k();
            KeyboardCapitalization.Companion companion3 = KeyboardCapitalization.Companion;
            if (KeyboardCapitalization.m3861equalsimpl0(iM3853getCapitalizationIUNYP9k, companion3.m3865getCharactersIUNYP9k())) {
                editorInfo.inputType |= 4096;
            } else if (KeyboardCapitalization.m3861equalsimpl0(iM3853getCapitalizationIUNYP9k, companion3.m3868getWordsIUNYP9k())) {
                editorInfo.inputType |= 8192;
            } else if (KeyboardCapitalization.m3861equalsimpl0(iM3853getCapitalizationIUNYP9k, companion3.m3867getSentencesIUNYP9k())) {
                editorInfo.inputType |= 16384;
            }
            if (imeOptions.getAutoCorrect()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = TextRange.m3713getStartimpl(textFieldValue.m3890getSelectiond9O1mEE());
        editorInfo.initialSelEnd = TextRange.m3708getEndimpl(textFieldValue.m3890getSelectiond9O1mEE());
        EditorInfoCompat.setInitialSurroundingText(editorInfo, textFieldValue.getText());
        editorInfo.imeOptions |= 33554432;
    }
}
