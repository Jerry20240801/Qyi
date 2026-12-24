package I;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.emoji2.text.k;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class b extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f273a;

    /* renamed from: b, reason: collision with root package name */
    public final H.c f274b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        H.c cVar = new H.c(1);
        super(inputConnection, false);
        this.f273a = textView;
        this.f274b = cVar;
        if (k.f1162k != null) {
            k kVarA = k.a();
            if (kVarA.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            androidx.emoji2.text.f fVar = kVarA.f1167e;
            fVar.getClass();
            Bundle bundle = editorInfo.extras;
            H.b bVar = (H.b) fVar.f1157c.f1886a;
            int iA = bVar.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bVar.f11d).getInt(iA + bVar.f8a) : 0);
            Bundle bundle2 = editorInfo.extras;
            fVar.f1155a.getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i2, int i3) {
        Editable editableText = this.f273a.getEditableText();
        this.f274b.getClass();
        return H.c.f(this, editableText, i2, i3, false) || super.deleteSurroundingText(i2, i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        Editable editableText = this.f273a.getEditableText();
        this.f274b.getClass();
        return H.c.f(this, editableText, i2, i3, true) || super.deleteSurroundingTextInCodePoints(i2, i3);
    }
}
