package com.gameloft.android.ANMP.GloftGGHM;

import android.content.ContentValues;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.gameloft.android.ANMP.GloftGGHM.DataSharing;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.gameloft.olplatform.OLPDataSharing;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class DataSharing {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ArrayList f19151a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap f19152b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ConcurrentHashMap f19153c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Thread f19154d = null;

    /* JADX INFO: renamed from: com.gameloft.android.ANMP.GloftGGHM.DataSharing$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Void lambda$run$0(Uri uri) throws Exception {
            DataSharing.fillDBArray(uri, false);
            return null;
        }

        @Override // java.lang.Runnable
        public void run() {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(4);
            ArrayList arrayList = new ArrayList();
            String packageName = SUtils.getApplicationContext().getPackageName();
            if (DataSharing.f19152b.isEmpty()) {
                for (String str : DataSharing.f19151a) {
                    if (!str.contains(packageName)) {
                        final Uri uri = Uri.parse("content://" + str + "/key/");
                        arrayList.add(new Callable() { // from class: com.gameloft.android.ANMP.GloftGGHM.a
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return DataSharing.AnonymousClass1.lambda$run$0(uri);
                            }
                        });
                    }
                }
            }
            try {
                executorServiceNewFixedThreadPool.invokeAll(arrayList);
            } catch (Exception unused) {
            }
            executorServiceNewFixedThreadPool.shutdown();
        }
    }

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19156b;

        a(String str, String str2) {
            this.f19155a = str;
            this.f19156b = str2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (DataSharing.f19151a) {
                try {
                    String packageName = SUtils.getApplicationContext().getPackageName();
                    int size = DataSharing.f19151a.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (!((String) DataSharing.f19151a.get(i10)).contains(packageName)) {
                            DataSharing.AddOrUpdate(Uri.parse("content://" + ((String) DataSharing.f19151a.get(i10)) + "/key/"), this.f19155a, this.f19156b);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19158b;

        b(String str, String str2) {
            this.f19157a = str;
            this.f19158b = str2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (DataSharing.f19151a) {
                DataSharing.AddOrUpdate(Uri.parse("content://" + SUtils.getApplicationContext().getPackageName() + ".KeyProvider/key/"), this.f19157a, this.f19158b);
            }
        }
    }

    class c extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19160b;

        c(String str, String str2) {
            this.f19159a = str;
            this.f19160b = str2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (DataSharing.f19151a) {
                try {
                    int size = DataSharing.f19151a.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        DataSharing.AddOrUpdate(Uri.parse("content://" + ((String) DataSharing.f19151a.get(i10)) + "/key/"), this.f19159a, this.f19160b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class d extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19161a;

        d(String str) {
            this.f19161a = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (DataSharing.f19151a) {
                int size = DataSharing.f19151a.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Uri uri = Uri.parse("content://" + ((String) DataSharing.f19151a.get(i10)) + "/key/");
                    try {
                        SUtils.getApplicationContext().getContentResolver().delete(uri, "key='" + this.f19161a + "'", null);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public static void AddOrUpdate(Uri uri, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("value", str2);
        try {
            if (SUtils.getApplicationContext().getContentResolver().update(uri, contentValues, "key='" + str + "'", null) < 1) {
                contentValues.put("key", str);
                contentValues.put("value", str2);
                SUtils.getApplicationContext().getContentResolver().insert(uri, contentValues);
            }
        } catch (Exception unused) {
        }
    }

    public static void Init() {
        InitGameloftPackages();
        Thread thread = new Thread(new AnonymousClass1());
        f19154d = thread;
        thread.start();
    }

    private static void InitGameloftPackages() {
        String str;
        if (f19151a.isEmpty()) {
            SUtils.getApplicationContext().getPackageManager().checkPermission(OLPDataSharing.ACCESS_SHARED_DATA, SUtils.getApplicationContext().getPackageName());
            List<PackageInfo> arrayList = new ArrayList<>();
            try {
                arrayList = SUtils.getApplicationContext().getPackageManager().getInstalledPackages(8);
            } catch (Exception unused) {
            }
            Iterator<PackageInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                ProviderInfo[] providerInfoArr = it.next().providers;
                if (providerInfoArr != null) {
                    for (ProviderInfo providerInfo : providerInfoArr) {
                        if (providerInfo != null && (str = providerInfo.authority) != null && str.contains("com.gameloft")) {
                            f19151a.add(providerInfo.authority);
                        }
                    }
                }
            }
        }
    }

    public static void LazyInit() {
        InitGameloftPackages();
        String packageName = SUtils.getApplicationContext().getPackageName();
        if (f19153c.isEmpty()) {
            for (int i10 = 0; i10 < f19151a.size(); i10++) {
                if (((String) f19151a.get(i10)).contains(packageName)) {
                    fillDBArray(Uri.parse("content://" + ((String) f19151a.get(i10)) + "/key/"), true);
                }
            }
        }
        Thread thread = f19154d;
        if (thread != null) {
            try {
                thread.join();
                return;
            } catch (InterruptedException unused) {
                return;
            }
        }
        if (f19152b.isEmpty()) {
            for (String str : f19151a) {
                if (!str.contains(packageName)) {
                    fillDBArray(Uri.parse("content://" + str + "/key/"), false);
                }
            }
        }
    }

    public static void deleteSharedValue(String str) {
        LazyInit();
        if (f19152b.containsKey(str) || f19153c.containsKey(str)) {
            f19153c.remove(str);
            f19152b.remove(str);
            new d(str).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fillDBArray(Uri uri, boolean z10) {
        try {
            Cursor cursorQuery = SUtils.getApplicationContext().getContentResolver().query(uri, new String[]{"key", "value"}, null, null, null);
            if (cursorQuery != null) {
                cursorQuery.moveToFirst();
                for (int i10 = 0; i10 < cursorQuery.getCount(); i10++) {
                    if (z10) {
                        f19153c.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    } else {
                        f19152b.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    }
                    if (!cursorQuery.isLast()) {
                        cursorQuery.moveToNext();
                    }
                }
                cursorQuery.close();
            }
        } catch (Exception unused) {
        }
    }

    public static String getSharedValue(String str) {
        String str2;
        LazyInit();
        str2 = "";
        if (f19153c.containsKey(str)) {
            String str3 = (String) f19153c.get(str);
            str2 = TextUtils.isEmpty(str3) ? "" : str3;
            if (!f19152b.containsKey(str)) {
                f19152b.put(str, str2);
                new a(str, str2).start();
            }
            return str2;
        }
        if (f19152b.containsKey(str)) {
            String str4 = (String) f19152b.get(str);
            str2 = TextUtils.isEmpty(str4) ? "" : str4;
            f19153c.put(str, str2);
            new b(str, str2).start();
        }
        return str2;
    }

    public static boolean isSharedValue(String str) {
        LazyInit();
        String sharedValue = getSharedValue(str);
        return (sharedValue == null || sharedValue.equals("")) ? false : true;
    }

    public static void setSharedValue(String str, String str2) {
        LazyInit();
        boolean z10 = f19152b.containsKey(str) && ((String) f19152b.get(str)).equals(str2);
        if (f19153c.containsKey(str) && ((String) f19153c.get(str)).equals(str2) && z10) {
            return;
        }
        f19153c.put(str, str2);
        f19152b.put(str, str2);
        new c(str, str2).start();
    }
}
