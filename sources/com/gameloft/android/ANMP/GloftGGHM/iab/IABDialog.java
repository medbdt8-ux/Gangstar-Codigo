package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.app.Dialog;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.gameloft.android.ANMP.GloftGGHM.R;

/* JADX INFO: loaded from: classes5.dex */
public class IABDialog extends Dialog {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f19823h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f19824i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f19825j = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button[] f19827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ProgressBar f19828c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f19829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f19830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19831g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IABDialog.dbg("InAppBilling", "Default OnClickListener");
            IABDialog.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IABDialog.dbg("InAppBilling", "Default OnClickListener");
            IABDialog.this.dismiss();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IABDialog.dbg("InAppBilling", "Default OnClickListener");
            IABDialog.this.dismiss();
        }
    }

    public IABDialog(Context context, int i10, int i11) {
        super(context, R.style.f19710a);
        this.f19826a = "InAppBilling";
        this.f19827b = new Button[3];
        this.f19828c = null;
        this.f19829e = null;
        this.f19830f = null;
        this.f19831g = -1;
        CreateIABDialog(context, i10, i11, -1);
    }

    private String a(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            return i10 != 0 ? context.getString(i10) : applicationInfo.nonLocalizedLabel.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static IABDialog createDialog(Context context, int i10, int i11) {
        return new IABDialog(context, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dbg(String str, String str2) {
    }

    private static void err(String str, String str2) {
    }

    public void CreateIABDialog(Context context, int i10, int i11, int i12) {
        this.f19831g = i10;
        setContentView(R.layout.f19595i);
        this.f19830f = (TextView) findViewById(R.id.I);
        this.f19829e = (TextView) findViewById(R.id.H);
        String strA = a(context);
        if (i11 > 0) {
            this.f19830f.setText(i11);
        } else if (strA != null) {
            this.f19830f.setText(strA);
        }
        if (i12 > 0) {
            this.f19829e.setText(i12);
        } else if (strA != null) {
            this.f19829e.setText(strA);
        }
        this.f19827b[0] = (Button) findViewById(R.id.f19561a);
        this.f19827b[1] = (Button) findViewById(R.id.f19562b);
        this.f19827b[2] = (Button) findViewById(R.id.f19563c);
        this.f19828c = (ProgressBar) findViewById(R.id.D);
        setCancelable(false);
        if (i10 == f19823h) {
            this.f19827b[1].setOnClickListener(new a());
        } else if (i10 == f19824i) {
            this.f19827b[0].setVisibility(0);
            this.f19827b[0].setOnClickListener(new b());
            this.f19827b[1].setVisibility(4);
            this.f19827b[2].setVisibility(0);
        } else if (i10 == f19825j) {
            this.f19827b[1].setOnClickListener(new c());
            this.f19828c.setVisibility(0);
        }
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            ((ViewGroup.LayoutParams) attributes).height = -1;
            ((ViewGroup.LayoutParams) attributes).width = -1;
            window.setAttributes(attributes);
        }
    }

    public Button getButton(int i10) {
        if (i10 <= 2 && i10 >= 0) {
            return this.f19827b[i10];
        }
        err("InAppBilling", "No button returned");
        return null;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        dbg("InAppBilling", "onKeyDown " + i10);
        int i11 = 0;
        if (i10 == 21 || i10 == 22) {
            Button[] buttonArr = this.f19827b;
            int length = buttonArr.length;
            while (i11 < length) {
                Button button = buttonArr[i11];
                if (button.getVisibility() == 0) {
                    button.setFocusableInTouchMode(true);
                    button.requestFocus();
                }
                i11++;
            }
        } else if (i10 == 96) {
            dbg("InAppBilling", "onKeyDown: KEYCODE_BUTTON_A");
            Button[] buttonArr2 = this.f19827b;
            int length2 = buttonArr2.length;
            while (i11 < length2) {
                Button button2 = buttonArr2[i11];
                if (button2.getVisibility() == 0 && button2.isSelected()) {
                    button2.performClick();
                    return true;
                }
                i11++;
            }
        } else if (i10 == 19 || i10 == 20) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    public IABDialog setButton(int i10, int i11, View.OnClickListener onClickListener) {
        if (i10 > 2 || i10 < 0) {
            err("InAppBilling", "No button Added");
            return this;
        }
        if (i11 > 0) {
            this.f19827b[i10].setText(i11);
        }
        this.f19827b[i10].setOnClickListener(onClickListener);
        return this;
    }

    public IABDialog setButtonVisibility(int i10, int i11) {
        if (i10 > 2 || i10 < 0) {
            err("InAppBilling", "No button updated");
            return this;
        }
        this.f19827b[i10].setVisibility(i11);
        if (this.f19827b[1].getVisibility() == 4 && this.f19827b[0].getVisibility() == 4 && this.f19827b[2].getVisibility() == 4) {
            findViewById(R.id.C).setVisibility(8);
        } else {
            findViewById(R.id.C).setVisibility(0);
        }
        return this;
    }

    public IABDialog setMessage(int i10) {
        TextView textView = this.f19830f;
        if (textView != null) {
            textView.setText(i10);
        }
        return this;
    }

    public IABDialog setProgressBarVisibility(int i10) {
        this.f19828c.setVisibility(i10);
        return this;
    }

    public IABDialog setTittle(int i10) {
        TextView textView = this.f19829e;
        if (textView != null) {
            textView.setText(i10);
        }
        return this;
    }

    public static IABDialog createDialog(Context context, int i10) {
        return new IABDialog(context, f19823h, i10);
    }

    public IABDialog setMessage(String str) {
        TextView textView = this.f19830f;
        if (textView != null) {
            textView.setText(str);
        }
        return this;
    }

    public IABDialog setTittle(String str) {
        TextView textView = this.f19829e;
        if (textView != null) {
            textView.setText(str);
        }
        return this;
    }

    public IABDialog(Context context, int i10, int i11, int i12) {
        super(context, R.style.f19710a);
        this.f19826a = "InAppBilling";
        this.f19827b = new Button[3];
        this.f19828c = null;
        this.f19829e = null;
        this.f19830f = null;
        this.f19831g = -1;
        CreateIABDialog(context, i10, i11, i12);
    }
}
