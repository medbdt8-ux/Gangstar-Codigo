package com.tapjoy;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class TJMemoryDataStorage {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static TJMemoryDataStorage f53042b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakHashMap f53043a = new WeakHashMap();

    public static TJMemoryDataStorage getInstance() {
        if (f53042b == null) {
            synchronized (TJMemoryDataStorage.class) {
                try {
                    if (f53042b == null) {
                        f53042b = new TJMemoryDataStorage();
                    }
                } finally {
                }
            }
        }
        return f53042b;
    }

    public Object get(String str) {
        return this.f53043a.get(str);
    }

    public void put(String str, Object obj) {
        this.f53043a.put(str, obj);
    }

    public Object remove(String str) {
        return this.f53043a.remove(str);
    }
}
