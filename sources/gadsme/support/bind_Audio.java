package gadsme.support;

import gadsme.bind.Support;

/* JADX INFO: loaded from: classes8.dex */
class bind_Audio {

    public static class bind_Result {
        Object value = null;

        private bind_Result() {
        }
    }

    public static native void callN_BooleanBooleanDoubleDoubleVoid(String str, int i10, int i11, double d10, double d11);

    public static native void callN_BooleanStringVoid(String str, int i10, String str2);

    public static native void callN_DoubleVoid(String str, double d10);

    public static native void callN_StringIntegerVoid(String str, String str2, int i10);

    public static native void callN_StringVoid(String str, String str2);

    public static double getSLastResolvedAudioVolume() {
        if (Support.isUIThread()) {
            return Audio.sLastResolvedAudioVolume;
        }
        final Support.BindResult bindResult = new Support.BindResult();
        Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Audio.12
            @Override // java.lang.Runnable
            public void run() {
                synchronized (bindResult) {
                    try {
                        bindResult.value = Double.valueOf(bind_Audio.getSLastResolvedAudioVolume());
                    } finally {
                    }
                    Support.BindResult bindResult2 = bindResult;
                    bindResult2.resolved = true;
                    bindResult2.notifyAll();
                }
            }
        });
        synchronized (bindResult) {
            try {
                if (!bindResult.resolved) {
                    try {
                        bindResult.wait();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ((Double) bindResult.value).doubleValue();
    }

    public static void load(final int i10, final String str, final int i11, final String str2, final String str3, final String str4) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Audio.1
                @Override // java.lang.Runnable
                public void run() {
                    bind_Audio.load(i10, str, i11, str2, str3, str4);
                }
            });
            return;
        }
        boolean z10 = i11 != 0;
        final Support.HObject hObject = str2 == null ? null : new Support.HObject(str2);
        Support.Func4<Boolean, Boolean, Double, Double, Void> func4 = str2 == null ? null : new Support.Func4<Boolean, Boolean, Double, Double, Void>() { // from class: gadsme.support.bind_Audio.2
            @Override // gadsme.bind.Support.Func4
            public Void run(Boolean bool, Boolean bool2, Double d10, Double d11) {
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = bool2.booleanValue();
                final double dDoubleValue = d10.doubleValue();
                final double dDoubleValue2 = d11.doubleValue();
                final int i12 = zBooleanValue ? 1 : 0;
                final int i13 = zBooleanValue2 ? 1 : 0;
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Audio.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Audio.callN_BooleanBooleanDoubleDoubleVoid(hObject.address, i12, i13, dDoubleValue, dDoubleValue2);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject2 = str3 == null ? null : new Support.HObject(str3);
        Support.Func1<String, Void> func1 = str3 == null ? null : new Support.Func1<String, Void>() { // from class: gadsme.support.bind_Audio.3
            @Override // gadsme.bind.Support.Func1
            public Void run(final String str5) {
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Audio.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Audio.callN_StringVoid(hObject2.address, str5);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject3 = str4 == null ? null : new Support.HObject(str4);
        Audio.load(i10, str, z10, func4, func1, str4 != null ? new Support.Func2<String, Integer, Void>() { // from class: gadsme.support.bind_Audio.4
            @Override // gadsme.bind.Support.Func2
            public Void run(final String str5, Integer num) {
                final int iIntValue = num.intValue();
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Audio.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Audio.callN_StringIntegerVoid(hObject3.address, str5, iIntValue);
                    }
                });
                return null;
            }
        } : null);
    }

    public static void pause(final int i10) {
        if (Support.isUIThread()) {
            Audio.pause(i10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Audio.6
                @Override // java.lang.Runnable
                public void run() {
                    bind_Audio.pause(i10);
                }
            });
        }
    }

    public static void play(final int i10) {
        if (Support.isUIThread()) {
            Audio.play(i10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Audio.5
                @Override // java.lang.Runnable
                public void run() {
                    bind_Audio.play(i10);
                }
            });
        }
    }

    public static void release(final int i10, final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Audio.8
                @Override // java.lang.Runnable
                public void run() {
                    bind_Audio.release(i10, str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Audio.release(i10, str != null ? new Support.Func2<Boolean, String, Void>() { // from class: gadsme.support.bind_Audio.9
                @Override // gadsme.bind.Support.Func2
                public Void run(Boolean bool, final String str2) {
                    final int i11 = bool.booleanValue() ? 1 : 0;
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Audio.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Audio.callN_BooleanStringVoid(hObject.address, i11, str2);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void resolveDeviceAudioVolume(final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Audio.10
                @Override // java.lang.Runnable
                public void run() {
                    bind_Audio.resolveDeviceAudioVolume(str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Audio.resolveDeviceAudioVolume(str != null ? new Support.Func1<Double, Void>() { // from class: gadsme.support.bind_Audio.11
                @Override // gadsme.bind.Support.Func1
                public Void run(Double d10) {
                    final double dDoubleValue = d10.doubleValue();
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Audio.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Audio.callN_DoubleVoid(hObject.address, dDoubleValue);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void setAudioVolumeAndPan(final int i10, final double d10, final double d11) {
        if (Support.isUIThread()) {
            Audio.setAudioVolumeAndPan(i10, d10, d11);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Audio.7
                @Override // java.lang.Runnable
                public void run() {
                    bind_Audio.setAudioVolumeAndPan(i10, d10, d11);
                }
            });
        }
    }

    public static void setSLastResolvedAudioVolume(final double d10) {
        if (Support.isUIThread()) {
            Audio.sLastResolvedAudioVolume = d10;
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Audio.13
                @Override // java.lang.Runnable
                public void run() {
                    bind_Audio.setSLastResolvedAudioVolume(d10);
                }
            });
        }
    }
}
