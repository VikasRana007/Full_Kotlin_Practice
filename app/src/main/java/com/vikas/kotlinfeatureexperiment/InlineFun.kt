package com.vikas.kotlinfeatureexperiment

//fun guide() {
//    print("guide start")
//    teach()
//    print("guide end")
//}
//
//inline fun teach() {
//    print("teach")
//}


// if we check the decompiled code of above two function we found the code inside
// the teach function is completely shifted
// into the guide function   , that is the power of inline feature of kotlin


// like as below

/*
fun guide() {
    print("guide start")
    teach()
    print("guide end")
}*/

//Above function will be converted to after use inline keyword with teach function

/*
fun guide() {
    print("guide start")
    print("teach")
    print("guide end")
}*/

