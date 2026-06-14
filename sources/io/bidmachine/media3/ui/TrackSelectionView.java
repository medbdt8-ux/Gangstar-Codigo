package io.bidmachine.media3.ui;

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
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.TrackSelectionOverride;
import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.ui.TrackSelectionView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f63119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LayoutInflater f63120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CheckedTextView f63121c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CheckedTextView f63122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f63123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f63124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f63125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f63126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f63127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private v0 f63128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CheckedTextView[][] f63129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f63130m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Comparator f63131n;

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
        public final Tracks.Group f63133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f63134b;

        public c(Tracks.Group group, int i10) {
            this.f63133a = group;
            this.f63134b = i10;
        }

        public Format getFormat() {
            return this.f63133a.getTrackFormat(this.f63134b);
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
        if (view == this.f63121c) {
            f();
        } else if (view == this.f63122e) {
            e();
        } else {
            g(view);
        }
        j();
    }

    private void e() {
        this.f63130m = false;
        this.f63125h.clear();
    }

    private void f() {
        this.f63130m = true;
        this.f63125h.clear();
    }

    public static Map<TrackGroup, TrackSelectionOverride> filterOverrides(Map<TrackGroup, TrackSelectionOverride> map, List<Tracks.Group> list, boolean z10) {
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            TrackSelectionOverride trackSelectionOverride = map.get(list.get(i10).getMediaTrackGroup());
            if (trackSelectionOverride != null && (z10 || map2.isEmpty())) {
                map2.put(trackSelectionOverride.f57694a, trackSelectionOverride);
            }
        }
        return map2;
    }

    private void g(View view) {
        this.f63130m = false;
        c cVar = (c) Assertions.checkNotNull(view.getTag());
        TrackGroup mediaTrackGroup = cVar.f63133a.getMediaTrackGroup();
        int i10 = cVar.f63134b;
        TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) this.f63125h.get(mediaTrackGroup);
        if (trackSelectionOverride == null) {
            if (!this.f63127j && this.f63125h.size() > 0) {
                this.f63125h.clear();
            }
            this.f63125h.put(mediaTrackGroup, new TrackSelectionOverride(mediaTrackGroup, ImmutableList.of(Integer.valueOf(i10))));
            return;
        }
        ArrayList arrayList = new ArrayList(trackSelectionOverride.f57695b);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zH = h(cVar.f63133a);
        boolean z10 = zH || i();
        if (zIsChecked && z10) {
            arrayList.remove(Integer.valueOf(i10));
            if (arrayList.isEmpty()) {
                this.f63125h.remove(mediaTrackGroup);
                return;
            } else {
                this.f63125h.put(mediaTrackGroup, new TrackSelectionOverride(mediaTrackGroup, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zH) {
            this.f63125h.put(mediaTrackGroup, new TrackSelectionOverride(mediaTrackGroup, ImmutableList.of(Integer.valueOf(i10))));
        } else {
            arrayList.add(Integer.valueOf(i10));
            this.f63125h.put(mediaTrackGroup, new TrackSelectionOverride(mediaTrackGroup, arrayList));
        }
    }

    private boolean h(Tracks.Group group) {
        return this.f63126i && group.isAdaptiveSupported();
    }

    private boolean i() {
        return this.f63127j && this.f63124g.size() > 1;
    }

    private void j() {
        this.f63121c.setChecked(this.f63130m);
        this.f63122e.setChecked(!this.f63130m && this.f63125h.size() == 0);
        for (int i10 = 0; i10 < this.f63129l.length; i10++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) this.f63125h.get(((Tracks.Group) this.f63124g.get(i10)).getMediaTrackGroup());
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f63129l[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (trackSelectionOverride != null) {
                        this.f63129l[i10][i11].setChecked(trackSelectionOverride.f57695b.contains(Integer.valueOf(((c) Assertions.checkNotNull(checkedTextViewArr[i11].getTag())).f63134b)));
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
        if (this.f63124g.isEmpty()) {
            this.f63121c.setEnabled(false);
            this.f63122e.setEnabled(false);
            return;
        }
        this.f63121c.setEnabled(true);
        this.f63122e.setEnabled(true);
        this.f63129l = new CheckedTextView[this.f63124g.size()][];
        boolean zI = i();
        for (int i10 = 0; i10 < this.f63124g.size(); i10++) {
            Tracks.Group group = (Tracks.Group) this.f63124g.get(i10);
            boolean zH = h(group);
            CheckedTextView[][] checkedTextViewArr = this.f63129l;
            int i11 = group.f57780a;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            c[] cVarArr = new c[i11];
            for (int i12 = 0; i12 < group.f57780a; i12++) {
                cVarArr[i12] = new c(group, i12);
            }
            Comparator comparator = this.f63131n;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i13 = 0; i13 < i11; i13++) {
                if (i13 == 0) {
                    addView(this.f63120b.inflate(R$layout.f63019a, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f63120b.inflate((zH || zI) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f63119a);
                checkedTextView.setText(this.f63128k.getTrackName(cVarArr[i13].getFormat()));
                checkedTextView.setTag(cVarArr[i13]);
                if (group.isTrackSupported(i13)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f63123f);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f63129l[i10][i13] = checkedTextView;
                addView(checkedTextView);
            }
        }
        j();
    }

    public boolean getIsDisabled() {
        return this.f63130m;
    }

    public Map<TrackGroup, TrackSelectionOverride> getOverrides() {
        return this.f63125h;
    }

    public void init(List<Tracks.Group> list, boolean z10, Map<TrackGroup, TrackSelectionOverride> map, @Nullable final Comparator<Format> comparator, @Nullable d dVar) {
        this.f63130m = z10;
        this.f63131n = comparator == null ? null : new Comparator() { // from class: io.bidmachine.media3.ui.w0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return TrackSelectionView.c(comparator, (TrackSelectionView.c) obj, (TrackSelectionView.c) obj2);
            }
        };
        this.f63124g.clear();
        this.f63124g.addAll(list);
        this.f63125h.clear();
        this.f63125h.putAll(filterOverrides(map, list, this.f63127j));
        k();
    }

    public void setAllowAdaptiveSelections(boolean z10) {
        if (this.f63126i != z10) {
            this.f63126i = z10;
            k();
        }
    }

    public void setAllowMultipleOverrides(boolean z10) {
        if (this.f63127j != z10) {
            this.f63127j = z10;
            if (!z10 && this.f63125h.size() > 1) {
                Map<TrackGroup, TrackSelectionOverride> mapFilterOverrides = filterOverrides(this.f63125h, this.f63124g, false);
                this.f63125h.clear();
                this.f63125h.putAll(mapFilterOverrides);
            }
            k();
        }
    }

    public void setShowDisableOption(boolean z10) {
        this.f63121c.setVisibility(z10 ? 0 : 8);
    }

    public void setTrackNameProvider(v0 v0Var) {
        this.f63128k = (v0) Assertions.checkNotNull(v0Var);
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
        this.f63119a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f63120b = layoutInflaterFrom;
        b bVar = new b();
        this.f63123f = bVar;
        this.f63128k = new f(getResources());
        this.f63124g = new ArrayList();
        this.f63125h = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f63121c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R$string.f63050x);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(R$layout.f63019a, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f63122e = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R$string.f63049w);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
