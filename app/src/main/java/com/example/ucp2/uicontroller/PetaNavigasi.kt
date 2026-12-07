
package com.example.ucp2.uicontroller

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.example.ucp2.modeldata.DataHewan
import com.example.ucp2.repositori.DefaultContainerApp
import com.example.ucp2.repositori.SessionManager
import com.example.ucp2.uicontroller.route.*
import com.example.ucp2.view.*
import com.example.ucp2.viewmodel.*

class TernakViewModelFactory(
    private val container: DefaultContainerApp,
    private val session: SessionManager
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        return when {
            modelClass.isAssignableFrom(LoginViewModel::class.java) ->
                LoginViewModel(
                    container.repositoryAuth,
                    session
                ) as T

            modelClass.isAssignableFrom(RegisterViewModel::class.java) ->
                RegisterViewModel(
                    container.repositoryAuth
                ) as T

            modelClass.isAssignableFrom(HomeViewModel::class.java) ->
                HomeViewModel(
                    container.repositoryHewan
                ) as T

            modelClass.isAssignableFrom(DetailViewModel::class.java) ->
                DetailViewModel(
                    container.repositoryHewan
                ) as T

            modelClass.isAssignableFrom(EntryViewModel::class.java) ->
                EntryViewModel(
                    container.repositoryHewan
                ) as T

            modelClass.isAssignableFrom(EditViewModel::class.java) ->
                EditViewModel(
                    container.repositoryHewan
                ) as T

            else -> throw IllegalArgumentException(
                "ViewModel tidak dikenal: ${modelClass.name}"
            )
        }
    }
}

@Composable
fun PetaNavigasi() {

    val context = LocalContext.current
    val navController = rememberNavController()

    val container = remember {
        DefaultContainerApp()
    }

    val session = remember {
        SessionManager(context)
    }

    val factory = remember {
        TernakViewModelFactory(container, session)
    }

    val loginViewModel: LoginViewModel =
        viewModel(factory = factory)

    val registerViewModel: RegisterViewModel =
        viewModel(factory = factory)

    val homeViewModel: HomeViewModel =
        viewModel(factory = factory)

    val detailViewModel: DetailViewModel =
        viewModel(factory = factory)

    val entryViewModel: EntryViewModel =
        viewModel(factory = factory)

    val editViewModel: EditViewModel =
        viewModel(factory = factory)

    val loginState by loginViewModel.uiState.collectAsState()
    val registerState by registerViewModel.uiState.collectAsState()
    val homeState by homeViewModel.uiState.collectAsState()
    val detailState by detailViewModel.uiState.collectAsState()
    val entryState by entryViewModel.uiState.collectAsState()
    val editState by editViewModel.uiState.collectAsState()

    val startDestination = if (session.getToken() != null) {
        DestinasiHome.route
    } else {
        DestinasiLogin.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        // LOGIN
        composable(DestinasiLogin.route) {

            HalamanLogin(
                loading = loginState.loading,
                message = loginState.message,
                onLogin = { email, password ->
                    loginViewModel.login(email, password)
                },
                onRegister = {
                    navController.navigate(
                        DestinasiRegister.route
                    )
                }
            )

            LaunchedEffect(loginState.success) {
                if (loginState.success) {
                    navController.navigate(
                        DestinasiHome.route
                    ) {
                        popUpTo(DestinasiLogin.route) {
                            inclusive = true
                        }
                    }

                    loginViewModel.resetState()
                }
            }
        }

        // REGISTER
        composable(DestinasiRegister.route) {

            HalamanRegister(
                loading = registerState.loading,
                message = registerState.message,
                onRegister = { username, email, password ->
                    registerViewModel.register(
                        username,
                        email,
                        password
                    )
                },
                onLogin = {
                    navController.popBackStack()
                }
            )

            LaunchedEffect(registerState.success) {
                if (registerState.success) {
                    navController.popBackStack()
                    registerViewModel.resetState()
                }
            }
        }

        // HOME
        composable(DestinasiHome.route) {

            val currentToken = session.getToken()

            LaunchedEffect(currentToken) {
                if (currentToken != null) {
                    homeViewModel.loadHewan(
                        "Bearer $currentToken"
                    )
                }
            }

            HalamanHome(
                loading = homeState.loading,
                data = homeState.data,
                message = homeState.message,
                onTambah = {
                    entryViewModel.resetState()
                    navController.navigate(
                        DestinasiEntry.route
                    )
                },
                onDetail = { id ->
                    navController.navigate(
                        DestinasiDetail.createRoute(id)
                    )
                },
                onHapus = { id ->
                    currentToken?.let {
                        homeViewModel.hapusHewan(
                            "Bearer $it",
                            id
                        )
                    }
                },
                onLogout = {
                    session.clearToken()

                    navController.navigate(
                        DestinasiLogin.route
                    ) {
                        popUpTo(DestinasiHome.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // DETAIL
        composable(
            route = DestinasiDetail.route,
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { entry ->

            val id = entry.arguments?.getInt("id") ?: 0
            val currentToken = session.getToken()

            LaunchedEffect(id, currentToken) {
                if (currentToken != null) {
                    detailViewModel.loadDetail(
                        "Bearer $currentToken",
                        id
                    )
                }
            }

            HalamanDetail(
                hewan = detailState.data,
                loading = detailState.loading,
                message = detailState.message,
                onBack = {
                    navController.popBackStack()
                },
                onEdit = {
                    editViewModel.resetState()
                    navController.navigate(
                        DestinasiEdit.createRoute(id)
                    )
                }
            )
        }

        // ENTRY
        composable(DestinasiEntry.route) {

            val currentToken = session.getToken()

            HalamanEntry(
                loading = entryState.loading,
                message = entryState.message,
                onSimpan = { hewan: DataHewan ->
                    currentToken?.let {
                        entryViewModel.tambahHewan(
                            "Bearer $it",
                            hewan
                        )
                    }
                },
                onBack = {
                    navController.popBackStack()
                }
            )

            LaunchedEffect(entryState.success) {
                if (entryState.success) {
                    currentToken?.let {
                        homeViewModel.loadHewan(
                            "Bearer $it"
                        )
                    }

                    navController.popBackStack()
                    entryViewModel.resetState()
                }
            }
        }

        // EDIT
        composable(
            route = DestinasiEdit.route,
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { entry ->

            val id = entry.arguments?.getInt("id") ?: 0
            val currentToken = session.getToken()

            LaunchedEffect(id, currentToken) {
                if (currentToken != null) {
                    detailViewModel.loadDetail(
                        "Bearer $currentToken",
                        id
                    )
                }
            }

            HalamanEdit(
                hewan = detailState.data,
                loading = editState.loading,
                message = editState.message,
                onSimpan = { hewan ->
                    currentToken?.let {
                        editViewModel.updateHewan(
                            "Bearer $it",
                            id,
                            hewan
                        )
                    }
                },
                onBack = {
                    navController.popBackStack()
                }
            )

            LaunchedEffect(editState.success) {
                if (editState.success) {
                    currentToken?.let {
                        homeViewModel.loadHewan(
                            "Bearer $it"
                        )
                    }

                    navController.popBackStack()
                    editViewModel.resetState()
                }
            }
        }
    }
}
