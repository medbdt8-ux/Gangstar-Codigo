package com.tiktok.appevents;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.tiktok.TikTokBusinessSdk;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
public class TTAppEvent implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicLong f53588a = new AtomicLong(new Date().getTime());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f53589b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static v5.b f53590c = null;
    private static final long serialVersionUID = 2;
    private String eventId;
    private String eventName;
    private Boolean isEdp;
    private String propertiesJson;
    private String screenShot;
    private List<String> tiktokAppIds;
    private Date timeStamp;
    private TTAppEventType type;
    private Long uniqueId;
    private TTUserInfo userInfo;

    public enum TTAppEventType {
        track,
        identify
    }

    static {
        String canonicalName = TTAppEventsQueue.class.getCanonicalName();
        f53589b = canonicalName;
        f53590c = new v5.b(canonicalName, TikTokBusinessSdk.getLogLevel());
    }

    TTAppEvent(TTAppEventType tTAppEventType, String str, String str2, String str3, String[] strArr) {
        this(tTAppEventType, str, new Date(), str2, str3, strArr);
    }

    public Boolean getEdp() {
        return this.isEdp;
    }

    public String getEventId() {
        return this.eventId;
    }

    public String getEventName() {
        return this.eventName;
    }

    public String getPropertiesJson() {
        return this.propertiesJson;
    }

    public String getScreenShot() {
        return this.screenShot;
    }

    public List<String> getTiktokAppIds() {
        return this.tiktokAppIds;
    }

    public Date getTimeStamp() {
        return this.timeStamp;
    }

    public String getType() {
        return this.type.name();
    }

    public Long getUniqueId() {
        return this.uniqueId;
    }

    public TTUserInfo getUserInfo() {
        return this.userInfo;
    }

    public void setEdp(Boolean bool) {
        this.isEdp = bool;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setEventName(String str) {
        this.eventName = str;
    }

    public void setPropertiesJson(String str) {
        this.propertiesJson = str;
    }

    public void setScreenShot() {
        try {
            View decorView = TTLifecycleListener.getActivityRef().get().getWindow().getDecorView();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(decorView.getWidth(), decorView.getHeight(), Bitmap.Config.RGB_565);
            decorView.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 5, byteArrayOutputStream);
            this.screenShot = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        } catch (Throwable th) {
            f53590c.error(th, "taker screen shot error", new Object[0]);
        }
    }

    public void setTiktokAppIds(List<String> list) {
        this.tiktokAppIds = list;
    }

    public void setTimeStamp(Date date) {
        this.timeStamp = date;
    }

    public String toString() {
        return "TTAppEvent{eventName='" + this.eventName + "', timeStamp=" + this.timeStamp + ", propertiesJson='" + this.propertiesJson + "', eventId='" + this.eventId + "', uniqueId=" + this.uniqueId + ", tiktokAppIds=" + this.tiktokAppIds + '}';
    }

    TTAppEvent(TTAppEventType tTAppEventType, String str, Date date, String str2, String str3, String[] strArr) {
        this.tiktokAppIds = new ArrayList();
        this.type = tTAppEventType;
        this.eventName = str;
        this.timeStamp = date;
        this.propertiesJson = str2;
        this.eventId = str3;
        try {
            if (TextUtils.isEmpty(str3)) {
                this.eventId = UUID.randomUUID().toString();
            }
        } catch (Throwable th) {
            f53590c.error(th, "set eventId error", new Object[0]);
        }
        this.uniqueId = Long.valueOf(f53588a.getAndIncrement());
        this.userInfo = TTUserInfo.f53671c.m7743clone();
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        for (String str4 : strArr) {
            this.tiktokAppIds.add(str4);
        }
    }
}
