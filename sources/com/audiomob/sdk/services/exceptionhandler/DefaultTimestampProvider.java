package com.audiomob.sdk.services.exceptionhandler;

import android.os.Build;
import j$.time.ZonedDateTime;
import j$.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultTimestampProvider implements TimestampProvider {
    @Override // com.audiomob.sdk.services.exceptionhandler.TimestampProvider
    @NotNull
    public String getIsoFormattedTimestamp() {
        if (Build.VERSION.SDK_INT >= 26) {
            String str = ZonedDateTime.now().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
            Intrinsics.checkNotNull(str);
            return str;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str2 = simpleDateFormat.format(new Date());
        Intrinsics.checkNotNull(str2);
        return str2;
    }
}
