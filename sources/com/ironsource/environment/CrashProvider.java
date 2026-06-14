package com.ironsource.environment;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.ironsource.F4;

/* JADX INFO: loaded from: classes7.dex */
public class CrashProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f37072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    F4 f37073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f37074c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Uri f37076e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f37079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f37080i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    UriMatcher f37075d = new UriMatcher(-1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f37077f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f37078g = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final String f37081j = "REPORTS";

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int iMatch = this.f37075d.match(uri);
        if (iMatch == 1) {
            return this.f37079h;
        }
        if (iMatch == 2) {
            return this.f37080i;
        }
        throw new IllegalArgumentException("Invalid URI: " + uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f37072a = getContext();
        this.f37073b = new F4(this.f37072a);
        this.f37074c = this.f37072a.getPackageName();
        this.f37076e = Uri.parse("content://" + this.f37074c + "/REPORTS");
        this.f37079h = "vnd.android.cursor.dir/CrashReporter.Reports";
        this.f37080i = "vnd.android.cursor.item/CrashReporter/Reports";
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int iMatch = this.f37075d.match(uri);
        if (iMatch == 1) {
            return F4.c();
        }
        if (iMatch == 2) {
            return F4.a(Integer.parseInt(uri.getLastPathSegment()));
        }
        throw new IllegalArgumentException("Invalid URI: " + uri);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
