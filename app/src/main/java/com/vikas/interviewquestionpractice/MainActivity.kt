package com.vikas.interviewquestionpractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.vikas.interviewquestionpractice.ui.theme.InterviewQuestionPracticeTheme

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

                   // testBlocking()

//                    Mentor("Vikas", "Rana", "Android Developer")

                   // guide()

                    val foo = CustomAnnotation::class.java   // this is happen by reflection

                    foo.methods.forEach{
                        val statusAnnotation = it.getAnnotation(Speed::class.java)
                        if (statusAnnotation != null) {
                            println(" Method Name : " + it.name)
                            println(" Author : " + statusAnnotation.author)
                            println(" Priority : " + statusAnnotation.priority)
                            println(" Completion Status : " + statusAnnotation.completion)
                        }
                    }


                    foo.methods.forEach{
                        val statusAnnotation = it.getAnnotation(Status::class.java)
                        if (statusAnnotation != null) {
                            println(" Method Name : " + it.name)
                            println(" Author : " + statusAnnotation.author)
                            println(" Status : " + statusAnnotation.category)
                            println(" Completion Status : " + statusAnnotation.completion)
                        }
                    }
                }
            }
        }
    }

     private fun guide() {
        print("guide start")
        teach {
            print("teach")
        }
        print("guide end")
    }


    private inline fun teach( vikas:() -> Unit) {
        vikas()
    }



    /*fun teach(abc: () -> Unit) {
        abc()
    }*/



   /* class Mentor(firstName : String, lastName : String){

        init {
            println("First init block : $firstName")
        }

        private val fullName = "$firstName $lastName".also { println("FullName property") }

        constructor(firstName: String, lastName: String, interest: String) : this(firstName, lastName) {
            println("Secondary Constructor: $interest")
        }

        init {
            println("Second init block : ${fullName.length}")
        }

        init {
            println("Third init block : ${fullName.length}")
        }

        init {
            println("Fourth init block : ${fullName.length}")
        }

        init {
            println("Fifth init block : ${fullName.length}")
        }

        init {
            println("Sixth init block : ${fullName.length}")
        }
    }
*/


    /*private  suspend fun timeTakingTask(){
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

         lifecycleScope.launch(dispatcher*//*dispatcher2*//*) {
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
    }*/



}



