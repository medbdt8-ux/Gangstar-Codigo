package com.gameloft.android.ANMP.GloftGGHM.GLUtils.controller;

import android.view.InputDevice;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.core.view.InputDeviceCompat;
import io.bidmachine.protobuf.ErrorReason;
import java.util.ArrayList;
import java.util.List;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class StandardHIDController {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static StandardHIDController f19314f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static TimerTask f19315g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f19316h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f19317i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19319b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f19320c = {102, 103, 100, 99, 96, 97, 106, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, 4, 109, 108, 98, 101};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f19321d = {11, 12, 13, 15, 14, 16, 20, 21, 19, 18, 17, 22, 23};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f19322e = new ArrayList();

    class a extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f19323a;

        a(int i10) {
            this.f19323a = i10;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            while (StandardHIDController.f19317i) {
                try {
                    if (StandardHIDController.f19316h) {
                        StandardHIDController.CheckForJoysticks();
                    }
                    Thread.sleep(this.f19323a * 1000);
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    private StandardHIDController(InputDevice inputDevice) {
        this.f19318a = inputDevice.getId();
        m(this.f19320c);
        l(inputDevice);
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void CheckForJoysticks() {
        InputDevice inputDeviceFindBySource = findBySource(InputDeviceCompat.SOURCE_JOYSTICK);
        StandardHIDController standardHIDController = f19314f;
        if (standardHIDController == null) {
            if (inputDeviceFindBySource == null) {
                return;
            }
            ControllerConnected(inputDeviceFindBySource);
        } else if (inputDeviceFindBySource == null) {
            ControllerDisconnected();
        } else {
            if (standardHIDController.f19318a == inputDeviceFindBySource.getId()) {
                return;
            }
            ControllerDisconnected();
        }
    }

    private static void ControllerConnected(InputDevice inputDevice) {
        f19314f = new StandardHIDController(inputDevice);
        String name = inputDevice.getName();
        if (name.length() <= 0 || !name.toLowerCase().equals("wireless controller") || inputDevice.getSources() != 16778513) {
            NativeBridgeHIDControllers.NativeControllerConnected(inputDevice.getName());
            return;
        }
        NativeBridgeHIDControllers.NativeControllerConnected(name + " PS4");
    }

    private static void ControllerDisconnected() {
        f19314f = null;
        System.gc();
        NativeBridgeHIDControllers.NativeControllerDisconnected();
    }

    public static boolean HandleInputEventPressed(KeyEvent keyEvent) {
        StandardHIDController standardHIDController = f19314f;
        if (standardHIDController == null || keyEvent == null) {
            return false;
        }
        return standardHIDController.g(keyEvent);
    }

    public static boolean HandleInputEventReleased(KeyEvent keyEvent) {
        StandardHIDController standardHIDController = f19314f;
        if (standardHIDController == null || keyEvent == null) {
            return false;
        }
        return standardHIDController.h(keyEvent);
    }

    public static boolean HandleMotionEvent(MotionEvent motionEvent) {
        StandardHIDController standardHIDController = f19314f;
        if (standardHIDController == null) {
            return false;
        }
        return standardHIDController.i(motionEvent);
    }

    public static void PauseControllerListener() {
        f19316h = false;
    }

    public static void ResumeControllerListener() {
        f19316h = true;
    }

    public static void StartControllerListener(int i10) {
        f19317i = true;
        if (f19315g == null) {
            f19315g = new a(i10);
            Executors.newSingleThreadScheduledExecutor().schedule(f19315g, 0L, TimeUnit.SECONDS);
        }
    }

    public static void StopControllerListener() {
        f19317i = false;
        f19315g = null;
    }

    private b a(int i10, int i11, boolean z10) {
        b bVarE = e(i11);
        a aVar = null;
        if (bVarE == null) {
            b bVar = new b(this, aVar);
            bVar.f19327d = 0.0d;
            d(i10 * (-1), i11, bVar);
            return bVar;
        }
        if (!z10) {
            return bVarE;
        }
        j(bVarE);
        b bVar2 = new b(this, aVar);
        bVar2.f19327d = 0.0d;
        d(i10 * (-1), i11, bVar2);
        return bVar2;
    }

    private b b(InputDevice.MotionRange motionRange, int i10, boolean z10) {
        b bVarE = e(i10);
        a aVar = null;
        if (bVarE == null) {
            b bVar = new b(this, aVar);
            bVar.f19327d = motionRange.getFlat() + motionRange.getFuzz();
            d(motionRange.getAxis(), i10, bVar);
            return bVar;
        }
        if (!z10) {
            return bVarE;
        }
        j(bVarE);
        b bVar2 = new b(this, aVar);
        bVar2.f19327d = motionRange.getFlat() + motionRange.getFuzz();
        d(motionRange.getAxis(), i10, bVar2);
        return bVar2;
    }

    private boolean c(float f10, b bVar) {
        if (Math.abs(f10) > bVar.f19327d) {
            double d10 = f10;
            bVar.f19326c = d10;
            NativeBridgeHIDControllers.NativeHandleInputEvents(bVar.f19325b, d10);
            return true;
        }
        if (Math.abs(bVar.f19326c) <= bVar.f19327d) {
            return false;
        }
        bVar.f19326c = 0.0d;
        NativeBridgeHIDControllers.NativeHandleInputEvents(bVar.f19325b, 0.0d);
        return true;
    }

    private void d(int i10, int i11, b bVar) {
        bVar.f19324a = i10;
        bVar.f19325b = i11;
        bVar.f19326c = 0.0d;
        this.f19322e.add(bVar);
    }

    private b e(int i10) {
        for (int i11 = 0; i11 < this.f19322e.size(); i11++) {
            b bVar = (b) this.f19322e.get(i11);
            if (bVar.f19325b == i10) {
                return bVar;
            }
        }
        return null;
    }

    private boolean f(MotionEvent motionEvent, int i10) {
        b bVarE = e(i10);
        if (bVarE == null || motionEvent == null) {
            return false;
        }
        return c(motionEvent.getAxisValue(bVarE.f19324a), bVarE);
    }

    public static InputDevice findBySource(int i10) {
        for (int i11 : InputDevice.getDeviceIds()) {
            InputDevice device = InputDevice.getDevice(i11);
            int sources = device.getSources();
            String name = device.getName();
            if (sources != 16777489 && !name.equalsIgnoreCase("uinput-fpc") && !name.equalsIgnoreCase("uinput-goodix") && !name.equalsIgnoreCase("uinput-goodixfp") && !name.equalsIgnoreCase("uinput-fortsense") && (sources & 16) == 16 && (((sources & 1025) == 1025 || device.getKeyboardType() != 2) && (sources & (-256) & i10) != 0)) {
                List<InputDevice.MotionRange> motionRanges = device.getMotionRanges();
                for (int i12 = 0; i12 < motionRanges.size(); i12++) {
                    if ((motionRanges.get(i12).getSource() & 16) != 0) {
                        return device;
                    }
                }
            }
        }
        return null;
    }

    private boolean g(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getDevice() != null && keyEvent.getDevice().getId() == this.f19318a && keyEvent.getAction() == 0) {
            for (int i10 = 0; i10 < this.f19322e.size(); i10++) {
                b bVar = (b) this.f19322e.get(i10);
                if (keyEvent.getKeyCode() == bVar.f19324a / (-1)) {
                    return c(1.0f, bVar);
                }
            }
        }
        return false;
    }

    private boolean h(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getDevice() != null && keyEvent.getDevice().getId() == this.f19318a && keyEvent.getAction() == 1) {
            for (int i10 = 0; i10 < this.f19322e.size(); i10++) {
                b bVar = (b) this.f19322e.get(i10);
                if (keyEvent.getKeyCode() == bVar.f19324a / (-1)) {
                    return c(0.0f, bVar);
                }
            }
        }
        return false;
    }

    private boolean i(MotionEvent motionEvent) {
        boolean zF;
        boolean zF2;
        if (motionEvent == null || motionEvent.getDevice() == null || motionEvent.getDevice().getId() != this.f19318a || motionEvent.getAction() != 2) {
            return false;
        }
        if (this.f19319b) {
            zF = false;
            zF2 = false;
        } else {
            zF = f(motionEvent, 1);
            zF2 = f(motionEvent, 2);
        }
        return zF || zF2 || f(motionEvent, 3) || f(motionEvent, 4) || f(motionEvent, 5) || f(motionEvent, 6);
    }

    private void j(b bVar) {
        this.f19322e.remove(bVar);
    }

    private void k() {
        a(104, 1, false);
        a(105, 2, false);
        n();
    }

    private void l(InputDevice inputDevice) {
        for (InputDevice.MotionRange motionRange : inputDevice.getMotionRanges()) {
            int axis = motionRange.getAxis();
            if (axis == 0) {
                b(motionRange, 3, true);
            } else if (axis == 1) {
                b(motionRange, 4, true);
            } else if (axis == 17) {
                b(motionRange, 1, false);
            } else if (axis == 18) {
                b(motionRange, 2, false);
            } else if (axis == 22) {
                b(motionRange, 2, true);
            } else if (axis != 23) {
                switch (axis) {
                    case 11:
                        b(motionRange, 5, true);
                        break;
                    case 12:
                        b(motionRange, 5, false);
                        break;
                    case 13:
                        b(motionRange, 6, false);
                        break;
                    case 14:
                        b(motionRange, 6, true);
                        break;
                }
            } else {
                b(motionRange, 1, true);
            }
        }
    }

    private void m(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            a(iArr[i10], this.f19321d[i10], true);
        }
        a(19, 7, true);
        a(20, 8, true);
        a(21, 9, true);
        a(22, 10, true);
    }

    private void n() {
        this.f19319b = false;
        if (e(1) == null && e(2) == null) {
            if (KeyCharacterMap.deviceHasKey(104) && KeyCharacterMap.deviceHasKey(105)) {
                a(104, 1, true);
                a(105, 2, true);
                this.f19319b = true;
            } else if (KeyCharacterMap.deviceHasKey(102) && KeyCharacterMap.deviceHasKey(103)) {
                j(e(11));
                a(102, 1, true);
                j(e(12));
                a(103, 2, true);
                this.f19319b = true;
            }
        }
    }

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f19325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f19326c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f19327d;

        private b() {
            this.f19324a = -1;
            this.f19325b = 0;
        }

        /* synthetic */ b(StandardHIDController standardHIDController, a aVar) {
            this();
        }
    }
}
