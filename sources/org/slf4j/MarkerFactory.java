package org.slf4j;

import org.slf4j.helpers.Reporter;
import vd.b;
import wd.e;

/* JADX INFO: loaded from: classes10.dex */
public class MarkerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static b f81440a;

    static {
        e eVarK = LoggerFactory.k();
        if (eVarK != null) {
            f81440a = eVarK.getMarkerFactory();
            return;
        }
        Reporter.error("Failed to find provider");
        Reporter.error("Defaulting to BasicMarkerFactory.");
        f81440a = new org.slf4j.helpers.b();
    }

    public static Marker getDetachedMarker(String str) {
        return f81440a.getDetachedMarker(str);
    }

    public static b getIMarkerFactory() {
        return f81440a;
    }

    public static Marker getMarker(String str) {
        return f81440a.getMarker(str);
    }
}
