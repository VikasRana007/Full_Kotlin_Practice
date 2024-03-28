package com.vikas.interviewquestionpractice

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.vikas.interviewquestionpractice.ui.theme.InterviewQuestionPracticeTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.asCoroutineDispatcher
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import java.util.concurrent.Executors

class MainActivity : ComponentActivity() {
     val TAG : String = MainActivity::class.java.simpleName

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InterviewQuestionPracticeTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                   // testSuspending()

                    testBlocking()
                }
            }
        }
    }

    private  suspend fun timeTakingTask(){
      //  lifecycleScope.launch(Dispatchers.IO) {
        withContext(Dispatchers.IO) {
            Thread.sleep(4000)
        }
        //}
    }


    private val dispatcher = Executors.newSingleThreadExecutor().asCoroutineDispatcher()
   // private val dispatcher2 = Executors.newSingleThreadExecutor().asCoroutineDispatcher()

     private fun testSuspending(){
// Here we allow the coroutine to use suspending feature , below dispatcher is completely free
// to work more when just free after completion of one task you can test and find the output accordingly
        lifecycleScope.launch(dispatcher) {
            Log.d(TAG, "test Suspending before task 1")
            timeTakingTask()
            Log.d(TAG, "test Suspending after task 1")
        }

         lifecycleScope.launch(dispatcher/*dispatcher2*/) {
             Log.d(TAG, "test Suspending before task 2")
             timeTakingTask()
             Log.d(TAG, "test Suspending after task 2")
         }
    }

    private fun testBlocking(){
// Here we allow the coroutine to use suspending feature , below dispatcher is completely free
// to work more when just free after completion of one task you can test and find the output accordingly

       lifecycleScope.launch(dispatcher) {
           runBlocking {
               Log.d(TAG, "test Blocking before task 1")
               timeTakingTask()
               Log.d(TAG, "test Blocking after task 1")
           }
       }

        lifecycleScope.launch(dispatcher) {
            runBlocking {
                Log.d(TAG, "test Blocking before task 2")
                timeTakingTask()
                Log.d(TAG, "test Blocking after task 2")
            }
        }
    }



}



