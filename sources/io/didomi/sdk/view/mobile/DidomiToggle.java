package io.didomi.sdk.view.mobile;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Switch;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Keep;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import com.google.android.material.navigation.NavigationBarView;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.ok;
import io.didomi.sdk.s2;
import io.didomi.sdk.s6;
import io.didomi.sdk.v;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class DidomiToggle extends FrameLayout {
    private boolean animate;

    @NotNull
    private final s6 binding;

    @Nullable
    private a callback;
    private boolean hasMiddleState;

    @NotNull
    private State state;
    public ok themeProvider;

    public interface a {
        void a(@NotNull DidomiToggle didomiToggle, @NotNull State state);
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68237a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f68237a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiToggle(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFinishInflate$lambda$3(DidomiToggle this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.toggleState();
    }

    private final void toggleView() {
        int i10;
        ImageView imageView = this.binding.f67601d;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(imageView.getLayoutParams());
        int i11 = b.f68237a[this.state.ordinal()];
        if (i11 == 1) {
            i10 = 8388629;
        } else if (i11 == 2) {
            i10 = NavigationBarView.ITEM_GRAVITY_START_CENTER;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = 17;
        }
        layoutParams.gravity = i10;
        imageView.setLayoutParams(layoutParams);
        ViewCompat.setBackgroundTintList(imageView, ColorStateList.valueOf(ContextCompat.getColor(imageView.getContext(), this.state.getColorRes())));
        imageView.setImageResource(this.state.getIconRes());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    @NotNull
    public CharSequence getAccessibilityClassName() {
        String name = Switch.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final boolean getAnimate() {
        return this.animate;
    }

    public final boolean getHasMiddleState() {
        return this.hasMiddleState;
    }

    @NotNull
    public final State getState() {
        return this.state;
    }

    @NotNull
    public final ok getThemeProvider() {
        ok okVar = this.themeProvider;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (this.themeProvider == null) {
            return;
        }
        View view = this.binding.f67600c;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(getResources().getDisplayMetrics().density * 180.0f);
        gradientDrawable.setColor(ContextCompat.getColor(getContext(), isInEditMode() ? R.color.darker_gray : getThemeProvider().t() ? io.didomi.sdk.R.color.didomi_dark_divider : io.didomi.sdk.R.color.didomi_light_divider));
        view.setBackground(gradientDrawable);
        if (this.hasMiddleState || this.state != State.UNKNOWN) {
            toggleView();
        } else {
            setState(State.DISABLED);
        }
        setAnimate(true);
        setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.view.mobile.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DidomiToggle.onFinishInflate$lambda$3(this.f68241a, view2);
            }
        });
    }

    public final void setAnimate(boolean z10) {
        LayoutTransition layoutTransition;
        this.animate = z10;
        FrameLayout frameLayout = this.binding.f67599b;
        if (!z10 || v.f68136a.get()) {
            layoutTransition = null;
        } else {
            layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(150L);
            layoutTransition.enableTransitionType(4);
            layoutTransition.setInterpolator(4, new FastOutLinearInInterpolator());
        }
        frameLayout.setLayoutTransition(layoutTransition);
    }

    public final void setCallback(@Nullable a aVar) {
        this.callback = aVar;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setAlpha(z10 ? 1.0f : 0.6f);
    }

    public final void setHasMiddleState(boolean z10) {
        this.hasMiddleState = z10;
    }

    public final void setState(@NotNull State value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.state = value;
        toggleView();
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(this, this.state);
        }
    }

    public final void setThemeProvider(@NotNull ok okVar) {
        Intrinsics.checkNotNullParameter(okVar, "<set-?>");
        this.themeProvider = okVar;
    }

    public final void toggleState() {
        setState(this.state.nextState(this.hasMiddleState));
        toggleView();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Keep
    public static final class State {
        private static final /* synthetic */ kc.a $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State DISABLED = new State("DISABLED", 0, io.didomi.sdk.R.color.didomi_toggle_disabled, io.didomi.sdk.R.drawable.didomi_ic_toggle_cross);
        public static final State ENABLED = new State("ENABLED", 1, io.didomi.sdk.R.color.didomi_toggle_enabled, io.didomi.sdk.R.drawable.didomi_ic_toggle_check);
        public static final State UNKNOWN = new State("UNKNOWN", 2, io.didomi.sdk.R.color.didomi_toggle_unknown, 0, 2, null);
        private final int colorRes;
        private final int iconRes;

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f68236a;

            static {
                int[] iArr = new int[State.values().length];
                try {
                    iArr[State.ENABLED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[State.DISABLED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[State.UNKNOWN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f68236a = iArr;
            }
        }

        private static final /* synthetic */ State[] $values() {
            return new State[]{DISABLED, ENABLED, UNKNOWN};
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }

        private State(@ColorRes String str, @DrawableRes int i10, int i11, int i12) {
            this.colorRes = i11;
            this.iconRes = i12;
        }

        @NotNull
        public static kc.a getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        public final int getColorRes() {
            return this.colorRes;
        }

        public final int getIconRes() {
            return this.iconRes;
        }

        @NotNull
        public final State nextState(boolean z10) {
            int i10 = a.f68236a[ordinal()];
            if (i10 == 1) {
                return DISABLED;
            }
            if (i10 == 2) {
                return z10 ? UNKNOWN : ENABLED;
            }
            if (i10 == 3) {
                return ENABLED;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* synthetic */ State(String str, int i10, int i11, int i12, int i13, l lVar) {
            this(str, i10, i11, (i13 & 2) != 0 ? 0 : i12);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiToggle(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DidomiToggle(Context context, AttributeSet attributeSet, int i10, int i11, l lVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DidomiToggle(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        s2 component$android_release;
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        s6 s6VarA = s6.a(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(s6VarA, "inflate(...)");
        this.binding = s6VarA;
        this.state = State.UNKNOWN;
        this.animate = !v.f68136a.get();
        this.hasMiddleState = true;
        if (!isInEditMode() && (component$android_release = Didomi.Companion.getInstance().getComponent$android_release()) != null) {
            component$android_release.a(this);
        }
        if (attributeSet != null) {
            int[] DidomiToggle = io.didomi.sdk.R.styleable.DidomiToggle;
            Intrinsics.checkNotNullExpressionValue(DidomiToggle, "DidomiToggle");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DidomiToggle, 0, 0);
            if (typedArrayObtainStyledAttributes.hasValue(io.didomi.sdk.R.styleable.DidomiToggle_didomi_enabled)) {
                setEnabled(typedArrayObtainStyledAttributes.getBoolean(io.didomi.sdk.R.styleable.DidomiToggle_didomi_enabled, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(io.didomi.sdk.R.styleable.DidomiToggle_didomi_has_middle_state)) {
                this.hasMiddleState = typedArrayObtainStyledAttributes.getBoolean(io.didomi.sdk.R.styleable.DidomiToggle_didomi_has_middle_state, true);
            }
            if (typedArrayObtainStyledAttributes.hasValue(io.didomi.sdk.R.styleable.DidomiToggle_didomi_state)) {
                setState((State) State.getEntries().get(typedArrayObtainStyledAttributes.getInt(io.didomi.sdk.R.styleable.DidomiToggle_didomi_state, 0)));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
