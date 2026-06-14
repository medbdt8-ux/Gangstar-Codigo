package org.slf4j.helpers;

import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class a implements wd.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f81486a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InheritableThreadLocal f81487b = new C1107a();

    /* JADX INFO: renamed from: org.slf4j.helpers.a$a, reason: collision with other inner class name */
    class C1107a extends InheritableThreadLocal {
        C1107a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.InheritableThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map childValue(Map map) {
            if (map == null) {
                return null;
            }
            return new HashMap(map);
        }
    }

    @Override // wd.d
    public void clear() {
        Map map = (Map) this.f81487b.get();
        if (map != null) {
            map.clear();
            this.f81487b.remove();
        }
    }

    @Override // wd.d
    public void clearDequeByKey(String str) {
        this.f81486a.clearDequeByKey(str);
    }

    @Override // wd.d
    public String get(String str) {
        Map map = (Map) this.f81487b.get();
        if (map == null || str == null) {
            return null;
        }
        return (String) map.get(str);
    }

    @Override // wd.d
    public Map<String, String> getCopyOfContextMap() {
        Map map = (Map) this.f81487b.get();
        if (map != null) {
            return new HashMap(map);
        }
        return null;
    }

    @Override // wd.d
    public Deque<String> getCopyOfDequeByKey(String str) {
        return this.f81486a.getCopyOfDequeByKey(str);
    }

    public Set<String> getKeys() {
        Map map = (Map) this.f81487b.get();
        if (map != null) {
            return map.keySet();
        }
        return null;
    }

    @Override // wd.d
    public String popByKey(String str) {
        return this.f81486a.popByKey(str);
    }

    @Override // wd.d
    public void pushByKey(String str, String str2) {
        this.f81486a.pushByKey(str, str2);
    }

    @Override // wd.d
    public void put(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("key cannot be null");
        }
        Map map = (Map) this.f81487b.get();
        if (map == null) {
            map = new HashMap();
            this.f81487b.set(map);
        }
        map.put(str, str2);
    }

    @Override // wd.d
    public void remove(String str) {
        Map map = (Map) this.f81487b.get();
        if (map != null) {
            map.remove(str);
        }
    }

    @Override // wd.d
    public void setContextMap(Map<String, String> map) {
        this.f81487b.set(map != null ? new HashMap(map) : null);
    }
}
