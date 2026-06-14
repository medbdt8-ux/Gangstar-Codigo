package com.moloco.sdk.acm.db;

import androidx.room.TypeConverter;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    @TypeConverter
    @NotNull
    public final String a(@NotNull c eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return eventType.name();
    }

    @TypeConverter
    @NotNull
    public final List<String> b(@NotNull String tagsString) {
        Intrinsics.checkNotNullParameter(tagsString, "tagsString");
        return tagsString.length() == 0 ? b0.emptyList() : j.split$default((CharSequence) tagsString, new String[]{","}, false, 0, 6, (Object) null);
    }

    @TypeConverter
    @NotNull
    public final c a(@NotNull String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return c.valueOf(eventType);
    }

    @TypeConverter
    @NotNull
    public final String a(@NotNull List<String> tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        return b0.joinToString$default(tags, ",", null, null, 0, null, null, 62, null);
    }
}
