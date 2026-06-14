package gadsme.support;

import gadsme.bind.Support;

/* JADX INFO: loaded from: classes8.dex */
class bind_Video {

    public static class bind_Result {
        Object value = null;

        private bind_Result() {
        }
    }

    public static native void callN_BooleanBooleanDoubleDoubleVoid(String str, int i10, int i11, double d10, double d11);

    public static native void callN_BooleanStringVoid(String str, int i10, String str2);

    public static native void callN_IntegerIntegerIntegerVoid(String str, int i10, int i11, int i12);

    public static native void callN_StringIntegerVoid(String str, String str2, int i10);

    public static native void callN_StringVoid(String str, String str2);

    public static void load(final int i10, final int i11, final int i12, final int i13, final String str, final int i14, final String str2, final String str3, final String str4, final String str5) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Video.1
                @Override // java.lang.Runnable
                public void run() {
                    bind_Video.load(i10, i11, i12, i13, str, i14, str2, str3, str4, str5);
                }
            });
            return;
        }
        boolean z10 = i14 != 0;
        final Support.HObject hObject = str2 == null ? null : new Support.HObject(str2);
        Support.Func4<Boolean, Boolean, Double, Double, Void> func4 = str2 == null ? null : new Support.Func4<Boolean, Boolean, Double, Double, Void>() { // from class: gadsme.support.bind_Video.2
            @Override // gadsme.bind.Support.Func4
            public Void run(Boolean bool, Boolean bool2, Double d10, Double d11) {
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = bool2.booleanValue();
                final double dDoubleValue = d10.doubleValue();
                final double dDoubleValue2 = d11.doubleValue();
                final int i15 = zBooleanValue ? 1 : 0;
                final int i16 = zBooleanValue2 ? 1 : 0;
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Video.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Video.callN_BooleanBooleanDoubleDoubleVoid(hObject.address, i15, i16, dDoubleValue, dDoubleValue2);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject2 = str3 == null ? null : new Support.HObject(str3);
        Support.Func3<Integer, Integer, Integer, Void> func3 = str3 == null ? null : new Support.Func3<Integer, Integer, Integer, Void>() { // from class: gadsme.support.bind_Video.3
            @Override // gadsme.bind.Support.Func3
            public Void run(Integer num, Integer num2, Integer num3) {
                final int iIntValue = num.intValue();
                final int iIntValue2 = num2.intValue();
                final int iIntValue3 = num3.intValue();
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Video.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Video.callN_IntegerIntegerIntegerVoid(hObject2.address, iIntValue, iIntValue2, iIntValue3);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject3 = str4 == null ? null : new Support.HObject(str4);
        Support.Func1<String, Void> func1 = str4 == null ? null : new Support.Func1<String, Void>() { // from class: gadsme.support.bind_Video.4
            @Override // gadsme.bind.Support.Func1
            public Void run(final String str6) {
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Video.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Video.callN_StringVoid(hObject3.address, str6);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject4 = str5 == null ? null : new Support.HObject(str5);
        Video.load(i10, i11, i12, i13, str, z10, func4, func3, func1, str5 != null ? new Support.Func2<String, Integer, Void>() { // from class: gadsme.support.bind_Video.5
            @Override // gadsme.bind.Support.Func2
            public Void run(final String str6, Integer num) {
                final int iIntValue = num.intValue();
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Video.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Video.callN_StringIntegerVoid(hObject4.address, str6, iIntValue);
                    }
                });
                return null;
            }
        } : null);
    }

    public static void pause(final int i10) {
        if (Support.isUIThread()) {
            Video.pause(i10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Video.7
                @Override // java.lang.Runnable
                public void run() {
                    bind_Video.pause(i10);
                }
            });
        }
    }

    public static void play(final int i10) {
        if (Support.isUIThread()) {
            Video.play(i10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Video.6
                @Override // java.lang.Runnable
                public void run() {
                    bind_Video.play(i10);
                }
            });
        }
    }

    public static void release(final int i10, final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Video.9
                @Override // java.lang.Runnable
                public void run() {
                    bind_Video.release(i10, str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Video.release(i10, str != null ? new Support.Func2<Boolean, String, Void>() { // from class: gadsme.support.bind_Video.10
                @Override // gadsme.bind.Support.Func2
                public Void run(Boolean bool, final String str2) {
                    final int i11 = bool.booleanValue() ? 1 : 0;
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Video.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Video.callN_BooleanStringVoid(hObject.address, i11, str2);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void requestBitmapRender(final int i10) {
        if (Support.isUIThread()) {
            Video.requestBitmapRender(i10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Video.11
                @Override // java.lang.Runnable
                public void run() {
                    bind_Video.requestBitmapRender(i10);
                }
            });
        }
    }

    public static void setAudioVolumeAndPan(final int i10, final double d10, final double d11) {
        if (Support.isUIThread()) {
            Video.setAudioVolumeAndPan(i10, d10, d11);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Video.8
                @Override // java.lang.Runnable
                public void run() {
                    bind_Video.setAudioVolumeAndPan(i10, d10, d11);
                }
            });
        }
    }
}
