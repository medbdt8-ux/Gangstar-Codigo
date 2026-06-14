package io.bidmachine.rendering.model;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class PrivacySheetParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f64652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f64653c;

    public static final class Action {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ActionType f64654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f64655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f64656c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Bitmap f64657d;

        public Action(@NotNull ActionType type, @NotNull String title, @NotNull String data) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(data, "data");
            this.f64654a = type;
            this.f64655b = title;
            this.f64656c = data;
        }

        public static /* synthetic */ Action copy$default(Action action, ActionType actionType, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                actionType = action.f64654a;
            }
            if ((i10 & 2) != 0) {
                str = action.f64655b;
            }
            if ((i10 & 4) != 0) {
                str2 = action.f64656c;
            }
            return action.copy(actionType, str, str2);
        }

        @NotNull
        public final ActionType component1() {
            return this.f64654a;
        }

        @NotNull
        public final String component2() {
            return this.f64655b;
        }

        @NotNull
        public final String component3() {
            return this.f64656c;
        }

        @NotNull
        public final Action copy(@NotNull ActionType type, @NotNull String title, @NotNull String data) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(data, "data");
            return new Action(type, title, data);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Action)) {
                return false;
            }
            Action action = (Action) obj;
            return this.f64654a == action.f64654a && Intrinsics.areEqual(this.f64655b, action.f64655b) && Intrinsics.areEqual(this.f64656c, action.f64656c);
        }

        @NotNull
        public final String getData() {
            return this.f64656c;
        }

        @Nullable
        public final Bitmap getIcon() {
            return this.f64657d;
        }

        @NotNull
        public final String getTitle() {
            return this.f64655b;
        }

        @NotNull
        public final ActionType getType() {
            return this.f64654a;
        }

        public int hashCode() {
            return (((this.f64654a.hashCode() * 31) + this.f64655b.hashCode()) * 31) + this.f64656c.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(type=" + this.f64654a + ", title=" + this.f64655b + ", data=" + this.f64656c + ')';
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Action(@NotNull ActionType type, @NotNull String title, @NotNull String data, @Nullable Bitmap bitmap) {
            this(type, title, data);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(data, "data");
            this.f64657d = bitmap;
        }

        public /* synthetic */ Action(ActionType actionType, String str, String str2, Bitmap bitmap, int i10, l lVar) {
            this(actionType, str, str2, (i10 & 8) != 0 ? null : bitmap);
        }
    }

    public enum ActionType {
        REDIRECT,
        COPY_TO_CLIPBOARD
    }

    public PrivacySheetParams(@NotNull String title, @NotNull String subtitle, @NotNull List<Action> actions) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.f64651a = title;
        this.f64652b = subtitle;
        this.f64653c = actions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrivacySheetParams copy$default(PrivacySheetParams privacySheetParams, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = privacySheetParams.f64651a;
        }
        if ((i10 & 2) != 0) {
            str2 = privacySheetParams.f64652b;
        }
        if ((i10 & 4) != 0) {
            list = privacySheetParams.f64653c;
        }
        return privacySheetParams.copy(str, str2, list);
    }

    @NotNull
    public final String component1() {
        return this.f64651a;
    }

    @NotNull
    public final String component2() {
        return this.f64652b;
    }

    @NotNull
    public final List<Action> component3() {
        return this.f64653c;
    }

    @NotNull
    public final PrivacySheetParams copy(@NotNull String title, @NotNull String subtitle, @NotNull List<Action> actions) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(actions, "actions");
        return new PrivacySheetParams(title, subtitle, actions);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacySheetParams)) {
            return false;
        }
        PrivacySheetParams privacySheetParams = (PrivacySheetParams) obj;
        return Intrinsics.areEqual(this.f64651a, privacySheetParams.f64651a) && Intrinsics.areEqual(this.f64652b, privacySheetParams.f64652b) && Intrinsics.areEqual(this.f64653c, privacySheetParams.f64653c);
    }

    @NotNull
    public final List<Action> getActions() {
        return this.f64653c;
    }

    @NotNull
    public final String getSubtitle() {
        return this.f64652b;
    }

    @NotNull
    public final String getTitle() {
        return this.f64651a;
    }

    public int hashCode() {
        return (((this.f64651a.hashCode() * 31) + this.f64652b.hashCode()) * 31) + this.f64653c.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrivacySheetParams(title=" + this.f64651a + ", subtitle=" + this.f64652b + ", actions=" + this.f64653c + ')';
    }
}
