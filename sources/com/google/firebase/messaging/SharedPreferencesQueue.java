package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
final class SharedPreferencesQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f29959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29961c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f29963e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ArrayDeque f29962d = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f29964f = false;

    private SharedPreferencesQueue(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f29959a = sharedPreferences;
        this.f29960b = str;
        this.f29961c = str2;
        this.f29963e = executor;
    }

    private String b(String str) {
        c(str != null);
        return str;
    }

    private boolean c(boolean z10) {
        if (z10 && !this.f29964f) {
            g();
        }
        return z10;
    }

    static SharedPreferencesQueue d(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        SharedPreferencesQueue sharedPreferencesQueue = new SharedPreferencesQueue(sharedPreferences, str, str2, executor);
        sharedPreferencesQueue.e();
        return sharedPreferencesQueue;
    }

    private void e() {
        synchronized (this.f29962d) {
            try {
                this.f29962d.clear();
                String string = this.f29959a.getString(this.f29960b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f29961c)) {
                    String[] strArrSplit = string.split(this.f29961c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f29962d.add(str);
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        synchronized (this.f29962d) {
            this.f29959a.edit().putString(this.f29960b, serialize()).commit();
        }
    }

    private void g() {
        this.f29963e.execute(new Runnable() { // from class: com.google.firebase.messaging.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f30035a.f();
            }
        });
    }

    public boolean add(@NonNull String str) {
        boolean zC;
        if (TextUtils.isEmpty(str) || str.contains(this.f29961c)) {
            return false;
        }
        synchronized (this.f29962d) {
            zC = c(this.f29962d.add(str));
        }
        return zC;
    }

    @GuardedBy("internalQueue")
    public void beginTransaction() {
        this.f29964f = true;
    }

    public void clear() {
        synchronized (this.f29962d) {
            this.f29962d.clear();
            c(true);
        }
    }

    @GuardedBy("internalQueue")
    public void commitTransaction() {
        this.f29964f = false;
        g();
    }

    @Nullable
    public String peek() {
        String str;
        synchronized (this.f29962d) {
            str = (String) this.f29962d.peek();
        }
        return str;
    }

    public boolean remove(@Nullable Object obj) {
        boolean zC;
        synchronized (this.f29962d) {
            zC = c(this.f29962d.remove(obj));
        }
        return zC;
    }

    @NonNull
    @GuardedBy("internalQueue")
    public String serialize() {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = this.f29962d.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append(this.f29961c);
        }
        return sb2.toString();
    }

    @VisibleForTesting
    public String serializeSync() {
        String strSerialize;
        synchronized (this.f29962d) {
            strSerialize = serialize();
        }
        return strSerialize;
    }

    public int size() {
        int size;
        synchronized (this.f29962d) {
            size = this.f29962d.size();
        }
        return size;
    }

    @NonNull
    public List<String> toList() {
        ArrayList arrayList;
        synchronized (this.f29962d) {
            arrayList = new ArrayList(this.f29962d);
        }
        return arrayList;
    }

    public String remove() {
        String strB;
        synchronized (this.f29962d) {
            strB = b((String) this.f29962d.remove());
        }
        return strB;
    }
}
