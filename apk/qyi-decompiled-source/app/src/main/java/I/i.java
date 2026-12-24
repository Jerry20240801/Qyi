package I;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.k;

/* loaded from: classes.dex */
public final class i implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    public final EditText f286a;

    /* renamed from: c, reason: collision with root package name */
    public h f288c;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f287b = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f289d = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(EditText editText) {
        this.f286a = editText;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(EditText editText, int i2) {
        int length;
        if (i2 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            k kVarA = k.a();
            if (editableText == null) {
                length = 0;
            } else {
                kVarA.getClass();
                length = editableText.length();
            }
            kVarA.f(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        EditText editText = this.f286a;
        if (editText.isInEditMode() || !this.f289d) {
            return;
        }
        if ((this.f287b || k.f1162k != null) && i3 <= i4 && (charSequence instanceof Spannable)) {
            int iB = k.a().b();
            if (iB != 0) {
                if (iB == 1) {
                    k.a().f((Spannable) charSequence, i2, i4 + i2);
                    return;
                } else if (iB != 3) {
                    return;
                }
            }
            k kVarA = k.a();
            if (this.f288c == null) {
                this.f288c = new h(editText);
            }
            kVarA.g(this.f288c);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
