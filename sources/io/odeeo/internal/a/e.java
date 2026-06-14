package io.odeeo.internal.a;

import android.annotation.SuppressLint;
import android.os.Build;
import io.odeeo.internal.a.c;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements c.b {
    @Override // io.odeeo.internal.a.c.b
    public void loadLibrary(String str) {
        System.loadLibrary(str);
    }

    @Override // io.odeeo.internal.a.c.b
    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    public void loadPath(String str) {
        System.load(str);
    }

    @Override // io.odeeo.internal.a.c.b
    public String mapLibraryName(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // io.odeeo.internal.a.c.b
    public String[] supportedAbis() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !f.isEmpty(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // io.odeeo.internal.a.c.b
    public String unmapLibraryName(String str) {
        return str.substring(3, str.length() - 3);
    }
}
