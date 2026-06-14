package com.gameloft.android.ANMP.GloftGGHM.PushNotification;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SQLiteDatabase f19549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f19550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f19551c = {"_id", "pn_alarm_id", "creation_time", "schedule_time", "message_group", "type", "message_content"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f19552d = {"_id", NotificationCompat.CATEGORY_TRANSPORT, "registration_id"};

    public a(Context context) {
        this.f19550b = new b(context);
    }

    public void close() {
        try {
            this.f19550b.close();
        } catch (Exception unused) {
        }
    }

    public void createPNRecord(ContentValues contentValues) {
        try {
            long jInsert = this.f19549a.insert("Message", null, contentValues);
            Cursor cursorQuery = this.f19549a.query("Message", this.f19551c, "_id = " + jInsert, null, null, null, null);
            cursorQuery.moveToFirst();
            cursorQuery.close();
        } catch (Exception unused) {
        }
    }

    public void deletePNRecord(String str, String str2) {
        try {
            this.f19549a.delete("Message", str + "=?", new String[]{str2});
        } catch (Exception unused) {
        }
    }

    public void open() {
        try {
            this.f19549a = this.f19550b.getWritableDatabase();
        } catch (SQLException unused) {
        }
    }

    public void updateEndpointRecord(ContentValues contentValues) {
        try {
            this.f19549a.replace("Endpoint", null, contentValues);
        } catch (Exception unused) {
        }
    }
}
