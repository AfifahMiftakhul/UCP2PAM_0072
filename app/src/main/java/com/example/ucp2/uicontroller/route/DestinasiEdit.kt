
package com.example.ucp2.uicontroller.route

object DestinasiEdit {
    const val route = "edit/{id}"

    fun createRoute(id: Int): String {
        return "edit/$id"
    }
}
