package com.helpshift.util;

import android.R;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.helpshift.AndroidOSUtil;
import com.helpshift.log.HSLogger;
import com.helpshift.util.ViewUtil;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class ViewUtil {
    private static int c(String str) {
        int color = Color.parseColor("#453FB9");
        if (!Utils.isNotEmpty(str) || !JsonUtils.isValidJsonString(str)) {
            return color;
        }
        try {
            return Color.parseColor(new JSONObject(str).optString("primaryColor", "#453FB9"));
        } catch (JSONException e10) {
            HSLogger.e("ViewUtil", "Error in getting status bar color", e10);
            return color;
        }
    }

    public static void callJavascriptCode(WebView webView, String str, ValueCallback<String> valueCallback) {
        if (AndroidOSUtil.currentOSAPILevel() >= 19) {
            webView.evaluateJavascript(str, valueCallback);
            return;
        }
        webView.loadUrl("javascript:" + str);
    }

    public static Bitmap clipBitmapWithCornersRadiiAndStroke(Bitmap bitmap, float f10, float f11, float f12, float f13, int i10, int i11) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float[] fArr = {f10, f10, f11, f11, f12, f12, f13, f13};
        Path path = new Path();
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, fArr, direction);
        Paint paint = new Paint(1);
        canvas.drawPath(path, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (i11 > 0) {
            Paint paint2 = new Paint(1);
            paint2.setStyle(Paint.Style.STROKE);
            float f14 = i11;
            paint2.setStrokeWidth(f14);
            paint2.setColor(i10);
            float f15 = f14 / 2.0f;
            RectF rectF2 = new RectF(f15, f15, bitmap.getWidth() - f15, bitmap.getHeight() - f15);
            Path path2 = new Path();
            path2.addRoundRect(rectF2, fArr, direction);
            canvas.drawPath(path2, paint2);
        }
        return bitmapCreateBitmap;
    }

    private static Uri[] d(Intent intent) {
        ClipData clipData = intent != null ? intent.getClipData() : null;
        if (clipData == null) {
            return new Uri[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < clipData.getItemCount(); i10++) {
            Uri uri = clipData.getItemAt(i10).getUri();
            if (uri != null) {
                arrayList.add(uri);
            }
        }
        return (Uri[]) arrayList.toArray(new Uri[0]);
    }

    public static int dpToPx(Context context, int i10) {
        return Math.round(i10 * context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsets e(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.statusBars());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = insets.top;
        view.setLayoutParams(layoutParams);
        return windowInsets.consumeSystemWindowInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsets f(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.ime());
        view.setPadding(insets.left, 0, insets.right, insets.bottom);
        return windowInsets;
    }

    public static void handleEdgeToEdgeLayout(View view, View view2) {
        try {
            if (Build.VERSION.SDK_INT < 35) {
                view2.setVisibility(8);
                return;
            }
            view2.setVisibility(0);
            view2.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: t4.i
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view3, WindowInsets windowInsets) {
                    return ViewUtil.e(view3, windowInsets);
                }
            });
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: t4.j
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view3, WindowInsets windowInsets) {
                    return ViewUtil.f(view3, windowInsets);
                }
            });
        } catch (Exception e10) {
            HSLogger.e("ViewUtil", "error in handling edge to edge layout", e10);
        }
    }

    public static boolean hasIntrinsicSize(int i10) {
        return (i10 == -2 || i10 == -1) ? false : true;
    }

    public static boolean isDeviceInLandscape(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static boolean isEdgeToEdgeOptedOut(Context context) {
        try {
            if (Build.VERSION.SDK_INT == 35) {
                TypedValue typedValue = new TypedValue();
                if (context.getTheme().resolveAttribute(R.attr.windowOptOutEdgeToEdgeEnforcement, typedValue, true)) {
                    return typedValue.data != 0;
                }
            }
        } catch (Exception e10) {
            HSLogger.e("ViewUtil", "error in checking edge to edge opt out", e10);
        }
        return false;
    }

    @RequiresApi(api = 4)
    public static boolean isTablet(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Exception e10) {
            HSLogger.e("ViewUtil", "Error checking device type", e10);
            return false;
        }
    }

    public static int parseColor(String str, String str2) {
        return TextUtils.isEmpty(str) ? Color.parseColor(str2) : Color.parseColor(str);
    }

    @RequiresApi(api = 21)
    public static Uri[] parseResultForFileFromWebView(Intent intent, int i10) {
        if (intent == null) {
            return null;
        }
        return intent.getClipData() == null ? WebChromeClient.FileChooserParams.parseResult(i10, intent) : d(intent);
    }

    @RequiresApi(api = 15)
    public static boolean performAncestorClick(View view) {
        try {
            Object parent = view.getParent();
            while (parent != null && (parent instanceof View)) {
                View view2 = (View) parent;
                if (view2.hasOnClickListeners()) {
                    view2.performClick();
                    return true;
                }
                parent = view2.getParent();
            }
            return false;
        } catch (Exception e10) {
            HSLogger.e("ViewUtil", "Error delegating click to ancestor", e10);
            return false;
        }
    }

    public static void setStatusBarColor(Activity activity, String str, View view) {
        int iCurrentOSAPILevel = AndroidOSUtil.currentOSAPILevel();
        if (activity == null || iCurrentOSAPILevel < 21) {
            return;
        }
        try {
            int iC = c(str);
            if (iCurrentOSAPILevel < 35) {
                activity.getWindow().setStatusBarColor(iC);
            } else if (view != null) {
                view.setBackgroundColor(iC);
            }
        } catch (Exception e10) {
            HSLogger.e("ViewUtil", "Error setting status bar color", e10);
        }
    }

    public static void setVisibility(View view, boolean z10) {
        if (z10) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }
}
