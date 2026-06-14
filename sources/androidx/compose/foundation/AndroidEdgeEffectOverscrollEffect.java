package androidx.compose.foundation;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.Velocity;
import java.util.List;
import jc.c;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidEdgeEffectOverscrollEffect implements OverscrollEffect {

    @NotNull
    private final List<EdgeEffect> allEffects;

    @NotNull
    private final EdgeEffect bottomEffect;

    @NotNull
    private final EdgeEffect bottomEffectNegation;
    private long containerSize;

    @NotNull
    private final Modifier effectModifier;
    private boolean invalidationEnabled;
    private boolean isEnabled;

    @NotNull
    private final MutableState<Boolean> isEnabledState;

    @NotNull
    private final EdgeEffect leftEffect;

    @NotNull
    private final EdgeEffect leftEffectNegation;

    @NotNull
    private final l onNewSize;

    @NotNull
    private final OverscrollConfiguration overscrollConfig;

    @NotNull
    private final MutableState<m> redrawSignal;

    @NotNull
    private final EdgeEffect rightEffect;

    @NotNull
    private final EdgeEffect rightEffectNegation;
    private boolean scrollCycleInProgress;

    @NotNull
    private final EdgeEffect topEffect;

    @NotNull
    private final EdgeEffect topEffectNegation;

    public AndroidEdgeEffectOverscrollEffect(@NotNull Context context, @NotNull OverscrollConfiguration overscrollConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(overscrollConfig, "overscrollConfig");
        this.overscrollConfig = overscrollConfig;
        EdgeEffectCompat edgeEffectCompat = EdgeEffectCompat.INSTANCE;
        EdgeEffect edgeEffectCreate = edgeEffectCompat.create(context, null);
        this.topEffect = edgeEffectCreate;
        EdgeEffect edgeEffectCreate2 = edgeEffectCompat.create(context, null);
        this.bottomEffect = edgeEffectCreate2;
        EdgeEffect edgeEffectCreate3 = edgeEffectCompat.create(context, null);
        this.leftEffect = edgeEffectCreate3;
        EdgeEffect edgeEffectCreate4 = edgeEffectCompat.create(context, null);
        this.rightEffect = edgeEffectCreate4;
        List<EdgeEffect> listListOf = b0.listOf((Object[]) new EdgeEffect[]{edgeEffectCreate3, edgeEffectCreate, edgeEffectCreate4, edgeEffectCreate2});
        this.allEffects = listListOf;
        this.topEffectNegation = edgeEffectCompat.create(context, null);
        this.bottomEffectNegation = edgeEffectCompat.create(context, null);
        this.leftEffectNegation = edgeEffectCompat.create(context, null);
        this.rightEffectNegation = edgeEffectCompat.create(context, null);
        int size = listListOf.size();
        for (int i10 = 0; i10 < size; i10++) {
            listListOf.get(i10).setColor(ColorKt.m1886toArgb8_81llA(this.overscrollConfig.m272getGlowColor0d7_KjU()));
        }
        this.redrawSignal = SnapshotStateKt.mutableStateOf(m.f77947a, SnapshotStateKt.neverEqualPolicy());
        this.invalidationEnabled = true;
        this.containerSize = Size.Companion.m1673getZeroNHjbRc();
        this.isEnabledState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        l lVar = new l() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$onNewSize$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m198invokeozmzZPI(((IntSize) obj).m4229unboximpl());
                return m.f77947a;
            }

            /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
            public final void m198invokeozmzZPI(long j10) {
                boolean zM1660equalsimpl0 = Size.m1660equalsimpl0(IntSizeKt.m4235toSizeozmzZPI(j10), this.this$0.containerSize);
                this.this$0.containerSize = IntSizeKt.m4235toSizeozmzZPI(j10);
                if (!zM1660equalsimpl0) {
                    this.this$0.topEffect.setSize(IntSize.m4225getWidthimpl(j10), IntSize.m4224getHeightimpl(j10));
                    this.this$0.bottomEffect.setSize(IntSize.m4225getWidthimpl(j10), IntSize.m4224getHeightimpl(j10));
                    this.this$0.leftEffect.setSize(IntSize.m4224getHeightimpl(j10), IntSize.m4225getWidthimpl(j10));
                    this.this$0.rightEffect.setSize(IntSize.m4224getHeightimpl(j10), IntSize.m4225getWidthimpl(j10));
                    this.this$0.topEffectNegation.setSize(IntSize.m4225getWidthimpl(j10), IntSize.m4224getHeightimpl(j10));
                    this.this$0.bottomEffectNegation.setSize(IntSize.m4225getWidthimpl(j10), IntSize.m4224getHeightimpl(j10));
                    this.this$0.leftEffectNegation.setSize(IntSize.m4224getHeightimpl(j10), IntSize.m4225getWidthimpl(j10));
                    this.this$0.rightEffectNegation.setSize(IntSize.m4224getHeightimpl(j10), IntSize.m4225getWidthimpl(j10));
                }
                if (zM1660equalsimpl0) {
                    return;
                }
                this.this$0.invalidateOverscroll();
                this.this$0.animateToRelease();
            }
        };
        this.onNewSize = lVar;
        this.effectModifier = OnRemeasuredModifierKt.onSizeChanged(Modifier.Companion.then(AndroidOverscrollKt.StretchOverscrollNonClippingLayer), lVar).then(new DrawOverscrollModifier(this, InspectableValueKt.isDebugInspectorInfoEnabled() ? new l() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$special$$inlined$debugInspectorInfo$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InspectorInfo) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull InspectorInfo inspectorInfo) {
                Intrinsics.checkNotNullParameter(inspectorInfo, "$this$null");
                inspectorInfo.setName("overscroll");
                inspectorInfo.setValue(this.this$0);
            }
        } : InspectableValueKt.getNoInspectorInfo()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateToRelease() {
        List<EdgeEffect> list = this.allEffects;
        int size = list.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            EdgeEffect edgeEffect = list.get(i10);
            edgeEffect.onRelease();
            z10 = edgeEffect.isFinished() || z10;
        }
        if (z10) {
            invalidateOverscroll();
        }
    }

    private final boolean drawBottom(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-Size.m1664getWidthimpl(this.containerSize), (-Size.m1661getHeightimpl(this.containerSize)) + drawScope.mo353toPx0680j_4(this.overscrollConfig.getDrawPadding().mo438calculateBottomPaddingD9Ej5fM()));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final boolean drawLeft(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-Size.m1661getHeightimpl(this.containerSize), drawScope.mo353toPx0680j_4(this.overscrollConfig.getDrawPadding().mo439calculateLeftPaddingu2uoSUM(drawScope.getLayoutDirection())));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final boolean drawRight(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        int iRoundToInt = kotlin.math.b.roundToInt(Size.m1664getWidthimpl(this.containerSize));
        float fMo440calculateRightPaddingu2uoSUM = this.overscrollConfig.getDrawPadding().mo440calculateRightPaddingu2uoSUM(drawScope.getLayoutDirection());
        canvas.rotate(90.0f);
        canvas.translate(0.0f, (-iRoundToInt) + drawScope.mo353toPx0680j_4(fMo440calculateRightPaddingu2uoSUM));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final boolean drawTop(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.translate(0.0f, drawScope.mo353toPx0680j_4(this.overscrollConfig.getDrawPadding().mo441calculateTopPaddingD9Ej5fM()));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @VisibleForTesting
    public static /* synthetic */ void getInvalidationEnabled$foundation_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateOverscroll() {
        if (this.invalidationEnabled) {
            this.redrawSignal.setValue(m.f77947a);
        }
    }

    /* JADX INFO: renamed from: pullBottom-0a9Yr6o, reason: not valid java name */
    private final float m189pullBottom0a9Yr6o(long j10, long j11) {
        return (-EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.bottomEffect, -(Offset.m1596getYimpl(j10) / Size.m1661getHeightimpl(this.containerSize)), 1 - (Offset.m1595getXimpl(j11) / Size.m1664getWidthimpl(this.containerSize)))) * Size.m1661getHeightimpl(this.containerSize);
    }

    /* JADX INFO: renamed from: pullLeft-0a9Yr6o, reason: not valid java name */
    private final float m190pullLeft0a9Yr6o(long j10, long j11) {
        return EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.leftEffect, Offset.m1595getXimpl(j10) / Size.m1664getWidthimpl(this.containerSize), 1 - (Offset.m1596getYimpl(j11) / Size.m1661getHeightimpl(this.containerSize))) * Size.m1664getWidthimpl(this.containerSize);
    }

    /* JADX INFO: renamed from: pullRight-0a9Yr6o, reason: not valid java name */
    private final float m191pullRight0a9Yr6o(long j10, long j11) {
        return (-EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.rightEffect, -(Offset.m1595getXimpl(j10) / Size.m1664getWidthimpl(this.containerSize)), Offset.m1596getYimpl(j11) / Size.m1661getHeightimpl(this.containerSize))) * Size.m1664getWidthimpl(this.containerSize);
    }

    /* JADX INFO: renamed from: pullTop-0a9Yr6o, reason: not valid java name */
    private final float m192pullTop0a9Yr6o(long j10, long j11) {
        float fM1595getXimpl = Offset.m1595getXimpl(j11) / Size.m1664getWidthimpl(this.containerSize);
        return EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.topEffect, Offset.m1596getYimpl(j10) / Size.m1661getHeightimpl(this.containerSize), fM1595getXimpl) * Size.m1661getHeightimpl(this.containerSize);
    }

    /* JADX INFO: renamed from: releaseOppositeOverscroll-k-4lQ0M, reason: not valid java name */
    private final boolean m193releaseOppositeOverscrollk4lQ0M(long j10) {
        boolean zIsFinished;
        if (this.leftEffect.isFinished() || Offset.m1595getXimpl(j10) >= 0.0f) {
            zIsFinished = false;
        } else {
            this.leftEffect.onRelease();
            zIsFinished = this.leftEffect.isFinished();
        }
        if (!this.rightEffect.isFinished() && Offset.m1595getXimpl(j10) > 0.0f) {
            this.rightEffect.onRelease();
            zIsFinished = zIsFinished || this.rightEffect.isFinished();
        }
        if (!this.topEffect.isFinished() && Offset.m1596getYimpl(j10) < 0.0f) {
            this.topEffect.onRelease();
            zIsFinished = zIsFinished || this.topEffect.isFinished();
        }
        if (this.bottomEffect.isFinished() || Offset.m1596getYimpl(j10) <= 0.0f) {
            return zIsFinished;
        }
        this.bottomEffect.onRelease();
        return zIsFinished || this.bottomEffect.isFinished();
    }

    private final boolean stopOverscrollAnimation() {
        boolean z10;
        long jM1674getCenteruvyYCjk = SizeKt.m1674getCenteruvyYCjk(this.containerSize);
        EdgeEffectCompat edgeEffectCompat = EdgeEffectCompat.INSTANCE;
        if (edgeEffectCompat.getDistanceCompat(this.leftEffect) == 0.0f) {
            z10 = false;
        } else {
            m190pullLeft0a9Yr6o(Offset.Companion.m1611getZeroF1C5BW0(), jM1674getCenteruvyYCjk);
            z10 = true;
        }
        if (edgeEffectCompat.getDistanceCompat(this.rightEffect) != 0.0f) {
            m191pullRight0a9Yr6o(Offset.Companion.m1611getZeroF1C5BW0(), jM1674getCenteruvyYCjk);
            z10 = true;
        }
        if (edgeEffectCompat.getDistanceCompat(this.topEffect) != 0.0f) {
            m192pullTop0a9Yr6o(Offset.Companion.m1611getZeroF1C5BW0(), jM1674getCenteruvyYCjk);
            z10 = true;
        }
        if (edgeEffectCompat.getDistanceCompat(this.bottomEffect) == 0.0f) {
            return z10;
        }
        m189pullBottom0a9Yr6o(Offset.Companion.m1611getZeroF1C5BW0(), jM1674getCenteruvyYCjk);
        return true;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    @Nullable
    /* JADX INFO: renamed from: consumePostFling-sF-c-tU, reason: not valid java name */
    public Object mo194consumePostFlingsFctU(long j10, @NotNull c<? super m> cVar) {
        this.scrollCycleInProgress = false;
        if (Velocity.m4290getXimpl(j10) > 0.0f) {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.leftEffect, kotlin.math.b.roundToInt(Velocity.m4290getXimpl(j10)));
        } else if (Velocity.m4290getXimpl(j10) < 0.0f) {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.rightEffect, -kotlin.math.b.roundToInt(Velocity.m4290getXimpl(j10)));
        }
        if (Velocity.m4291getYimpl(j10) > 0.0f) {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.topEffect, kotlin.math.b.roundToInt(Velocity.m4291getYimpl(j10)));
        } else if (Velocity.m4291getYimpl(j10) < 0.0f) {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.bottomEffect, -kotlin.math.b.roundToInt(Velocity.m4291getYimpl(j10)));
        }
        if (!Velocity.m4289equalsimpl0(j10, Velocity.Companion.m4301getZero9UxMQ8M())) {
            invalidateOverscroll();
        }
        animateToRelease();
        return m.f77947a;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: consumePostScroll-l7mfB5k, reason: not valid java name */
    public void mo195consumePostScrolll7mfB5k(long j10, long j11, @Nullable Offset offset, int i10) {
        boolean z10;
        if (NestedScrollSource.m3096equalsimpl0(i10, NestedScrollSource.Companion.m3101getDragWNlRxjI())) {
            long jM1605unboximpl = offset != null ? offset.m1605unboximpl() : SizeKt.m1674getCenteruvyYCjk(this.containerSize);
            if (Offset.m1595getXimpl(j11) > 0.0f) {
                m190pullLeft0a9Yr6o(j11, jM1605unboximpl);
            } else if (Offset.m1595getXimpl(j11) < 0.0f) {
                m191pullRight0a9Yr6o(j11, jM1605unboximpl);
            }
            if (Offset.m1596getYimpl(j11) > 0.0f) {
                m192pullTop0a9Yr6o(j11, jM1605unboximpl);
            } else if (Offset.m1596getYimpl(j11) < 0.0f) {
                m189pullBottom0a9Yr6o(j11, jM1605unboximpl);
            }
            z10 = !Offset.m1592equalsimpl0(j11, Offset.Companion.m1611getZeroF1C5BW0());
        } else {
            z10 = false;
        }
        if (m193releaseOppositeOverscrollk4lQ0M(j10) || z10) {
            invalidateOverscroll();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // androidx.compose.foundation.OverscrollEffect
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: consumePreFling-QWom1Mo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo196consumePreFlingQWom1Mo(long r4, @org.jetbrains.annotations.NotNull jc.c<? super androidx.compose.ui.unit.Velocity> r6) {
        /*
            r3 = this;
            float r6 = androidx.compose.ui.unit.Velocity.m4290getXimpl(r4)
            r0 = 0
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 <= 0) goto L28
            androidx.compose.foundation.EdgeEffectCompat r6 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            android.widget.EdgeEffect r1 = r3.leftEffect
            float r1 = r6.getDistanceCompat(r1)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 != 0) goto L16
            goto L28
        L16:
            android.widget.EdgeEffect r1 = r3.leftEffect
            float r2 = androidx.compose.ui.unit.Velocity.m4290getXimpl(r4)
            int r2 = kotlin.math.b.roundToInt(r2)
            r6.onAbsorbCompat(r1, r2)
            float r6 = androidx.compose.ui.unit.Velocity.m4290getXimpl(r4)
            goto L51
        L28:
            float r6 = androidx.compose.ui.unit.Velocity.m4290getXimpl(r4)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 >= 0) goto L50
            androidx.compose.foundation.EdgeEffectCompat r6 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            android.widget.EdgeEffect r1 = r3.rightEffect
            float r1 = r6.getDistanceCompat(r1)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 != 0) goto L3d
            goto L50
        L3d:
            android.widget.EdgeEffect r1 = r3.rightEffect
            float r2 = androidx.compose.ui.unit.Velocity.m4290getXimpl(r4)
            int r2 = kotlin.math.b.roundToInt(r2)
            int r2 = -r2
            r6.onAbsorbCompat(r1, r2)
            float r6 = androidx.compose.ui.unit.Velocity.m4290getXimpl(r4)
            goto L51
        L50:
            r6 = r0
        L51:
            float r1 = androidx.compose.ui.unit.Velocity.m4291getYimpl(r4)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 <= 0) goto L78
            androidx.compose.foundation.EdgeEffectCompat r1 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            android.widget.EdgeEffect r2 = r3.topEffect
            float r2 = r1.getDistanceCompat(r2)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L66
            goto L78
        L66:
            android.widget.EdgeEffect r0 = r3.topEffect
            float r2 = androidx.compose.ui.unit.Velocity.m4291getYimpl(r4)
            int r2 = kotlin.math.b.roundToInt(r2)
            r1.onAbsorbCompat(r0, r2)
            float r0 = androidx.compose.ui.unit.Velocity.m4291getYimpl(r4)
            goto L9f
        L78:
            float r1 = androidx.compose.ui.unit.Velocity.m4291getYimpl(r4)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 >= 0) goto L9f
            androidx.compose.foundation.EdgeEffectCompat r1 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            android.widget.EdgeEffect r2 = r3.bottomEffect
            float r2 = r1.getDistanceCompat(r2)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L8d
            goto L9f
        L8d:
            android.widget.EdgeEffect r0 = r3.bottomEffect
            float r2 = androidx.compose.ui.unit.Velocity.m4291getYimpl(r4)
            int r2 = kotlin.math.b.roundToInt(r2)
            int r2 = -r2
            r1.onAbsorbCompat(r0, r2)
            float r0 = androidx.compose.ui.unit.Velocity.m4291getYimpl(r4)
        L9f:
            long r4 = androidx.compose.ui.unit.VelocityKt.Velocity(r6, r0)
            androidx.compose.ui.unit.Velocity$Companion r6 = androidx.compose.ui.unit.Velocity.Companion
            long r0 = r6.m4301getZero9UxMQ8M()
            boolean r6 = androidx.compose.ui.unit.Velocity.m4289equalsimpl0(r4, r0)
            if (r6 != 0) goto Lb2
            r3.invalidateOverscroll()
        Lb2:
            androidx.compose.ui.unit.Velocity r4 = androidx.compose.ui.unit.Velocity.m4281boximpl(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.mo196consumePreFlingQWom1Mo(long, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: consumePreScroll-A0NYTsA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long mo197consumePreScrollA0NYTsA(long r5, @org.jetbrains.annotations.Nullable androidx.compose.ui.geometry.Offset r7, int r8) {
        /*
            r4 = this;
            boolean r8 = r4.scrollCycleInProgress
            if (r8 != 0) goto La
            r4.stopOverscrollAnimation()
            r8 = 1
            r4.scrollCycleInProgress = r8
        La:
            if (r7 == 0) goto L11
            long r7 = r7.m1605unboximpl()
            goto L17
        L11:
            long r7 = r4.containerSize
            long r7 = androidx.compose.ui.geometry.SizeKt.m1674getCenteruvyYCjk(r7)
        L17:
            float r0 = androidx.compose.ui.geometry.Offset.m1596getYimpl(r5)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L22
        L20:
            r2 = r1
            goto L60
        L22:
            androidx.compose.foundation.EdgeEffectCompat r0 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            android.widget.EdgeEffect r2 = r4.topEffect
            float r2 = r0.getDistanceCompat(r2)
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 != 0) goto L4d
            android.widget.EdgeEffect r2 = r4.bottomEffect
            float r2 = r0.getDistanceCompat(r2)
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 != 0) goto L39
            goto L20
        L39:
            float r2 = r4.m189pullBottom0a9Yr6o(r5, r7)
            android.widget.EdgeEffect r3 = r4.bottomEffect
            float r0 = r0.getDistanceCompat(r3)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L60
            android.widget.EdgeEffect r0 = r4.bottomEffect
            r0.onRelease()
            goto L60
        L4d:
            float r2 = r4.m192pullTop0a9Yr6o(r5, r7)
            android.widget.EdgeEffect r3 = r4.topEffect
            float r0 = r0.getDistanceCompat(r3)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L60
            android.widget.EdgeEffect r0 = r4.topEffect
            r0.onRelease()
        L60:
            float r0 = androidx.compose.ui.geometry.Offset.m1595getXimpl(r5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L69
            goto La9
        L69:
            androidx.compose.foundation.EdgeEffectCompat r0 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            android.widget.EdgeEffect r3 = r4.leftEffect
            float r3 = r0.getDistanceCompat(r3)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L95
            android.widget.EdgeEffect r3 = r4.rightEffect
            float r3 = r0.getDistanceCompat(r3)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L80
            goto La9
        L80:
            float r5 = r4.m191pullRight0a9Yr6o(r5, r7)
            android.widget.EdgeEffect r6 = r4.rightEffect
            float r6 = r0.getDistanceCompat(r6)
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 != 0) goto L93
            android.widget.EdgeEffect r6 = r4.rightEffect
            r6.onRelease()
        L93:
            r1 = r5
            goto La9
        L95:
            float r5 = r4.m190pullLeft0a9Yr6o(r5, r7)
            android.widget.EdgeEffect r6 = r4.leftEffect
            float r6 = r0.getDistanceCompat(r6)
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 != 0) goto L93
            android.widget.EdgeEffect r6 = r4.leftEffect
            r6.onRelease()
            goto L93
        La9:
            long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r2)
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m1611getZeroF1C5BW0()
            boolean r7 = androidx.compose.ui.geometry.Offset.m1592equalsimpl0(r5, r7)
            if (r7 != 0) goto Lbc
            r4.invalidateOverscroll()
        Lbc:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.mo197consumePreScrollA0NYTsA(long, androidx.compose.ui.geometry.Offset, int):long");
    }

    public final void drawOverscroll(@NotNull DrawScope drawScope) {
        boolean zDrawLeft;
        Intrinsics.checkNotNullParameter(drawScope, "<this>");
        androidx.compose.ui.graphics.Canvas canvas = drawScope.getDrawContext().getCanvas();
        this.redrawSignal.getValue();
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        EdgeEffectCompat edgeEffectCompat = EdgeEffectCompat.INSTANCE;
        if (edgeEffectCompat.getDistanceCompat(this.leftEffectNegation) != 0.0f) {
            drawRight(drawScope, this.leftEffectNegation, nativeCanvas);
            this.leftEffectNegation.finish();
        }
        if (this.leftEffect.isFinished()) {
            zDrawLeft = false;
        } else {
            zDrawLeft = drawLeft(drawScope, this.leftEffect, nativeCanvas);
            edgeEffectCompat.onPullDistanceCompat(this.leftEffectNegation, edgeEffectCompat.getDistanceCompat(this.leftEffect), 0.0f);
        }
        if (edgeEffectCompat.getDistanceCompat(this.topEffectNegation) != 0.0f) {
            drawBottom(drawScope, this.topEffectNegation, nativeCanvas);
            this.topEffectNegation.finish();
        }
        if (!this.topEffect.isFinished()) {
            zDrawLeft = drawTop(drawScope, this.topEffect, nativeCanvas) || zDrawLeft;
            edgeEffectCompat.onPullDistanceCompat(this.topEffectNegation, edgeEffectCompat.getDistanceCompat(this.topEffect), 0.0f);
        }
        if (edgeEffectCompat.getDistanceCompat(this.rightEffectNegation) != 0.0f) {
            drawLeft(drawScope, this.rightEffectNegation, nativeCanvas);
            this.rightEffectNegation.finish();
        }
        if (!this.rightEffect.isFinished()) {
            zDrawLeft = drawRight(drawScope, this.rightEffect, nativeCanvas) || zDrawLeft;
            edgeEffectCompat.onPullDistanceCompat(this.rightEffectNegation, edgeEffectCompat.getDistanceCompat(this.rightEffect), 0.0f);
        }
        if (edgeEffectCompat.getDistanceCompat(this.bottomEffectNegation) != 0.0f) {
            drawTop(drawScope, this.bottomEffectNegation, nativeCanvas);
            this.bottomEffectNegation.finish();
        }
        if (!this.bottomEffect.isFinished()) {
            boolean z10 = drawBottom(drawScope, this.bottomEffect, nativeCanvas) || zDrawLeft;
            edgeEffectCompat.onPullDistanceCompat(this.bottomEffectNegation, edgeEffectCompat.getDistanceCompat(this.bottomEffect), 0.0f);
            zDrawLeft = z10;
        }
        if (zDrawLeft) {
            invalidateOverscroll();
        }
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    @NotNull
    public Modifier getEffectModifier() {
        return this.effectModifier;
    }

    public final boolean getInvalidationEnabled$foundation_release() {
        return this.invalidationEnabled;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public boolean isEnabled() {
        return this.isEnabledState.getValue().booleanValue();
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public boolean isInProgress() {
        List<EdgeEffect> list = this.allEffects;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!(EdgeEffectCompat.INSTANCE.getDistanceCompat(list.get(i10)) == 0.0f)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public void setEnabled(boolean z10) {
        boolean z11 = this.isEnabled != z10;
        this.isEnabledState.setValue(Boolean.valueOf(z10));
        this.isEnabled = z10;
        if (z11) {
            this.scrollCycleInProgress = false;
            animateToRelease();
        }
    }

    public final void setInvalidationEnabled$foundation_release(boolean z10) {
        this.invalidationEnabled = z10;
    }
}
