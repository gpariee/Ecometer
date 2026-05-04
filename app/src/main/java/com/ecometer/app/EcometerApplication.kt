package com.ecometer.app

import android.app.Application
import com.ecometer.app.data.local.EcometerDatabase

class EcometerApplication : Application() {
    val database by lazy { EcometerDatabase.getDatabase(this) }
}
