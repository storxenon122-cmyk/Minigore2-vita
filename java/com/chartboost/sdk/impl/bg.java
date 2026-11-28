package com.chartboost.sdk.impl;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import java.util.ArrayList;

public class bg {
    private static final String[] b = {"arg:left", "arg:center", "arg:right"};
    final b a;

    public static abstract class b {
        public abstract void a(bg bgVar, int i);

        public void a(bg bgVar) {
        }
    }

    public bg(Context context, Bundle bundle, b bVar) {
        this.a = bVar;
        String string = bundle.getString("arg:title");
        String string2 = bundle.getString("arg:message");
        int i = bundle.getInt("arg:default", -1);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 3; i2++) {
            String string3 = bundle.getString(b[i2]);
            if (!TextUtils.isEmpty(string3)) {
                arrayList.add(string3);
            }
        }
        AlertDialog.Builder message = ((AlertDialog.Builder) com.chartboost.sdk.g.a().a(new AlertDialog.Builder(context))).setTitle(string).setMessage(string2);
        int size = arrayList.size();
        switch (size) {
            case 3:
                message.setNegativeButton((CharSequence) arrayList.get(2), (DialogInterface.OnClickListener) null);
            case 2:
                message.setNeutralButton((CharSequence) arrayList.get(1), (DialogInterface.OnClickListener) null);
            case 1:
                message.setPositiveButton((CharSequence) arrayList.get(0), (DialogInterface.OnClickListener) null);
                break;
        }
        AlertDialog alertDialogCreate = message.create();
        alertDialogCreate.setOnShowListener(new 1(alertDialogCreate, size, arrayList, i));
        alertDialogCreate.setOnCancelListener(new 2());
        alertDialogCreate.show();
    }

    class 1 implements DialogInterface.OnShowListener {
        final AlertDialog a;
        final int b;
        final ArrayList c;
        final int d;

        1(AlertDialog alertDialog, int i, ArrayList arrayList, int i2) {
            this.a = alertDialog;
            this.b = i;
            this.c = arrayList;
            this.d = i2;
        }

        @Override
        public void onShow(DialogInterface d) {
            Button[] buttonArrA = bg.a(this.a);
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 < this.b) {
                    CharSequence charSequence = (CharSequence) this.c.get(i2);
                    Button button = buttonArrA[i2];
                    if (this.d == i2) {
                        button.setTypeface(null, 1);
                    }
                    button.setText(charSequence);
                    button.setOnClickListener(new 1(i2));
                    i = i2 + 1;
                } else {
                    return;
                }
            }
        }

        class 1 implements View.OnClickListener {
            final int a;

            1(int i) {
                this.a = i;
            }

            @Override
            public void onClick(View v) {
                if (bg.this.a != null) {
                    bg.this.a.a(bg.this, this.a);
                }
                1.this.a.dismiss();
            }
        }
    }

    class 2 implements DialogInterface.OnCancelListener {
        2() {
        }

        @Override
        public void onCancel(DialogInterface arg0) {
            bg.this.a.a(bg.this);
        }
    }

    static Button[] a(AlertDialog alertDialog) {
        ViewGroup viewGroup = (ViewGroup) alertDialog.getButton(-1).getParent();
        int childCount = viewGroup.getChildCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0 && (childAt instanceof Button)) {
                arrayList.add((Button) childAt);
            }
        }
        Button[] buttonArr = new Button[arrayList.size()];
        arrayList.toArray(buttonArr);
        return buttonArr;
    }

    public static class a {
        private final Bundle a = new Bundle();

        public a a(String str) {
            this.a.putString("arg:title", str);
            return this;
        }

        public a b(String str) {
            this.a.putString("arg:message", str);
            return this;
        }

        public a c(String str) {
            this.a.putString("arg:left", str);
            return this;
        }

        public a d(String str) {
            this.a.putString("arg:right", str);
            return this;
        }

        public bg a(Context context, b bVar) {
            return new bg(context, this.a, bVar);
        }
    }
}
