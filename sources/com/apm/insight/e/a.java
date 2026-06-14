package com.apm.insight.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.e;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f6302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.apm.insight.e.a.b f6303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SQLiteDatabase f6304c;

    private a() {
    }

    public static a a() {
        if (f6302a == null) {
            synchronized (a.class) {
                try {
                    if (f6302a == null) {
                        f6302a = new a();
                    }
                } finally {
                }
            }
        }
        return f6302a;
    }

    private void b() {
        if (this.f6303b == null) {
            a(e.g());
        }
    }

    public final synchronized void a(Context context) {
        try {
            this.f6304c = new b(context).getWritableDatabase();
        } finally {
        }
        this.f6303b = new com.apm.insight.e.a.b();
    }

    public final synchronized void a(com.apm.insight.d.a aVar) {
        b();
        com.apm.insight.e.a.b bVar = this.f6303b;
        if (bVar != null) {
            bVar.a(this.f6304c, aVar);
        }
    }

    public final synchronized boolean a(String str) {
        b();
        com.apm.insight.e.a.b bVar = this.f6303b;
        if (bVar == null) {
            return false;
        }
        return bVar.a(this.f6304c, str);
    }
}
