package com.rocketmotorteststand;
/*
 * @description: Asks the user to save his changes when he leaves a configuration screen
 * (Dismiss button or Back) while they have not been saved. Also takes a "snapshot" of the
 * values entered in a screen so that a screen can know whether they have been modified.
 * @author: boris.dureau@neuf.fr
 */

import android.app.Activity;
import android.app.AlertDialog;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.EditText;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public final class UnsavedChangesHelper {

    /** Implemented by each configuration screen. */
    public interface Screen {
        /** @return true if values have been changed and not saved yet */
        boolean hasUnsavedChanges();

        /** Saves the configuration (same as the Save / Upload button). */
        void saveChanges();

        /** Leaves the screen without saving (same as the Dismiss button). */
        void exitScreen();
    }

    private UnsavedChangesHelper() {
    }

    /**
     * Routes the Back button (and the back gesture) of the activity through
     * requestExit(), so that the user is warned when changes are not saved.
     */
    public static void install(final AppCompatActivity activity, final Screen screen) {
        activity.getOnBackPressedDispatcher().addCallback(activity, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                requestExit(activity, screen);
            }
        });
    }

    /**
     * Leaves the screen, after asking the user to save if his changes have not been saved.
     */
    public static void requestExit(Activity activity, final Screen screen) {
        if (activity.isFinishing())
            return;
        if (!screen.hasUnsavedChanges()) {
            screen.exitScreen();
            return;
        }
        new AlertDialog.Builder(activity)
                .setTitle(R.string.unsaved_changes_title)
                .setMessage(R.string.unsaved_changes_msg)
                .setCancelable(true)
                .setPositiveButton(R.string.unsaved_changes_save, (dialog, which) -> {
                    dialog.dismiss();
                    screen.saveChanges();
                })
                .setNegativeButton(R.string.unsaved_changes_discard, (dialog, which) -> {
                    dialog.dismiss();
                    screen.exitScreen();
                })
                .setNeutralButton(R.string.dialog_cancel, (dialog, which) -> dialog.dismiss())
                .show();
    }

    /**
     * Returns a string describing the values of every input field (text fields, check
     * boxes, switches, drop down lists) found under root. Two snapshots of the same screen
     * are equal when no value has been changed.
     *
     * @param excludedIds ids of the fields that are not part of the configuration (for
     *                    instance the choice of the module type)
     */
    public static String snapshot(View root, int... excludedIds) {
        StringBuilder sb = new StringBuilder();
        appendState(root, sb, excludedIds);
        return sb.toString();
    }

    private static void appendState(View view, StringBuilder sb, int[] excludedIds) {
        if (view == null)
            return;
        for (int id : excludedIds) {
            if (id != View.NO_ID && view.getId() == id)
                return;
        }
        if (view instanceof AdapterView) {
            // Spinner: only its selection matters, its children are just the displayed row
            sb.append('S').append(((AdapterView<?>) view).getSelectedItemPosition()).append('|');
            return;
        }
        if (view instanceof CompoundButton) {
            // CheckBox, Switch, RadioButton...
            sb.append('C').append(((CompoundButton) view).isChecked() ? '1' : '0').append('|');
            return;
        }
        if (view instanceof EditText) {
            sb.append('T').append(((EditText) view).getText().toString()).append('\u0001');
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                appendState(group.getChildAt(i), sb, excludedIds);
            }
        }
    }
}
