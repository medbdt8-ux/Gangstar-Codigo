package com.fyber.inneractive.sdk.flow.endcard;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.i1;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f15590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f15591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f15592e;

    public f(b bVar) {
        super(bVar);
        View viewInflate = LayoutInflater.from(IAConfigManager.O.f15251v.a()).inflate(R.layout.ia_layout_default_video_end_card, (ViewGroup) null);
        this.f15591d = (Button) viewInflate.findViewById(R.id.ia_b_end_card_call_to_action);
        this.f15592e = (TextView) viewInflate.findViewById(R.id.ia_endcard_tv_app_info_button);
        this.f15590c = a.a(viewInflate);
    }

    public final void a(com.fyber.inneractive.sdk.player.ui.b bVar, com.fyber.inneractive.sdk.player.ui.n nVar) {
        com.fyber.inneractive.sdk.ignite.m mVar;
        Context context = this.f15591d.getContext();
        this.f15591d.setAllCaps(bVar.f18269b);
        this.f15591d.setVisibility(0);
        if (IAConfigManager.O.E.n() && (mVar = bVar.f18276i) != null && mVar == com.fyber.inneractive.sdk.ignite.m.TRUE_SINGLE_TAP) {
            this.f15591d.setText(R.string.ia_video_instant_install_text);
            if (bVar.f18274g) {
                String str = bVar.f18275h;
                if (str != null && str.length() == 1) {
                    TextView textView = this.f15592e;
                    int dimensionPixelSize = textView.getContext().getResources().getDimensionPixelSize(R.dimen.ia_image_control_size);
                    textView.setBackgroundResource(R.drawable.ia_bg_circle_overlay);
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    layoutParams.width = dimensionPixelSize;
                    layoutParams.height = dimensionPixelSize;
                    textView.setLayoutParams(layoutParams);
                }
                this.f15592e.setText(str);
                this.f15592e.setVisibility(0);
            }
        } else {
            this.f15592e.setVisibility(8);
            Button button = this.f15591d;
            Context context2 = this.f15590c.getContext();
            String str2 = bVar.f18270c;
            button.setText(!TextUtils.isEmpty(str2) ? i1.a(str2, 15) : context2.getString(R.string.ia_video_install_now_text));
        }
        this.f15591d.setBackgroundResource(R.drawable.ia_bg_green);
        this.f15591d.setTextSize(0, context.getResources().getDimension(R.dimen.ia_video_overlay_text_large_plus));
        TextView textView2 = this.f15592e;
        if (nVar != null) {
            textView2.setOnTouchListener(new e(10, nVar));
        } else {
            textView2.setOnTouchListener(null);
        }
        Button button2 = this.f15591d;
        if (nVar != null) {
            button2.setOnTouchListener(new e(8, nVar));
        } else {
            button2.setOnTouchListener(null);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.n
    public final View b() {
        return this.f15590c;
    }
}
