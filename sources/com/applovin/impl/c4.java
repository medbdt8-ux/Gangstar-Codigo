package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f7028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f7030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f7031e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Deque f7032f = new ArrayDeque();

    public c4(com.applovin.impl.sdk.k kVar) {
        this.f7027a = (String) kVar.a(x4.f9971u4);
        this.f7028b = kVar.c(x4.f9979v4);
        this.f7029c = ((Integer) kVar.a(x4.f9987w4)).intValue();
    }

    public Long a() {
        return this.f7030d;
    }

    public Deque b() {
        return this.f7032f;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str) || this.f7029c <= 0) {
            return;
        }
        Map map = (Map) this.f7031e.remove(str);
        if (CollectionUtils.isEmpty(map)) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("cc_ms", Long.valueOf(System.currentTimeMillis()));
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            if (!CollectionUtils.isEmpty(list)) {
                Iterator it = list.iterator();
                long jLongValue = 0;
                while (it.hasNext()) {
                    jLongValue += ((Long) it.next()).longValue();
                }
                map2.put((String) entry.getKey(), Long.valueOf(jLongValue / ((long) list.size())));
            }
        }
        if (this.f7032f.size() == this.f7029c) {
            this.f7032f.pollLast();
        }
        this.f7032f.addFirst(map2);
    }

    public void b(long j10, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (!CollectionUtils.isEmpty(this.f7028b) && this.f7029c > 0) {
            Iterator it = this.f7028b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str3 = (String) it.next();
                if (StringUtils.isValidString(str3) && str.endsWith(str3)) {
                    a(j10, str3, str2);
                    break;
                }
            }
        }
        if (StringUtils.isValidString(this.f7027a) && str.endsWith(this.f7027a)) {
            this.f7030d = Long.valueOf(j10);
        }
    }

    private void a(long j10, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        Map map = (Map) this.f7031e.get(str2);
        if (map == null) {
            map = new HashMap();
            this.f7031e.put(str2, map);
        }
        List arrayList = (List) map.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(str, arrayList);
        }
        arrayList.add(Long.valueOf(j10));
    }
}
