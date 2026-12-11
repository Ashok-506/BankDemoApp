package com.test.bankdemoapp.common

import android.app.Activity
import android.content.Context
import androidx.appcompat.app.AlertDialog

object ErrorDialog {

    fun show(
        context: Context,
        message: String,
        shouldCloseActivity: Boolean = false
    ) {
        AlertDialog.Builder(context)
            .setTitle("Error")
            .setMessage(message)
            .setCancelable(false)
            .setPositiveButton("OK") { dialog, _ ->

                dialog.dismiss()

                if (shouldCloseActivity && context is Activity) {
                    context.finish()
                }
            }
            .show()
    }
}