package com.example.myapplication.data.remote.interceptor

import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response
import okhttp3.ResponseBody
import okio.Buffer
import java.nio.charset.StandardCharsets
import javax.inject.Inject

class LoggingInterceptor @Inject constructor() : Interceptor {
    
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val requestBody = request.body
        
        val requestLog = StringBuilder()
        requestLog.append("REQUEST: ${request.method} ${request.url}\n")
        requestLog.append("Headers: ${request.headers}\n")
        
        if (requestBody != null) {
            val buffer = Buffer()
            requestBody.writeTo(buffer)
            requestLog.append("Body: ${buffer.readString(StandardCharsets.UTF_8)}\n")
        }
        
        Log.d(TAG, requestLog.toString())
        
        val startTime = System.currentTimeMillis()
        val response = chain.proceed(request)
        val endTime = System.currentTimeMillis()
        
        val responseLog = StringBuilder()
        responseLog.append("RESPONSE: ${response.code} ${response.message}\n")
        responseLog.append("URL: ${response.request.url}\n")
        responseLog.append("Time: ${endTime - startTime}ms\n")
        responseLog.append("Headers: ${response.headers}\n")
        
        val responseBody = response.body
        if (responseBody != null) {
            val source = responseBody.source()
            source.request(Long.MAX_VALUE)
            val buffer = source.buffer
            responseLog.append("Body: ${buffer.clone().readString(StandardCharsets.UTF_8)}\n")
        }
        
        Log.d(TAG, responseLog.toString())
        
        return response
    }
    
    companion object {
        private const val TAG = "LoggingInterceptor"
    }
}
