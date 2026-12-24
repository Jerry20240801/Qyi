package androidx.core.app;

import X.a;
import X.b;
import X.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarG = remoteActionCompat.f1097a;
        if (aVar.e(1)) {
            cVarG = aVar.g();
        }
        remoteActionCompat.f1097a = (IconCompat) cVarG;
        CharSequence charSequence = remoteActionCompat.f1098b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f686e);
        }
        remoteActionCompat.f1098b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f1099c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f686e);
        }
        remoteActionCompat.f1099c = charSequence2;
        remoteActionCompat.f1100d = (PendingIntent) aVar.f(remoteActionCompat.f1100d, 4);
        boolean z2 = remoteActionCompat.f1101e;
        if (aVar.e(5)) {
            z2 = ((b) aVar).f686e.readInt() != 0;
        }
        remoteActionCompat.f1101e = z2;
        boolean z3 = remoteActionCompat.f1102f;
        if (aVar.e(6)) {
            z3 = ((b) aVar).f686e.readInt() != 0;
        }
        remoteActionCompat.f1102f = z3;
        return remoteActionCompat;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void write(RemoteActionCompat remoteActionCompat, a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f1097a;
        aVar.h(1);
        aVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1098b;
        aVar.h(2);
        Parcel parcel = ((b) aVar).f686e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f1099c;
        aVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f1100d;
        aVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z2 = remoteActionCompat.f1101e;
        aVar.h(5);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = remoteActionCompat.f1102f;
        aVar.h(6);
        parcel.writeInt(z3 ? 1 : 0);
    }
}
