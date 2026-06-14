package com.mbridge.msdk.config.component.load.downloader.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import com.ironsource.V5;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.config.component.load.downloader.database.c;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes7.dex */
public class a implements com.mbridge.msdk.config.component.load.downloader.database.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.load.downloader.database.d f40902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f40903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f40904c = com.mbridge.msdk.config.component.database.c.TABLE_FILE_DB;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile SQLiteDatabase f40905d;

    /* JADX INFO: renamed from: com.mbridge.msdk.config.component.load.downloader.database.a$a, reason: collision with other inner class name */
    class RunnableC0481a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f40906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f40907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f40908c;

        RunnableC0481a(c.a aVar, String str, String str2) {
            this.f40906a = aVar;
            this.f40907b = str;
            this.f40908c = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [boolean] */
        /* JADX WARN: Type inference failed for: r0v12, types: [android.database.Cursor] */
        /* JADX WARN: Type inference failed for: r0v14 */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            Cursor cursorRawQuery;
            c.a aVar;
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d)) {
                a aVar2 = a.this;
                aVar2.f40905d = aVar2.f40902a.getWritableDatabase();
            }
            com.mbridge.msdk.config.component.load.downloader.database.b bVarA = null;
            if (!com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d)) {
                ?? IsOpen = a.this.f40905d.isOpen();
                try {
                    if (IsOpen != 0) {
                        try {
                            cursorRawQuery = a.this.f40905d.rawQuery("SELECT * FROM " + a.this.f40904c + " WHERE URL = ? AND " + V5.c.f35907c + " = ?", new String[]{this.f40907b, this.f40908c});
                            if (cursorRawQuery != null) {
                                try {
                                    if (cursorRawQuery.moveToFirst()) {
                                        bVarA = com.mbridge.msdk.config.component.load.downloader.database.b.a(cursorRawQuery);
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    if (MBridgeConstans.DEBUG) {
                                        e.printStackTrace();
                                    }
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    aVar = this.f40906a;
                                    if (aVar == null) {
                                        return;
                                    }
                                }
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            aVar = this.f40906a;
                            if (aVar == null) {
                                return;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            cursorRawQuery = null;
                        } catch (Throwable th) {
                            th = th;
                            IsOpen = 0;
                            if (IsOpen != 0) {
                                IsOpen.close();
                            }
                            c.a aVar3 = this.f40906a;
                            if (aVar3 != null) {
                                aVar3.a(null);
                            }
                            throw th;
                        }
                        aVar.a(bVarA);
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.a(this.f40906a)) {
                this.f40906a.a(null);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.database.b f40910a;

        b(com.mbridge.msdk.config.component.load.downloader.database.b bVar) {
            this.f40910a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d)) {
                a aVar = a.this;
                aVar.f40905d = aVar.f40902a.getWritableDatabase();
            }
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d) || !a.this.f40905d.isOpen()) {
                return;
            }
            try {
                try {
                    a.this.f40905d.beginTransaction();
                    a.this.f40905d.insert(a.this.f40904c, null, com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f40910a));
                    a.this.f40905d.setTransactionSuccessful();
                    try {
                        if (a.this.f40905d.inTransaction()) {
                            a.this.f40905d.endTransaction();
                        }
                    } catch (Throwable th) {
                        q0.b(IDatabaseHelper.TAG, th.getMessage());
                    }
                } catch (Exception e10) {
                    q0.b(IDatabaseHelper.TAG, e10.getMessage());
                    try {
                        if (a.this.f40905d.inTransaction()) {
                            a.this.f40905d.endTransaction();
                        }
                    } catch (Throwable th2) {
                        q0.b(IDatabaseHelper.TAG, th2.getMessage());
                    }
                }
            } catch (Throwable th3) {
                try {
                    if (a.this.f40905d.inTransaction()) {
                        a.this.f40905d.endTransaction();
                    }
                } catch (Throwable th4) {
                    q0.b(IDatabaseHelper.TAG, th4.getMessage());
                }
                throw th3;
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.database.b f40912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f40913b;

        c(com.mbridge.msdk.config.component.load.downloader.database.b bVar, String str) {
            this.f40912a = bVar;
            this.f40913b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d)) {
                a aVar = a.this;
                aVar.f40905d = aVar.f40902a.getWritableDatabase();
            }
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d) || !a.this.f40905d.isOpen()) {
                return;
            }
            try {
                a.this.f40905d.update(a.this.f40904c, com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f40912a), "URL = ? AND filePath = ?", new String[]{this.f40912a.c(), this.f40913b});
            } catch (Exception e10) {
                q0.b(IDatabaseHelper.TAG, e10.getMessage());
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.database.b f40915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f40916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f40917c;

        d(com.mbridge.msdk.config.component.load.downloader.database.b bVar, String str, String str2) {
            this.f40915a = bVar;
            this.f40916b = str;
            this.f40917c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d)) {
                a aVar = a.this;
                aVar.f40905d = aVar.f40902a.getWritableDatabase();
            }
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d) || !a.this.f40905d.isOpen()) {
                return;
            }
            try {
                a.this.f40905d.update(a.this.f40904c, com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f40915a), "URL = ? AND filePath = ?", new String[]{this.f40916b, this.f40917c});
            } catch (Exception e10) {
                q0.b(IDatabaseHelper.TAG, e10.getMessage());
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f40919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f40920b;

        e(String str, String str2) {
            this.f40919a = str;
            this.f40920b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d)) {
                a aVar = a.this;
                aVar.f40905d = aVar.f40902a.getWritableDatabase();
            }
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d) || !a.this.f40905d.isOpen()) {
                return;
            }
            try {
                a.this.f40905d.execSQL("DELETE FROM " + a.this.f40904c + " WHERE URL = ? AND " + V5.c.f35907c + " = ?", new Object[]{this.f40919a, this.f40920b});
            } catch (Exception e10) {
                q0.b(IDatabaseHelper.TAG, e10.getMessage());
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f40922a;

        f(String str) {
            this.f40922a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d)) {
                a aVar = a.this;
                aVar.f40905d = aVar.f40902a.getWritableDatabase();
            }
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.f40905d) || !a.this.f40905d.isOpen()) {
                return;
            }
            try {
                a.this.f40905d.execSQL("DELETE FROM " + a.this.f40904c + " WHERE URL = ?", new Object[]{this.f40922a});
            } catch (Exception e10) {
                q0.b(IDatabaseHelper.TAG, e10.getMessage());
            }
        }
    }

    public a(Handler handler, com.mbridge.msdk.config.component.load.downloader.database.d dVar) {
        this.f40903b = handler;
        this.f40902a = dVar;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void remove(String str, String str2) {
        this.f40903b.post(new e(str, str2));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void remove(String str) {
        this.f40903b.post(new f(str));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void a(String str, String str2, c.a aVar) {
        this.f40903b.post(new RunnableC0481a(aVar, str, str2));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void a(com.mbridge.msdk.config.component.load.downloader.database.b bVar) {
        this.f40903b.postAtFrontOfQueue(new b(bVar));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void a(com.mbridge.msdk.config.component.load.downloader.database.b bVar, String str) {
        this.f40903b.post(new c(bVar, str));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void a(String str, String str2, com.mbridge.msdk.config.component.load.downloader.database.b bVar) {
        this.f40903b.post(new d(bVar, str, str2));
    }
}
