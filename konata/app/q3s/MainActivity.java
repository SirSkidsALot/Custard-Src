package konata.app.q3s;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.StateSet;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.trinadhthatakula.wadb.Wadb;
import com.trinadhthatakula.wadb.WadbShellResult;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import konata.app.q3s.ConnectionManager;
import konata.app.q3s.FlowResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.uuid.Uuid;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 v2\u00020\u00012\u00020\u0002:\u0002uvB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\b\u0010+\u001a\u00020(H\u0014J\u0010\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020 H\u0002J3\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020 2\u0006\u00101\u001a\u00020 2\n\b\u0002\u00102\u001a\u0004\u0018\u00010 2\b\b\u0002\u00103\u001a\u00020 H\u0002¢\u0006\u0002\u00104J=\u00105\u001a\u00020/2\u0006\u00106\u001a\u0002072\u0006\u00101\u001a\u00020 2\b\b\u0002\u00108\u001a\u0002092\n\b\u0002\u00102\u001a\u0004\u0018\u00010 2\b\b\u0002\u00103\u001a\u00020 H\u0002¢\u0006\u0002\u0010:J(\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020<2\u0006\u0010?\u001a\u00020<2\u0006\u0010@\u001a\u00020 H\u0002J.\u0010A\u001a\u00020\u00112\u0006\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020 2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020(0GH\u0002J \u0010H\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020 H\u0002J\b\u0010M\u001a\u00020NH\u0002J*\u0010O\u001a\u00020(2\u0006\u0010P\u001a\u00020N2\b\u0010Q\u001a\u0004\u0018\u00010\u001b2\u0006\u0010R\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020\u001bH\u0002J \u0010T\u001a\u00020(2\u0006\u0010U\u001a\u00020N2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020 H\u0002J\b\u0010Y\u001a\u00020ZH\u0002J\b\u0010[\u001a\u00020(H\u0002J\b\u0010\\\u001a\u00020(H\u0002J\b\u0010]\u001a\u00020^H\u0002J\u0018\u0010_\u001a\u00020#2\u0006\u0010`\u001a\u00020\u00062\u0006\u0010a\u001a\u00020\u001bH\u0002J\b\u0010b\u001a\u00020\u001bH\u0002J\b\u0010c\u001a\u00020(H\u0002J\u0010\u0010d\u001a\u00020(2\u0006\u0010e\u001a\u00020\u001bH\u0002J\u0018\u0010f\u001a\u00020(2\u0006\u0010I\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020 H\u0002J\u0018\u0010g\u001a\u00020(2\u0006\u0010I\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020 H\u0002J\b\u0010h\u001a\u00020(H\u0002J\u0017\u0010i\u001a\u00020(2\b\u0010j\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0002\u0010kJ\u0017\u0010l\u001a\u00020(2\b\u0010j\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0002\u0010kJ\u0010\u0010m\u001a\u00020(2\u0006\u0010n\u001a\u00020\u001bH\u0016J\u0012\u0010o\u001a\u00020(2\b\u0010p\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010q\u001a\u00020(2\u0006\u0010e\u001a\u00020\u001bH\u0016J\u001a\u0010r\u001a\u00020(2\u0006\u0010s\u001a\u00020#2\b\u0010e\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010t\u001a\u00020(H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00060\u001dj\u0002`\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006w"}, d2 = {"Lkonata/app/q3s/MainActivity;", "Landroid/app/Activity;", "Lkonata/app/q3s/ConnectionManager$Listener;", "<init>", "()V", "cm", "Lkonata/app/q3s/ConnectionManager;", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "statusView", "Landroid/widget/TextView;", "connBadgeView", "logView", "codeInput", "Landroid/widget/EditText;", "btnEnable", "Landroid/widget/Button;", "btnPairStart", "btnPair", "btnReconnect", "btnRoot", "btnForget", "logLock", "", "logLines", "Ljava/util/ArrayDeque;", "", "fullLog", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "pairingPort", "", "Ljava/lang/Integer;", "connected", "", "rootRunning", "pairBusy", "destroying", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "dp", "value", "shape", "Landroid/graphics/drawable/GradientDrawable;", "fill", "radiusDp", "strokeColor", "strokeDp", "(IILjava/lang/Integer;I)Landroid/graphics/drawable/GradientDrawable;", "gradient", "colors", "", "orientation", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "([IILandroid/graphics/drawable/GradientDrawable$Orientation;Ljava/lang/Integer;I)Landroid/graphics/drawable/GradientDrawable;", "buttonBackground", "Landroid/graphics/drawable/Drawable;", "normal", "pressed", "disabled", "ripple", "makeButton", "label", "style", "Lkonata/app/q3s/MainActivity$BtnStyle;", "heightDp", "action", "Lkotlin/Function0;", "makeText", "text", "sizeSp", "", "color", "makeCard", "Landroid/widget/LinearLayout;", "addCardHeader", "card", "number", "title", "subtitle", "addWithTopMargin", "parent", "child", "Landroid/view/View;", "topDp", "buildUi", "Landroid/widget/ScrollView;", "enableWirelessAdb", "onRootClicked", "prepareStage", "Ljava/io/File;", "shellCanRead", "manager", "path", "stageToDownloads", "saveLogToDownloads", "appendLog", "message", "setStatus", "setConnBadge", "updateButtons", "onPairingPort", "port", "(Ljava/lang/Integer;)V", "onConnectionPort", "onConnected", "uid", "onDisconnected", "reason", "onLog", "onPairResult", "ok", "onIdentityRemoved", "BtnStyle", "Companion", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class MainActivity extends Activity implements ConnectionManager.Listener {
    private Button btnEnable;
    private Button btnForget;
    private Button btnPair;
    private Button btnPairStart;
    private Button btnReconnect;
    private Button btnRoot;
    private ConnectionManager cm;
    private EditText codeInput;
    private TextView connBadgeView;
    private volatile boolean connected;
    private volatile boolean destroying;
    private TextView logView;
    private volatile boolean pairBusy;
    private volatile Integer pairingPort;
    private volatile boolean rootRunning;
    private TextView statusView;
    private static final int SKY = Color.parseColor("#FFF4C36A");
    private static final int SKY_PRESSED = Color.parseColor("#FFD7A349");
    private static final int BLUE = Color.parseColor("#FFC98A4B");
    private static final int BLUE_PRESSED = Color.parseColor("#FFA86E35");
    private static final int INDIGO = Color.parseColor("#FF7A4A22");
    private static final int ON_ACCENT = Color.parseColor("#FF1A0F05");
    private static final int TEXT_PRIMARY = Color.parseColor("#FFFFF3E2");
    private static final int TEXT_SECONDARY = Color.parseColor("#FFD9C3A3");
    private static final int TEXT_MUTED = Color.parseColor("#FFA08568");
    private static final int TEXT_DISABLED = Color.parseColor("#FF6B5642");
    private static final int CYAN = Color.parseColor("#FFFFE3A8");
    private static final int GREEN = Color.parseColor("#FF9BE29B");
    private static final int RED = Color.parseColor("#FFFF7D64");
    private static final int AMBER = Color.parseColor("#FFFFBE5C");
    private final ExecutorService worker = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: konata.app.q3s.MainActivity$$ExternalSyntheticLambda7
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread worker$lambda$1;
            worker$lambda$1 = MainActivity.worker$lambda$1(runnable);
            return worker$lambda$1;
        }
    });
    private final Object logLock = new Object();
    private final ArrayDeque<String> logLines = new ArrayDeque<>();
    private final StringBuilder fullLog = new StringBuilder();

    /* compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BtnStyle.values().length];
            try {
                iArr[BtnStyle.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BtnStyle.ACCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BtnStyle.SECONDARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BtnStyle.GHOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final ScrollView buildUi() {
        return CustardUi.build(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread worker$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "custard-root-flow");
        thread.setDaemon(true);
        return thread;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(Uuid.SIZE_BITS);
        setContentView(buildUi());
        updateButtons();
        setConnBadge("●  Not connected", TEXT_MUTED);
        setStatus("Turn on Wireless debugging and pair this app once. Then tap ROOT NOW.", CYAN);
        appendLog("Custard temp root started.");
        if (!Wadb.isSupported()) {
            setStatus("This headset must run Android 12 or later for Wireless debugging pairing.", RED);
            appendLog("Unsupported Android version: " + Build.VERSION.SDK_INT);
        } else {
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            ConnectionManager connectionManager = new ConnectionManager(applicationContext, this);
            connectionManager.start();
            this.cm = connectionManager;
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.destroying = true;
        ConnectionManager connectionManager = this.cm;
        if (connectionManager != null) {
            connectionManager.dispose();
        }
        this.worker.shutdownNow();
        super.onDestroy();
    }

    private final int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    static /* synthetic */ GradientDrawable shape$default(MainActivity mainActivity, int i, int i2, Integer num, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            num = null;
        }
        if ((i4 & 8) != 0) {
            i3 = 1;
        }
        return mainActivity.shape(i, i2, num, i3);
    }

    private final GradientDrawable shape(int fill, int radiusDp, Integer strokeColor, int strokeDp) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp(radiusDp));
        gradientDrawable.setColor(fill);
        if (strokeColor != null) {
            gradientDrawable.setStroke(dp(strokeDp), strokeColor.intValue());
        }
        return gradientDrawable;
    }

    static /* synthetic */ GradientDrawable gradient$default(MainActivity mainActivity, int[] iArr, int i, GradientDrawable.Orientation orientation, Integer num, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            orientation = GradientDrawable.Orientation.TL_BR;
        }
        GradientDrawable.Orientation orientation2 = orientation;
        if ((i3 & 8) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i3 & 16) != 0) {
            i2 = 1;
        }
        return mainActivity.gradient(iArr, i, orientation2, num2, i2);
    }

    private final GradientDrawable gradient(int[] colors, int radiusDp, GradientDrawable.Orientation orientation, Integer strokeColor, int strokeDp) {
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, colors);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp(radiusDp));
        if (strokeColor != null) {
            gradientDrawable.setStroke(dp(strokeDp), strokeColor.intValue());
        }
        return gradientDrawable;
    }

    private final Drawable buttonBackground(Drawable normal, Drawable pressed, Drawable disabled, int ripple) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, disabled);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, pressed);
        stateListDrawable.addState(StateSet.WILD_CARD, normal);
        return new RippleDrawable(ColorStateList.valueOf(ripple), stateListDrawable, null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkonata/app/q3s/MainActivity$BtnStyle;", "", "<init>", "(Ljava/lang/String;I)V", "PRIMARY", "ACCENT", "SECONDARY", "GHOST", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class BtnStyle {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BtnStyle[] $VALUES;
        public static final BtnStyle PRIMARY = new BtnStyle("PRIMARY", 0);
        public static final BtnStyle ACCENT = new BtnStyle("ACCENT", 1);
        public static final BtnStyle SECONDARY = new BtnStyle("SECONDARY", 2);
        public static final BtnStyle GHOST = new BtnStyle("GHOST", 3);

        private static final /* synthetic */ BtnStyle[] $values() {
            return new BtnStyle[]{PRIMARY, ACCENT, SECONDARY, GHOST};
        }

        public static EnumEntries<BtnStyle> getEntries() {
            return $ENTRIES;
        }

        public static BtnStyle valueOf(String str) {
            return (BtnStyle) Enum.valueOf(BtnStyle.class, str);
        }

        public static BtnStyle[] values() {
            return (BtnStyle[]) $VALUES.clone();
        }

        static {
            BtnStyle[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BtnStyle(String str, int i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.widget.Button makeButton(java.lang.String r16, konata.app.q3s.MainActivity.BtnStyle r17, int r18, final kotlin.jvm.functions.Function0<kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: konata.app.q3s.MainActivity.makeButton(java.lang.String, konata.app.q3s.MainActivity$BtnStyle, int, kotlin.jvm.functions.Function0):android.widget.Button");
    }

    private final TextView makeText(String text, float sizeSp, int color) {
        TextView textView = new TextView(this);
        textView.setText(text);
        textView.setTextSize(sizeSp);
        textView.setTextColor(color);
        textView.setLineSpacing(0.0f, 1.15f);
        return textView;
    }

    private final LinearLayout makeCard() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(gradient(new int[]{-15463415, -15988730}, 22, GradientDrawable.Orientation.TL_BR, -11915748, 1));
        linearLayout.setPadding(dp(18), dp(18), dp(18), dp(18));
        return linearLayout;
    }

    private final void addCardHeader(LinearLayout card, String number, String title, String subtitle) {
        MainActivity mainActivity;
        MainActivity mainActivity2 = this;
        LinearLayout linearLayout = new LinearLayout(mainActivity2);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        if (number != null) {
            TextView textView = new TextView(mainActivity2);
            textView.setText(number);
            textView.setTextSize(14.0f);
            textView.setTextColor(ON_ACCENT);
            textView.setTypeface(Typeface.create("sans-serif-black", 0));
            textView.setGravity(17);
            textView.setIncludeFontPadding(false);
            mainActivity = this;
            textView.setBackground(shape$default(mainActivity, SKY, 12, null, 0, 12, null));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(mainActivity.dp(30), mainActivity.dp(30));
            layoutParams.setMarginEnd(mainActivity.dp(12));
            textView.setLayoutParams(layoutParams);
            linearLayout.addView(textView);
        } else {
            mainActivity = this;
        }
        LinearLayout linearLayout2 = new LinearLayout(mainActivity2);
        linearLayout2.setOrientation(1);
        TextView makeText = mainActivity.makeText(title, 18.0f, TEXT_PRIMARY);
        makeText.setTypeface(Typeface.create("sans-serif-medium", 0));
        makeText.setLineSpacing(0.0f, 1.05f);
        linearLayout2.addView(makeText);
        TextView makeText2 = mainActivity.makeText(subtitle, 12.5f, TEXT_SECONDARY);
        makeText2.setPadding(0, mainActivity.dp(3), 0, 0);
        linearLayout2.addView(makeText2);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        card.addView(linearLayout);
    }

    private final void addWithTopMargin(LinearLayout parent, View child, int topDp) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(topDp);
        Unit unit = Unit.INSTANCE;
        parent.addView(child, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildUi$lambda$37(MainActivity mainActivity) {
        mainActivity.enableWirelessAdb();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildUi$lambda$40(MainActivity mainActivity) {
        if (!mainActivity.rootRunning && !mainActivity.pairBusy) {
            mainActivity.pairingPort = null;
            mainActivity.updateButtons();
            mainActivity.setStatus("Open Settings → System → Developer → Wireless debugging → Pair device with pairing code. This app will find the port automatically.", CYAN);
            ConnectionManager connectionManager = mainActivity.cm;
            if (connectionManager != null) {
                connectionManager.startPairingDiscovery();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildUi$lambda$46(MainActivity mainActivity) {
        ConnectionManager connectionManager;
        if (mainActivity.rootRunning || mainActivity.pairBusy) {
            return Unit.INSTANCE;
        }
        EditText editText = mainActivity.codeInput;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("codeInput");
            editText = null;
        }
        String obj = StringsKt.trim((CharSequence) editText.getText().toString()).toString();
        if (obj.length() != 6) {
            mainActivity.setStatus("Enter the 6-digit code shown on the headset.", AMBER);
            return Unit.INSTANCE;
        }
        if (mainActivity.pairingPort == null && (connectionManager = mainActivity.cm) != null) {
            connectionManager.startPairingDiscovery();
            mainActivity.setStatus("Finding the pairing port. Keep 'Pair device with pairing code' open on the headset — pairing continues automatically.", CYAN);
            return Unit.INSTANCE;
        }
        mainActivity.pairBusy = true;
        mainActivity.updateButtons();
        mainActivity.setStatus("Pairing with the headset...", CYAN);
        ConnectionManager connectionManager2 = mainActivity.cm;
        if (connectionManager2 != null) {
            connectionManager2.pair(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildUi$lambda$49(MainActivity mainActivity) {
        if (mainActivity.rootRunning) {
            return Unit.INSTANCE;
        }
        mainActivity.connected = false;
        mainActivity.setStatus("Refreshing the Wireless debugging connection...", CYAN);
        ConnectionManager connectionManager = mainActivity.cm;
        if (connectionManager != null) {
            connectionManager.reconnect();
        }
        mainActivity.updateButtons();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildUi$lambda$51(MainActivity mainActivity) {
        if (!mainActivity.rootRunning && !mainActivity.pairBusy) {
            mainActivity.setStatus("Removing this app's pairing key...", CYAN);
            ConnectionManager connectionManager = mainActivity.cm;
            if (connectionManager != null) {
                connectionManager.forgetIdentity();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildUi$lambda$55(MainActivity mainActivity) {
        mainActivity.onRootClicked();
        return Unit.INSTANCE;
    }

    private final void enableWirelessAdb() {
        ConnectionManager connectionManager;
        if (checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") != 0) {
            setStatus("No secure-settings permission.\nOpen Settings → System → Developer → Wireless debugging and turn it on.\nOr grant once from a PC: adb shell pm grant konata.app.q3s android.permission.WRITE_SECURE_SETTINGS", AMBER);
            return;
        }
        try {
            Settings.Global.putInt(getContentResolver(), "adb_wifi_enabled", 1);
            appendLog("Set adb_wifi_enabled=1");
            setStatus("Wireless debugging requested. Accept the 'Allow wireless debugging on this network?' prompt in the headset.", CYAN);
            if (this.rootRunning || (connectionManager = this.cm) == null) {
                return;
            }
            connectionManager.startConnectionDiscovery();
        } catch (Exception e) {
            setStatus("Could not enable Wireless debugging: " + e.getMessage() + ". Turn it on in Settings manually.", AMBER);
            appendLog("Enable Wireless ADB failed: " + e.getMessage());
        }
    }

    private final void onRootClicked() {
        final ConnectionManager connectionManager = this.cm;
        if (connectionManager == null || this.rootRunning) {
            return;
        }
        if (!connectionManager.isConnected()) {
            setStatus("Not connected to ADB shell. Keep Wireless debugging on and tap Reconnect.", AMBER);
            return;
        }
        this.rootRunning = true;
        this.connected = true;
        updateButtons();
        setStatus("Preparing payload files...", CYAN);
        this.worker.execute(new Runnable() { // from class: konata.app.q3s.MainActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.onRootClicked$lambda$67(MainActivity.this, connectionManager);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRootClicked$lambda$67(final MainActivity mainActivity, final ConnectionManager connectionManager) {
        Runnable runnable;
        try {
            try {
                mainActivity.appendLog("== Preparing payload files ==");
                String absolutePath = mainActivity.prepareStage().getAbsolutePath();
                Intrinsics.checkNotNull(absolutePath);
                if (!mainActivity.shellCanRead(connectionManager, absolutePath)) {
                    mainActivity.appendLog("The ADB shell cannot read the app folder. Copying payload to Downloads...");
                    absolutePath = mainActivity.stageToDownloads();
                    if (!mainActivity.shellCanRead(connectionManager, absolutePath)) {
                        throw new IOException("ADB shell cannot read the staged payload files at " + absolutePath + ".");
                    }
                }
                mainActivity.appendLog("Payload files are ready for the ADB shell.");
                RootFlow rootFlow = new RootFlow(new Function3() { // from class: konata.app.q3s.MainActivity$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        WadbShellResult onRootClicked$lambda$67$lambda$63;
                        onRootClicked$lambda$67$lambda$63 = MainActivity.onRootClicked$lambda$67$lambda$63(ConnectionManager.this, (String) obj, ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue());
                        return onRootClicked$lambda$67$lambda$63;
                    }
                }, new Function1() { // from class: konata.app.q3s.MainActivity$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onRootClicked$lambda$67$lambda$64;
                        onRootClicked$lambda$67$lambda$64 = MainActivity.onRootClicked$lambda$67$lambda$64(MainActivity.this, (String) obj);
                        return onRootClicked$lambda$67$lambda$64;
                    }
                });
                Intrinsics.checkNotNull(absolutePath);
                FlowResult run = rootFlow.run(absolutePath);
                if (run instanceof FlowResult.Success) {
                    mainActivity.appendLog("Proof:\n" + ((FlowResult.Success) run).getProof());
                    mainActivity.setStatus("SUCCESS: root is active on this boot.\nOpen 'Singularity Magisk' in Unknown Sources to manage root. Root is lost after reboot.", GREEN);
                } else if (run instanceof FlowResult.AlreadyRoot) {
                    mainActivity.setStatus("Root is already active on this boot.\n" + ((FlowResult.AlreadyRoot) run).getIdentity(), GREEN);
                } else {
                    if (!(run instanceof FlowResult.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    mainActivity.appendLog("FAILED: " + ((FlowResult.Failure) run).getMessage());
                    if (((FlowResult.Failure) run).getRebootRequired()) {
                        mainActivity.appendLog("A probe or exploit ran on this boot. Reboot the headset before trying again.");
                    }
                    String deviceTail = ((FlowResult.Failure) run).getDeviceTail();
                    if (deviceTail != null && !StringsKt.isBlank(deviceTail)) {
                        mainActivity.appendLog("--- device exploit log tail ---\n" + ((FlowResult.Failure) run).getDeviceTail());
                    }
                    mainActivity.setStatus("FAILED: " + ((FlowResult.Failure) run).getMessage() + (((FlowResult.Failure) run).getRebootRequired() ? "\nReboot the headset before trying again." : ""), RED);
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    mainActivity.saveLogToDownloads();
                    Result.m22constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m22constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = e.toString();
                }
                mainActivity.appendLog("FAILED: " + message);
                String message2 = e.getMessage();
                if (message2 == null) {
                    message2 = e.toString();
                }
                mainActivity.setStatus("FAILED: " + message2, RED);
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    mainActivity.saveLogToDownloads();
                    Result.m22constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m22constructorimpl(ResultKt.createFailure(th2));
                }
                if (mainActivity.destroying) {
                    return;
                } else {
                    runnable = new Runnable() { // from class: konata.app.q3s.MainActivity$$ExternalSyntheticLambda6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MainActivity.onRootClicked$lambda$67$lambda$66(MainActivity.this, connectionManager);
                        }
                    };
                }
            }
            if (mainActivity.destroying) {
                return;
            }
            runnable = new Runnable() { // from class: konata.app.q3s.MainActivity$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.onRootClicked$lambda$67$lambda$66(MainActivity.this, connectionManager);
                }
            };
            mainActivity.runOnUiThread(runnable);
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WadbShellResult onRootClicked$lambda$67$lambda$63(ConnectionManager connectionManager, String command, int i, boolean z) {
        Intrinsics.checkNotNullParameter(command, "command");
        return connectionManager.shell(command, i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRootClicked$lambda$67$lambda$64(MainActivity mainActivity, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        mainActivity.appendLog(message);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRootClicked$lambda$67$lambda$66(MainActivity mainActivity, ConnectionManager connectionManager) {
        mainActivity.rootRunning = false;
        mainActivity.connected = connectionManager.isConnected();
        mainActivity.updateButtons();
    }

    private final File prepareStage() {
        File externalFilesDir = getExternalFilesDir(null);
        if (externalFilesDir == null) {
            throw new IOException("No external files directory is available.");
        }
        File file = new File(externalFilesDir, "stage");
        if (!file.exists() && !file.mkdirs()) {
            throw new IOException("Could not create " + file.getAbsolutePath());
        }
        byte[] bArr = new byte[R.mipmap.ic_launcher];
        for (String str : RootFlow.INSTANCE.getASSET_NAMES()) {
            FileOutputStream open = getAssets().open("payload/" + str);
            try {
                InputStream inputStream = open;
                open = new FileOutputStream(new File(file, str));
                try {
                    FileOutputStream fileOutputStream = open;
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read <= 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(open, null);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(open, null);
                } finally {
                }
            } finally {
            }
        }
        return file;
    }

    private final boolean shellCanRead(ConnectionManager manager, String path) {
        try {
            WadbShellResult shell$default = ConnectionManager.shell$default(manager, "test -r \"" + path + "/wq7x_run\" && echo STAGE_READ", 10000, false, 4, null);
            if (shell$default.getExitCode() == 0) {
                if (StringsKt.contains$default((CharSequence) shell$default.getStdout(), (CharSequence) "STAGE_READ", false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            this.appendLog("Staged file readability check failed: " + e.getMessage());
            return false;
        }
    }

    private final String stageToDownloads() {
        Uri EXTERNAL_CONTENT_URI = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
        ContentResolver contentResolver = getContentResolver();
        byte[] bArr = new byte[R.mipmap.ic_launcher];
        for (String str : RootFlow.INSTANCE.getASSET_NAMES()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                MainActivity mainActivity = this;
                Result.m22constructorimpl(Integer.valueOf(contentResolver.delete(EXTERNAL_CONTENT_URI, "_display_name=? AND relative_path=?", new String[]{str, "Download/Custard/"})));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m22constructorimpl(ResultKt.createFailure(th));
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", "application/octet-stream");
            contentValues.put("relative_path", "Download/Custard/");
            contentValues.put("is_pending", (Integer) 1);
            Uri insert = contentResolver.insert(EXTERNAL_CONTENT_URI, contentValues);
            if (insert == null) {
                throw new IOException("Could not create a Downloads entry for " + str);
            }
            OutputStream openOutputStream = contentResolver.openOutputStream(insert);
            if (openOutputStream == null) {
                throw new IOException("Could not open a Downloads file for " + str);
            }
            InputStream inputStream = openOutputStream;
            try {
                OutputStream outputStream = inputStream;
                inputStream = getAssets().open("payload/" + str);
                try {
                    InputStream inputStream2 = inputStream;
                    while (true) {
                        int read = inputStream2.read(bArr);
                        if (read <= 0) {
                            break;
                        }
                        outputStream.write(bArr, 0, read);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStream, null);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStream, null);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("is_pending", (Integer) 0);
                    contentResolver.update(insert, contentValues2, null, null);
                } finally {
                }
            } finally {
            }
        }
        return "/sdcard/Download/Custard";
    }

    private final void saveLogToDownloads() {
        String sb;
        Object m22constructorimpl;
        ContentResolver contentResolver;
        Uri insert;
        synchronized (this.logLock) {
            sb = this.fullLog.toString();
        }
        Intrinsics.checkNotNullExpressionValue(sb, "synchronized(...)");
        if (sb.length() == 0) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MainActivity mainActivity = this;
            Uri EXTERNAL_CONTENT_URI = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
            Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
            contentResolver = getContentResolver();
            try {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m22constructorimpl(Integer.valueOf(contentResolver.delete(EXTERNAL_CONTENT_URI, "_display_name=? AND relative_path=?", new String[]{"custard_app_log.txt", "Download/Custard/"})));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m22constructorimpl(ResultKt.createFailure(th));
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", "custard_app_log.txt");
            contentValues.put("mime_type", "text/plain");
            contentValues.put("relative_path", "Download/Custard/");
            contentValues.put("is_pending", (Integer) 1);
            insert = contentResolver.insert(EXTERNAL_CONTENT_URI, contentValues);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            m22constructorimpl = Result.m22constructorimpl(ResultKt.createFailure(th2));
        }
        if (insert == null) {
            return;
        }
        OutputStream openOutputStream = contentResolver.openOutputStream(insert);
        if (openOutputStream != null) {
            OutputStream outputStream = openOutputStream;
            try {
                byte[] bytes = sb.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                outputStream.write(bytes);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
            } finally {
            }
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("is_pending", (Integer) 0);
        contentResolver.update(insert, contentValues2, null, null);
        appendLog("Log saved to /sdcard/Download/Custard/custard_app_log.txt");
        m22constructorimpl = Result.m22constructorimpl(Unit.INSTANCE);
        Throwable m25exceptionOrNullimpl = Result.m25exceptionOrNullimpl(m22constructorimpl);
        if (m25exceptionOrNullimpl != null) {
            appendLog("Could not save the log to Downloads: " + m25exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.String] */
    private final void appendLog(String message) {
        final String str = null;
        String str2 = StringsKt.startsWith$default(message, "  ", false, 2, (Object) null) ? message : "[" + new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date()) + "] " + message;
        if (StringsKt.startsWith$default(message, "== ", false, 2, (Object) null) && StringsKt.endsWith$default(message, " ==", false, 2, (Object) null)) {
            str = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(message, (CharSequence) "== "), (CharSequence) " ==")).toString();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.logLock) {
            this.fullLog.append(str2).append('\n');
            this.logLines.addLast(str2);
            while (this.logLines.size() > 240) {
                this.logLines.removeFirst();
            }
            objectRef.element = CollectionsKt.joinToString$default(this.logLines, "\n", null, null, 0, null, null, 62, null);
            Unit unit = Unit.INSTANCE;
        }
        runOnUiThread(new Runnable() { // from class: konata.app.q3s.MainActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.appendLog$lambda$83(MainActivity.this, objectRef, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void appendLog$lambda$83(MainActivity mainActivity, Ref.ObjectRef objectRef, String str) {
        TextView textView;
        if (mainActivity.destroying || (textView = mainActivity.logView) == null) {
            return;
        }
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logView");
            textView = null;
        }
        textView.setText((CharSequence) objectRef.element);
        if (str != null) {
            TextView textView3 = mainActivity.statusView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                textView3 = null;
            }
            textView3.setText(str);
            TextView textView4 = mainActivity.statusView;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                textView2 = textView4;
            }
            textView2.setTextColor(CYAN);
        }
    }

    private final void setStatus(final String text, final int color) {
        runOnUiThread(new Runnable() { // from class: konata.app.q3s.MainActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.setStatus$lambda$84(MainActivity.this, text, color);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStatus$lambda$84(MainActivity mainActivity, String str, int i) {
        TextView textView;
        if (mainActivity.destroying || (textView = mainActivity.statusView) == null) {
            return;
        }
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText(str);
        TextView textView3 = mainActivity.statusView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            textView2 = textView3;
        }
        textView2.setTextColor(i);
    }

    private final void setConnBadge(final String text, final int color) {
        runOnUiThread(new Runnable() { // from class: konata.app.q3s.MainActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.setConnBadge$lambda$85(MainActivity.this, text, color);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setConnBadge$lambda$85(MainActivity mainActivity, String str, int i) {
        TextView textView;
        if (mainActivity.destroying || (textView = mainActivity.connBadgeView) == null) {
            return;
        }
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connBadgeView");
            textView = null;
        }
        textView.setText(str);
        TextView textView3 = mainActivity.connBadgeView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connBadgeView");
        } else {
            textView2 = textView3;
        }
        textView2.setTextColor(i);
    }

    private final void updateButtons() {
        runOnUiThread(new Runnable() { // from class: konata.app.q3s.MainActivity$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.updateButtons$lambda$86(MainActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateButtons$lambda$86(MainActivity mainActivity) {
        ConnectionManager connectionManager;
        if (mainActivity.destroying || mainActivity.btnRoot == null) {
            return;
        }
        Button button = mainActivity.btnEnable;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnEnable");
            button = null;
        }
        button.setEnabled(!mainActivity.rootRunning);
        Button button3 = mainActivity.btnPairStart;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPairStart");
            button3 = null;
        }
        button3.setEnabled((mainActivity.rootRunning || mainActivity.pairBusy) ? false : true);
        EditText editText = mainActivity.codeInput;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("codeInput");
            editText = null;
        }
        editText.setEnabled((mainActivity.rootRunning || mainActivity.pairBusy) ? false : true);
        Button button4 = mainActivity.btnPair;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPair");
            button4 = null;
        }
        button4.setEnabled((mainActivity.rootRunning || mainActivity.pairBusy) ? false : true);
        Button button5 = mainActivity.btnReconnect;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnReconnect");
            button5 = null;
        }
        button5.setEnabled(!mainActivity.rootRunning);
        Button button6 = mainActivity.btnRoot;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnRoot");
            button6 = null;
        }
        button6.setEnabled((mainActivity.rootRunning || (connectionManager = mainActivity.cm) == null || !connectionManager.isConnected()) ? false : true);
        Button button7 = mainActivity.btnForget;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnForget");
        } else {
            button2 = button7;
        }
        button2.setEnabled((mainActivity.rootRunning || mainActivity.pairBusy) ? false : true);
    }

    @Override // konata.app.q3s.ConnectionManager.Listener
    public void onPairingPort(Integer port) {
        EditText editText;
        ConnectionManager connectionManager;
        if (this.destroying) {
            return;
        }
        this.pairingPort = port;
        if (port != null) {
            appendLog("Pairing port found: " + port);
            int i = CYAN;
            setConnBadge("●  Pairing port " + port + " found", i);
            setStatus("Pairing port " + port + " found. Enter the 6-digit code and tap Pair.", i);
        }
        updateButtons();
        if (this.rootRunning || this.pairBusy || this.pairingPort == null || (editText = this.codeInput) == null || editText.getText().toString().trim().length() != 6 || (connectionManager = this.cm) == null || connectionManager.isConnected()) {
            return;
        }
        buildUi$lambda$46(this);
    }

    @Override // konata.app.q3s.ConnectionManager.Listener
    public void onConnectionPort(Integer port) {
        if (this.destroying) {
            return;
        }
        if (port != null) {
            appendLog("Connection port found: " + port + ". Connecting...");
            int i = CYAN;
            setConnBadge("●  Connecting...", i);
            if (this.rootRunning) {
                return;
            }
            setStatus("Connection port found. Connecting to ADB shell...", i);
            return;
        }
        if (this.rootRunning || this.connected) {
            return;
        }
        ConnectionManager connectionManager = this.cm;
        if (connectionManager == null || !connectionManager.isConnected()) {
            setStatus("Waiting for Wireless debugging connection port. Keep Wireless debugging on.", CYAN);
        }
    }

    @Override // konata.app.q3s.ConnectionManager.Listener
    public void onConnected(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (this.destroying) {
            return;
        }
        this.connected = true;
        appendLog("Connected to ADB shell as uid " + uid + ".");
        int i = GREEN;
        setConnBadge("●  Connected · uid " + uid, i);
        if (!this.rootRunning) {
            setStatus("Connected as ADB shell (uid " + uid + ").\nTap ROOT NOW. Keep this app open until it finishes.", i);
        }
        updateButtons();
    }

    @Override // konata.app.q3s.ConnectionManager.Listener
    public void onDisconnected(String reason) {
        if (this.destroying) {
            return;
        }
        ConnectionManager connectionManager = this.cm;
        this.connected = connectionManager != null ? connectionManager.isConnected() : false;
        if (reason != null) {
            appendLog("ADB disconnected: " + reason);
        }
        if (!this.rootRunning && !this.connected) {
            int i = AMBER;
            setConnBadge("●  Disconnected", i);
            setStatus("ADB is disconnected. Keep Wireless debugging on, then tap Reconnect.", i);
        }
        updateButtons();
    }

    @Override // konata.app.q3s.ConnectionManager.Listener
    public void onLog(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.destroying) {
            return;
        }
        appendLog(message);
    }

    @Override // konata.app.q3s.ConnectionManager.Listener
    public void onPairResult(boolean ok, String message) {
        if (this.destroying) {
            return;
        }
        this.pairBusy = false;
        if (ok) {
            EditText editText = this.codeInput;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("codeInput");
                editText = null;
            }
            editText.setText("");
            appendLog("Pairing succeeded.");
            int i = CYAN;
            setConnBadge("●  Paired · waiting for connection", i);
            setStatus("Paired. Waiting for the Wireless debugging connection port...", i);
        } else {
            appendLog("Pairing failed: " + message);
            int i2 = RED;
            setConnBadge("●  Pairing failed", i2);
            setStatus("Pairing failed: " + message, i2);
        }
        updateButtons();
    }

    @Override // konata.app.q3s.ConnectionManager.Listener
    public void onIdentityRemoved() {
        if (this.destroying) {
            return;
        }
        this.connected = false;
        this.pairingPort = null;
        setConnBadge("●  Not paired", TEXT_MUTED);
        appendLog("This app's pairing key was removed. Remove 'Custard temp root' from Paired devices in Settings too.");
        setStatus("Pairing removed. Tap Start pairing to pair again.", CYAN);
        updateButtons();
    }
}
