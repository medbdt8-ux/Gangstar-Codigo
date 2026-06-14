package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
final class TopicOperation {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f29975d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29978c;

    private TopicOperation(String str, String str2) {
        this.f29976a = b(str2, str);
        this.f29977b = str;
        this.f29978c = str + "!" + str2;
    }

    static TopicOperation a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new TopicOperation(strArrSplit[0], strArrSplit[1]);
    }

    private static String b(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f29975d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public static TopicOperation subscribe(@NonNull String str) {
        return new TopicOperation(ExifInterface.LATITUDE_SOUTH, str);
    }

    public static TopicOperation unsubscribe(@NonNull String str) {
        return new TopicOperation("U", str);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof TopicOperation)) {
            return false;
        }
        TopicOperation topicOperation = (TopicOperation) obj;
        return this.f29976a.equals(topicOperation.f29976a) && this.f29977b.equals(topicOperation.f29977b);
    }

    public String getOperation() {
        return this.f29977b;
    }

    public String getTopic() {
        return this.f29976a;
    }

    public int hashCode() {
        return Objects.hashCode(this.f29977b, this.f29976a);
    }

    public String serialize() {
        return this.f29978c;
    }
}
