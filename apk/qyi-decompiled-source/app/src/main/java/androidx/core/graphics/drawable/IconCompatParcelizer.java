package androidx.core.graphics.drawable;

import X.a;
import X.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i2 = iconCompat.f1111a;
        if (aVar.e(1)) {
            i2 = ((b) aVar).f686e.readInt();
        }
        iconCompat.f1111a = i2;
        byte[] bArr = iconCompat.f1113c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f686e;
            int i3 = parcel.readInt();
            if (i3 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i3];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f1113c = bArr;
        iconCompat.f1114d = aVar.f(iconCompat.f1114d, 3);
        int i4 = iconCompat.f1115e;
        if (aVar.e(4)) {
            i4 = ((b) aVar).f686e.readInt();
        }
        iconCompat.f1115e = i4;
        int i5 = iconCompat.f1116f;
        if (aVar.e(5)) {
            i5 = ((b) aVar).f686e.readInt();
        }
        iconCompat.f1116f = i5;
        iconCompat.f1117g = (ColorStateList) aVar.f(iconCompat.f1117g, 6);
        String string = iconCompat.f1118i;
        if (aVar.e(7)) {
            string = ((b) aVar).f686e.readString();
        }
        iconCompat.f1118i = string;
        String string2 = iconCompat.f1119j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f686e.readString();
        }
        iconCompat.f1119j = string2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.f1118i);
        switch (iconCompat.f1111a) {
            case -1:
                Parcelable parcelable = iconCompat.f1114d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f1112b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f1114d;
                if (parcelable2 != null) {
                    iconCompat.f1112b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.f1113c;
                    iconCompat.f1112b = bArr3;
                    iconCompat.f1111a = 3;
                    iconCompat.f1115e = 0;
                    iconCompat.f1116f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f1113c, Charset.forName("UTF-16"));
                iconCompat.f1112b = str;
                if (iconCompat.f1111a == 2 && iconCompat.f1119j == null) {
                    iconCompat.f1119j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1112b = iconCompat.f1113c;
                return iconCompat;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f1118i = iconCompat.h.name();
        switch (iconCompat.f1111a) {
            case -1:
                iconCompat.f1114d = (Parcelable) iconCompat.f1112b;
                break;
            case 1:
            case 5:
                iconCompat.f1114d = (Parcelable) iconCompat.f1112b;
                break;
            case 2:
                iconCompat.f1113c = ((String) iconCompat.f1112b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1113c = (byte[]) iconCompat.f1112b;
                break;
            case 4:
            case 6:
                iconCompat.f1113c = iconCompat.f1112b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i2 = iconCompat.f1111a;
        if (-1 != i2) {
            aVar.h(1);
            ((b) aVar).f686e.writeInt(i2);
        }
        byte[] bArr = iconCompat.f1113c;
        if (bArr != null) {
            aVar.h(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).f686e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f1114d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).f686e.writeParcelable(parcelable, 0);
        }
        int i3 = iconCompat.f1115e;
        if (i3 != 0) {
            aVar.h(4);
            ((b) aVar).f686e.writeInt(i3);
        }
        int i4 = iconCompat.f1116f;
        if (i4 != 0) {
            aVar.h(5);
            ((b) aVar).f686e.writeInt(i4);
        }
        ColorStateList colorStateList = iconCompat.f1117g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).f686e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f1118i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).f686e.writeString(str);
        }
        String str2 = iconCompat.f1119j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).f686e.writeString(str2);
        }
    }
}
