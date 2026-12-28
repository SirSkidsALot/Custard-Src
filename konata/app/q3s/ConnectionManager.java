package konata.app.q3s;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.trinadhthatakula.wadb.Wadb;
import com.trinadhthatakula.wadb.WadbDiscoveryException;
import com.trinadhthatakula.wadb.WadbSession;
import com.trinadhthatakula.wadb.WadbShellResult;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: ConnectionManager.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 92\u00020\u0001:\u000289B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020\u001fJ\u0006\u0010%\u001a\u00020\u001fJ\b\u0010&\u001a\u00020\u001fH\u0002J\u0017\u0010'\u001a\u00020\u001f2\b\u0010(\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u0012H\u0002J\u0018\u0010+\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0012H\u0002J\u0006\u0010-\u001a\u00020\u0016J\"\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020#2\b\b\u0002\u00101\u001a\u00020\u00122\b\b\u0002\u00102\u001a\u00020\u0016J\u0012\u00103\u001a\u0004\u0018\u00010\u00102\u0006\u00101\u001a\u000204H\u0002J\u0006\u00105\u001a\u00020\u001fJ\u0006\u00106\u001a\u00020\u001fJ\b\u00107\u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \t*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u001b\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u001d\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lkonata/app/q3s/ConnectionManager;", "", "context", "Landroid/content/Context;", "listener", "Lkonata/app/q3s/ConnectionManager$Listener;", "<init>", "(Landroid/content/Context;Lkonata/app/q3s/ConnectionManager$Listener;)V", "appContext", "kotlin.jvm.PlatformType", "main", "Landroid/os/Handler;", "net", "Ljava/util/concurrent/ExecutorService;", "connectLock", "session", "Lcom/trinadhthatakula/wadb/WadbSession;", "connectionPort", "", "Ljava/lang/Integer;", "pairingPort", "disposed", "", "connectionDiscovery", "Ljava/io/Closeable;", "pairingDiscovery", "sessionPort", "connecting", "pendingPort", "attemptGeneration", "start", "", "startPairingDiscovery", "pair", "code", "", "startConnectionDiscovery", "reconnect", "startConnectionDiscoveryOnMain", "onDiscoveredPort", "port", "(Ljava/lang/Integer;)V", "connectAsync", "runConnectAttempt", "generation", "isConnected", "shell", "Lcom/trinadhthatakula/wadb/WadbShellResult;", "command", "timeoutMs", "retryable", "waitForSession", "", "forgetIdentity", "dispose", "stopPairingDiscoveryOnMain", "Listener", "Companion", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ConnectionManager {
    public static final String DISPLAY_NAME = "Custard temp root";
    public static final String IDENTITY = "custard-root";
    private final Context appContext;
    private int attemptGeneration;
    private final Object connectLock;
    private boolean connecting;
    private Closeable connectionDiscovery;
    private volatile Integer connectionPort;
    private volatile boolean disposed;
    private final Listener listener;
    private final Handler main;
    private final ExecutorService net;
    private Closeable pairingDiscovery;
    private volatile Integer pairingPort;
    private Integer pendingPort;
    private volatile WadbSession session;
    private Integer sessionPort;

    /* compiled from: ConnectionManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH&J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\nH&J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lkonata/app/q3s/ConnectionManager$Listener;", "", "onPairingPort", "", "port", "", "(Ljava/lang/Integer;)V", "onConnectionPort", "onConnected", "uid", "", "onDisconnected", "reason", "onLog", "message", "onPairResult", "ok", "", "onIdentityRemoved", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onConnected(String uid);

        void onConnectionPort(Integer port);

        void onDisconnected(String reason);

        void onIdentityRemoved();

        void onLog(String message);

        void onPairResult(boolean ok, String message);

        void onPairingPort(Integer port);
    }

    public ConnectionManager(Context context, Listener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.appContext = context.getApplicationContext();
        this.main = new Handler(Looper.getMainLooper());
        this.net = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda11
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread net$lambda$1;
                net$lambda$1 = ConnectionManager.net$lambda$1(runnable);
                return net$lambda$1;
            }
        });
        this.connectLock = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread net$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "custard-adb");
        thread.setDaemon(true);
        return thread;
    }

    public final void start() {
        if (!Wadb.isSupported()) {
            this.listener.onLog("This app needs Android 12 or later for Wireless debugging pairing.");
        } else {
            this.net.execute(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    ConnectionManager.start$lambda$5(ConnectionManager.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$5(final ConnectionManager connectionManager) {
        boolean z;
        try {
            z = Wadb.hasIdentity(IDENTITY);
        } catch (Exception e) {
            connectionManager.main.post(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda20
                @Override // java.lang.Runnable
                public final void run() {
                    ConnectionManager.start$lambda$5$lambda$2(ConnectionManager.this, e);
                }
            });
            z = false;
        }
        if (connectionManager.disposed) {
            return;
        }
        if (z) {
            connectionManager.main.post(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    ConnectionManager.start$lambda$5$lambda$3(ConnectionManager.this);
                }
            });
        } else {
            connectionManager.main.post(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda22
                @Override // java.lang.Runnable
                public final void run() {
                    ConnectionManager.start$lambda$5$lambda$4(ConnectionManager.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$5$lambda$2(ConnectionManager connectionManager, Exception exc) {
        if (connectionManager.disposed) {
            return;
        }
        connectionManager.listener.onLog("Could not read the app pairing key: " + exc.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$5$lambda$3(ConnectionManager connectionManager) {
        if (connectionManager.disposed) {
            return;
        }
        connectionManager.listener.onLog("Saved pairing found. Waiting for Wireless debugging connection port...");
        connectionManager.startConnectionDiscoveryOnMain();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$5$lambda$4(ConnectionManager connectionManager) {
        if (connectionManager.disposed) {
            return;
        }
        connectionManager.listener.onLog("No pairing yet. Tap 'Start pairing' to pair this app once.");
    }

    public final void startPairingDiscovery() {
        this.main.post(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                ConnectionManager.startPairingDiscovery$lambda$9(ConnectionManager.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPairingDiscovery$lambda$9(final ConnectionManager connectionManager) {
        if (connectionManager.disposed) {
            return;
        }
        connectionManager.stopPairingDiscoveryOnMain();
        try {
            Context appContext = connectionManager.appContext;
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            connectionManager.pairingDiscovery = Wadb.discoverPairingPort(appContext, new Function1() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit startPairingDiscovery$lambda$9$lambda$6;
                    startPairingDiscovery$lambda$9$lambda$6 = ConnectionManager.startPairingDiscovery$lambda$9$lambda$6(ConnectionManager.this, (Integer) obj);
                    return startPairingDiscovery$lambda$9$lambda$6;
                }
            }, new Function1() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit startPairingDiscovery$lambda$9$lambda$7;
                    startPairingDiscovery$lambda$9$lambda$7 = ConnectionManager.startPairingDiscovery$lambda$9$lambda$7(ConnectionManager.this, (IOException) obj);
                    return startPairingDiscovery$lambda$9$lambda$7;
                }
            }, new Function1() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit startPairingDiscovery$lambda$9$lambda$8;
                    startPairingDiscovery$lambda$9$lambda$8 = ConnectionManager.startPairingDiscovery$lambda$9$lambda$8((WadbDiscoveryException) obj);
                    return startPairingDiscovery$lambda$9$lambda$8;
                }
            });
            connectionManager.listener.onLog("Watching for the Wireless debugging pairing dialog...");
        } catch (Exception e) {
            connectionManager.listener.onLog("Could not start pairing discovery: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startPairingDiscovery$lambda$9$lambda$6(ConnectionManager connectionManager, Integer num) {
        connectionManager.pairingPort = num;
        connectionManager.listener.onPairingPort(num);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startPairingDiscovery$lambda$9$lambda$7(ConnectionManager connectionManager, IOException e) {
        Intrinsics.checkNotNullParameter(e, "e");
        connectionManager.listener.onLog("Pairing discovery error: " + e.getMessage());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startPairingDiscovery$lambda$9$lambda$8(WadbDiscoveryException it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void pair(final String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        final Integer num = this.pairingPort;
        if (num == null) {
            this.listener.onPairResult(false, "No pairing port found yet. Open 'Pair device with pairing code' on the headset first.");
            return;
        }
        if (code.length() == 6) {
            String str = code;
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if ('0' <= charAt && charAt < ':') {
                }
            }
            this.net.execute(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    ConnectionManager.pair$lambda$13(num, code, this);
                }
            });
            return;
        }
        this.listener.onPairResult(false, "Enter the 6-digit code shown on the headset.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pair$lambda$13(Integer num, String str, final ConnectionManager connectionManager) {
        try {
            Wadb.pair(num.intValue(), str, IDENTITY, DISPLAY_NAME, 12000);
            connectionManager.main.post(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    ConnectionManager.pair$lambda$13$lambda$11(ConnectionManager.this);
                }
            });
        } catch (Exception e) {
            connectionManager.main.post(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    ConnectionManager.pair$lambda$13$lambda$12(ConnectionManager.this, e);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pair$lambda$13$lambda$11(ConnectionManager connectionManager) {
        if (connectionManager.disposed) {
            return;
        }
        connectionManager.stopPairingDiscoveryOnMain();
        connectionManager.listener.onPairResult(true, null);
        connectionManager.listener.onLog("Pairing complete. Watching for Wireless debugging connection port...");
        connectionManager.startConnectionDiscoveryOnMain();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pair$lambda$13$lambda$12(ConnectionManager connectionManager, Exception exc) {
        if (connectionManager.disposed) {
            return;
        }
        Listener listener = connectionManager.listener;
        String message = exc.getMessage();
        if (message == null) {
            message = "Pairing failed.";
        }
        listener.onPairResult(false, message);
    }

    public final void startConnectionDiscovery() {
        this.main.post(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                ConnectionManager.this.startConnectionDiscoveryOnMain();
            }
        });
    }

    public final void reconnect() {
        this.main.post(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ConnectionManager.reconnect$lambda$17(ConnectionManager.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reconnect$lambda$17(ConnectionManager connectionManager) {
        WadbSession wadbSession;
        Unit unit;
        if (connectionManager.disposed) {
            return;
        }
        synchronized (connectionManager.connectLock) {
            connectionManager.attemptGeneration++;
            connectionManager.connecting = false;
            connectionManager.pendingPort = null;
            wadbSession = connectionManager.session;
            connectionManager.session = null;
            connectionManager.sessionPort = null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            if (wadbSession != null) {
                wadbSession.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m22constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m22constructorimpl(ResultKt.createFailure(th));
        }
        if (wadbSession != null) {
            connectionManager.listener.onDisconnected(null);
        }
        connectionManager.startConnectionDiscoveryOnMain();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startConnectionDiscoveryOnMain() {
        Unit unit;
        if (this.disposed) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ConnectionManager connectionManager = this;
            Closeable closeable = this.connectionDiscovery;
            if (closeable != null) {
                closeable.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m22constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m22constructorimpl(ResultKt.createFailure(th));
        }
        this.connectionDiscovery = null;
        this.connectionPort = null;
        this.listener.onConnectionPort(null);
        try {
            Context appContext = this.appContext;
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            this.connectionDiscovery = Wadb.discoverConnectionPort(appContext, new Function1() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit startConnectionDiscoveryOnMain$lambda$19;
                    startConnectionDiscoveryOnMain$lambda$19 = ConnectionManager.startConnectionDiscoveryOnMain$lambda$19(ConnectionManager.this, (Integer) obj);
                    return startConnectionDiscoveryOnMain$lambda$19;
                }
            }, new Function1() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit startConnectionDiscoveryOnMain$lambda$20;
                    startConnectionDiscoveryOnMain$lambda$20 = ConnectionManager.startConnectionDiscoveryOnMain$lambda$20(ConnectionManager.this, (IOException) obj);
                    return startConnectionDiscoveryOnMain$lambda$20;
                }
            }, new Function1() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit startConnectionDiscoveryOnMain$lambda$21;
                    startConnectionDiscoveryOnMain$lambda$21 = ConnectionManager.startConnectionDiscoveryOnMain$lambda$21((WadbDiscoveryException) obj);
                    return startConnectionDiscoveryOnMain$lambda$21;
                }
            });
        } catch (Exception e) {
            this.listener.onLog("Could not start connection discovery: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startConnectionDiscoveryOnMain$lambda$19(ConnectionManager connectionManager, Integer num) {
        connectionManager.onDiscoveredPort(num);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startConnectionDiscoveryOnMain$lambda$20(ConnectionManager connectionManager, IOException e) {
        Intrinsics.checkNotNullParameter(e, "e");
        connectionManager.listener.onLog("Connection discovery error: " + e.getMessage());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startConnectionDiscoveryOnMain$lambda$21(WadbDiscoveryException it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private final void onDiscoveredPort(Integer port) {
        WadbSession wadbSession;
        if (this.disposed) {
            return;
        }
        this.connectionPort = port;
        this.listener.onConnectionPort(port);
        if (port == null) {
            synchronized (this.connectLock) {
                this.attemptGeneration++;
                this.connecting = false;
                this.pendingPort = null;
                wadbSession = this.session;
                this.session = null;
                this.sessionPort = null;
            }
            if (wadbSession != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ConnectionManager connectionManager = this;
                    wadbSession.close();
                    Result.m22constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m22constructorimpl(ResultKt.createFailure(th));
                }
                this.listener.onDisconnected("Wireless debugging connection port was lost.");
                return;
            }
            return;
        }
        connectAsync(port.intValue());
    }

    private final void connectAsync(final int port) {
        final Ref.IntRef intRef = new Ref.IntRef();
        synchronized (this.connectLock) {
            if (this.disposed) {
                return;
            }
            if (this.connecting) {
                this.pendingPort = Integer.valueOf(port);
                return;
            }
            WadbSession wadbSession = this.session;
            if (wadbSession != null) {
                Integer num = this.sessionPort;
                if (num != null && num.intValue() == port) {
                    return;
                }
                this.session = null;
                this.sessionPort = null;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ConnectionManager connectionManager = this;
                    wadbSession.close();
                    Result.m22constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m22constructorimpl(ResultKt.createFailure(th));
                }
            }
            this.connecting = true;
            int i = this.attemptGeneration + 1;
            this.attemptGeneration = i;
            intRef.element = i;
            this.pendingPort = null;
            Unit unit = Unit.INSTANCE;
            this.net.execute(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    ConnectionManager.connectAsync$lambda$26(ConnectionManager.this, port, intRef);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connectAsync$lambda$26(ConnectionManager connectionManager, int i, Ref.IntRef intRef) {
        connectionManager.runConnectAttempt(i, intRef.element);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(5:96|97|29|30|31)|24|25|26|27|28|29|30|31) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:13|14|(11:19|(5:96|97|29|30|31)|23|24|25|26|27|28|29|30|31)|98|99|100|29|30|31) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x009d, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x009e, code lost:
    
        r8 = kotlin.Result.INSTANCE;
        kotlin.Result.m22constructorimpl(kotlin.ResultKt.createFailure(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x00b9, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x00ba, code lost:
    
        r10 = true;
        r1 = null;
        r9 = r8;
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x013b, code lost:
    
        if (r4.intValue() != r12) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0070, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0071, code lost:
    
        r9 = kotlin.Result.INSTANCE;
        kotlin.Result.m22constructorimpl(kotlin.ResultKt.createFailure(r8));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r8v10, types: [T, java.lang.Object, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void runConnectAttempt(final int r12, final int r13) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: konata.app.q3s.ConnectionManager.runConnectAttempt(int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void runConnectAttempt$lambda$33(ConnectionManager connectionManager, Ref.ObjectRef objectRef) {
        if (connectionManager.disposed) {
            return;
        }
        connectionManager.listener.onLog("ADB connect attempt failed: " + ((Exception) objectRef.element).getMessage());
        connectionManager.listener.onDisconnected(((Exception) objectRef.element).getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void runConnectAttempt$lambda$35(ConnectionManager connectionManager, Ref.ObjectRef objectRef, int i, int i2) {
        boolean z;
        Integer num;
        synchronized (connectionManager.connectLock) {
            if (!connectionManager.disposed && i == connectionManager.attemptGeneration && connectionManager.session != null && (num = connectionManager.sessionPort) != null) {
                z = num.intValue() == i2;
            }
        }
        if (z) {
            connectionManager.listener.onConnected((String) objectRef.element);
        }
    }

    public final boolean isConnected() {
        return this.session != null;
    }

    public static /* synthetic */ WadbShellResult shell$default(ConnectionManager connectionManager, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 12000;
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        return connectionManager.shell(str, i, z);
    }

    public final WadbShellResult shell(String command, int timeoutMs, boolean retryable) {
        String str;
        Intrinsics.checkNotNullParameter(command, "command");
        int i = retryable ? 3 : 1;
        IOException iOException = null;
        for (int i2 = 0; i2 < i; i2++) {
            WadbSession wadbSession = this.session;
            if (wadbSession == null) {
                wadbSession = this.waitForSession(25000L);
            }
            if (wadbSession == null) {
                iOException = new IOException("ADB shell is not connected.");
                if (i2 + 1 < i) {
                    try {
                        Thread.sleep(800L);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                } else {
                    continue;
                }
            } else {
                try {
                    return wadbSession.shell(command, timeoutMs);
                } catch (IOException e) {
                    IOException iOException2 = e;
                    synchronized (this.connectLock) {
                        if (this.session == wadbSession) {
                            this.session = null;
                            this.sessionPort = null;
                        }
                        Unit unit = Unit.INSTANCE;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            WadbSession wadbSession2 = wadbSession;
                            wadbSession.close();
                            Result.m22constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m22constructorimpl(ResultKt.createFailure(th));
                        }
                        this.main.post(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda19
                            @Override // java.lang.Runnable
                            public final void run() {
                                ConnectionManager.shell$lambda$39(ConnectionManager.this, e);
                            }
                        });
                        if (i2 + 1 < i) {
                            try {
                                Thread.sleep(800L);
                            } catch (InterruptedException unused2) {
                                Thread.currentThread().interrupt();
                                iOException = iOException2;
                            }
                        }
                        iOException = iOException2;
                    }
                }
            }
        }
        if (iOException == null || (str = iOException.getMessage()) == null) {
            str = "not connected";
        }
        throw new IOException("ADB shell connection failed: " + str, iOException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shell$lambda$39(ConnectionManager connectionManager, IOException iOException) {
        if (connectionManager.disposed) {
            return;
        }
        connectionManager.listener.onDisconnected(iOException.getMessage());
        connectionManager.startConnectionDiscoveryOnMain();
    }

    private final WadbSession waitForSession(long timeoutMs) {
        long currentTimeMillis = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < currentTimeMillis && !this.disposed) {
            WadbSession wadbSession = this.session;
            if (wadbSession != null) {
                return wadbSession;
            }
            Integer num = this.connectionPort;
            if (num != null) {
                connectAsync(num.intValue());
            }
            try {
                Thread.sleep(300L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return this.session;
    }

    public final void forgetIdentity() {
        this.net.execute(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                ConnectionManager.forgetIdentity$lambda$46(ConnectionManager.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void forgetIdentity$lambda$46(final ConnectionManager connectionManager) {
        try {
            Result.Companion companion = Result.INSTANCE;
            Wadb.forgetIdentity(IDENTITY);
            Result.m22constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m22constructorimpl(ResultKt.createFailure(th));
        }
        synchronized (connectionManager.connectLock) {
            connectionManager.attemptGeneration++;
            connectionManager.connecting = false;
            Unit unit = null;
            connectionManager.pendingPort = null;
            WadbSession wadbSession = connectionManager.session;
            connectionManager.session = null;
            connectionManager.sessionPort = null;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                if (wadbSession != null) {
                    wadbSession.close();
                    unit = Unit.INSTANCE;
                }
                Result.m22constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m22constructorimpl(ResultKt.createFailure(th2));
            }
        }
        connectionManager.main.post(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                ConnectionManager.forgetIdentity$lambda$46$lambda$45(ConnectionManager.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void forgetIdentity$lambda$46$lambda$45(ConnectionManager connectionManager) {
        Unit unit;
        if (connectionManager.disposed) {
            return;
        }
        connectionManager.stopPairingDiscoveryOnMain();
        try {
            Result.Companion companion = Result.INSTANCE;
            Closeable closeable = connectionManager.connectionDiscovery;
            if (closeable != null) {
                closeable.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m22constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m22constructorimpl(ResultKt.createFailure(th));
        }
        connectionManager.connectionDiscovery = null;
        connectionManager.connectionPort = null;
        connectionManager.listener.onConnectionPort(null);
        connectionManager.listener.onIdentityRemoved();
    }

    public final void dispose() {
        this.disposed = true;
        this.main.post(new Runnable() { // from class: konata.app.q3s.ConnectionManager$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                ConnectionManager.dispose$lambda$49(ConnectionManager.this);
            }
        });
        synchronized (this.connectLock) {
            this.attemptGeneration++;
            this.connecting = false;
            Unit unit = null;
            this.pendingPort = null;
            WadbSession wadbSession = this.session;
            this.session = null;
            this.sessionPort = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                ConnectionManager connectionManager = this;
                if (wadbSession != null) {
                    wadbSession.close();
                    unit = Unit.INSTANCE;
                }
                Result.m22constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m22constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.net.shutdownNow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispose$lambda$49(ConnectionManager connectionManager) {
        Unit unit;
        Unit unit2;
        try {
            Result.Companion companion = Result.INSTANCE;
            Closeable closeable = connectionManager.pairingDiscovery;
            if (closeable != null) {
                closeable.close();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m22constructorimpl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m22constructorimpl(ResultKt.createFailure(th));
        }
        connectionManager.pairingDiscovery = null;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Closeable closeable2 = connectionManager.connectionDiscovery;
            if (closeable2 != null) {
                closeable2.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m22constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m22constructorimpl(ResultKt.createFailure(th2));
        }
        connectionManager.connectionDiscovery = null;
    }

    private final void stopPairingDiscoveryOnMain() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            ConnectionManager connectionManager = this;
            Closeable closeable = this.pairingDiscovery;
            if (closeable != null) {
                closeable.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m22constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m22constructorimpl(ResultKt.createFailure(th));
        }
        this.pairingDiscovery = null;
        this.pairingPort = null;
        this.listener.onPairingPort(null);
    }
}
