package A;

import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: A.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0011l {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f70a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0011l(DisplayCutout displayCutout) {
        this.f70a = displayCutout;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0011l.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f70a, ((C0011l) obj).f70a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        DisplayCutout displayCutout = this.f70a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DisplayCutoutCompat{" + this.f70a + "}";
    }
}
