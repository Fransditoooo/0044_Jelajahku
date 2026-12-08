package com.example.jelajahku.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.local.TokenManager
import com.example.jelajahku.data.model.Booking
import com.example.jelajahku.data.model.Destination
import com.example.jelajahku.data.remote.BookingRequest
import com.example.jelajahku.data.remote.DestinationRequest
import com.example.jelajahku.data.remote.FavoriteRequest
import com.example.jelajahku.data.remote.SessionTokenStore
import com.example.jelajahku.data.remote.TripRequest
import com.example.jelajahku.data.repository.AuthRepository
import com.example.jelajahku.data.repository.BackendBookingRepository
import com.example.jelajahku.data.repository.BackendDestinationRepository
import com.example.jelajahku.data.repository.BackendFavoriteRepository
import com.example.jelajahku.data.repository.RegisterRepository
import com.example.jelajahku.ui.admin.AddDestinationScreen
import com.example.jelajahku.ui.admin.AdminDashboardScreen
import com.example.jelajahku.ui.auth.AdminLoginScreen
import com.example.jelajahku.ui.auth.LoginScreen
import com.example.jelajahku.ui.auth.RegisterScreen
import com.example.jelajahku.ui.booking.BookingScreen
import com.example.jelajahku.ui.components.toDisplayDate
import com.example.jelajahku.ui.destination.DestinationScreen
import com.example.jelajahku.ui.favorite.EmptyFavoriteScreen
import com.example.jelajahku.ui.favorite.FavoriteScreen
import com.example.jelajahku.ui.home.HomeScreen
import com.example.jelajahku.ui.profile.ProfileScreen
import com.example.jelajahku.ui.trip.AddTripScreen
import com.example.jelajahku.ui.trip.TripScreen
import com.example.jelajahku.viewmodel.DestinationViewModel
import com.example.jelajahku.viewmodel.FavoriteViewModel
import com.example.jelajahku.viewmodel.TripViewModel
import kotlinx.coroutines.launch

private enum class Route {
    HOME, EXPLORE, FAVORITES, PROFILE, DETAIL, TRIPS, ADD_TRIP,
    BOOKINGS, LOGIN, REGISTER, ADMIN_LOGIN, ADMIN, ADD_DESTINATION
}

