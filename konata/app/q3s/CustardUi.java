package konata.app.q3s;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes2.dex */
public final class CustardUi {
    private static final int AMBER = -8762846;
    private static final int BAD = -33436;
    private static final int BG_BOT = -16186108;
    private static final int BG_MID = -15069172;
    private static final int BG_TOP = -12967150;
    private static final int CARAMEL = -3569077;
    private static final int CARD_BOT = -652997368;
    private static final int CARD_STROKE = -11914463;
    private static final int CARD_TOP = -433973745;
    private static final int CREAM = -3102;
    private static final int DISABLED = -9742782;
    private static final int GOLD = -736406;
    private static final int GOLD_DARK = -2645175;
    private static final int INSET_FILL = -15594744;
    private static final int INSET_STROKE = -12965861;
    private static final int MUTED = -6257304;
    private static final int OK = -6561125;
    private static final int ON_GOLD = -15069432;
    private static final int TAN = -2505821;
    private static final int WARN = -16804;
    private final Activity act;
    private Button btnEnable;
    private Button btnForget;
    private Button btnPair;
    private Button btnPairStart;
    private Button btnReconnect;
    private Button btnRoot;
    private EditText codeInput;
    private TextView connBadgeView;
    private final float density;
    private TextView logView;
    private TextView statusView;
    private final Typeface regular = Typeface.create("sans-serif", 0);
    private final Typeface medium = Typeface.create("sans-serif-medium", 0);
    private final Typeface black = Typeface.create("sans-serif-black", 0);
    private final Typeface mono = Typeface.MONOSPACE;

    private enum Style {
        GOLD,
        DARK,
        OUTLINE_GOLD,
        GHOST
    }

    private CustardUi(Activity activity) {
        this.act = activity;
        this.density = activity.getResources().getDisplayMetrics().density;
    }

    public static ScrollView build(Activity activity) {
        return new CustardUi(activity).create();
    }

