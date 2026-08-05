package com.arman.dev.sdui.app.adapters

import android.content.Context
import android.util.Log
import android.widget.Toast
import com.arman.dev.sdui.core.action.Analytics
import com.arman.dev.sdui.core.action.ApiClient
import com.arman.dev.sdui.core.action.ApiRequest
import com.arman.dev.sdui.core.action.ImageLoader
import com.arman.dev.sdui.core.action.Logger
import com.arman.dev.sdui.core.action.Navigator

class AndroidNavigator(private val context: Context) : Navigator {
    override fun navigate(route: String, params: Map<String, String>, clearBackStack: Boolean) {
        Toast.makeText(context, "Navigate → $route $params", Toast.LENGTH_SHORT).show()
    }

    override fun openBottomSheet(sheetId: String, params: Map<String, String>) {
        Toast.makeText(context, "Sheet → $sheetId", Toast.LENGTH_SHORT).show()
    }

    override fun popBackStack() {
        Toast.makeText(context, "Pop back stack", Toast.LENGTH_SHORT).show()
    }
}

class AndroidAnalytics : Analytics {
    override fun track(event: String, params: Map<String, String>) {
        Log.i("SDUI-Analytics", "$event $params")
    }
}

class AndroidApiClient : ApiClient {
    override fun execute(request: ApiRequest) {
        Log.i("SDUI-Api", "${request.method} ${request.endpoint}")
    }
}

class AndroidLogger : Logger {
    override fun debug(tag: String, message: String) {
        Log.d(tag, message)
    }

    override fun info(tag: String, message: String) {
        Log.i(tag, message)
    }

    override fun warn(tag: String, message: String) {
        Log.w(tag, message)
    }

    override fun error(tag: String, message: String, throwable: Throwable?) {
        Log.e(tag, message, throwable)
    }
}

class NoOpImageLoader : ImageLoader {
    override fun load(url: String) = Unit
}
