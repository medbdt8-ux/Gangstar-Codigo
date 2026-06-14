package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.core.view.DisplayCutoutCompat;
import com.gameloft.android.ANMP.GloftGGHM.MainActivity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CutoutHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MainActivity f19168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DisplayCutoutCompat f19169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DisplayMetrics f19170c = new DisplayMetrics();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f19171d = new int[2];

    public enum PointTransformation {
        ViewportToScreen,
        ScreenToViewport
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19175a;

        static {
            int[] iArr = new int[PointTransformation.values().length];
            f19175a = iArr;
            try {
                iArr[PointTransformation.ViewportToScreen.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19175a[PointTransformation.ScreenToViewport.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public CutoutHelper(DisplayCutoutCompat displayCutoutCompat) {
        MainActivity mainActivity = MainActivity.G;
        this.f19168a = mainActivity;
        if (mainActivity == null || mainActivity.getWindowManager() == null) {
            return;
        }
        this.f19168a.getWindowManager().getDefaultDisplay().getMetrics(this.f19170c);
        this.f19169b = displayCutoutCompat;
    }

    public static int CutoutSafeInset(int i10) {
        MainActivity mainActivity = MainActivity.G;
        CutoutHelper cutoutHelper = mainActivity != null ? mainActivity.f19366x : null;
        if (cutoutHelper == null || !cutoutHelper.HasCutout()) {
            return 0;
        }
        DisplayCutoutCompat cutout = cutoutHelper.getCutout();
        if (i10 == 0) {
            return cutout.getSafeInsetLeft();
        }
        if (i10 == 1) {
            return cutout.getSafeInsetRight();
        }
        if (i10 == 2) {
            return cutout.getSafeInsetTop();
        }
        if (i10 != 3) {
            return 0;
        }
        return cutout.getSafeInsetBottom();
    }

    public static boolean DeviceHasCutout() {
        CutoutHelper cutoutHelper;
        MainActivity mainActivity = MainActivity.G;
        if (mainActivity == null || (cutoutHelper = mainActivity.f19366x) == null) {
            return false;
        }
        return cutoutHelper.HasCutout();
    }

    public static int[] GetBoundingRectangles() {
        CutoutHelper cutoutHelper;
        MainActivity mainActivity = MainActivity.G;
        int i10 = 0;
        int[] iArr = {0, 0, 0, 0};
        if (mainActivity != null && (cutoutHelper = mainActivity.f19366x) != null && cutoutHelper.HasCutout()) {
            List<Rect> listGetRects = cutoutHelper.GetRects();
            iArr = new int[listGetRects.size() * 4];
            for (Rect rect : listGetRects) {
                iArr[i10] = rect.left;
                iArr[i10 + 1] = rect.right;
                int i11 = i10 + 3;
                iArr[i10 + 2] = rect.top;
                i10 += 4;
                iArr[i11] = rect.bottom;
            }
        }
        return iArr;
    }

    public static int WaterfallSafeInset(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            MainActivity mainActivity = MainActivity.G;
            CutoutHelper cutoutHelper = mainActivity != null ? mainActivity.f19366x : null;
            if (cutoutHelper != null && cutoutHelper.HasCutout()) {
                DisplayCutoutCompat cutout = cutoutHelper.getCutout();
                if (i10 == 0) {
                    return cutout.getWaterfallInsets().left;
                }
                if (i10 == 1) {
                    return cutout.getWaterfallInsets().right;
                }
                if (i10 == 2) {
                    return cutout.getWaterfallInsets().top;
                }
                if (i10 != 3) {
                    return 0;
                }
                return cutout.getWaterfallInsets().bottom;
            }
        }
        return 0;
    }

    private Rect a(Rect rect, PointTransformation pointTransformation) {
        int i10 = a.f19175a[pointTransformation.ordinal()];
        if (i10 == 1) {
            int i11 = rect.left;
            DisplayMetrics displayMetrics = this.f19170c;
            int i12 = displayMetrics.widthPixels;
            int[] iArr = this.f19171d;
            int i13 = iArr[0];
            rect.left = i11 * (i12 / i13);
            int i14 = rect.top;
            int i15 = displayMetrics.heightPixels;
            int i16 = iArr[1];
            rect.top = i14 * (i15 / i16);
            rect.right *= i12 / i13;
            rect.bottom *= i15 / i16;
        } else if (i10 == 2) {
            int i17 = rect.left;
            int[] iArr2 = this.f19171d;
            int i18 = iArr2[0];
            DisplayMetrics displayMetrics2 = this.f19170c;
            int i19 = displayMetrics2.widthPixels;
            rect.left = i17 * (i18 / i19);
            int i20 = rect.top;
            int i21 = iArr2[1];
            int i22 = displayMetrics2.heightPixels;
            rect.top = i20 * (i21 / i22);
            rect.right *= i18 / i19;
            rect.bottom *= i21 / i22;
        }
        return rect;
    }

    public List<Rect> GetRects() {
        return this.f19169b.getBoundingRects();
    }

    public boolean HasCutout() {
        return this.f19169b != null;
    }

    public boolean IsSafe(int i10, int i11, int i12, int i13, boolean z10) {
        Rect rect = new Rect(i10, i11, i12, i13);
        if (z10) {
            rect = a(rect, PointTransformation.ViewportToScreen);
        }
        Iterator<Rect> it = this.f19169b.getBoundingRects().iterator();
        while (it.hasNext()) {
            if (it.next().contains(rect)) {
                return false;
            }
        }
        return true;
    }

    public Rect SafeBoundingBox(int i10, int i11, int i12, int i13, boolean z10) {
        Rect rect = new Rect(i10, i11, i12, i13);
        Rect rect2 = new Rect();
        rect2.left = this.f19169b.getSafeInsetLeft();
        rect2.right = this.f19169b.getSafeInsetRight();
        rect2.bottom = this.f19169b.getSafeInsetBottom();
        rect2.top = this.f19169b.getSafeInsetTop();
        if (z10) {
            rect2 = a(rect2, PointTransformation.ScreenToViewport);
        }
        int i14 = rect2.left;
        if (i10 < i14) {
            rect.left = i14;
        }
        int i15 = rect2.top;
        if (i11 < i15) {
            rect.top = i15;
        }
        DisplayMetrics displayMetrics = this.f19170c;
        int i16 = displayMetrics.widthPixels;
        int i17 = rect2.right;
        if (i12 > i16 - i17) {
            rect.right = i16 - i17;
        }
        int i18 = displayMetrics.heightPixels;
        int i19 = rect2.bottom;
        if (i13 > i18 - i19) {
            rect.left = i18 - i19;
        }
        return rect;
    }

    public void SetViewport(int i10, int i11) {
        int[] iArr = this.f19171d;
        iArr[0] = i10;
        iArr[1] = i11;
    }

    public DisplayCutoutCompat getCutout() {
        return this.f19169b;
    }
}
