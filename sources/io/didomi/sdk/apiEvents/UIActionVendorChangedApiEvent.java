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
public final class UIActionVendorChangedApiEvent implements i {

    @Nullable
    private final UIActionApiEventParameters parameters;
    private final float rate;

    @NotNull
    private final Source source;

    @NotNull
    private final String timestamp;

    @NotNull
    private final String type;

    @NotNull
    private final User user;

    public UIActionVendorChangedApiEvent(@NotNull String type, @NotNull String timestamp, float f10, @NotNull User user, @NotNull Source source, @Nullable UIActionApiEventParameters uIActionApiEventParameters) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        this.type = type;
        this.timestamp = timestamp;
        this.rate = f10;
        this.user = user;
        this.source = source;
        this.parameters = uIActionApiEventParameters;
    }

    public static /* synthetic */ UIActionVendorChangedApiEvent copy$default(UIActionVendorChangedApiEvent uIActionVendorChangedApiEvent, String str, String str2, float f10, User user, Source source, UIActionApiEventParameters uIActionApiEventParameters, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = uIActionVendorChangedApiEvent.type;
        }
        if ((i10 & 2) != 0) {
            str2 = uIActionVendorChangedApiEvent.timestamp;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            f10 = uIActionVendorChangedApiEvent.rate;
        }
        float f11 = f10;
        if ((i10 & 8) != 0) {
            user = uIActionVendorChangedApiEvent.user;
        }
        User user2 = user;
        if ((i10 & 16) != 0) {
            source = uIActionVendorChangedApiEvent.source;
        }
        Source source2 = source;
        if ((i10 & 32) != 0) {
            uIActionApiEventParameters = uIActionVendorChangedApiEvent.parameters;
        }
        return uIActionVendorChangedApiEvent.copy(str, str3, f11, user2, source2, uIActionApiEventParameters);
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
    public final UIActionApiEventParameters component6() {
        return this.parameters;
    }

    @NotNull
    public final UIActionVendorChangedApiEvent copy(@NotNull String type, @NotNull String timestamp, float f10, @NotNull User user, @NotNull Source source, @Nullable UIActionApiEventParameters uIActionApiEventParameters) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        return new UIActionVendorChangedApiEvent(type, timestamp, f10, user, source, uIActionApiEventParameters);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UIActionVendorChangedApiEvent)) {
            return false;
        }
        UIActionVendorChangedApiEvent uIActionVendorChangedApiEvent = (UIActionVendorChangedApiEvent) obj;
        return Intrinsics.areEqual(this.type, uIActionVendorChangedApiEvent.type) && Intrinsics.areEqual(this.timestamp, uIActionVendorChangedApiEvent.timestamp) && Float.compare(this.rate, uIActionVendorChangedApiEvent.rate) == 0 && Intrinsics.areEqual(this.user, uIActionVendorChangedApiEvent.user) && Intrinsics.areEqual(this.source, uIActionVendorChangedApiEvent.source) && Intrinsics.areEqual(this.parameters, uIActionVendorChangedApiEvent.parameters);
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
        UIActionApiEventParameters uIActionApiEventParameters = this.parameters;
        return iHashCode + (uIActionApiEventParameters == null ? 0 : uIActionApiEventParameters.hashCode());
    }

    @NotNull
    public String toString() {
        return "UIActionVendorChangedApiEvent(type=" + this.type + ", timestamp=" + this.timestamp + ", rate=" + this.rate + ", user=" + this.user + ", source=" + this.source + ", parameters=" + this.parameters + ")";
    }

    @Nullable
    /* JADX INFO: renamed from: getParameters, reason: merged with bridge method [inline-methods] */
    public UIActionApiEventParameters m8058getParameters() {
        return this.parameters;
    }

    public /* synthetic */ UIActionVendorChangedApiEvent(String str, String str2, float f10, User user, Source source, UIActionApiEventParameters uIActionApiEventParameters, int i10, l lVar) {
        this((i10 & 1) != 0 ? "ui.action" : str, (i10 & 2) != 0 ? String.valueOf(d2.f65521a.b()) : str2, (i10 & 4) != 0 ? 1.0f : f10, user, source, (i10 & 32) != 0 ? new UIActionApiEventParameters("preferences.vendorchanged") : uIActionApiEventParameters);
    }
}
