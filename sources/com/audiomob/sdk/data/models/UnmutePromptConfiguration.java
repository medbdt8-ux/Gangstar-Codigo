package com.audiomob.sdk.data.models;

import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class UnmutePromptConfiguration {

    @NotNull
    private final TextView promptText;

    @NotNull
    private final View raiseVolumeButton;

    @NotNull
    private final View stopAdButton;

    @NotNull
    private final View unmutePrompt;

    public UnmutePromptConfiguration(@NotNull View unmutePrompt, @NotNull TextView promptText, @NotNull View raiseVolumeButton, @NotNull View stopAdButton) {
        Intrinsics.checkNotNullParameter(unmutePrompt, "unmutePrompt");
        Intrinsics.checkNotNullParameter(promptText, "promptText");
        Intrinsics.checkNotNullParameter(raiseVolumeButton, "raiseVolumeButton");
        Intrinsics.checkNotNullParameter(stopAdButton, "stopAdButton");
        this.unmutePrompt = unmutePrompt;
        this.promptText = promptText;
        this.raiseVolumeButton = raiseVolumeButton;
        this.stopAdButton = stopAdButton;
    }

    public static /* synthetic */ UnmutePromptConfiguration copy$default(UnmutePromptConfiguration unmutePromptConfiguration, View view, TextView textView, View view2, View view3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            view = unmutePromptConfiguration.unmutePrompt;
        }
        if ((i10 & 2) != 0) {
            textView = unmutePromptConfiguration.promptText;
        }
        if ((i10 & 4) != 0) {
            view2 = unmutePromptConfiguration.raiseVolumeButton;
        }
        if ((i10 & 8) != 0) {
            view3 = unmutePromptConfiguration.stopAdButton;
        }
        return unmutePromptConfiguration.copy(view, textView, view2, view3);
    }

    @NotNull
    public final View component1() {
        return this.unmutePrompt;
    }

    @NotNull
    public final TextView component2() {
        return this.promptText;
    }

    @NotNull
    public final View component3() {
        return this.raiseVolumeButton;
    }

    @NotNull
    public final View component4() {
        return this.stopAdButton;
    }

    @NotNull
    public final UnmutePromptConfiguration copy(@NotNull View unmutePrompt, @NotNull TextView promptText, @NotNull View raiseVolumeButton, @NotNull View stopAdButton) {
        Intrinsics.checkNotNullParameter(unmutePrompt, "unmutePrompt");
        Intrinsics.checkNotNullParameter(promptText, "promptText");
        Intrinsics.checkNotNullParameter(raiseVolumeButton, "raiseVolumeButton");
        Intrinsics.checkNotNullParameter(stopAdButton, "stopAdButton");
        return new UnmutePromptConfiguration(unmutePrompt, promptText, raiseVolumeButton, stopAdButton);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnmutePromptConfiguration)) {
            return false;
        }
        UnmutePromptConfiguration unmutePromptConfiguration = (UnmutePromptConfiguration) obj;
        return Intrinsics.areEqual(this.unmutePrompt, unmutePromptConfiguration.unmutePrompt) && Intrinsics.areEqual(this.promptText, unmutePromptConfiguration.promptText) && Intrinsics.areEqual(this.raiseVolumeButton, unmutePromptConfiguration.raiseVolumeButton) && Intrinsics.areEqual(this.stopAdButton, unmutePromptConfiguration.stopAdButton);
    }

    @NotNull
    public final TextView getPromptText() {
        return this.promptText;
    }

    @NotNull
    public final View getRaiseVolumeButton() {
        return this.raiseVolumeButton;
    }

    @NotNull
    public final View getStopAdButton() {
        return this.stopAdButton;
    }

    @NotNull
    public final View getUnmutePrompt() {
        return this.unmutePrompt;
    }

    public int hashCode() {
        return (((((this.unmutePrompt.hashCode() * 31) + this.promptText.hashCode()) * 31) + this.raiseVolumeButton.hashCode()) * 31) + this.stopAdButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "UnmutePromptConfiguration(unmutePrompt=" + this.unmutePrompt + ", promptText=" + this.promptText + ", raiseVolumeButton=" + this.raiseVolumeButton + ", stopAdButton=" + this.stopAdButton + ')';
    }
}
