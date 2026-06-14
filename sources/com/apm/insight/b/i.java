package com.apm.insight.b;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f6253a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f6254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f6255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Printer f6256d;

    public interface a {
    }

    static class b implements Printer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<Printer> f6257a = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<Printer> f6260d = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<Printer> f6258b = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f6261e = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f6259c = false;

        b() {
        }

        @Override // android.util.Printer
        public final void println(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            i.b();
            if (str.charAt(0) == '>' && this.f6259c) {
                for (Printer printer : this.f6258b) {
                    if (!this.f6257a.contains(printer)) {
                        this.f6257a.add(printer);
                    }
                }
                this.f6258b.clear();
                this.f6259c = false;
            }
            if (this.f6257a.size() > i.f6253a) {
                Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
            }
            for (Printer printer2 : this.f6257a) {
                if (printer2 != null) {
                    printer2.println(str);
                }
            }
            str.charAt(0);
            i.b();
        }
    }

    public static void a() {
        if (f6255c) {
            return;
        }
        f6255c = true;
        f6254b = new b();
        Printer printerD = d();
        f6256d = printerD;
        if (printerD != null) {
            f6254b.f6257a.add(printerD);
        }
        if (com.apm.insight.e.s()) {
            Looper.getMainLooper().setMessageLogging(f6254b);
        }
    }

    static /* synthetic */ a b() {
        return null;
    }

    private static Printer d() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Printer printer) {
        if (printer == null || f6254b.f6258b.contains(printer)) {
            return;
        }
        f6254b.f6258b.add(printer);
        f6254b.f6259c = true;
    }
}
