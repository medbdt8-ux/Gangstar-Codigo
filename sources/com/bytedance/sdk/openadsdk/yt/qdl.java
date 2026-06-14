package com.bytedance.sdk.openadsdk.yt;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class qdl {
    private static Context mzz;
    private com.bytedance.sdk.openadsdk.yt.lnr.qdl lnr;
    private Boolean mml;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private ud f13493ud;
    private static final long mo = System.currentTimeMillis();
    public static final long qdl = com.bytedance.sdk.openadsdk.yt.mml.qdl.qdl();

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private int f13494wd = 0;
    private final ArrayList<mml> jpc = new ArrayList<>();
    private Runnable tvp = new Runnable() { // from class: com.bytedance.sdk.openadsdk.yt.qdl.2
        @Override // java.lang.Runnable
        public void run() {
            qdl qdlVar = qdl.this;
            qdlVar.mml = Boolean.valueOf(qdlVar.f13493ud.isMonitorOpen());
            if (qdl.this.mml.booleanValue()) {
                qdl qdlVar2 = qdl.this;
                qdlVar2.qdl(qdlVar2.jpc);
                qdl.this.jpc.clear();
            }
        }
    };
    private Runnable to = new Runnable() { // from class: com.bytedance.sdk.openadsdk.yt.qdl.4
        @Override // java.lang.Runnable
        public void run() {
            String str;
            String str2;
            ArrayList arrayList;
            AnonymousClass4 anonymousClass4 = this;
            String str3 = "_id";
            try {
                SQLiteDatabase sQLiteDatabaseUd = com.bytedance.sdk.openadsdk.yt.qdl.qdl.ud();
                if (sQLiteDatabaseUd != null) {
                    String[] strArr = {"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", "timestamp", "mediation", "is_init", "extra"};
                    try {
                        String str4 = "extra";
                        String[] strArr2 = {String.valueOf(qdl.this.f13493ud.getOnceLogInterval() < 86400000 ? qdl.mo : qdl.qdl)};
                        int iMax = Math.max(10, qdl.this.f13493ud.getOnceLogCount());
                        int i10 = iMax > 100 ? 10 : iMax;
                        Cursor cursorQuery = sQLiteDatabaseUd.query("monitor_table", strArr, "timestamp < ?", strArr2, null, null, null, String.valueOf(i10));
                        if (cursorQuery != null) {
                            ArrayList arrayList2 = new ArrayList();
                            int i11 = i10;
                            ArrayList arrayList3 = new ArrayList();
                            while (cursorQuery.moveToNext()) {
                                try {
                                    com.bytedance.sdk.openadsdk.yt.ud.qdl qdlVar = new com.bytedance.sdk.openadsdk.yt.ud.qdl();
                                    if (cursorQuery.getColumnIndex(str3) >= 0) {
                                        arrayList = arrayList2;
                                        str2 = str3;
                                        long j10 = cursorQuery.getLong(cursorQuery.getColumnIndex(str3));
                                        qdlVar.qdl(j10);
                                        arrayList3.add(String.valueOf(j10));
                                    } else {
                                        str2 = str3;
                                        arrayList = arrayList2;
                                    }
                                    if (cursorQuery.getColumnIndex("sdk_version") >= 0) {
                                        qdlVar.qdl(cursorQuery.getString(cursorQuery.getColumnIndex("sdk_version")));
                                    }
                                    if (cursorQuery.getColumnIndex("scene") >= 0) {
                                        qdlVar.ud(cursorQuery.getString(cursorQuery.getColumnIndex("scene")));
                                    }
                                    if (cursorQuery.getColumnIndex("start_count") >= 0) {
                                        qdlVar.qdl(cursorQuery.getInt(cursorQuery.getColumnIndex("start_count")));
                                    }
                                    if (cursorQuery.getColumnIndex("success_count") >= 0) {
                                        qdlVar.ud(cursorQuery.getInt(cursorQuery.getColumnIndex("success_count")));
                                    }
                                    if (cursorQuery.getColumnIndex("fail_count") >= 0) {
                                        qdlVar.lnr(cursorQuery.getInt(cursorQuery.getColumnIndex("fail_count")));
                                    }
                                    if (cursorQuery.getColumnIndex("rit") >= 0) {
                                        qdlVar.lnr(cursorQuery.getString(cursorQuery.getColumnIndex("rit")));
                                    }
                                    if (cursorQuery.getColumnIndex("tag") >= 0) {
                                        qdlVar.mml(cursorQuery.getString(cursorQuery.getColumnIndex("tag")));
                                    }
                                    if (cursorQuery.getColumnIndex("label") >= 0) {
                                        qdlVar.mzz(cursorQuery.getString(cursorQuery.getColumnIndex("label")));
                                    }
                                    if (cursorQuery.getColumnIndex("timestamp") >= 0) {
                                        qdlVar.ud(cursorQuery.getLong(cursorQuery.getColumnIndex("timestamp")));
                                    }
                                    if (cursorQuery.getColumnIndex("mediation") >= 0) {
                                        qdlVar.mo(cursorQuery.getString(cursorQuery.getColumnIndex("mediation")));
                                    }
                                    if (cursorQuery.getColumnIndex("is_init") >= 0) {
                                        qdlVar.mml(cursorQuery.getInt(cursorQuery.getColumnIndex("is_init")));
                                    }
                                    String str5 = str4;
                                    if (cursorQuery.getColumnIndex(str5) >= 0) {
                                        qdlVar.wd(cursorQuery.getString(cursorQuery.getColumnIndex(str5)));
                                    }
                                    arrayList2 = arrayList;
                                    arrayList2.add(qdlVar);
                                    anonymousClass4 = this;
                                    str4 = str5;
                                    str3 = str2;
                                } catch (Throwable th) {
                                    th = th;
                                    str = "BusMonitorCenter";
                                    Log.e(str, th.getMessage());
                                }
                            }
                            cursorQuery.close();
                            str = "BusMonitorCenter";
                            try {
                                Log.i(str, "exec upload ...");
                                if (arrayList2.isEmpty()) {
                                    return;
                                }
                                try {
                                    qdl.this.f13493ud.onMonitorUpload(arrayList2);
                                    SQLiteDatabase sQLiteDatabaseQdl = com.bytedance.sdk.openadsdk.yt.qdl.qdl.qdl();
                                    if (sQLiteDatabaseQdl != null && sQLiteDatabaseQdl.isOpen()) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("_id IN (");
                                        for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                            sb2.append("?");
                                            if (i12 < arrayList3.size() - 1) {
                                                sb2.append(",");
                                            }
                                        }
                                        sb2.append(")");
                                        sQLiteDatabaseQdl.delete("monitor_table", sb2.toString(), (String[]) arrayList3.toArray(new String[0]));
                                        if (qdl.this.lnr != null) {
                                            qdl.this.lnr.qdl(qdl.mo);
                                        }
                                    }
                                    if (arrayList2.size() < i11 || qdl.this.f13494wd > 1000) {
                                        return;
                                    }
                                    qdl.this.qdl(false);
                                } catch (Throwable th2) {
                                    th = th2;
                                    Log.e(str, th.getMessage());
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                str = "BusMonitorCenter";
            }
        }
    };

    private qdl(ud udVar) {
        try {
            this.f13493ud = new BusMonitorDependWrapper(udVar);
            this.lnr = new com.bytedance.sdk.openadsdk.yt.lnr.qdl(udVar.getContext());
            mzz = udVar.getContext();
        } catch (Throwable th) {
            Log.e("BusMonitorCenter", th.getMessage());
        }
    }

    static /* synthetic */ int mml(qdl qdlVar) {
        int i10 = qdlVar.f13494wd;
        qdlVar.f13494wd = i10 + 1;
        return i10;
    }

    private boolean lnr() {
        if (this.mml == null) {
            ud udVar = this.f13493ud;
            if (udVar == null || udVar.getContext() == null || this.f13493ud.getHandler() == null) {
                return false;
            }
        } else {
            ud udVar2 = this.f13493ud;
            if (udVar2 == null || udVar2.getContext() == null || !this.f13493ud.isMonitorOpen() || this.f13493ud.getHandler() == null) {
                return false;
            }
        }
        return true;
    }

    public static qdl qdl(ud udVar) {
        return new qdl(udVar);
    }

    public static Context qdl() {
        Context context = mzz;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public void qdl(final mml mmlVar) {
        if (mmlVar == null || !lnr()) {
            return;
        }
        this.f13493ud.getHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.yt.qdl.1
            @Override // java.lang.Runnable
            public void run() {
                qdl qdlVar = qdl.this;
                qdlVar.mml = Boolean.valueOf(qdlVar.f13493ud.isMonitorOpen());
                if (qdl.this.mml.booleanValue()) {
                    qdl.this.jpc.add(mmlVar);
                    if (qdl.this.jpc.size() >= 10) {
                        qdl qdlVar2 = qdl.this;
                        qdlVar2.qdl(qdlVar2.jpc);
                        qdl.this.jpc.clear();
                    }
                }
            }
        });
        this.f13493ud.getHandler().removeCallbacks(this.tvp);
        this.f13493ud.getHandler().postDelayed(this.tvp, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qdl(List<mml> list) {
        com.bytedance.sdk.openadsdk.yt.ud.qdl qdlVarGeneratorModel;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            if (list != null) {
                try {
                    if (!list.isEmpty()) {
                        SQLiteDatabase sQLiteDatabaseQdl = com.bytedance.sdk.openadsdk.yt.qdl.qdl.qdl();
                        if (sQLiteDatabaseQdl != null) {
                            try {
                                sQLiteDatabaseQdl.beginTransaction();
                                for (int i10 = 0; i10 < list.size(); i10++) {
                                    mml mmlVar = list.get(i10);
                                    if (mmlVar != null && (qdlVarGeneratorModel = mmlVar.generatorModel()) != null) {
                                        Cursor cursorQuery = sQLiteDatabaseQdl.query("monitor_table", new String[]{"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", "timestamp", "mediation", "is_init", "extra"}, new StringBuilder("sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND timestamp = ? AND extra = ?").toString(), new String[]{qdlVarGeneratorModel.ud(), qdlVarGeneratorModel.lnr(), qdlVarGeneratorModel.wd(), qdlVarGeneratorModel.jpc(), qdlVarGeneratorModel.tvp(), qdlVarGeneratorModel.rq(), String.valueOf(qdlVarGeneratorModel.fs()), String.valueOf(qdlVarGeneratorModel.to()), qdlVarGeneratorModel.exu()}, null, null, null);
                                        if (cursorQuery != null) {
                                            if (cursorQuery.moveToNext()) {
                                                int columnIndex = cursorQuery.getColumnIndex("_id");
                                                if (columnIndex >= 0) {
                                                    qdlVarGeneratorModel.qdl(cursorQuery.getLong(columnIndex));
                                                }
                                                int columnIndex2 = cursorQuery.getColumnIndex("start_count");
                                                if (columnIndex2 >= 0) {
                                                    qdlVarGeneratorModel.qdl(cursorQuery.getInt(columnIndex2) + qdlVarGeneratorModel.mml());
                                                }
                                                int columnIndex3 = cursorQuery.getColumnIndex("success_count");
                                                if (columnIndex3 >= 0) {
                                                    qdlVarGeneratorModel.ud(cursorQuery.getInt(columnIndex3) + qdlVarGeneratorModel.mzz());
                                                }
                                                int columnIndex4 = cursorQuery.getColumnIndex("fail_count");
                                                if (columnIndex4 >= 0) {
                                                    qdlVarGeneratorModel.lnr(cursorQuery.getInt(columnIndex4) + qdlVarGeneratorModel.mo());
                                                }
                                            }
                                            cursorQuery.close();
                                        }
                                        ContentValues contentValues = new ContentValues();
                                        if (qdlVarGeneratorModel.qdl() > 0) {
                                            contentValues.put("_id", Long.valueOf(qdlVarGeneratorModel.qdl()));
                                        }
                                        contentValues.put("sdk_version", qdlVarGeneratorModel.ud());
                                        contentValues.put("scene", qdlVarGeneratorModel.lnr());
                                        contentValues.put("start_count", Integer.valueOf(qdlVarGeneratorModel.mml()));
                                        contentValues.put("success_count", Integer.valueOf(qdlVarGeneratorModel.mzz()));
                                        contentValues.put("fail_count", Integer.valueOf(qdlVarGeneratorModel.mo()));
                                        contentValues.put("rit", qdlVarGeneratorModel.wd());
                                        contentValues.put("tag", qdlVarGeneratorModel.jpc());
                                        contentValues.put("label", qdlVarGeneratorModel.tvp());
                                        contentValues.put("timestamp", Long.valueOf(qdlVarGeneratorModel.to()));
                                        contentValues.put("mediation", qdlVarGeneratorModel.rq());
                                        contentValues.put("is_init", Integer.valueOf(qdlVarGeneratorModel.fs()));
                                        contentValues.put("extra", qdlVarGeneratorModel.exu());
                                        sQLiteDatabaseQdl.insertWithOnConflict("monitor_table", null, contentValues, 5);
                                    }
                                }
                                Log.i("BusMonitorCenter", "exec save size = " + list.size());
                                sQLiteDatabaseQdl.setTransactionSuccessful();
                            } catch (Throwable th) {
                                th = th;
                                sQLiteDatabase = sQLiteDatabaseQdl;
                                try {
                                    Log.e("BusMonitorCenter", th.getMessage());
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.endTransaction();
                                        return;
                                    }
                                    return;
                                } finally {
                                }
                            }
                        }
                        sQLiteDatabase = sQLiteDatabaseQdl;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th3) {
            Log.e("BusMonitorCenter", th3.getMessage());
        }
    }

    public void qdl(final boolean z10) {
        ud udVar = this.f13493ud;
        if (udVar == null || udVar.getHandler() == null || this.f13493ud.getContext() == null || this.lnr == null || !this.f13493ud.isMonitorOpen()) {
            return;
        }
        this.f13493ud.getHandler().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.yt.qdl.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    qdl.mml(qdl.this);
                    if (z10) {
                        long jQdl = qdl.this.lnr.qdl();
                        if (jQdl == 0) {
                            qdl.this.lnr.qdl(System.currentTimeMillis());
                            return;
                        } else if (com.bytedance.sdk.openadsdk.yt.mml.qdl.qdl(jQdl) && System.currentTimeMillis() - jQdl < qdl.this.f13493ud.getUploadIntervalTime()) {
                            return;
                        }
                    }
                    if (qdl.this.f13493ud.getHandler() != null) {
                        qdl.this.f13493ud.getHandler().post(qdl.this.to);
                    }
                } catch (Throwable th) {
                    Log.e("BusMonitorCenter", th.getMessage());
                }
            }
        }, Math.max(this.f13493ud.getOnceLogInterval(), 10000));
    }
}
