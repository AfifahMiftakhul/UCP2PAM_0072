
package com.example.ucp2.uicontroller.route

object DestinasiDetail {
    const val route = "detail/{id}"

    fun createRoute(id: Int): String {
        return "detail/$id"
    }
}
