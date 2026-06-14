package androidx.compose.foundation;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.Key_androidKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class Clickable_androidKt {
    private static final long TapIndicationDelay = ViewConfiguration.getTapTimeout();

    public static final long getTapIndicationDelay() {
        return TapIndicationDelay;
    }

    /* JADX INFO: renamed from: isClick-ZmokQxo, reason: not valid java name */
    public static final boolean m236isClickZmokQxo(@NotNull KeyEvent isClick) {
        int iM3078getNativeKeyCodeYVgTNJs;
        Intrinsics.checkNotNullParameter(isClick, "$this$isClick");
        return KeyEventType.m3061equalsimpl0(KeyEvent_androidKt.m3069getTypeZmokQxo(isClick), KeyEventType.Companion.m3066getKeyUpCS__XNY()) && ((iM3078getNativeKeyCodeYVgTNJs = Key_androidKt.m3078getNativeKeyCodeYVgTNJs(KeyEvent_androidKt.m3068getKeyZmokQxo(isClick))) == 23 || iM3078getNativeKeyCodeYVgTNJs == 66 || iM3078getNativeKeyCodeYVgTNJs == 160);
    }

    @Composable
    @NotNull
    public static final oc.a isComposeRootInScrollableContainer(@Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(-1990508712);
        final View view = (View) composer.consume(AndroidCompositionLocals_androidKt.getLocalView());
        oc.a aVar = new oc.a() { // from class: androidx.compose.foundation.Clickable_androidKt.isComposeRootInScrollableContainer.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(Clickable_androidKt.isInScrollableViewGroup(view));
            }
        };
        composer.endReplaceableGroup();
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isInScrollableViewGroup(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }
}