@Composable
fun AppNavigation() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val tokenManager = remember { TokenManager(context) }
    val authRepository = remember { AuthRepository(tokenManager) }
    val registerRepository = remember { RegisterRepository() }
    val bookingRepository = remember { BackendBookingRepository() }
    val destinationRepository = remember { BackendDestinationRepository() }
    val favoriteRepository = remember { BackendFavoriteRepository() }
    val destinationViewModel = remember { DestinationViewModel() }
    val tripViewModel = remember { TripViewModel() }
    val favoriteViewModel = remember { FavoriteViewModel() }

    val destinations by destinationViewModel.destinations.collectAsState()
    val trips by tripViewModel.trips.collectAsState()
    val favorites by favoriteViewModel.favorites.collectAsState()
    val destinationMessage by destinationViewModel.message.collectAsState()

    var authMessage by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf("") }
    var isLoggedIn by remember { mutableStateOf(authRepository.isLoggedIn()) }
    var route by remember { mutableStateOf(Route.HOME) }
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<Destination?>(null) }
    var previousRoute by remember { mutableStateOf(Route.EXPLORE) }
    var userBookings by remember { mutableStateOf(emptyList<Booking>()) }
    var adminBookings by remember { mutableStateOf(emptyList<Booking>()) }

    // Pulihkan sesi dari SharedPreferences lalu muat data awal dari backend.
    LaunchedEffect(Unit) {
        SessionTokenStore.accessToken = tokenManager.accessToken
        destinationViewModel.load()
    }

    LaunchedEffect(notice) {
        if (notice.isNotBlank()) {
            snackbarHostState.showSnackbar(notice)
            notice = ""
        }
    }

    LaunchedEffect(route, isLoggedIn) {
        if (!isLoggedIn) return@LaunchedEffect
        when (route) {
            Route.FAVORITES -> favoriteViewModel.load()
            Route.TRIPS -> tripViewModel.load()
            Route.BOOKINGS -> runCatching { bookingRepository.getAll() }
                .onSuccess { userBookings = it }
                .onFailure { notice = it.message ?: "Gagal memuat booking" }
            Route.ADMIN -> runCatching { bookingRepository.getAll() }
                .onSuccess { adminBookings = it }
                .onFailure { notice = it.message ?: "Gagal memuat booking admin" }
            else -> Unit
        }
    }

    val bottomRoutes = setOf(Route.HOME, Route.EXPLORE, Route.FAVORITES, Route.PROFILE)

    // Tombol back perangkat: kembali ke layar sebelumnya, bukan menutup aplikasi.
    androidx.activity.compose.BackHandler(enabled = route !in bottomRoutes) {
        route = when (route) {
            Route.DETAIL -> previousRoute
            Route.ADD_TRIP -> Route.TRIPS
            Route.ADD_DESTINATION -> Route.ADMIN
            else -> Route.HOME
        }
    }

    val bottomItems = listOf(
        Route.HOME to ("Beranda" to Icons.Filled.Home),
        Route.EXPLORE to ("Jelajah" to Icons.Filled.TravelExplore),
        Route.FAVORITES to ("Favorit" to Icons.Filled.FavoriteBorder),
        Route.PROFILE to ("Profil" to Icons.Filled.Person)
    )

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (route in bottomRoutes) {
                NavigationBar {
                    bottomItems.forEach { (target, labelAndIcon) ->
                        NavigationBarItem(
                            selected = route == target,
                            onClick = { route = target },
                            icon = { Icon(labelAndIcon.second, contentDescription = labelAndIcon.first) },
                            label = { Text(labelAndIcon.first) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        when (route) {
            Route.HOME -> HomeScreen(
                destinations = destinations,
                query = query,
                onQueryChange = { query = it; selectedCategory = "" },
                onExploreClick = { selectedCategory = ""; query = ""; route = Route.EXPLORE },
                onCategoryClick = { category -> selectedCategory = category; query = ""; route = Route.EXPLORE },
                onFavoriteClick = { previousRoute = route; selected = it; route = Route.DETAIL },
                message = destinationMessage,
                modifier = Modifier.padding(padding)
            )

            Route.EXPLORE -> DestinationScreen(
                destinations = if (selectedCategory.isBlank()) destinations else destinations.filter { it.category.equals(selectedCategory, true) },
                query = query,
                onQueryChange = { query = it },
                onDestinationClick = { previousRoute = Route.EXPLORE; selected = it; route = Route.DETAIL }
            )

            Route.FAVORITES -> if (!isLoggedIn) {
                LoginScreen(
                    onLogin = { email, password ->
                        scope.launch {
                            val result = authRepository.login(email, password)
                            authMessage = result.message
                            if (result.success) { isLoggedIn = true; route = Route.FAVORITES }
                        }
                    },
                    onRegister = { route = Route.REGISTER },
                    message = "Silakan login untuk melihat favorit"
                )
            } else if (favorites.isEmpty()) {
                EmptyFavoriteScreen()
            } else {
                FavoriteScreen(
                    favorites = favorites.map { it.destination },
                    onDestinationClick = { previousRoute = Route.FAVORITES; selected = it; route = Route.DETAIL },
                    onRemove = { favoriteViewModel.delete(it.id) }
                )
            }

            Route.PROFILE -> ProfileScreen(
                onTrips = { route = Route.TRIPS },
                onBookings = { route = Route.BOOKINGS },
                onLogin = { route = Route.LOGIN },
                onAdmin = { route = Route.ADMIN_LOGIN }
            )

            Route.DETAIL -> {
                val destination = selected
                if (destination == null) {
                    LaunchedEffect(Unit) { route = Route.EXPLORE }
                } else {
                    DetailScreen(
                        destination,
                        onBack = { route = previousRoute },
                        onBooking = {
                            if (!isLoggedIn) {
                                notice = "Silakan login sebelum membuat booking"
                                route = Route.LOGIN
                            } else {
                                scope.launch {
                                    runCatching {
                                        bookingRepository.create(
                                            BookingRequest(destination.id, status = "Draft", totalPrice = destination.price)
                                        )
                                    }.onSuccess {
                                        notice = "Berhasil menambahkan ${destination.name} ke booking"
                                        route = Route.BOOKINGS
                                    }.onFailure { notice = it.message ?: "Gagal membuat booking" }
                                }
                            }
                        },
                        onFavorite = {
                            if (!isLoggedIn) {
                                notice = "Silakan login untuk menyimpan favorit"
                                route = Route.LOGIN
                            } else {
                                scope.launch {
                                    runCatching { favoriteRepository.add(FavoriteRequest(destination.id)) }
                                        .onSuccess {
                                            favoriteViewModel.load()
                                            notice = "${destination.name} ditambahkan ke favorit"
                                        }
                                        .onFailure { notice = it.message ?: "Gagal menambah favorit" }
                                }
                            }
                        }
                    )
                }
            }

            Route.TRIPS -> TripScreen(
                trips = trips,
                onAddTrip = { route = Route.ADD_TRIP },
                onTripClick = { },
                onBack = { route = Route.PROFILE }
            )

            Route.ADD_TRIP -> AddTripScreen(
                onSave = { title, destination ->
                    scope.launch {
                        runCatching { tripViewModel.create(TripRequest(name = title, notes = destination)) }
                            .onSuccess { route = Route.TRIPS }
                            .onFailure { notice = it.message ?: "Gagal membuat trip" }
                    }
                },
                onBack = { route = Route.TRIPS }
            )

            Route.BOOKINGS -> BookingScreen(
                bookings = userBookings,
                onBookingClick = { booking ->
                    destinations.firstOrNull { it.name == booking.destination }?.let {
                        selected = it
                        route = Route.DETAIL
                    }
                },
                onDelete = { booking ->
                    scope.launch {
                        runCatching { bookingRepository.delete(booking.id) }
                            .onSuccess { userBookings = userBookings.filterNot { item -> item.id == booking.id } }
                            .onFailure { notice = it.message ?: "Gagal menghapus booking" }
                    }
                },
                onConfirm = { booking ->
                    scope.launch {
                        runCatching {
                            bookingRepository.update(
                                booking.id,
                                BookingRequest(booking.destinationId, booking.date.takeIf { it.isNotBlank() }, "Pending", booking.totalPrice)
                            )
                        }.onSuccess { updated -> userBookings = userBookings.map { if (it.id == booking.id) updated else it } }
                            .onFailure { notice = it.message ?: "Gagal mengirim booking" }
                    }
                },
                onBack = { route = Route.PROFILE }
            )

            Route.LOGIN -> LoginScreen(
                onLogin = { email, password ->
                    scope.launch {
                        val result = authRepository.login(email, password)
                        authMessage = result.message
                        if (result.success) { isLoggedIn = true; route = Route.HOME }
                    }
                },
                onRegister = { route = Route.REGISTER },
                message = authMessage
            )

            Route.REGISTER -> RegisterScreen(
                onRegister = { name, email, password ->
                    scope.launch {
                        val result = registerRepository.register(name, email, password)
                        authMessage = result.message
                        if (result.success) route = Route.LOGIN
                    }
                },
                onLogin = { route = Route.LOGIN },
                message = authMessage
            )

            Route.ADMIN_LOGIN -> AdminLoginScreen(
                onLogin = { email, password ->
                    scope.launch {
                        val result = authRepository.login(email, password)
                        authMessage = result.message
                        if (result.success && result.role == "admin") {
                            isLoggedIn = true
                            route = Route.ADMIN
                        } else if (result.success) {
                            authMessage = "Akun ini bukan admin"
                        }
                    }
                },
                onBack = { route = Route.PROFILE },
                message = authMessage
            )

            Route.ADMIN -> AdminDashboardScreen(
                bookings = adminBookings,
                destinationCount = destinations.size,
                onApproveBooking = { booking ->
                    scope.launch {
                        runCatching { bookingRepository.updateStatus(booking.id, "Approved") }
                            .onSuccess { updated -> adminBookings = adminBookings.map { if (it.id == booking.id) updated else it } }
                            .onFailure { notice = it.message ?: "Gagal menyetujui booking" }
                    }
                },
                onRejectBooking = { booking ->
                    scope.launch {
                        runCatching { bookingRepository.updateStatus(booking.id, "Rejected") }
                            .onSuccess { updated -> adminBookings = adminBookings.map { if (it.id == booking.id) updated else it } }
                            .onFailure { notice = it.message ?: "Gagal menolak booking" }
                    }
                },
                onAddDestination = { route = Route.ADD_DESTINATION },
                onBack = { route = Route.PROFILE }
            )

            Route.ADD_DESTINATION -> AddDestinationScreen(
                onSave = { name, city, category ->
                    scope.launch {
                        runCatching { destinationRepository.create(DestinationRequest(name, city, category)) }
                            .onSuccess {
                                destinationViewModel.load()
                                route = Route.ADMIN
                                notice = "Destinasi $name berhasil ditambahkan"
                            }
                            .onFailure { notice = it.message ?: "Gagal menambah destinasi" }
                    }
                },
                onBack = { route = Route.ADMIN }
            )
        }
    }
}

@Composable
private fun DetailScreen(item: Destination, onBack: () -> Unit, onBooking: () -> Unit, onFavorite: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
        Text(item.name, style = MaterialTheme.typography.headlineMedium)
        Text("${item.city} • ${item.category}", color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(20.dp))
        Card(Modifier.fillMaxWidth().height(180.dp)) {
            Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Icon(Icons.Filled.Landscape, contentDescription = null, modifier = Modifier.size(70.dp))
            }
        }
        Spacer(Modifier.height(20.dp))
        Text(item.description)
        Spacer(Modifier.height(12.dp))
        Text("Harga tiket mulai Rp${item.price}", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(20.dp))
        Button(onBooking, Modifier.fillMaxWidth()) { Text("Tambah ke Booking") }
        Spacer(Modifier.height(10.dp))
        OutlinedButton(onFavorite, Modifier.fillMaxWidth()) { Text("Simpan ke Favorit") }
    }
}
