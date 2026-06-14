package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.ui.TrackSelectionView;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.x3;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LayoutInflater f24696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CheckedTextView f24697c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CheckedTextView f24698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f24699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f24700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f24701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f24703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n0 f24704k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CheckedTextView[][] f24705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f24706m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Comparator f24707n;

    private class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.d(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x3.a f24709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24710b;

        public c(x3.a aVar, int i10) {
            this.f24709a = aVar;
            this.f24710b = i10;
        }

        public Format getFormat() {
            return this.f24709a.getTrackFormat(this.f24710b);
        }
    }

    public interface d {
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int c(Comparator comparator, c cVar, c cVar2) {
        return comparator.compare(cVar.getFormat(), cVar2.getFormat());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(View view) {
        if (view == this.f24697c) {
            f();
        } else if (view == this.f24698e) {
            e();
        } else {
            g(view);
        }
        j();
    }

    private void e() {
        this.f24706m = false;
        this.f24701h.clear();
    }

    private void f() {
        this.f24706m = true;
        this.f24701h.clear();
    }

    public static Map<z0, com.google.android.exoplayer2.trackselection.w> filterOverrides(Map<z0, com.google.android.exoplayer2.trackselection.w> map, List<x3.a> list, boolean z10) {
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            com.google.android.exoplayer2.trackselection.w wVar = map.get(list.get(i10).getMediaTrackGroup());
            if (wVar != null && (z10 || map2.isEmpty())) {
                map2.put(wVar.f24397a, wVar);
            }
        }
        return map2;
    }

    private void g(View view) {
        this.f24706m = false;
        c cVar = (c) Assertions.checkNotNull(view.getTag());
        z0 mediaTrackGroup = cVar.f24709a.getMediaTrackGroup();
        int i10 = cVar.f24710b;
        com.google.android.exoplayer2.trackselection.w wVar = (com.google.android.exoplayer2.trackselection.w) this.f24701h.get(mediaTrackGroup);
        if (wVar == null) {
            if (!this.f24703j && this.f24701h.size() > 0) {
                this.f24701h.clear();
            }
            this.f24701h.put(mediaTrackGroup, new com.google.android.exoplayer2.trackselection.w(mediaTrackGroup, ImmutableList.of(Integer.valueOf(i10))));
            return;
        }
        ArrayList arrayList = new ArrayList(wVar.f24398b);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zH = h(cVar.f24709a);
        boolean z10 = zH || i();
        if (zIsChecked && z10) {
            arrayList.remove(Integer.valueOf(i10));
            if (arrayList.isEmpty()) {
                this.f24701h.remove(mediaTrackGroup);
                return;
            } else {
                this.f24701h.put(mediaTrackGroup, new com.google.android.exoplayer2.trackselection.w(mediaTrackGroup, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zH) {
            this.f24701h.put(mediaTrackGroup, new com.google.android.exoplayer2.trackselection.w(mediaTrackGroup, ImmutableList.of(Integer.valueOf(i10))));
        } else {
            arrayList.add(Integer.valueOf(i10));
            this.f24701h.put(mediaTrackGroup, new com.google.android.exoplayer2.trackselection.w(mediaTrackGroup, arrayList));
        }
    }

    private boolean h(x3.a aVar) {
        return this.f24702i && aVar.isAdaptiveSupported();
    }

    private boolean i() {
        return this.f24703j && this.f24700g.size() > 1;
    }

    private void j() {
        this.f24697c.setChecked(this.f24706m);
        this.f24698e.setChecked(!this.f24706m && this.f24701h.size() == 0);
        for (int i10 = 0; i10 < this.f24705l.length; i10++) {
            com.google.android.exoplayer2.trackselection.w wVar = (com.google.android.exoplayer2.trackselection.w) this.f24701h.get(((x3.a) this.f24700g.get(i10)).getMediaTrackGroup());
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f24705l[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (wVar != null) {
                        this.f24705l[i10][i11].setChecked(wVar.f24398b.contains(Integer.valueOf(((c) Assertions.checkNotNull(checkedTextViewArr[i11].getTag())).f24710b)));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    private void k() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f24700g.isEmpty()) {
            this.f24697c.setEnabled(false);
            this.f24698e.setEnabled(false);
            return;
        }
        this.f24697c.setEnabled(true);
        this.f24698e.setEnabled(true);
        this.f24705l = new CheckedTextView[this.f24700g.size()][];
        boolean zI = i();
        for (int i10 = 0; i10 < this.f24700g.size(); i10++) {
            x3.a aVar = (x3.a) this.f24700g.get(i10);
            boolean zH = h(aVar);
            CheckedTextView[][] checkedTextViewArr = this.f24705l;
            int i11 = aVar.f25639a;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            c[] cVarArr = new c[i11];
            for (int i12 = 0; i12 < aVar.f25639a; i12++) {
                cVarArr[i12] = new c(aVar, i12);
            }
            Comparator comparator = this.f24707n;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i13 = 0; i13 < i11; i13++) {
                if (i13 == 0) {
                    addView(this.f24696b.inflate(R$layout.f24560a, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f24696b.inflate((zH || zI) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f24695a);
                checkedTextView.setText(this.f24704k.getTrackName(cVarArr[i13].getFormat()));
                checkedTextView.setTag(cVarArr[i13]);
                if (aVar.isTrackSupported(i13)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f24699f);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f24705l[i10][i13] = checkedTextView;
                addView(checkedTextView);
            }
        }
        j();
    }

    public boolean getIsDisabled() {
        return this.f24706m;
    }

    public Map<z0, com.google.android.exoplayer2.trackselection.w> getOverrides() {
        return this.f24701h;
    }

    public void init(List<x3.a> list, boolean z10, Map<z0, com.google.android.exoplayer2.trackselection.w> map, @Nullable final Comparator<Format> comparator, @Nullable d dVar) {
        this.f24706m = z10;
        this.f24707n = comparator == null ? null : new Comparator() { // from class: com.google.android.exoplayer2.ui.o0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return TrackSelectionView.c(comparator, (TrackSelectionView.c) obj, (TrackSelectionView.c) obj2);
            }
        };
        this.f24700g.clear();
        this.f24700g.addAll(list);
        this.f24701h.clear();
        this.f24701h.putAll(filterOverrides(map, list, this.f24703j));
        k();
    }

    public void setAllowAdaptiveSelections(boolean z10) {
        if (this.f24702i != z10) {
            this.f24702i = z10;
            k();
        }
    }

    public void setAllowMultipleOverrides(boolean z10) {
        if (this.f24703j != z10) {
            this.f24703j = z10;
            if (!z10 && this.f24701h.size() > 1) {
                Map<z0, com.google.android.exoplayer2.trackselection.w> mapFilterOverrides = filterOverrides(this.f24701h, this.f24700g, false);
                this.f24701h.clear();
                this.f24701h.putAll(mapFilterOverrides);
            }
            k();
        }
    }

    public void setShowDisableOption(boolean z10) {
        this.f24697c.setVisibility(z10 ? 0 : 8);
    }

    public void setTrackNameProvider(n0 n0Var) {
        this.f24704k = (n0) Assertions.checkNotNull(n0Var);
        k();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f24695a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f24696b = layoutInflaterFrom;
        b bVar = new b();
        this.f24699f = bVar;
        this.f24704k = new h(getResources());
        this.f24700g = new ArrayList();
        this.f24701h = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f24697c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R$string.f24593x);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(R$layout.f24560a, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f24698e = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R$string.f24592w);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
