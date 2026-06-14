package org.slf4j.helpers;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes3.dex */
public class b implements vd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f81489a = new ConcurrentHashMap();

    @Override // vd.b
    public boolean detachMarker(String str) {
        return (str == null || this.f81489a.remove(str) == null) ? false : true;
    }

    @Override // vd.b
    public boolean exists(String str) {
        if (str == null) {
            return false;
        }
        return this.f81489a.containsKey(str);
    }

    @Override // vd.b
    public Marker getDetachedMarker(String str) {
        return new BasicMarker(str);
    }

    @Override // vd.b
    public Marker getMarker(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Marker name cannot be null");
        }
        Marker marker = (Marker) this.f81489a.get(str);
        if (marker != null) {
            return marker;
        }
        BasicMarker basicMarker = new BasicMarker(str);
        Marker marker2 = (Marker) this.f81489a.putIfAbsent(str, basicMarker);
        return marker2 != null ? marker2 : basicMarker;
    }
}
