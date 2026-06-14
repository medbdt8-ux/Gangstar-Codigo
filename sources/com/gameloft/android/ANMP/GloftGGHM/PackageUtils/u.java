package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Vibrator f19504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static m6.a f19505g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19508c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f19510e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f19506a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19507b = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f19509d = "com.zui.legion.light";

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long[] f19511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f19512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        VibrationEffect f19513c;

        a(long[] jArr, int[] iArr) {
            this.f19511a = (long[]) jArr.clone();
            int[] iArr2 = (int[]) iArr.clone();
            this.f19512b = iArr2;
            if (Build.VERSION.SDK_INT >= 26) {
                this.f19513c = VibrationEffect.createWaveform(this.f19511a, iArr2, -1);
            }
        }
    }

    public u(Context context) {
        f19504f = (Vibrator) context.getSystemService("vibrator");
        f19505g = new m6.a(context);
        this.f19508c = context.getPackageManager().hasSystemFeature(this.f19509d);
        this.f19510e = context;
    }

    public synchronized void PlayRGBLight(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (this.f19508c) {
            NotificationManager notificationManager = (NotificationManager) this.f19510e.getSystemService("notification");
            try {
                try {
                    try {
                        Class<?> cls = Class.forName("android.app.NotificationManager");
                        Class cls2 = Integer.TYPE;
                        cls.getMethod("setYLightFlashing", cls2, cls2, cls2, cls2, cls2, cls2).invoke(notificationManager, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15));
                    } catch (InvocationTargetException e10) {
                        e10.printStackTrace();
                    }
                } catch (IllegalAccessException e11) {
                    e11.printStackTrace();
                }
            } catch (ClassNotFoundException e12) {
                e12.printStackTrace();
            } catch (NoSuchMethodException e13) {
                e13.printStackTrace();
            }
        }
    }

    public synchronized void PlayStereoVibrateFX(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10) {
        try {
            m6.a aVar = f19505g;
            if (aVar == null || !aVar.hasDualVibrator()) {
                int i16 = Build.VERSION.SDK_INT;
                if (i16 >= 26) {
                    f19504f.vibrate(VibrationEffect.createOneShot(150L, 10));
                } else if (i16 <= 26) {
                    f19504f.vibrate(200L);
                }
            } else {
                f19505g.startVibrationOrFail(i10, i11, i12, i13, i14, i15, z10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void PlayVibrateFX(int i10, float f10, float f11, int i11) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                a aVar = (a) this.f19506a.get(i10);
                if (f11 == 1.0f || f10 == 1.0f || i11 <= 0) {
                    f19504f.cancel();
                    f19504f.vibrate(aVar.f19513c);
                } else {
                    long[] jArr = aVar.f19511a;
                    int length = jArr.length;
                    long[] jArr2 = (long[]) jArr.clone();
                    if (f11 != 1.0f) {
                        for (int i12 = 0; i12 < length; i12++) {
                            jArr2[i12] = (long) (jArr2[i12] * f11);
                        }
                    }
                    int[] iArr = (int[]) aVar.f19512b.clone();
                    if (f10 != 1.0f) {
                        for (int i13 = 0; i13 < length; i13++) {
                            iArr[i13] = (int) (iArr[i13] * f10);
                        }
                    }
                    int i14 = i11 + 1;
                    int i15 = length * i14;
                    long[] jArr3 = new long[i15];
                    int[] iArr2 = new int[i15];
                    for (int i16 = 0; i16 < i14; i16++) {
                        int i17 = length * i16;
                        System.arraycopy(jArr2, 0, jArr3, i17, length);
                        System.arraycopy(iArr, 0, iArr2, i17, length);
                    }
                    vibratePatternWithAmplitudes(jArr3, iArr2);
                }
            } else {
                f19504f.vibrate(200L);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public int RegisterHapticEffect(long[] jArr, int[] iArr) {
        a aVar = new a(jArr, iArr);
        this.f19506a.add(aVar);
        return this.f19506a.indexOf(aVar);
    }

    public void StopRGBLight(int i10) {
        if (this.f19508c) {
            try {
                Class.forName("android.app.NotificationManager").getMethod("turnYLightOff", Integer.TYPE).invoke((NotificationManager) this.f19510e.getSystemService("notification"), Integer.valueOf(i10));
            } catch (ClassNotFoundException e10) {
                e10.printStackTrace();
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
            } catch (NoSuchMethodException e12) {
                e12.printStackTrace();
            } catch (InvocationTargetException e13) {
                e13.printStackTrace();
            }
        }
    }

    public void StopVibrateFX() {
        m6.a aVar = f19505g;
        if (aVar == null || !aVar.hasDualVibrator()) {
            f19504f.cancel();
        } else {
            f19505g.cancelVibration();
        }
    }

    public boolean isAmplitudeSupported() {
        Vibrator vibrator;
        return Build.VERSION.SDK_INT >= 26 && (vibrator = f19504f) != null && vibrator.hasAmplitudeControl() && f19504f.hasVibrator();
    }

    public boolean isDualVibratorSupported() {
        m6.a aVar = f19505g;
        if (aVar != null) {
            return aVar.hasDualVibrator();
        }
        return false;
    }

    public boolean isVibrationSupported() {
        Vibrator vibrator = f19504f;
        if (vibrator != null) {
            return vibrator.hasVibrator();
        }
        return false;
    }

    public void vibrateOneShot(long j10, int... iArr) {
        int i10;
        f19504f.cancel();
        if (Build.VERSION.SDK_INT < 26) {
            f19504f.vibrate(j10);
            return;
        }
        if (iArr.length > 0) {
            i10 = Integer.parseInt(iArr[0] + "");
        } else {
            i10 = -1;
        }
        f19504f.vibrate(VibrationEffect.createOneShot(j10, i10));
    }

    public void vibratePatternOnly(long[] jArr) {
        if (Build.VERSION.SDK_INT < 26) {
            f19504f.vibrate(jArr, -1);
        } else {
            f19504f.vibrate(VibrationEffect.createWaveform(jArr, -1));
        }
    }

    public void vibratePatternWithAmplitudes(long[] jArr, int[] iArr) {
        f19504f.cancel();
        if (Build.VERSION.SDK_INT < 26) {
            f19504f.vibrate(jArr, -1);
        } else {
            f19504f.vibrate(VibrationEffect.createWaveform(jArr, iArr, -1));
        }
    }
}
