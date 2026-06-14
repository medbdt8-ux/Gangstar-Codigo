package io.odeeo.internal.a;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes10.dex */
public class c {

    public interface a {
        void installLibrary(Context context, String[] strArr, String str, File file, io.odeeo.internal.a.d dVar);
    }

    public interface b {
        void loadLibrary(String str);

        void loadPath(String str);

        String mapLibraryName(String str);

        String[] supportedAbis();

        String unmapLibraryName(String str);
    }

    /* JADX INFO: renamed from: io.odeeo.internal.a.c$c, reason: collision with other inner class name */
    public interface InterfaceC0940c {
        void failure(Throwable th);

        void success();
    }

    public interface d {
        void log(String str);
    }

    public static io.odeeo.internal.a.d force() {
        return new io.odeeo.internal.a.d().force();
    }

    public static void loadLibrary(Context context, String str) {
        loadLibrary(context, str, null, null);
    }

    public static io.odeeo.internal.a.d log(d dVar) {
        return new io.odeeo.internal.a.d().log(dVar);
    }

    public static io.odeeo.internal.a.d recursively() {
        return new io.odeeo.internal.a.d().recursively();
    }

    public static void loadLibrary(Context context, String str, String str2) {
        loadLibrary(context, str, str2, null);
    }

    public static void loadLibrary(Context context, String str, InterfaceC0940c interfaceC0940c) {
        loadLibrary(context, str, null, interfaceC0940c);
    }

    public static void loadLibrary(Context context, String str, String str2, InterfaceC0940c interfaceC0940c) {
        new io.odeeo.internal.a.d().loadLibrary(context, str, str2, interfaceC0940c);
    }
}
