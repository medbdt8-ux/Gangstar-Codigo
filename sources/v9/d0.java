package v9;

import io.bidmachine.rendering.model.SideType;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SideType f82906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f82907b;

    public d0(@NotNull SideType targetSideType, @NotNull String targetName) {
        Intrinsics.checkNotNullParameter(targetSideType, "targetSideType");
        Intrinsics.checkNotNullParameter(targetName, "targetName");
        this.f82906a = targetSideType;
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = targetName.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        this.f82907b = lowerCase;
    }

    @NotNull
    public final String getTargetName() {
        return this.f82907b;
    }

    @NotNull
    public final SideType getTargetSideType() {
        return this.f82906a;
    }
}
