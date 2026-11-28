package android.support.v13.view.inputmethod;

import android.annotation.TargetApi;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

@RequiresApi(25)
@TargetApi(25)
final class InputConnectionCompatApi25 {

    public interface OnCommitContentListener {
        boolean onCommitContent(Object obj, int i, Bundle bundle);
    }

    InputConnectionCompatApi25() {
    }

    public static boolean commitContent(InputConnection ic, Object inputContentInfo, int flags, Bundle opts) {
        return ic.commitContent((InputContentInfo) inputContentInfo, flags, opts);
    }

    static class 1 extends InputConnectionWrapper {
        final OnCommitContentListener val$onCommitContentListener;

        1(InputConnection x0, boolean x1, OnCommitContentListener onCommitContentListener) {
            super(x0, x1);
            this.val$onCommitContentListener = onCommitContentListener;
        }

        @Override
        public boolean commitContent(InputContentInfo inputContentInfo, int flags, Bundle opts) {
            if (this.val$onCommitContentListener.onCommitContent(inputContentInfo, flags, opts)) {
                return true;
            }
            return super.commitContent(inputContentInfo, flags, opts);
        }
    }

    public static InputConnection createWrapper(InputConnection ic, OnCommitContentListener onCommitContentListener) {
        return new 1(ic, false, onCommitContentListener);
    }
}
