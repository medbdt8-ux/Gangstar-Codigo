package com.google.firebase.messaging;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.messaging.Constants;
import com.tapjoy.TapjoyCacheKt;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "RemoteMessageCreator")
@SafeParcelable.Reserved({1})
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new RemoteMessageCreator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f29921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f29922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Notification f29923c;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f29924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f29925b;

        public Builder(@NonNull String str) {
            Bundle bundle = new Bundle();
            this.f29924a = bundle;
            this.f29925b = new ArrayMap();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("google.to", str);
                return;
            }
            throw new IllegalArgumentException("Invalid to: " + str);
        }

        @NonNull
        public Builder addData(@NonNull String str, @Nullable String str2) {
            this.f29925b.put(str, str2);
            return this;
        }

        @NonNull
        public RemoteMessage build() {
            Bundle bundle = new Bundle();
            for (Map.Entry entry : this.f29925b.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
            bundle.putAll(this.f29924a);
            this.f29924a.remove(TypedValues.TransitionType.S_FROM);
            return new RemoteMessage(bundle);
        }

        @NonNull
        public Builder clearData() {
            this.f29925b.clear();
            return this;
        }

        @Nullable
        public String getCollapseKey() {
            return this.f29924a.getString("collapse_key");
        }

        @NonNull
        public Map<String, String> getData() {
            return this.f29925b;
        }

        @NonNull
        public String getMessageId() {
            return this.f29924a.getString("google.message_id", "");
        }

        @Nullable
        public String getMessageType() {
            return this.f29924a.getString("message_type");
        }

        @IntRange(from = 0, to = TapjoyCacheKt.DEFAULT_TIME_TO_LIVE)
        public int getTtl() {
            return Integer.parseInt(this.f29924a.getString("google.ttl", "0"));
        }

        @NonNull
        public Builder setCollapseKey(@Nullable String str) {
            this.f29924a.putString("collapse_key", str);
            return this;
        }

        @NonNull
        public Builder setData(@NonNull Map<String, String> map) {
            this.f29925b.clear();
            this.f29925b.putAll(map);
            return this;
        }

        @NonNull
        public Builder setMessageId(@NonNull String str) {
            this.f29924a.putString("google.message_id", str);
            return this;
        }

        @NonNull
        public Builder setMessageType(@Nullable String str) {
            this.f29924a.putString("message_type", str);
            return this;
        }

        @NonNull
        @ShowFirstParty
        public Builder setRawData(byte[] bArr) {
            this.f29924a.putByteArray("rawData", bArr);
            return this;
        }

        @NonNull
        public Builder setTtl(@IntRange(from = 0, to = TapjoyCacheKt.DEFAULT_TIME_TO_LIVE) int i10) {
            this.f29924a.putString("google.ttl", String.valueOf(i10));
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MessagePriority {
    }

    public static class Notification {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f29926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f29927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f29928c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f29929d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f29930e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String[] f29931f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f29932g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f29933h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f29934i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f29935j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f29936k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f29937l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f29938m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final Uri f29939n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final String f29940o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Integer f29941p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Integer f29942q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Integer f29943r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int[] f29944s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final Long f29945t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f29946u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f29947v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f29948w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final boolean f29949x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f29950y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final long[] f29951z;

        private static String[] a(NotificationParams notificationParams, String str) {
            Object[] localizationArgsForKey = notificationParams.getLocalizationArgsForKey(str);
            if (localizationArgsForKey == null) {
                return null;
            }
            String[] strArr = new String[localizationArgsForKey.length];
            for (int i10 = 0; i10 < localizationArgsForKey.length; i10++) {
                strArr[i10] = String.valueOf(localizationArgsForKey[i10]);
            }
            return strArr;
        }

        @Nullable
        public String getBody() {
            return this.f29929d;
        }

        @Nullable
        public String[] getBodyLocalizationArgs() {
            return this.f29931f;
        }

        @Nullable
        public String getBodyLocalizationKey() {
            return this.f29930e;
        }

        @Nullable
        public String getChannelId() {
            return this.f29938m;
        }

        @Nullable
        public String getClickAction() {
            return this.f29937l;
        }

        @Nullable
        public String getColor() {
            return this.f29936k;
        }

        public boolean getDefaultLightSettings() {
            return this.f29950y;
        }

        public boolean getDefaultSound() {
            return this.f29948w;
        }

        public boolean getDefaultVibrateSettings() {
            return this.f29949x;
        }

        @Nullable
        public Long getEventTime() {
            return this.f29945t;
        }

        @Nullable
        public String getIcon() {
            return this.f29932g;
        }

        @Nullable
        public Uri getImageUrl() {
            String str = this.f29933h;
            if (str != null) {
                return Uri.parse(str);
            }
            return null;
        }

        @Nullable
        public int[] getLightSettings() {
            return this.f29944s;
        }

        @Nullable
        public Uri getLink() {
            return this.f29939n;
        }

        public boolean getLocalOnly() {
            return this.f29947v;
        }

        @Nullable
        public Integer getNotificationCount() {
            return this.f29943r;
        }

        @Nullable
        public Integer getNotificationPriority() {
            return this.f29941p;
        }

        @Nullable
        public String getSound() {
            return this.f29934i;
        }

        public boolean getSticky() {
            return this.f29946u;
        }

        @Nullable
        public String getTag() {
            return this.f29935j;
        }

        @Nullable
        public String getTicker() {
            return this.f29940o;
        }

        @Nullable
        public String getTitle() {
            return this.f29926a;
        }

        @Nullable
        public String[] getTitleLocalizationArgs() {
            return this.f29928c;
        }

        @Nullable
        public String getTitleLocalizationKey() {
            return this.f29927b;
        }

        @Nullable
        public long[] getVibrateTimings() {
            return this.f29951z;
        }

        @Nullable
        public Integer getVisibility() {
            return this.f29942q;
        }

        private Notification(NotificationParams notificationParams) {
            this.f29926a = notificationParams.getString("gcm.n.title");
            this.f29927b = notificationParams.getLocalizationResourceForKey("gcm.n.title");
            this.f29928c = a(notificationParams, "gcm.n.title");
            this.f29929d = notificationParams.getString("gcm.n.body");
            this.f29930e = notificationParams.getLocalizationResourceForKey("gcm.n.body");
            this.f29931f = a(notificationParams, "gcm.n.body");
            this.f29932g = notificationParams.getString("gcm.n.icon");
            this.f29934i = notificationParams.getSoundResourceName();
            this.f29935j = notificationParams.getString("gcm.n.tag");
            this.f29936k = notificationParams.getString("gcm.n.color");
            this.f29937l = notificationParams.getString("gcm.n.click_action");
            this.f29938m = notificationParams.getString("gcm.n.android_channel_id");
            this.f29939n = notificationParams.getLink();
            this.f29933h = notificationParams.getString("gcm.n.image");
            this.f29940o = notificationParams.getString("gcm.n.ticker");
            this.f29941p = notificationParams.getInteger("gcm.n.notification_priority");
            this.f29942q = notificationParams.getInteger("gcm.n.visibility");
            this.f29943r = notificationParams.getInteger("gcm.n.notification_count");
            this.f29946u = notificationParams.getBoolean("gcm.n.sticky");
            this.f29947v = notificationParams.getBoolean("gcm.n.local_only");
            this.f29948w = notificationParams.getBoolean("gcm.n.default_sound");
            this.f29949x = notificationParams.getBoolean("gcm.n.default_vibrate_timings");
            this.f29950y = notificationParams.getBoolean("gcm.n.default_light_settings");
            this.f29945t = notificationParams.getLong("gcm.n.event_time");
            this.f29944s = notificationParams.b();
            this.f29951z = notificationParams.getVibrateTimings();
        }
    }

    @SafeParcelable.Constructor
    public RemoteMessage(@SafeParcelable.Param(id = 2) Bundle bundle) {
        this.f29921a = bundle;
    }

    private int c(String str) {
        if (com.singular.sdk.internal.Constants.HIGH.equals(str)) {
            return 1;
        }
        return com.singular.sdk.internal.Constants.NORMAL.equals(str) ? 2 : 0;
    }

    void d(Intent intent) {
        intent.putExtras(this.f29921a);
    }

    @Nullable
    public String getCollapseKey() {
        return this.f29921a.getString("collapse_key");
    }

    @NonNull
    public Map<String, String> getData() {
        if (this.f29922b == null) {
            this.f29922b = Constants.MessagePayloadKeys.extractDeveloperDefinedPayload(this.f29921a);
        }
        return this.f29922b;
    }

    @Nullable
    public String getFrom() {
        return this.f29921a.getString(TypedValues.TransitionType.S_FROM);
    }

    @Nullable
    public String getMessageId() {
        String string = this.f29921a.getString("google.message_id");
        return string == null ? this.f29921a.getString("message_id") : string;
    }

    @Nullable
    public String getMessageType() {
        return this.f29921a.getString("message_type");
    }

    @Nullable
    public Notification getNotification() {
        if (this.f29923c == null && NotificationParams.isNotification(this.f29921a)) {
            this.f29923c = new Notification(new NotificationParams(this.f29921a));
        }
        return this.f29923c;
    }

    public int getOriginalPriority() {
        String string = this.f29921a.getString("google.original_priority");
        if (string == null) {
            string = this.f29921a.getString("google.priority");
        }
        return c(string);
    }

    public int getPriority() {
        String string = this.f29921a.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(this.f29921a.getString("google.priority_reduced"))) {
                return 2;
            }
            string = this.f29921a.getString("google.priority");
        }
        return c(string);
    }

    @Nullable
    @ShowFirstParty
    public byte[] getRawData() {
        return this.f29921a.getByteArray("rawData");
    }

    @Nullable
    public String getSenderId() {
        return this.f29921a.getString("google.c.sender.id");
    }

    public long getSentTime() {
        Object obj = this.f29921a.get("google.sent_time");
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        try {
            return Long.parseLong((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid sent time: " + obj);
            return 0L;
        }
    }

    @Nullable
    @Deprecated
    public String getTo() {
        return this.f29921a.getString("google.to");
    }

    public int getTtl() {
        Object obj = this.f29921a.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
            return 0;
        }
    }

    @KeepForSdk
    public Intent toIntent() {
        Intent intent = new Intent();
        intent.putExtras(this.f29921a);
        return intent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        RemoteMessageCreator.a(this, parcel, i10);
    }
}
