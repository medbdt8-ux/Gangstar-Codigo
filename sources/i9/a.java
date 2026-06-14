package i9;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import f9.c;
import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.rendering.internal.i;
import io.bidmachine.rendering.internal.y;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AppearanceParams;
import io.bidmachine.rendering.model.FontStyleType;
import io.bidmachine.util.UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import v9.f;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends f9.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C0784a f55339u = new C0784a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final TextView f55340t;

    /* JADX INFO: renamed from: i9.a$a, reason: collision with other inner class name */
    public static final class C0784a {
        public /* synthetic */ C0784a(l lVar) {
            this();
        }

        private C0784a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Object assetsHolder, io.bidmachine.rendering.a repository, AdElementParams adElementParams, c adFormListener, b eventCallback, io.bidmachine.rendering.internal.detector.brokencreative.a aVar) {
        super(context, assetsHolder, repository, adElementParams, adFormListener, eventCallback, aVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(adElementParams, "adElementParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        this.f55340t = new TextView(context);
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public /* bridge */ /* synthetic */ void a(ViewGroup viewGroup) {
        super.a(viewGroup);
    }

    @Override // f9.a
    protected void c(View view, y yVar) {
        Intrinsics.checkNotNullParameter(view, "view");
        int cornerRadiusPxOrDefault$default = AppearanceParams.getCornerRadiusPxOrDefault$default(t(), u(), 0, 2, null);
        f border = t().getBorder(u());
        if (yVar != null) {
            yVar.a(v(), this.f55340t, (12 & 4) != 0 ? null : Integer.valueOf(cornerRadiusPxOrDefault$default), (12 & 8) != 0 ? null : border, (12 & 16) != 0, (12 & 32) != 0 ? null : null);
            return;
        }
        TextView textView = this.f55340t;
        i iVar = new i();
        iVar.b(AppearanceParams.getBackgroundOrDefault$default(t(), 0, 1, null));
        iVar.a(cornerRadiusPxOrDefault$default);
        if (border != null) {
            i.a(iVar, border.getStrokeWidthPx(), border.getStrokeColor(), 0.0f, 0.0f, 12, null);
            this.f55340t.setPadding(border.getStrokeWidthPx(), border.getStrokeWidthPx() - UtilsKt.dpToPx(u(), 2.0f), border.getStrokeWidthPx(), border.getStrokeWidthPx() + UtilsKt.dpToPx(u(), 2.0f));
        }
        textView.setBackground(iVar);
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public /* bridge */ /* synthetic */ void o() {
        super.o();
    }

    @Override // f9.a
    public View x() {
        return this.f55340t;
    }

    @Override // f9.a, io.bidmachine.rendering.internal.f
    public void c() {
        this.f55340t.setText(h().getText());
        Integer strokeColor = t().getStrokeColor();
        if (strokeColor != null) {
            this.f55340t.setTextColor(strokeColor.intValue());
        }
        Float fontSize = t().getFontSize();
        if (fontSize != null && fontSize.floatValue() > 0.0f) {
            this.f55340t.setTextSize(1, fontSize.floatValue());
        }
        FontStyleType fontStyleType = t().getFontStyleType();
        if (fontStyleType != null) {
            this.f55340t.setTypeface(Typeface.create(Typeface.DEFAULT, fontStyleType.getTypeface()));
        }
        Integer textMaxLines = t().getTextMaxLines();
        if (textMaxLines != null && textMaxLines.intValue() > 0) {
            this.f55340t.setMaxLines(textMaxLines.intValue());
        }
        if (t().getTextLineSpacingPx(u()) != null) {
            this.f55340t.setLineSpacing(r0.intValue(), 1.0f);
        }
        this.f55340t.setGravity(t().getTextHorizontalGravity().getValue() | 16);
        Integer shadowColor = t().getShadowColor();
        if (shadowColor != null) {
            int iIntValue = shadowColor.intValue();
            float fDpToPx = UtilsKt.dpToPx(u(), 1.0f);
            this.f55340t.setShadowLayer(UtilsKt.dpToPx(u(), 1.0f), fDpToPx, fDpToPx, iIntValue);
        }
        this.f55340t.setIncludeFontPadding(false);
        s().b(this);
    }
}
