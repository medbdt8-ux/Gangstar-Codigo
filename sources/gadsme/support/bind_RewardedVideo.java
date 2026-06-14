package gadsme.support;

import gadsme.bind.Support;

/* JADX INFO: loaded from: classes8.dex */
class bind_RewardedVideo {

    public static class bind_Result {
        Object value = null;

        private bind_Result() {
        }
    }

    public static native void callN_BooleanBooleanDoubleDoubleVoid(String str, int i10, int i11, double d10, double d11);

    public static native void callN_BooleanStringVoid(String str, int i10, String str2);

    public static native void callN_BooleanVoid(String str, int i10);

    public static native void callN_StringIntegerVoid(String str, String str2, int i10);

    public static native void callN_StringVoid(String str, String str2);

    public static native void callN_Void(String str);

    public static void close(final int i10) {
        if (Support.isUIThread()) {
            RewardedVideo.close(i10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.13
                @Override // java.lang.Runnable
                public void run() {
                    bind_RewardedVideo.close(i10);
                }
            });
        }
    }

    public static void destroy(final int i10, final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.16
                @Override // java.lang.Runnable
                public void run() {
                    bind_RewardedVideo.destroy(i10, str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            RewardedVideo.destroy(i10, str != null ? new Support.Func2<Boolean, String, Void>() { // from class: gadsme.support.bind_RewardedVideo.17
                @Override // gadsme.bind.Support.Func2
                public Void run(Boolean bool, final String str2) {
                    final int i11 = bool.booleanValue() ? 1 : 0;
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.17.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_RewardedVideo.callN_BooleanStringVoid(hObject.address, i11, str2);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void load(final int i10, final String str, final int i11, final int i12, final double d10, final String str2, final String str3, final int i13, final int i14, final int i15, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9) {
        String str10;
        Support.Func1<String, Void> func1;
        Support.Func2<String, Integer, Void> func2;
        String str11;
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.3
                @Override // java.lang.Runnable
                public void run() {
                    bind_RewardedVideo.load(i10, str, i11, i12, d10, str2, str3, i13, i14, i15, str4, str5, str6, str7, str8, str9);
                }
            });
            return;
        }
        boolean z10 = i11 != 0;
        boolean z11 = i15 != 0;
        final Support.HObject hObject = str4 == null ? null : new Support.HObject(str4);
        Support.Func4<Boolean, Boolean, Double, Double, Void> func4 = str4 == null ? null : new Support.Func4<Boolean, Boolean, Double, Double, Void>() { // from class: gadsme.support.bind_RewardedVideo.4
            @Override // gadsme.bind.Support.Func4
            public Void run(Boolean bool, Boolean bool2, Double d11, Double d12) {
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = bool2.booleanValue();
                final double dDoubleValue = d11.doubleValue();
                final double dDoubleValue2 = d12.doubleValue();
                final int i16 = zBooleanValue ? 1 : 0;
                final int i17 = zBooleanValue2 ? 1 : 0;
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_RewardedVideo.callN_BooleanBooleanDoubleDoubleVoid(hObject.address, i16, i17, dDoubleValue, dDoubleValue2);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject2 = str5 == null ? null : new Support.HObject(str5);
        Support.Func0<Void> func0 = str5 == null ? null : new Support.Func0<Void>() { // from class: gadsme.support.bind_RewardedVideo.5
            @Override // gadsme.bind.Support.Func0
            public Void run() {
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_RewardedVideo.callN_Void(hObject2.address);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject3 = str6 == null ? null : new Support.HObject(str6);
        Support.Func1<Boolean, Void> func12 = str6 == null ? null : new Support.Func1<Boolean, Void>() { // from class: gadsme.support.bind_RewardedVideo.6
            @Override // gadsme.bind.Support.Func1
            public Void run(Boolean bool) {
                final int i16 = bool.booleanValue() ? 1 : 0;
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_RewardedVideo.callN_BooleanVoid(hObject3.address, i16);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject4 = str7 == null ? null : new Support.HObject(str7);
        if (str7 == null) {
            str10 = str8;
            func1 = null;
        } else {
            Support.Func1<String, Void> func13 = new Support.Func1<String, Void>() { // from class: gadsme.support.bind_RewardedVideo.7
                @Override // gadsme.bind.Support.Func1
                public Void run(final String str12) {
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_RewardedVideo.callN_StringVoid(hObject4.address, str12);
                        }
                    });
                    return null;
                }
            };
            str10 = str8;
            func1 = func13;
        }
        final Support.HObject hObject5 = str10 == null ? null : new Support.HObject(str10);
        if (str10 == null) {
            str11 = str9;
            func2 = null;
        } else {
            func2 = new Support.Func2<String, Integer, Void>() { // from class: gadsme.support.bind_RewardedVideo.8
                @Override // gadsme.bind.Support.Func2
                public Void run(final String str12, Integer num) {
                    final int iIntValue = num.intValue();
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_RewardedVideo.callN_StringIntegerVoid(hObject5.address, str12, iIntValue);
                        }
                    });
                    return null;
                }
            };
            str11 = str9;
        }
        final Support.HObject hObject6 = str11 == null ? null : new Support.HObject(str11);
        RewardedVideo.load(i10, str, z10, i12, d10, str2, str3, i13, i14, z11, func4, func0, func12, func1, func2, str11 != null ? new Support.Func1<String, Void>() { // from class: gadsme.support.bind_RewardedVideo.9
            @Override // gadsme.bind.Support.Func1
            public Void run(final String str12) {
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_RewardedVideo.callN_StringVoid(hObject6.address, str12);
                    }
                });
                return null;
            }
        } : null);
    }

    public static void pause(final int i10) {
        if (Support.isUIThread()) {
            RewardedVideo.pause(i10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.12
                @Override // java.lang.Runnable
                public void run() {
                    bind_RewardedVideo.pause(i10);
                }
            });
        }
    }

    public static void play(final int i10) {
        if (Support.isUIThread()) {
            RewardedVideo.play(i10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.11
                @Override // java.lang.Runnable
                public void run() {
                    bind_RewardedVideo.play(i10);
                }
            });
        }
    }

    public static void setAudioVolume(final int i10, final double d10) {
        if (Support.isUIThread()) {
            RewardedVideo.setAudioVolume(i10, d10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.15
                @Override // java.lang.Runnable
                public void run() {
                    bind_RewardedVideo.setAudioVolume(i10, d10);
                }
            });
        }
    }

    public static void setupCloseIcon(final String str, final String str2) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.1
                @Override // java.lang.Runnable
                public void run() {
                    bind_RewardedVideo.setupCloseIcon(str, str2);
                }
            });
        } else {
            final Support.HObject hObject = str2 == null ? null : new Support.HObject(str2);
            RewardedVideo.setupCloseIcon(str, str2 != null ? new Support.Func1<Boolean, Void>() { // from class: gadsme.support.bind_RewardedVideo.2
                @Override // gadsme.bind.Support.Func1
                public Void run(Boolean bool) {
                    final int i10 = bool.booleanValue() ? 1 : 0;
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_RewardedVideo.callN_BooleanVoid(hObject.address, i10);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void show(final int i10) {
        if (Support.isUIThread()) {
            RewardedVideo.show(i10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.10
                @Override // java.lang.Runnable
                public void run() {
                    bind_RewardedVideo.show(i10);
                }
            });
        }
    }

    public static void showCloseButton(final int i10) {
        if (Support.isUIThread()) {
            RewardedVideo.showCloseButton(i10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_RewardedVideo.14
                @Override // java.lang.Runnable
                public void run() {
                    bind_RewardedVideo.showCloseButton(i10);
                }
            });
        }
    }
}
