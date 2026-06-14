package org.slf4j.helpers;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ThreadLocal f81511a = new ThreadLocal();

    public void clearDequeByKey(String str) {
        Map map;
        Deque deque;
        if (str == null || (map = (Map) this.f81511a.get()) == null || (deque = (Deque) map.get(str)) == null) {
            return;
        }
        deque.clear();
    }

    public Deque<String> getCopyOfDequeByKey(String str) {
        Map map;
        Deque deque;
        if (str == null || (map = (Map) this.f81511a.get()) == null || (deque = (Deque) map.get(str)) == null) {
            return null;
        }
        return new ArrayDeque(deque);
    }

    public String popByKey(String str) {
        Map map;
        Deque deque;
        if (str == null || (map = (Map) this.f81511a.get()) == null || (deque = (Deque) map.get(str)) == null) {
            return null;
        }
        return (String) deque.pop();
    }

    public void pushByKey(String str, String str2) {
        if (str == null) {
            return;
        }
        Map map = (Map) this.f81511a.get();
        if (map == null) {
            map = new HashMap();
            this.f81511a.set(map);
        }
        Deque arrayDeque = (Deque) map.get(str);
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
        }
        arrayDeque.push(str2);
        map.put(str, arrayDeque);
    }
}
