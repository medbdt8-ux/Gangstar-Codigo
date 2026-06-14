package io.didomi.sdk.apiEvents;

import androidx.annotation.Keep;
import io.didomi.sdk.d2;
import io.didomi.sdk.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class UIActionPurposeCategoryChangedApiEvent implements i {

    @Nullable
    private final PurposeChangedApiEventParameters parameters;
    private final float rate;

    @NotNull
    private final Source source;

    @NotNull
    private final String timestamp;

    @NotNull
    private final String type;

    @NotNull
    private final User user;

    public UIActionPurposeCategoryChangedApiEvent(@NotNull String type, @NotNull String timestamp, float f10, @NotNull User user, @NotNull Source source, @Nullable PurposeChangedApiEventParameters purposeChangedApiEventParameters) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        this.type = type;
        this.timestamp = timestamp;
        this.rate = f10;
        this.user = user;
        this.source = source;
        this.parameters = purposeChangedApiEventParameters;
    }

    public static /* synthetic */ UIActionPurposeCategoryChangedApiEvent copy$default(UIActionPurposeCategoryChangedApiEvent uIActionPurposeCategoryChangedApiEvent, String str, String str2, float f10, User user, Source source, PurposeChangedApiEventParameters purposeChangedApiEventParameters, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = uIActionPurposeCategoryChangedApiEvent.type;
        }
        if ((i10 & 2) != 0) {
            str2 = uIActionPurposeCategoryChangedApiEvent.timestamp;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            f10 = uIActionPurposeCategoryChangedApiEvent.rate;
        }
        float f11 = f10;
        if ((i10 & 8) != 0) {
            user = uIActionPurposeCategoryChangedApiEvent.user;
        }
        User user2 = user;
        if ((i10 & 16) != 0) {
            source = uIActionPurposeCategoryChangedApiEvent.source;
        }
        Source source2 = source;
        if ((i10 & 32) != 0) {
            purposeChangedApiEventParameters = uIActionPurposeCategoryChangedApiEvent.parameters;
        }
        return uIActionPurposeCategoryChangedApiEvent.copy(str, str3, f11, user2, source2, purposeChangedApiEventParameters);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.timestamp;
    }

    public final float component3() {
        return this.rate;
    }

    @NotNull
    public final User component4() {
        return this.user;
    }

    @NotNull
    public final Source component5() {
        return this.source;
    }

    @Nullable
    public final PurposeChangedApiEventParameters component6() {
        return this.parameters;
    }

    @NotNull
    public final UIActionPurposeCategoryChangedApiEvent copy(@NotNull String type, @NotNull String timestamp, float f10, @NotNull User user, @NotNull Source source, @Nullable PurposeChangedApiEventParameters purposeChangedApiEventParameters) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        return new UIActionPurposeCategoryChangedApiEvent(type, timestamp, f10, user, source, purposeChangedApiEventParameters);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UIActionPurposeCategoryChangedApiEvent)) {
            return false;
        }
        UIActionPurposeCategoryChangedApiEvent uIActionPurposeCategoryChangedApiEvent = (UIActionPurposeCategoryChangedApiEvent) obj;
        return Intrinsics.areEqual(this.type, uIActionPurposeCategoryChangedApiEvent.type) && Intrinsics.areEqual(this.timestamp, uIActionPurposeCategoryChangedApiEvent.timestamp) && Float.compare(this.rate, uIActionPurposeCategoryChangedApiEvent.rate) == 0 && Intrinsics.areEqual(this.user, uIActionPurposeCategoryChangedApiEvent.user) && Intrinsics.areEqual(this.source, uIActionPurposeCategoryChangedApiEvent.source) && Intrinsics.areEqual(this.parameters, uIActionPurposeCategoryChangedApiEvent.parameters);
    }

    @Override // io.didomi.sdk.i
    public float getRate() {
        return this.rate;
    }

    @NotNull
    public Source getSource() {
        return this.source;
    }

    @NotNull
    public String getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public String getType() {
        return this.type;
    }

    @Override // io.didomi.sdk.i
    @NotNull
    public User getUser() {
        return this.user;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.type.hashCode() * 31) + this.timestamp.hashCode()) * 31) + Float.hashCode(this.rate)) * 31) + this.user.hashCode()) * 31) + this.source.hashCode()) * 31;
        PurposeChangedApiEventParameters purposeChangedApiEventParameters = this.parameters;
        return iHashCode + (purposeChangedApiEventParameters == null ? 0 : purposeChangedApiEventParameters.hashCode());
    }

    @NotNull
    public String toString() {
        return "UIActionPurposeCategoryChangedApiEvent(type=" + this.type + ", timestamp=" + this.timestamp + ", rate=" + this.rate + ", user=" + this.user + ", source=" + this.source + ", parameters=" + this.parameters + ")";
    }

    @Nullable
    /* JADX INFO: renamed from: getParameters, reason: merged with bridge method [inline-methods] */
    public PurposeChangedApiEventParameters m8054getParameters() {
        return this.parameters;
    }

    public /* synthetic */ UIActionPurposeCategoryChangedApiEvent(String str, String str2, float f10, User user, Source source, PurposeChangedApiEventParameters purposeChangedApiEventParameters, int i10, l lVar) {
        this((i10 & 1) != 0 ? "ui.action" : str, (i10 & 2) != 0 ? String.valueOf(d2.f65521a.b()) : str2, (i10 & 4) != 0 ? 1.0f : f10, user, source, (i10 & 32) != 0 ? new PurposeChangedApiEventParameters("preferences.purposechanged", Boolean.TRUE) : purposeChangedApiEventParameters);
    }
}
