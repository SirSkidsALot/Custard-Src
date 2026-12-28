package konata.app.q3s;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RootFlow.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lkonata/app/q3s/FlowResult;", "", "<init>", "()V", "Success", "AlreadyRoot", "Failure", "Lkonata/app/q3s/FlowResult$AlreadyRoot;", "Lkonata/app/q3s/FlowResult$Failure;", "Lkonata/app/q3s/FlowResult$Success;", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class FlowResult {
    public /* synthetic */ FlowResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: RootFlow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lkonata/app/q3s/FlowResult$Success;", "Lkonata/app/q3s/FlowResult;", "proof", "", "<init>", "(Ljava/lang/String;)V", "getProof", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Success extends FlowResult {
        private final String proof;

        public static /* synthetic */ Success copy$default(Success success, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = success.proof;
            }
            return success.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getProof() {
            return this.proof;
        }

        public final Success copy(String proof) {
            Intrinsics.checkNotNullParameter(proof, "proof");
            return new Success(proof);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.proof, ((Success) other).proof);
        }

        public int hashCode() {
            return this.proof.hashCode();
        }

        public String toString() {
            return "Success(proof=" + this.proof + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String proof) {
            super(null);
            Intrinsics.checkNotNullParameter(proof, "proof");
            this.proof = proof;
        }

        public final String getProof() {
            return this.proof;
        }
    }

    private FlowResult() {
    }

    /* compiled from: RootFlow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lkonata/app/q3s/FlowResult$AlreadyRoot;", "Lkonata/app/q3s/FlowResult;", "identity", "", "<init>", "(Ljava/lang/String;)V", "getIdentity", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AlreadyRoot extends FlowResult {
        private final String identity;

        public static /* synthetic */ AlreadyRoot copy$default(AlreadyRoot alreadyRoot, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = alreadyRoot.identity;
            }
            return alreadyRoot.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getIdentity() {
            return this.identity;
        }

        public final AlreadyRoot copy(String identity) {
            Intrinsics.checkNotNullParameter(identity, "identity");
            return new AlreadyRoot(identity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AlreadyRoot) && Intrinsics.areEqual(this.identity, ((AlreadyRoot) other).identity);
        }

        public int hashCode() {
            return this.identity.hashCode();
        }

        public String toString() {
            return "AlreadyRoot(identity=" + this.identity + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AlreadyRoot(String identity) {
            super(null);
            Intrinsics.checkNotNullParameter(identity, "identity");
            this.identity = identity;
        }

        public final String getIdentity() {
            return this.identity;
        }
    }

    /* compiled from: RootFlow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lkonata/app/q3s/FlowResult$Failure;", "Lkonata/app/q3s/FlowResult;", "message", "", "rebootRequired", "", "deviceTail", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getRebootRequired", "()Z", "getDeviceTail", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Failure extends FlowResult {
        private final String deviceTail;
        private final String message;
        private final boolean rebootRequired;

        public static /* synthetic */ Failure copy$default(Failure failure, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failure.message;
            }
            if ((i & 2) != 0) {
                z = failure.rebootRequired;
            }
            if ((i & 4) != 0) {
                str2 = failure.deviceTail;
            }
            return failure.copy(str, z, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getRebootRequired() {
            return this.rebootRequired;
        }

        /* renamed from: component3, reason: from getter */
        public final String getDeviceTail() {
            return this.deviceTail;
        }

        public final Failure copy(String message, boolean rebootRequired, String deviceTail) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Failure(message, rebootRequired, deviceTail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.areEqual(this.message, failure.message) && this.rebootRequired == failure.rebootRequired && Intrinsics.areEqual(this.deviceTail, failure.deviceTail);
        }

        public int hashCode() {
            int hashCode = ((this.message.hashCode() * 31) + Boolean.hashCode(this.rebootRequired)) * 31;
            String str = this.deviceTail;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Failure(message=" + this.message + ", rebootRequired=" + this.rebootRequired + ", deviceTail=" + this.deviceTail + ")";
        }

        public /* synthetic */ Failure(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, (i & 4) != 0 ? null : str2);
        }

        public final String getMessage() {
            return this.message;
        }

        public final boolean getRebootRequired() {
            return this.rebootRequired;
        }

        public final String getDeviceTail() {
            return this.deviceTail;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(String message, boolean z, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.rebootRequired = z;
            this.deviceTail = str;
        }
    }
}