    private ScrollView create() {
        ScrollView scrollView = new ScrollView(this.act);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{BG_TOP, BG_MID, BG_BOT});
        gradientDrawable.setCornerRadius(0.0f);
        scrollView.setBackground(gradientDrawable);
        FrameLayout frameLayout = new FrameLayout(this.act);
        frameLayout.setBackground(gradientDrawable);
        addBlob(frameLayout, 18, 586466154, 8388661, 0, 22, 132, 0);
        addBlob(frameLayout, 10, 868846155, 8388661, 0, 64, 96, 0);
        addBlob(frameLayout, 22, 536134506, 8388661, 0, 18, 40, 0);
        addBlob(frameLayout, 8, 785883977, 8388661, 0, 86, 268, 0);
        addBlob(frameLayout, 9, 653575018, 8388661, 0, 134, 690, 0);
        LinearLayout linearLayout = new LinearLayout(this.act);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(38.0f), dp(24.0f), dp(38.0f), dp(30.0f));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        scrollView.addView(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        buildHeader(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(this.act);
        linearLayout2.setOrientation(0);
        linearLayout2.setBaselineAligned(false);
        LinearLayout makeCard = makeCard();
        buildPairCard(makeCard);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginEnd(dp(14.0f));
        linearLayout2.addView(makeCard, layoutParams);
        LinearLayout makeCard2 = makeCard();
        buildRootCard(makeCard2);
        linearLayout2.addView(makeCard2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(16.0f);
        linearLayout.addView(linearLayout2, layoutParams2);
        buildInfoRow(linearLayout, "Build gate", "Quest 3S (panther)  ·  build 4183210031400610  ·  kernel 5.10.252-ge3ce31dc3774", "●  VERIFIED", OK, 12);
        buildInfoRow(linearLayout, "Runtime-only root", "Temporary root for this boot. No partition is written. Start from a fresh reboot with SELinux Enforcing.", "●  ENFORCING", GOLD, 10);
        LinearLayout makeCard3 = makeCard();
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = dp(12.0f);
        linearLayout.addView(makeCard3, layoutParams3);
        buildLogCard(makeCard3);
        TextView makeText = makeText("For Quest 3S (panther)  ·  build 4183210031400610\nRuntime-only root. No partition is written.", 10.5f, MUTED, this.regular);
        makeText.setGravity(17);
        makeText.setPadding(0, dp(16.0f), 0, 0);
        linearLayout.addView(makeText, new LinearLayout.LayoutParams(-1, -2));
        pushFields();
        return scrollView;
    }

    private void buildHeader(LinearLayout linearLayout) {
        LinearLayout linearLayout2 = new LinearLayout(this.act);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        LinearLayout linearLayout3 = new LinearLayout(this.act);
        linearLayout3.setOrientation(1);
        TextView makeText = makeText("ROOT & CONNECTION", 10.5f, GOLD, this.medium);
        makeText.setLetterSpacing(0.22f);
        linearLayout3.addView(makeText);
        TextView makeText2 = makeText("Headset setup", 34.0f, CREAM, this.black);
        makeText2.setLineSpacing(0.0f, 1.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = dp(1.0f);
        linearLayout3.addView(makeText2, layoutParams);
        TextView makeText3 = makeText("Custard  ·  Quest 3S (panther)", 11.5f, MUTED, this.medium);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = dp(3.0f);
        linearLayout3.addView(makeText3, layoutParams2);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout linearLayout4 = new LinearLayout(this.act);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        this.connBadgeView = makeText("●  Not connected", 12.5f, MUTED, this.medium);
        this.connBadgeView.setSingleLine(true);
        this.connBadgeView.setMaxWidth(dp(300.0f));
        this.connBadgeView.setEllipsize(TextUtils.TruncateAt.END);
        this.connBadgeView.setGravity(17);
        this.connBadgeView.setPadding(dp(15.0f), dp(9.0f), dp(15.0f), dp(9.0f));
        this.connBadgeView.setBackground(round(-870641139, 22.0f, CARD_STROKE, 1.0f));
        linearLayout4.addView(this.connBadgeView, new LinearLayout.LayoutParams(-2, -2));
        TextView makeText4 = makeText("●  Quest 3S", 12.0f, GOLD, this.medium);
        makeText4.setSingleLine(true);
        makeText4.setGravity(17);
        makeText4.setPadding(dp(15.0f), dp(9.0f), dp(15.0f), dp(9.0f));
        makeText4.setBackground(round(-870641139, 22.0f, AMBER, 1.2f));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginStart(dp(10.0f));
        linearLayout4.addView(makeText4, layoutParams3);
        linearLayout2.addView(linearLayout4, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
    }

    private void buildPairCard(LinearLayout linearLayout) {
        addCardHeader(linearLayout, "◈", "1 · Pair & connect", "Pair once with the headset's own debugging. No PC needed.", OK);
        TextView makeText = makeText("●  Wireless ADB  ·  Quest 3S (panther)", 12.0f, GOLD, this.medium);
        makeText.setPadding(dp(14.0f), dp(10.0f), dp(14.0f), dp(10.0f));
        makeText.setBackground(round(858528785, 12.0f, -9746394, 1.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(14.0f);
        linearLayout.addView(makeText, layoutParams);
        View makeText2 = makeText("Build 4183210031400610  ·  Kernel 5.10.252-ge3ce31dc3774", 11.0f, MUTED, this.regular);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(7.0f);
        linearLayout.addView(makeText2, layoutParams2);
        TextView makeText3 = makeText("PAIRING CODE", 10.0f, MUTED, this.medium);
        makeText3.setLetterSpacing(0.16f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = dp(14.0f);
        linearLayout.addView(makeText3, layoutParams3);
        LinearLayout linearLayout2 = new LinearLayout(this.act);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        this.codeInput = new EditText(this.act);
        this.codeInput.setHint("6-digit code");
        this.codeInput.setInputType(2);
        this.codeInput.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
        this.codeInput.setTextColor(CREAM);
        this.codeInput.setHintTextColor(MUTED);
        this.codeInput.setTextSize(2, 22.0f);
        this.codeInput.setTypeface(this.medium);
        this.codeInput.setGravity(17);
        this.codeInput.setIncludeFontPadding(false);
        this.codeInput.setSingleLine(true);
        this.codeInput.setBackgroundTintList(null);
        this.codeInput.setBackground(round(INSET_FILL, 14.0f, INSET_STROKE, 1.2f));
        this.codeInput.setPadding(dp(14.0f), 0, dp(14.0f), 0);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, dp(54.0f), 1.0f);
        layoutParams4.setMarginEnd(dp(10.0f));
        linearLayout2.addView(this.codeInput, layoutParams4);
        this.btnPair = makeButton("PAIR & CONNECT", Style.GOLD, 54.0f, 12.5f);
        this.btnPair.setOnClickListener(actionClick("buildUi$lambda$46"));
        linearLayout2.addView(this.btnPair, new LinearLayout.LayoutParams(dp(178.0f), dp(54.0f)));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = dp(6.0f);
        linearLayout.addView(linearLayout2, layoutParams5);
        LinearLayout linearLayout3 = new LinearLayout(this.act);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        this.btnPairStart = makeButton("FIND PAIRING PORT", Style.DARK, 46.0f, 11.5f);
        this.btnPairStart.setOnClickListener(actionClick("buildUi$lambda$40"));
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, dp(46.0f), 1.0f);
        layoutParams6.setMarginEnd(dp(8.0f));
        linearLayout3.addView(this.btnPairStart, layoutParams6);
        this.btnReconnect = makeButton("RECONNECT", Style.DARK, 46.0f, 11.5f);
        this.btnReconnect.setOnClickListener(actionClick("buildUi$lambda$49"));
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(dp(132.0f), dp(46.0f));
        layoutParams7.setMarginEnd(dp(8.0f));
        linearLayout3.addView(this.btnReconnect, layoutParams7);
        this.btnForget = makeButton("FORGET PAIRING", Style.GHOST, 46.0f, 11.0f);
        this.btnForget.setOnClickListener(actionClick("buildUi$lambda$51"));
        linearLayout3.addView(this.btnForget, new LinearLayout.LayoutParams(dp(146.0f), dp(46.0f)));
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams8.topMargin = dp(10.0f);
        linearLayout.addView(linearLayout3, layoutParams8);
        this.btnEnable = makeButton("ENABLE WIRELESS ADB", Style.OUTLINE_GOLD, 46.0f, 11.5f);
        this.btnEnable.setOnClickListener(actionClick("enableWirelessAdb"));
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, dp(46.0f));
        layoutParams9.topMargin = dp(10.0f);
        linearLayout.addView(this.btnEnable, layoutParams9);
        TextView makeText4 = makeText("⚙  OPEN DEVELOPER SETTINGS  ·  WIRELESS DEBUGGING", 11.0f, GOLD, this.medium);
        makeText4.setLetterSpacing(0.04f);
        makeText4.setClickable(true);
        makeText4.setFocusable(true);
        makeText4.setPadding(dp(4.0f), dp(13.0f), dp(4.0f), dp(4.0f));
        makeText4.setBackground(touchRipple(871678826));
        makeText4.setOnClickListener(new View.OnClickListener() { // from class: konata.app.q3s.CustardUi.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustardUi.this.openDeveloperSettings();
            }
        });
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams10.topMargin = dp(4.0f);
        linearLayout.addView(makeText4, layoutParams10);
        TextView makeText5 = makeText("On the headset: Settings → System → Developer → Wireless debugging → Pair device with pairing code. Keep that dialog open while pairing.", 11.0f, MUTED, this.regular);
        makeText5.setLineSpacing(0.0f, 1.15f);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams11.topMargin = dp(5.0f);
        linearLayout.addView(makeText5, layoutParams11);
    }

    private void buildRootCard(LinearLayout linearLayout) {
        addCardHeader(linearLayout, "✦", "2 · Root with Custard", "Kernel 5.10.252-ge3ce31dc3774  ·  Temporary root", OK);
        TextView makeText = makeText("Ready to root", 22.0f, CREAM, this.black);
        makeText.setLineSpacing(0.0f, 1.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(18.0f);
        linearLayout.addView(makeText, layoutParams);
        this.statusView = makeText("Ready to root. Pair Wireless debugging, then tap ROOT.", 13.0f, TAN, this.regular);
        this.statusView.setLineSpacing(0.0f, 1.25f);
        this.statusView.setMinHeight(dp(64.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(6.0f);
        linearLayout.addView(this.statusView, layoutParams2);
        this.btnRoot = makeButton("ROOT", Style.GOLD, 62.0f, 16.0f);
        this.btnRoot.setOnClickListener(actionClick("onRootClicked"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, dp(62.0f));
        layoutParams3.topMargin = dp(14.0f);
        linearLayout.addView(this.btnRoot, layoutParams3);
        Button makeButton = makeButton("OPEN SINGULARITY MAGISK", Style.DARK, 46.0f, 11.5f);
        makeButton.setOnClickListener(new View.OnClickListener() { // from class: konata.app.q3s.CustardUi.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustardUi.this.openManager();
            }
        });
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, dp(46.0f));
        layoutParams4.topMargin = dp(10.0f);
        linearLayout.addView(makeButton, layoutParams4);
        TextView makeText2 = makeText("Keep this app open. Start from a fresh reboot with SELinux Enforcing. Root is lost after reboot. One probe and one attempt per boot.", 11.5f, MUTED, this.regular);
        makeText2.setLineSpacing(0.0f, 1.18f);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = dp(12.0f);
        linearLayout.addView(makeText2, layoutParams5);
    }

    private void buildInfoRow(LinearLayout linearLayout, String str, String str2, String str3, int i, int i2) {
        LinearLayout linearLayout2 = new LinearLayout(this.act);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(dp(20.0f), dp(15.0f), dp(18.0f), dp(15.0f));
        linearLayout2.setBackground(gradient(new int[]{-434105073, -653063160}, GradientDrawable.Orientation.TL_BR, 18.0f, CARD_STROKE, 1.0f));
        LinearLayout linearLayout3 = new LinearLayout(this.act);
        linearLayout3.setOrientation(1);
        linearLayout3.addView(makeText(str, 14.0f, CREAM, this.medium));
        TextView makeText = makeText(str2, 11.5f, MUTED, this.regular);
        makeText.setLineSpacing(0.0f, 1.15f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = dp(2.0f);
        linearLayout3.addView(makeText, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginEnd(dp(16.0f));
        linearLayout2.addView(linearLayout3, layoutParams2);
        TextView makeText2 = makeText(str3, 10.5f, i, this.medium);
        makeText2.setLetterSpacing(0.06f);
        makeText2.setSingleLine(true);
        makeText2.setPadding(dp(13.0f), dp(8.0f), dp(13.0f), dp(8.0f));
        makeText2.setBackground(round(-870641139, 18.0f, CARD_STROKE, 1.0f));
        linearLayout2.addView(makeText2, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = dp(i2);
        linearLayout.addView(linearLayout2, layoutParams3);
    }

    private void buildLogCard(LinearLayout linearLayout) {
        LinearLayout linearLayout2 = new LinearLayout(this.act);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        LinearLayout linearLayout3 = new LinearLayout(this.act);
        linearLayout3.setOrientation(1);
        linearLayout3.addView(makeText("Live log", 16.0f, CREAM, this.black));
        TextView makeText = makeText("Saved to /sdcard/Download/Custard/custard_app_log.txt", 11.0f, MUTED, this.regular);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = dp(2.0f);
        linearLayout3.addView(makeText, layoutParams);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView makeText2 = makeText("●  LIVE", 10.5f, OK, this.medium);
        makeText2.setLetterSpacing(0.08f);
        makeText2.setPadding(dp(12.0f), dp(7.0f), dp(12.0f), dp(7.0f));
        makeText2.setBackground(round(-870641139, 16.0f, CARD_STROKE, 1.0f));
        linearLayout2.addView(makeText2, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        this.logView = new TextView(this.act);
        this.logView.setTextSize(2, 11.0f);
        this.logView.setTextColor(-1782874);
        this.logView.setTypeface(this.mono);
        this.logView.setLineSpacing(0.0f, 1.2f);
        this.logView.setTextIsSelectable(true);
        this.logView.setIncludeFontPadding(false);
        this.logView.setBackground(round(INSET_FILL, 16.0f, INSET_STROKE, 1.0f));
        this.logView.setPadding(dp(14.0f), dp(12.0f), dp(14.0f), dp(12.0f));
        this.logView.setMinHeight(dp(140.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(12.0f);
        linearLayout.addView(this.logView, layoutParams2);
    }

    private LinearLayout makeCard() {
        LinearLayout linearLayout = new LinearLayout(this.act);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(24.0f), dp(20.0f), dp(24.0f), dp(22.0f));
        linearLayout.setBackground(gradient(new int[]{CARD_TOP, CARD_BOT}, GradientDrawable.Orientation.TL_BR, 22.0f, CARD_STROKE, 1.2f));
        return linearLayout;
    }

    private void addCardHeader(LinearLayout linearLayout, String str, String str2, String str3, int i) {
        LinearLayout linearLayout2 = new LinearLayout(this.act);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView makeText = makeText(str, 17.0f, GOLD, this.black);
        makeText.setGravity(17);
        makeText.setBackground(round(-14017518, 13.0f, AMBER, 1.2f));
        linearLayout2.addView(makeText, new LinearLayout.LayoutParams(dp(42.0f), dp(42.0f)));
        LinearLayout linearLayout3 = new LinearLayout(this.act);
        linearLayout3.setOrientation(1);
        TextView makeText2 = makeText(str2, 18.0f, CREAM, this.black);
        makeText2.setLineSpacing(0.0f, 1.0f);
        linearLayout3.addView(makeText2);
        TextView makeText3 = makeText(str3, 11.5f, MUTED, this.regular);
        makeText3.setLineSpacing(0.0f, 1.12f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = dp(2.0f);
        linearLayout3.addView(makeText3, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginStart(dp(12.0f));
        linearLayout2.addView(linearLayout3, layoutParams2);
        View makeText4 = makeText("●", 12.0f, i, this.regular);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginStart(dp(8.0f));
        linearLayout2.addView(makeText4, layoutParams3);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
    }

    private Button makeButton(String str, Style style, float f, float f2) {
        int i;
        Button button = new Button(this.act);
        button.setAllCaps(false);
        button.setText(str);
        button.setTextSize(2, f2);
        button.setTypeface(style == Style.GOLD ? this.black : this.medium);
        button.setLetterSpacing(style == Style.GOLD ? 0.07f : 0.04f);
        button.setGravity(17);
        button.setIncludeFontPadding(false);
        button.setMinWidth(0);
        button.setMinimumWidth(0);
        button.setMinHeight(0);
        button.setMinimumHeight(0);
        button.setPadding(dp(12.0f), 0, dp(12.0f), 0);
        button.setStateListAnimator(null);
        button.setElevation(0.0f);
        button.setBackground(buttonBackground(style));
        int i2 = AnonymousClass4.$SwitchMap$konata$app$q3s$CustardUi$Style[style.ordinal()];
        int i3 = DISABLED;
        switch (i2) {
            case 1:
                i = ON_GOLD;
                i3 = -7703461;
                break;
            case 2:
                i = GOLD;
                break;
            case 3:
                i = TAN;
                break;
            default:
                i = MUTED;
                break;
        }
        button.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{i3, i}));
        return button;
    }

    private Drawable buttonBackground(Style style) {
        GradientDrawable gradient;
        GradientDrawable round;
        GradientDrawable gradientDrawable;
        int i = 871678826;
        switch (style) {
            case GOLD:
                GradientDrawable gradient2 = gradient(new int[]{GOLD, GOLD_DARK}, GradientDrawable.Orientation.LEFT_RIGHT, 14.0f, 0, 0.0f);
                gradient = gradient(new int[]{GOLD_DARK, -4683978}, GradientDrawable.Orientation.LEFT_RIGHT, 14.0f, 0, 0.0f);
                round = round(-12899040, 14.0f, -12899040, 1.0f);
                i = 1427771141;
                gradientDrawable = gradient2;
                break;
            case OUTLINE_GOLD:
                gradientDrawable = round(-14871795, 14.0f, CARAMEL, 1.2f);
                gradient = round(-14017776, 14.0f, GOLD, 1.2f);
                round = round(-15331316, 14.0f, -12965347, 1.0f);
                break;
            case DARK:
                gradientDrawable = round(-14674673, 14.0f, -10731740, 1.2f);
                gradient = round(-13886189, 14.0f, CARAMEL, 1.2f);
                round = round(-15462902, 14.0f, -13951210, 1.0f);
                break;
            default:
                gradientDrawable = round(856952330, 14.0f, -12899811, 1.0f);
                gradient = round(1428691472, 14.0f, -9746394, 1.0f);
                round = round(437521930, 14.0f, -14016745, 1.0f);
                i = 586466154;
                break;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, round);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradient);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        return new RippleDrawable(ColorStateList.valueOf(i), stateListDrawable, null);
    }

    private Drawable touchRipple(int i) {
        return new RippleDrawable(ColorStateList.valueOf(i), new ColorDrawable(0), null);
    }

    private GradientDrawable round(int i, float f, int i2, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(dp(f));
        if (f2 > 0.0f) {
            gradientDrawable.setStroke(Math.max(1, dp(f2)), i2);
        }
        return gradientDrawable;
    }

    private GradientDrawable gradient(int[] iArr, GradientDrawable.Orientation orientation, float f, int i, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp(f));
        if (f2 > 0.0f) {
            gradientDrawable.setStroke(Math.max(1, dp(f2)), i);
        }
        return gradientDrawable;
    }

    private GradientDrawable oval(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    private void addBlob(FrameLayout frameLayout, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        View view = new View(this.act);
        view.setBackground(oval(i2));
        float f = i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dp(f), dp(f), i3);
        layoutParams.leftMargin = dp(i4);
        layoutParams.topMargin = dp(i5);
        layoutParams.rightMargin = dp(i6);
        layoutParams.bottomMargin = dp(i7);
        frameLayout.addView(view, layoutParams);
    }

    private TextView makeText(String str, float f, int i, Typeface typeface) {
        TextView textView = new TextView(this.act);
        textView.setText(str);
        textView.setTextSize(2, f);
        textView.setTextColor(i);
        textView.setTypeface(typeface);
        textView.setIncludeFontPadding(false);
        textView.setLineSpacing(0.0f, 1.15f);
        return textView;
    }

    private void pushFields() {
        setField("btnEnable", this.btnEnable);
        setField("btnForget", this.btnForget);
        setField("btnPair", this.btnPair);
        setField("btnPairStart", this.btnPairStart);
        setField("btnReconnect", this.btnReconnect);
        setField("btnRoot", this.btnRoot);
        setField("codeInput", this.codeInput);
        setField("connBadgeView", this.connBadgeView);
        setField("statusView", this.statusView);
        setField("logView", this.logView);
    }

    private void setField(String str, Object obj) {
        try {
            Field declaredField = this.act.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(this.act, obj);
        } catch (Throwable th) {
            throw new RuntimeException("CustardUi field " + str, th);
        }
    }

    private View.OnClickListener actionClick(final String str) {
        return new View.OnClickListener() { // from class: konata.app.q3s.CustardUi.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustardUi.this.invokeMain(str);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeMain(String str) {
        Activity activity;
        Method method;
        try {
            Method[] declaredMethods = this.act.getClass().getDeclaredMethods();
            int length = declaredMethods.length;
            int i = 0;
            while (true) {
                activity = null;
                if (i >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i];
                if (method.getName().equals(str)) {
                    break;
                } else {
                    i++;
                }
            }
            if (method == null) {
                throw new NoSuchMethodException(str);
            }
            method.setAccessible(true);
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (!Modifier.isStatic(method.getModifiers())) {
                activity = this.act;
            }
            Object[] objArr = new Object[parameterTypes.length];
            if (parameterTypes.length == 1 && parameterTypes[0].isInstance(this.act)) {
                objArr[0] = this.act;
            }
            method.invoke(activity, objArr);
        } catch (Throwable th) {
            Toast.makeText(this.act, "Action failed: " + str, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openDeveloperSettings() {
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS");
            intent.addFlags(268435456);
            this.act.startActivity(intent);
        } catch (Throwable th) {
            try {
                Intent intent2 = new Intent("android.settings.SETTINGS");
                intent2.addFlags(268435456);
                this.act.startActivity(intent2);
            } catch (Throwable th2) {
                Toast.makeText(this.act, "Open Settings manually.", 0).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openManager() {
        try {
            Intent launchIntentForPackage = this.act.getPackageManager().getLaunchIntentForPackage("com.singularity.magisk");
            if (launchIntentForPackage == null) {
                Toast.makeText(this.act, "Root first, then open Singularity Magisk.", 0).show();
            } else {
                launchIntentForPackage.addFlags(268435456);
                this.act.startActivity(launchIntentForPackage);
            }
        } catch (Throwable th) {
            Toast.makeText(this.act, "Could not open Singularity Magisk.", 0).show();
        }
    }

    private int dp(float f) {
        return Math.round(f * this.density);
    }
}
