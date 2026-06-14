package com.kpadplayer.general.parentalLock;

import android.R;
import android.animation.Animator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kpadplayer.general.EventMessage;
import com.kpadplayer.general.assets_handling.StringAssetsUtils;
import com.kpadplayer.general.parentalLock.CustomCardView.KPCardView;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.general.utils.ScreenUtils;
import com.kpadplayer.general.utils.SdkAnimationsUtils;
import com.kpadplayer.general.utils.SdkToast;
import com.kpadplayer.general.utils.SharedPreferencesUtils;
import com.kpadplayer.general.utils.Utils;
import java.util.Random;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public class ParentalLockDialog extends BaseDialog {
    private static final int DIALOG_BACKGROUND = Color.parseColor("#0fcaf7");
    private static final int DIALOG_BACKGROUND_CORNER_RADIUS = 4;
    public static final String PARENTAL_LOCK_ACTIVE_KEY = "PARENTAL_LOCK_ACTIVE_KEY_BOOLEAN";
    public static final float PIVOT_X_FACTOR = 0.722f;
    public static final float PIVOT_Y_FACTOR = 0.04f;
    private final int NUMBER_OF_COLUMNS;
    private final String TAG;
    private View mAnimatableView;
    private int mCounter;
    private TextView mDialogMessage;
    private TextView mDialogTitleTextView;
    private LinearLayout mEquationContainerView;
    private TextView mEquationTextView;
    private TextView mFeedbackMessage;
    private TextView mFeedbackMessageAction;
    private View mFeedbackMessageContainer;
    private Handler mHandler;
    private RelativeLayout mInnerViewContainer;
    private boolean mIsGateToGooglePlay;
    private boolean mIsLockActive;
    private boolean mIsLockChangeSuccessfully;
    private ParentLockDialogListener mParentLockDialogListener;
    private int[] mPopLocation;
    private TextView mResTextView1;
    private TextView mResTextView2;
    private TextView mResTextView3;
    private TextView mResTextView4;
    private int mRightResultIndex;
    private View mRootView;
    private int mSize;
    private Random random;

    public interface IOnParentalDialogListener {
        void onCloseDialog();

        void onInputPass(boolean z10);
    }

    public interface ParentLockDialogListener {
        void onPasswordEntered(boolean z10);
    }

    public ParentalLockDialog(Context context, boolean z10, int[] iArr) {
        super(context, R.style.Theme.Translucent.NoTitleBar.Fullscreen);
        this.TAG = ParentalLockDialog.class.getSimpleName();
        this.NUMBER_OF_COLUMNS = 4;
        this.random = new Random();
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        requestWindowFeature(1);
        this.mPopLocation = iArr;
        this.mIsGateToGooglePlay = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateFeedBackMessageBack() {
        this.mFeedbackMessageContainer.setVisibility(4);
        this.mEquationContainerView.setVisibility(0);
    }

    private void animateFeedBackMessageError() {
        this.mCounter++;
        String langString = StringAssetsUtils.getLangString(getContext(), StringAssetsUtils.PLD_TITLE_WRONG_SELECTION_TRY_AGAIN);
        SpannableString spannableString = new SpannableString(StringAssetsUtils.getLangString(getContext(), StringAssetsUtils.PLD_TITLE_WRONG_SELECTION));
        SpannableString spannableString2 = new SpannableString(langString);
        spannableString2.setSpan(new StyleSpan(1), 0, spannableString2.length(), 0);
        this.mFeedbackMessage.setText(spannableString);
        this.mFeedbackMessageAction.setText(spannableString2);
        this.mFeedbackMessageContainer.setVisibility(0);
        this.mEquationContainerView.setVisibility(4);
    }

    private void animateFeedBackMessageSuccess(boolean z10) {
        if (z10) {
            closeParentalDialog();
            SdkToast.getSdkInstance(getContext()).showToast(StringAssetsUtils.getLangString(getContext(), StringAssetsUtils.PLD_TITLE_LOCK_DEACTIVATED), 1);
        } else {
            closeParentalDialog();
            SdkToast.getSdkInstance(getContext()).showToast(StringAssetsUtils.getLangString(getContext(), StringAssetsUtils.PLD_TITLE_LOCK_ACTIVATED), 1);
        }
        this.mFeedbackMessageContainer.setVisibility(0);
        this.mInnerViewContainer.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkResolutionResult(int i10) {
        try {
            if (i10 != this.mRightResultIndex) {
                animateFeedBackMessageError();
                return;
            }
            this.mIsLockChangeSuccessfully = true;
            if (this.mIsGateToGooglePlay) {
                closeParentalDialog();
            } else {
                if (this.mIsLockActive) {
                    saveParentalLockState(getContext(), false);
                } else {
                    saveParentalLockState(getContext(), true);
                }
                animateFeedBackMessageSuccess(this.mIsLockActive);
                ParentLockDialogListener parentLockDialogListener = this.mParentLockDialogListener;
                if (parentLockDialogListener != null) {
                    parentLockDialogListener.onPasswordEntered(true);
                }
            }
            ParentLockDialogListener parentLockDialogListener2 = this.mParentLockDialogListener;
            if (parentLockDialogListener2 != null) {
                parentLockDialogListener2.onPasswordEntered(true);
                this.mCounter++;
            }
        } catch (Exception e10) {
            KPLogger.e(this.TAG, "Error when trying to handle lock icon click: " + e10.getMessage());
        }
    }

    private void generateQuestionAnswerSequence() {
        int iNextInt;
        int[] iArr = new int[20];
        int[] iArr2 = new int[4];
        int iNextInt2 = this.random.nextInt(9);
        int iNextInt3 = this.random.nextInt(9);
        int iNextInt4 = this.random.nextInt(3);
        this.mRightResultIndex = iNextInt4;
        iArr2[iNextInt4] = iNextInt2 + iNextInt3;
        for (int i10 = 0; i10 < 4; i10++) {
            if (i10 != this.mRightResultIndex) {
                while (true) {
                    iNextInt = this.random.nextInt(19);
                    iArr2[i10] = iNextInt;
                    if (iArr[iNextInt] == 0 && iNextInt != iArr2[this.mRightResultIndex]) {
                        break;
                    }
                }
                iArr[iNextInt] = 1;
            }
        }
        this.mEquationTextView.setText("" + iNextInt2 + " + " + iNextInt3 + " = ?");
        for (int i11 = 0; i11 < 4; i11++) {
            if (i11 == 0) {
                this.mResTextView1.setText("" + iArr2[0]);
            } else if (i11 == 1) {
                this.mResTextView2.setText("" + iArr2[1]);
            } else if (i11 == 2) {
                this.mResTextView3.setText("" + iArr2[2]);
            } else if (i11 == 3) {
                this.mResTextView4.setText("" + iArr2[3]);
            }
        }
    }

    private void initDialog() {
        this.mHandler = new Handler();
        initDialogBackgroundView();
        initTitle();
        initDialogWidth();
        initExitButton();
        initQuestionAnswerView();
        initMessageTextView();
        initFeedbackMessageView();
        prepareDialog();
        this.mCounter = 0;
    }

    private void initDialogBackgroundView() {
        KPCardView kPCardView = (KPCardView) this.mRootView.findViewById(ParentalLockLayoutGenerator.PARENTAL_CARDVIEW_ID);
        kPCardView.setRadius(Utils.dpTOpx(getContext(), 4.0f));
        kPCardView.setCardBackgroundColor(DIALOG_BACKGROUND);
    }

    private void initDialogWidth() {
        this.mAnimatableView = this.mRootView.findViewById(ParentalLockLayoutGenerator.ANIMATABLE_VIEW);
        if (ScreenUtils.getIsTablet(getContext())) {
            this.mAnimatableView.getLayoutParams().width = (int) (Math.min(ScreenUtils.getScreenSize(getContext(), true), ScreenUtils.getScreenSize(getContext(), false)) * 0.8f);
        } else {
            this.mAnimatableView.getLayoutParams().width = Math.min(ScreenUtils.getScreenSize(getContext(), true), ScreenUtils.getScreenSize(getContext(), false));
        }
    }

    private void initExitButton() {
        this.mRootView.findViewById(ParentalLockLayoutGenerator.EXIT_BUTTON_ID).setOnClickListener(new View.OnClickListener() { // from class: com.kpadplayer.general.parentalLock.ParentalLockDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SdkAnimationsUtils.animateClick(view, new Animator.AnimatorListener() { // from class: com.kpadplayer.general.parentalLock.ParentalLockDialog.2.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ParentalLockDialog.this.closeParentalDialog();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
            }
        });
    }

    private void initFeedbackMessageView() {
        View viewFindViewById = this.mRootView.findViewById(ParentalLockLayoutGenerator.FEEDBACK_MESSAGE_CONTAINER_ID);
        this.mFeedbackMessageContainer = viewFindViewById;
        viewFindViewById.setSoundEffectsEnabled(false);
        this.mFeedbackMessageContainer.setOnClickListener(new View.OnClickListener() { // from class: com.kpadplayer.general.parentalLock.ParentalLockDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ParentalLockDialog.this.prepareDialog();
                if (ParentalLockDialog.this.mIsLockChangeSuccessfully) {
                    ParentalLockDialog.this.mIsLockChangeSuccessfully = false;
                }
                ParentalLockDialog.this.animateFeedBackMessageBack();
            }
        });
        this.mFeedbackMessage = (TextView) this.mRootView.findViewById(ParentalLockLayoutGenerator.FEEDBACK_MESSAGE_TEXT_VIEW_ID);
        this.mFeedbackMessageAction = (TextView) this.mRootView.findViewById(ParentalLockLayoutGenerator.FEEDBACK_ACTION_TEXT_VIEW_ID);
        RelativeLayout relativeLayout = (RelativeLayout) this.mRootView.findViewById(ParentalLockLayoutGenerator.INNER_VIEW_CONTAINER_ID);
        this.mInnerViewContainer = relativeLayout;
        relativeLayout.getLayoutParams().width = this.mSize;
        this.mInnerViewContainer.getLayoutParams().height = (int) ((this.mSize / 4) * 1.85f);
    }

    private void initMessageTextView() {
        this.mDialogMessage = (TextView) this.mRootView.findViewById(ParentalLockLayoutGenerator.PARENTAL_LOCK_DIALOG_MESSAGE_TEXTVIEW_ID);
    }

    private void initQuestionAnswerView() {
        this.mEquationContainerView = (LinearLayout) this.mRootView.findViewById(ParentalLockLayoutGenerator.EQUATION_VIEW_CONTAINER_ID);
        this.mEquationTextView = (TextView) this.mRootView.findViewById(ParentalLockLayoutGenerator.EQUATION_TEXT_VIEW_ID);
        TextView textView = (TextView) this.mRootView.findViewById(ParentalLockLayoutGenerator.ANSWER_1_TEXT_VIEW_ID);
        this.mResTextView1 = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kpadplayer.general.parentalLock.ParentalLockDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ParentalLockDialog.this.checkResolutionResult(0);
            }
        });
        TextView textView2 = (TextView) this.mRootView.findViewById(ParentalLockLayoutGenerator.ANSWER_2_TEXT_VIEW_ID);
        this.mResTextView2 = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kpadplayer.general.parentalLock.ParentalLockDialog.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ParentalLockDialog.this.checkResolutionResult(1);
            }
        });
        TextView textView3 = (TextView) this.mRootView.findViewById(ParentalLockLayoutGenerator.ANSWER_3_TEXT_VIEW_ID);
        this.mResTextView3 = textView3;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.kpadplayer.general.parentalLock.ParentalLockDialog.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ParentalLockDialog.this.checkResolutionResult(2);
            }
        });
        TextView textView4 = (TextView) this.mRootView.findViewById(ParentalLockLayoutGenerator.ANSWER_4_TEXT_VIEW_ID);
        this.mResTextView4 = textView4;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.kpadplayer.general.parentalLock.ParentalLockDialog.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ParentalLockDialog.this.checkResolutionResult(3);
            }
        });
    }

    private void initTitle() {
        this.mDialogTitleTextView = (TextView) this.mRootView.findViewById(ParentalLockLayoutGenerator.PARENTAL_DIALOG_TITLE_ID);
    }

    public static boolean isLockStateChanged(Context context) {
        return SharedPreferencesUtils.hasBooleanSharedPreferencesData(context, PARENTAL_LOCK_ACTIVE_KEY);
    }

    public static boolean isParentalLockActive(Context context) {
        return SharedPreferencesUtils.loadBooleanValue(context, PARENTAL_LOCK_ACTIVE_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepareDialog() {
        try {
            boolean zIsParentalLockActive = isParentalLockActive(getContext());
            this.mIsLockActive = zIsParentalLockActive;
            if (this.mIsGateToGooglePlay) {
                this.mDialogTitleTextView.setText(StringAssetsUtils.getLangString(getContext(), StringAssetsUtils.PLD_TITLE_FOR_GOOGLE_PLAY));
            } else if (zIsParentalLockActive) {
                this.mDialogTitleTextView.setText(StringAssetsUtils.getLangString(getContext(), StringAssetsUtils.PLD_TITLE_DEACTIVATE));
            } else {
                this.mDialogTitleTextView.setText(StringAssetsUtils.getLangString(getContext(), StringAssetsUtils.PLD_TITLE_ACTIVATE));
            }
            if (this.mIsGateToGooglePlay) {
                this.mDialogMessage.setText(StringAssetsUtils.getLangString(getContext(), StringAssetsUtils.PLD_TITLE_GOOGLE_PLAY_GATE_NEW));
            } else if (this.mIsLockActive) {
                this.mDialogMessage.setText(StringAssetsUtils.getLangString(getContext(), StringAssetsUtils.PLD_TITLE_LOCK_DEACTIVATION_NEW));
            } else {
                this.mDialogMessage.setText(StringAssetsUtils.getLangString(getContext(), StringAssetsUtils.PLD_TITLE_LOCK_ACTIVATION_NEW));
            }
        } catch (Exception e10) {
            KPLogger.e(this.TAG, "Error when trying to prepareDialog: " + e10.getMessage());
        }
        generateQuestionAnswerSequence();
    }

    public static void saveParentalLockState(Context context, boolean z10) {
        SharedPreferencesUtils.saveBooleanValue(context, PARENTAL_LOCK_ACTIVE_KEY, z10);
    }

    public static ParentalLockDialog startParentalDialog(Context context, boolean z10, float f10, float f11, final IOnParentalDialogListener iOnParentalDialogListener) {
        ParentalLockDialog parentalLockDialog = new ParentalLockDialog(context, z10, new int[]{(int) (ScreenUtils.getScreenSize(context, true) * f10), (int) (ScreenUtils.getScreenSize(context, false) * f11)});
        parentalLockDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.kpadplayer.general.parentalLock.ParentalLockDialog.8
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                iOnParentalDialogListener.onCloseDialog();
            }
        });
        parentalLockDialog.setParentLockDialogListener(new ParentLockDialogListener() { // from class: com.kpadplayer.general.parentalLock.ParentalLockDialog.9
            @Override // com.kpadplayer.general.parentalLock.ParentalLockDialog.ParentLockDialogListener
            public void onPasswordEntered(boolean z11) {
                iOnParentalDialogListener.onInputPass(z11);
            }
        });
        parentalLockDialog.show();
        return parentalLockDialog;
    }

    @Override // com.kpadplayer.general.parentalLock.BaseDialog
    public void closeDialog() {
        try {
            EventBus.getDefault().post(new EventMessage(EventMessage.MessageType.PARENTAL_DIALOG_CLOSE));
        } catch (Exception e10) {
            KPLogger.e(this.TAG, "Error when trying to send parental dialog close message: " + e10.getMessage());
        }
        super.closeDialog();
    }

    public void closeParentalDialog() {
        this.mHandler.removeCallbacksAndMessages(null);
        ParentLockDialogListener parentLockDialogListener = this.mParentLockDialogListener;
        if (parentLockDialogListener != null) {
            parentLockDialogListener.onPasswordEntered(false);
        }
        closeDialog();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mSize = Math.min(ScreenUtils.getScreenSize(getContext(), true), ScreenUtils.getScreenSize(getContext(), false));
        if (ScreenUtils.getIsTablet(getContext())) {
            this.mSize = (int) (this.mSize * 0.8f);
        }
        View viewGenerateParentalLockView = ParentalLockLayoutGenerator.generateParentalLockView(getContext(), this.mSize);
        this.mRootView = viewGenerateParentalLockView;
        setContentView(viewGenerateParentalLockView);
        initDialog();
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
    }

    public void setParentLockDialogListener(ParentLockDialogListener parentLockDialogListener) {
        this.mParentLockDialogListener = parentLockDialogListener;
    }

    @Override // com.kpadplayer.general.parentalLock.BaseDialog, android.app.Dialog
    public void show() {
        super.openDialog();
        this.mAnimatableView.setVisibility(0);
        Utils.setOnGlobalLayoutFinishListener(this.mAnimatableView, new Utils.OnGlobalLayoutFinishedListener() { // from class: com.kpadplayer.general.parentalLock.ParentalLockDialog.7
            @Override // com.kpadplayer.general.utils.Utils.OnGlobalLayoutFinishedListener
            public void onLayoutFinished() {
                ParentalLockDialog.this.mAnimatableView.setVisibility(0);
            }
        });
    }
}
