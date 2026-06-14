package v9;

import io.bidmachine.rendering.model.EventTaskParams;
import io.bidmachine.rendering.model.EventType;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EventType f82964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f82965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f82966c;

    public o(@NotNull EventType eventType, @NotNull String source, @NotNull List<EventTaskParams> eventTaskParamsList) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(eventTaskParamsList, "eventTaskParamsList");
        this.f82964a = eventType;
        this.f82965b = eventTaskParamsList;
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = source.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        this.f82966c = lowerCase;
    }

    @NotNull
    public final List<EventTaskParams> getEventTaskParamsList() {
        return this.f82965b;
    }

    @NotNull
    public final EventType getEventType() {
        return this.f82964a;
    }

    @NotNull
    public final String getSource() {
        return this.f82966c;
    }

    public /* synthetic */ o(EventType eventType, String str, List list, int i10, kotlin.jvm.internal.l lVar) {
        this(eventType, str, (i10 & 4) != 0 ? new ArrayList() : list);
    }
}
