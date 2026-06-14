package com.tiktok.appevents;

import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTConst$AutoEvents;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
class v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SimpleDateFormat f53813c = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SimpleDateFormat f53814d = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss", Locale.getDefault());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TTAppEventLogger f53815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v5.a f53816b = new v5.a(TikTokBusinessSdk.getApplicationContext());

    public v(TTAppEventLogger tTAppEventLogger) {
        this.f53815a = tTAppEventLogger;
    }

    private boolean a(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, 1);
        SimpleDateFormat simpleDateFormat = f53813c;
        return simpleDateFormat.format(calendar.getTime()).equals(simpleDateFormat.format(date2));
    }

    private void d() {
        if (this.f53816b.get("com.tiktok.sdk.firstInstall") != null) {
            return;
        }
        Date date = new Date();
        HashMap<String, Object> map = new HashMap<>();
        map.put("com.tiktok.sdk.firstInstall", f53814d.format(date));
        TTConst$AutoEvents tTConst$AutoEvents = TTConst$AutoEvents.InstallApp;
        if (b(tTConst$AutoEvents).booleanValue()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("type", TtmlNode.TEXT_EMPHASIS_AUTO);
                this.f53815a.track(tTConst$AutoEvents.name, jSONObject);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        this.f53816b.set(map);
    }

    private void e() {
        TTConst$AutoEvents tTConst$AutoEvents = TTConst$AutoEvents.LaunchAPP;
        if (b(tTConst$AutoEvents).booleanValue()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("type", TtmlNode.TEXT_EMPHASIS_AUTO);
                this.f53815a.track(tTConst$AutoEvents.name, jSONObject);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            this.f53816b.set("com.tiktok.sdk.lastLaunch", f53814d.format(new Date()));
        }
    }

    Boolean b(TTConst$AutoEvents tTConst$AutoEvents) {
        TTAppEventLogger tTAppEventLogger = this.f53815a;
        return Boolean.valueOf(tTAppEventLogger.f53604b && !tTAppEventLogger.f53605c.contains(tTConst$AutoEvents));
    }

    void c() {
        if (this.f53816b.get("com.tiktok.sdk.2drTime") != null) {
            return;
        }
        String str = this.f53816b.get("com.tiktok.sdk.firstInstall");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Date date = f53814d.parse(str);
            Date date2 = new Date();
            TTConst$AutoEvents tTConst$AutoEvents = TTConst$AutoEvents.SecondDayRetention;
            if (b(tTConst$AutoEvents).booleanValue() && a(date, date2) && TTAppEventLogger.f53597p) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("type", TtmlNode.TEXT_EMPHASIS_AUTO);
                    this.f53815a.track(tTConst$AutoEvents.name, jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                this.f53816b.set("com.tiktok.sdk.2drTime", f53814d.format(date2));
            }
        } catch (ParseException unused) {
        }
    }

    public void trackOnAppOpenEvents() {
        d();
        c();
        e();
    }
}
