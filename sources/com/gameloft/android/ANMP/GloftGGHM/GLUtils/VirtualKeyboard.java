package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import android.app.Activity;
import android.os.Build;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.JNIBridge;

/* JADX INFO: loaded from: classes5.dex */
public class VirtualKeyboard extends EditText implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static VirtualKeyboard f19262a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static Activity f19263b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static ViewGroup f19264c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static View f19265e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static boolean f19266f = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19268b;

        a(String str) {
            this.f19268b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VirtualKeyboard.isKeyboardVisible()) {
                VirtualKeyboard.this.setText(this.f19268b);
                VirtualKeyboard virtualKeyboard = VirtualKeyboard.this;
                virtualKeyboard.setSelection(virtualKeyboard.getText().length());
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f19270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f19271c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f19272e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ View f19273f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f19274g;

        b(int i10, int i11, String str, View view, int i12) {
            this.f19270b = i10;
            this.f19271c = i11;
            this.f19272e = str;
            this.f19273f = view;
            this.f19274g = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VirtualKeyboard.isKeyboardVisible()) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                VirtualKeyboard.f19266f = true;
                VirtualKeyboard.this.clearFocus();
            }
            VirtualKeyboard.this.setImeOptions(this.f19270b);
            VirtualKeyboard.this.setRawInputType(this.f19271c);
            VirtualKeyboard.this.setText(this.f19272e);
            VirtualKeyboard virtualKeyboard = VirtualKeyboard.this;
            virtualKeyboard.setSelection(virtualKeyboard.getText().length());
            VirtualKeyboard virtualKeyboard2 = VirtualKeyboard.this;
            VirtualKeyboard.f19265e = this.f19273f;
            if (this.f19274g > 0) {
                virtualKeyboard2.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f19274g)});
            } else {
                virtualKeyboard2.setFilters(new InputFilter[0]);
            }
            if (VirtualKeyboard.this.getParent() != null) {
                ((ViewGroup) VirtualKeyboard.this.getParent()).removeView(VirtualKeyboard.this);
            }
            ViewParent parent = VirtualKeyboard.this.getParent();
            ViewGroup viewGroup = VirtualKeyboard.f19264c;
            if (parent != viewGroup) {
                viewGroup.addView(VirtualKeyboard.this, 0);
            }
            VirtualKeyboard.this.requestFocus();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VirtualKeyboard.isKeyboardVisible()) {
                View view = VirtualKeyboard.f19265e;
                if (view != null) {
                    view.requestFocus();
                }
                if (VirtualKeyboard.f19264c == VirtualKeyboard.this.getParent()) {
                    VirtualKeyboard.f19264c.removeView(VirtualKeyboard.this);
                }
            }
        }
    }

    public VirtualKeyboard(Activity activity, ViewGroup viewGroup) {
        super(activity);
        setWidth(0);
        setHeight(0);
        setMaxHeight(0);
        setMaxWidth(0);
        setOnFocusChangeListener(this);
        setFocusableInTouchMode(true);
        f19264c = viewGroup;
        f19262a = this;
        f19263b = activity;
        f19266f = false;
    }

    public static String GetVirtualKeyboardText() {
        return getInstance() != null ? getInstance().getText().toString() : "";
    }

    public static void HideKeyboard() {
        getInstance().HideVKeyboard();
    }

    public static void SetKeyboardText(String str) {
        try {
            f19263b.runOnUiThread(getInstance().new a(str));
        } catch (Exception unused) {
        }
    }

    public static void ShowKeyboard(String str, int i10, int i11, int i12, int i13) {
        if (i12 == 0) {
            i11 |= 33554432;
        }
        ShowKeyboardInternal(getInstance(), f19264c.findFocus(), str, i10, i11, i13);
    }

    private static void ShowKeyboardInternal(VirtualKeyboard virtualKeyboard, View view, String str, int i10, int i11, int i12) {
        try {
            f19263b.runOnUiThread(virtualKeyboard.new b(i11, i10, str, view, i12));
        } catch (Exception unused) {
        }
    }

    public static VirtualKeyboard getInstance() {
        return f19262a;
    }

    public static boolean isKeyboardVisible() {
        WindowInsetsCompat rootWindowInsets;
        boolean z10 = f19264c.findFocus() == getInstance();
        return (Build.VERSION.SDK_INT < 34 || (rootWindowInsets = ViewCompat.getRootWindowInsets(f19264c)) == null) ? z10 : rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime());
    }

    public void HideVKeyboard() {
        try {
            f19263b.runOnUiThread(new c());
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || (4 != keyEvent.getKeyCode() && 66 != keyEvent.getKeyCode())) {
            return super.dispatchKeyEvent(keyEvent);
        }
        HideKeyboard();
        return true;
    }

    @Override // android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || (4 != keyEvent.getKeyCode() && 66 != keyEvent.getKeyCode())) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        HideKeyboard();
        return true;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z10) {
        InputMethodManager inputMethodManager = (InputMethodManager) f19263b.getSystemService("input_method");
        if (z10) {
            inputMethodManager.showSoftInput(this, 2);
            if (Build.VERSION.SDK_INT >= 34) {
                f19266f = false;
                return;
            }
            return;
        }
        if (f19266f) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        LowProfileListener.ActivateImmersiveMode(f19263b);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (charSequence.toString() != null) {
            try {
                JNIBridge.NativeSendKeyboardData(charSequence.toString(), 0);
            } catch (Exception unused) {
            }
        }
        super.onTextChanged(charSequence, i10, i11, i12);
    }
}
