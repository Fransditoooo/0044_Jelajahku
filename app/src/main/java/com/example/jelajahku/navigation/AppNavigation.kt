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
import com.example.jelajahku.data.model.Trip
import com.example.jelajahku.data.model.User
import com.example.jelajahku.data.remote.BookingRequest
import com.example.jelajahku.data.remote.DestinationRequest
import com.example.jelajahku.data.remote.FavoriteRequest
import com.example.jelajahku.data.remote.SessionTokenStore
import com.example.jelajahku.data.remote.TripRequest
import com.example.jelajahku.data.repository.AuthRepository
import com.example.jelajahku.data.repository.BackendBookingRepository
import com.example.jelajahku.data.repository.BackendDestinationRepository
import com.example.jelajahku.data.repository.BackendFavoriteRepository
import com.example.jelajahku.data.repository.BackendTripRepository
import com.example.jelajahku.data.repository.BackendUserRepository
import com.example.jelajahku.data.repository.RegisterRepository
import com.example.jelajahku.ui.admin.AddDestinationScreen
import com.example.jelajahku.ui.admin.AdminDashboardScreen
import com.example.jelajahku.ui.admin.EditDestinationScreen
import com.example.jelajahku.ui.admin.ManageBookingScreen
import com.example.jelajahku.ui.admin.ManageDestinationScreen
import com.example.jelajahku.ui.admin.ManageUserScreen
import com.example.jelajahku.ui.auth.AdminLoginScreen
import com.example.jelajahku.ui.auth.LoginScreen
import com.example.jelajahku.ui.auth.RegisterScreen
import com.example.jelajahku.ui.auth.SplashScreen
import com.example.jelajahku.ui.booking.BookingScreen
import com.example.jelajahku.ui.components.DateField
import com.example.jelajahku.ui.components.DestinationImage
import com.example.jelajahku.ui.destination.DestinationScreen
import com.example.jelajahku.ui.favorite.EmptyFavoriteScreen
import com.example.jelajahku.ui.favorite.FavoriteScreen
import com.example.jelajahku.ui.home.HomeScreen
import com.example.jelajahku.ui.profile.ProfileScreen
import com.example.jelajahku.ui.trip.AddTripScreen
import com.example.jelajahku.ui.trip.EditTripScreen
import com.example.jelajahku.ui.trip.TripScreen
import kotlinx.coroutines.launch

private enum class Route {
    SPLASH, HOME, EXPLORE, FAVORITES, PROFILE, DETAIL,
    TRIPS, ADD_TRIP, EDIT_TRIP,
    BOOKINGS, LOGIN, REGISTER,
    ADMIN_LOGIN, ADMIN, ADD_DESTINATION, EDIT_DESTINATION,
    MANAGE_DESTINATION, MANAGE_BOOKING, MANAGE_USERS
}

@Composable
fun AppNavigation() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val tokenManager = remember { TokenManager(context) }
    // AuthRepository memasang SessionRefresher sehingga token kedaluwarsa
    // diperbarui otomatis tanpa mengeluarkan pengguna dari aplikasi.
    val authRepository = remember { AuthRepository(tokenManager) }
    val registerRepository = remember { RegisterRepository() }
    val bookingRepository = remember { BackendBookingRepository() }
    val destinationRepository = remember { BackendDestinationRepository() }
    val tripRepository = remember { BackendTripRepository() }
    val favoriteRepository = remember { BackendFavoriteRepository() }
    val userRepository = remember { BackendUserRepository() }

    var route by remember { mutableStateOf(Route.SPLASH) }
    var isLoggedIn by remember { mutableStateOf(authRepository.isLoggedIn()) }
    var currentUser by remember { mutableStateOf<User?>(authRepository.currentUser()) }
    val isAdmin = currentUser?.role.equals("admin", ignoreCase = true)

    var destinations by remember { mutableStateOf(emptyList<Destination>()) }
    var trips by remember { mutableStateOf(emptyList<Trip>()) }
    var favorites by remember { mutableStateOf(emptyList<Destination>()) }
    var bookings by remember { mutableStateOf(emptyList<Booking>()) }
    var users by remember { mutableStateOf(emptyList<User>()) }

    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<Destination?>(null) }
    var selectedTrip by remember { mutableStateOf<Trip?>(null) }
    var editTarget by remember { mutableStateOf<Destination?>(null) }
    var bookingTarget by remember { mutableStateOf<Destination?>(null) }
    var previousRoute by remember { mutableStateOf(Route.EXPLORE) }
    var authMessage by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf("") }
    var loadError by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(true) }

    fun showMessage(text: String) { notice = text }

    suspend fun loadDestinations() {
        isLoading = true
        runCatching { destinationRepository.getAll() }
            .onSuccess { destinations = it; loadError = "" }
            .onFailure { loadError = it.message ?: "Gagal memuat destinasi" }
        isLoading = false
    }

    suspend fun loadFavorites() {
        if (!isLoggedIn) { favorites = emptyList(); return }
        runCatching { favoriteRepository.getAll().map { it.destination } }
            .onSuccess { favorites = it }
            .onFailure { showMessage(it.message ?: "Gagal memuat favorit") }
    }

    suspend fun loadTrips() {
        if (!isLoggedIn) { trips = emptyList(); return }
        runCatching { tripRepository.getAll() }
            .onSuccess { trips = it }
            .onFailure { showMessage(it.message ?: "Gagal memuat trip") }
    }

    suspend fun loadBookings() {
        if (!isLoggedIn) { bookings = emptyList(); return }
        runCatching { bookingRepository.getAll() }
            .onSuccess { bookings = it }
            .onFailure { showMessage(it.message ?: "Gagal memuat booking") }
    }

    suspend fun loadUsers() {
        if (!isAdmin) { users = emptyList(); return }
        runCatching { userRepository.getAll() }
            .onSuccess { users = it }
            .onFailure { showMessage(it.message ?: "Gagal memuat pengguna") }
    }

    // Sesi dipulihkan sekali saat aplikasi dibuka.
    LaunchedEffect(Unit) {
        SessionTokenStore.accessToken = tokenManager.accessToken
        if (isLoggedIn) {
            val result = authRepository.me()
            if (result.success) currentUser = result.user else {
                // Token tidak dapat diperbarui lagi; paksa login ulang.
                authRepository.logout()
                isLoggedIn = false
                currentUser = null
                authMessage = result.message
            }
        }
        loadDestinations()
        kotlinx.coroutines.delay(600)
        route = Route.HOME
    }

    LaunchedEffect(notice) {
        if (notice.isNotBlank()) {
            snackbarHostState.showSnackbar(notice)
            notice = ""
        }
    }

    // Data dimuat ulang setiap kali berpindah ke layar yang membutuhkannya.
    LaunchedEffect(route, isLoggedIn, isAdmin) {
        when (route) {
            Route.FAVORITES -> loadFavorites()
            Route.TRIPS -> loadTrips()
            Route.BOOKINGS -> loadBookings()
            Route.ADMIN -> { loadBookings(); loadDestinations() }
            Route.MANAGE_BOOKING -> loadBookings()
            Route.MANAGE_DESTINATION -> loadDestinations()
            Route.MANAGE_USERS -> loadUsers()
            else -> Unit
        }
    }

    val bottomRoutes = setOf(Route.HOME, Route.EXPLORE, Route.FAVORITES, Route.PROFILE)
    val bottomItems = listOf(
        Route.HOME to ("Beranda" to Icons.Filled.Home),
        Route.EXPLORE to ("Jelajah" to Icons.Filled.TravelExplore),
        Route.FAVORITES to ("Favorit" to Icons.Filled.FavoriteBorder),
        Route.PROFILE to ("Profil" to Icons.Filled.Person)
    )

    androidx.activity.compose.BackHandler(enabled = route !in bottomRoutes && route != Route.SPLASH) {
        route = when (route) {
            Route.DETAIL -> previousRoute
            Route.ADD_TRIP, Route.EDIT_TRIP -> Route.TRIPS
            Route.ADD_DESTINATION, Route.EDIT_DESTINATION -> Route.MANAGE_DESTINATION
            Route.MANAGE_DESTINATION, Route.MANAGE_BOOKING, Route.MANAGE_USERS -> Route.ADMIN
            Route.REGISTER -> Route.LOGIN
            else -> Route.HOME
        }
    }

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
        // Seluruh layar diberi inset dari Scaffold agar konten tidak tertutup status bar
        // dan tombol paling atas tetap dapat diklik.
        Box(Modifier.fillMaxSize().padding(padding)) {
        when (route) {
            Route.SPLASH -> SplashScreen(onFinished = { route = Route.HOME })

            Route.HOME -> HomeScreen(
                destinations = destinations,
                query = query,
                onQueryChange = { query = it; selectedCategory = "" },
                onExploreClick = { selectedCategory = ""; query = ""; route = Route.EXPLORE },
                onCategoryClick = { category -> selectedCategory = category; query = ""; route = Route.EXPLORE },
                onFavoriteClick = { previousRoute = Route.HOME; selected = it; route = Route.DETAIL },
                message = loadError,
                isLoading = isLoading
            )

            Route.EXPLORE -> DestinationScreen(
                destinations = if (selectedCategory.isBlank()) destinations
                else destinations.filter { it.category.equals(selectedCategory, true) },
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
                            if (result.success) {
                                isLoggedIn = true
                                currentUser = result.user
                                route = Route.FAVORITES
                            }
                        }
                    },
                    onRegister = { route = Route.REGISTER },
                    message = if (authMessage.isNotBlank()) authMessage else "Silakan login untuk melihat favorit"
                )
            } else if (favorites.isEmpty()) {
                EmptyFavoriteScreen()
            } else {
                FavoriteScreen(
                    favorites = favorites,
                    onDestinationClick = { previousRoute = Route.FAVORITES; selected = it; route = Route.DETAIL },
                    onRemove = { destination ->
                        scope.launch {
                            runCatching { favoriteRepository.delete(destination.id) }
                                .onSuccess { favorites = favorites.filterNot { it.id == destination.id } }
                                .onFailure { showMessage(it.message ?: "Gagal menghapus favorit") }
                        }
                    }
                )
            }

            Route.PROFILE -> ProfileScreen(
                user = currentUser,
                isLoggedIn = isLoggedIn,
                isAdmin = isAdmin,
                onTrips = { route = Route.TRIPS },
                onBookings = { route = Route.BOOKINGS },
                onFavorites = { route = Route.FAVORITES },
                onLogin = { authMessage = ""; route = Route.LOGIN },
                onLogout = {
                    authRepository.logout()
                    isLoggedIn = false
                    currentUser = null
                    bookings = emptyList()
                    trips = emptyList()
                    favorites = emptyList()
                    users = emptyList()
                    route = Route.HOME
                    showMessage("Anda telah keluar")
                },
                onAdmin = { route = Route.ADMIN },
                onManageUsers = { route = Route.MANAGE_USERS }
            )

            Route.DETAIL -> {
                val destination = selected
                if (destination == null) {
                    LaunchedEffect(Unit) { route = previousRoute }
                } else {
                    DetailScreen(
                        item = destination,
                        isFavorite = favorites.any { it.id == destination.id },
                        onBack = { route = previousRoute },
                        onBooking = {
                            if (!isLoggedIn) {
                                authMessage = "Silakan login sebelum membuat booking"
                                route = Route.LOGIN
                            } else bookingTarget = destination
                        },
                        onFavorite = {
                            if (!isLoggedIn) {
                                authMessage = "Silakan login untuk menyimpan favorit"
                                route = Route.LOGIN
                            } else scope.launch {
                                runCatching { favoriteRepository.add(FavoriteRequest(destination.id)) }
                                    .onSuccess {
                                        loadFavorites()
                                        showMessage("${destination.name} ditambahkan ke favorit")
                                    }
                                    .onFailure { showMessage(it.message ?: "Gagal menambah favorit") }
                            }
                        }
                    )
                }
            }

            Route.TRIPS -> if (!isLoggedIn) {
                LoginScreen(
                    onLogin = { email, password ->
                        scope.launch {
                            val result = authRepository.login(email, password)
                            authMessage = result.message
                            if (result.success) { isLoggedIn = true; currentUser = result.user; route = Route.TRIPS }
                        }
                    },
                    onRegister = { route = Route.REGISTER },
                    message = "Silakan login untuk melihat trip"
                )
            } else TripScreen(
                trips = trips,
                onAddTrip = { route = Route.ADD_TRIP },
                onTripClick = { selectedTrip = it; route = Route.EDIT_TRIP },
                onDelete = { trip ->
                    scope.launch {
                        runCatching { tripRepository.delete(trip.id) }
                            .onSuccess { trips = trips.filterNot { it.id == trip.id }; showMessage("Trip dihapus") }
                            .onFailure { showMessage(it.message ?: "Gagal menghapus trip") }
                    }
                },
                onBack = { route = Route.PROFILE }
            )

            Route.ADD_TRIP -> AddTripScreen(
                onSave = { title, destination, startDate, endDate ->
                    scope.launch {
                        runCatching {
                            tripRepository.create(
                                TripRequest(name = title, startDate = startDate, endDate = endDate, notes = destination)
                            )
                        }.onSuccess {
                            loadTrips()
                            route = Route.TRIPS
                            showMessage("Trip $title dibuat")
                        }.onFailure { showMessage(it.message ?: "Gagal membuat trip") }
                    }
                },
                onBack = { route = Route.TRIPS }
            )

            Route.EDIT_TRIP -> {
                val trip = selectedTrip
                if (trip == null) {
                    LaunchedEffect(Unit) { route = Route.TRIPS }
                } else EditTripScreen(
                    trip = trip,
                    onSave = { updated ->
                        scope.launch {
                            runCatching {
                                tripRepository.update(
                                    updated.id,
                                    TripRequest(
                                        name = updated.title,
                                        startDate = updated.startDate,
                                        endDate = updated.endDate,
                                        notes = updated.destination
                                    )
                                )
                            }.onSuccess {
                                loadTrips()
                                route = Route.TRIPS
                                showMessage("Trip diperbarui")
                            }.onFailure { showMessage(it.message ?: "Gagal memperbarui trip") }
                        }
                    },
                    onBack = { route = Route.TRIPS }
                )
            }

            Route.BOOKINGS -> if (!isLoggedIn) {
                LoginScreen(
                    onLogin = { email, password ->
                        scope.launch {
                            val result = authRepository.login(email, password)
                            authMessage = result.message
                            if (result.success) { isLoggedIn = true; currentUser = result.user; route = Route.BOOKINGS }
                        }
                    },
                    onRegister = { route = Route.REGISTER },
                    message = "Silakan login untuk melihat booking"
                )
            } else BookingScreen(
                bookings = bookings,
                onBookingClick = { booking ->
                    destinations.firstOrNull { it.name == booking.destination }?.let {
                        previousRoute = Route.BOOKINGS
                        selected = it
                        route = Route.DETAIL
                    }
                },
                onDelete = { booking ->
                    scope.launch {
                        runCatching { bookingRepository.delete(booking.id) }
                            .onSuccess {
                                bookings = bookings.filterNot { it.id == booking.id }
                                showMessage("Booking dihapus")
                            }
                            .onFailure { showMessage(it.message ?: "Gagal menghapus booking") }
                    }
                },
                onConfirm = { booking ->
                    scope.launch {
                        runCatching {
                            bookingRepository.update(
                                booking.id,
                                BookingRequest(
                                    booking.destinationId,
                                    booking.date?.takeIf { it.isNotBlank() },
                                    "Pending",
                                    booking.totalPrice
                                )
                            )
                        }.onSuccess { updated ->
                            bookings = bookings.map { if (it.id == booking.id) updated else it }
                            showMessage("Booking dikirim ke admin")
                        }.onFailure { showMessage(it.message ?: "Gagal mengirim booking") }
                    }
                },
                onDateChange = { booking, date ->
                    scope.launch {
                        runCatching {
                            bookingRepository.update(
                                booking.id,
                                BookingRequest(booking.destinationId, date, booking.status, booking.totalPrice)
                            )
                        }.onSuccess { updated ->
                            bookings = bookings.map { if (it.id == booking.id) updated else it }
                            showMessage("Tanggal perjalanan diperbarui")
                        }.onFailure { showMessage(it.message ?: "Gagal memperbarui tanggal") }
                    }
                },
                onBack = { route = Route.PROFILE }
            )

            Route.LOGIN -> LoginScreen(
                onLogin = { email, password ->
                    scope.launch {
                        val result = authRepository.login(email, password)
                        authMessage = result.message
                        if (result.success) {
                            isLoggedIn = true
                            currentUser = result.user
                            showMessage("Selamat datang, ${result.user?.name ?: "Jelajahers"}")
                            route = Route.HOME
                        }
                    }
                },
                onRegister = { authMessage = ""; route = Route.REGISTER },
                message = authMessage
            )

            Route.REGISTER -> RegisterScreen(
                onRegister = { name, email, password ->
                    scope.launch {
                        val result = registerRepository.register(name, email, password)
                        authMessage = if (result.success) "Registrasi berhasil, silakan masuk" else result.message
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
                        if (result.success && result.role == "admin") {
                            isLoggedIn = true
                            currentUser = result.user
                            authMessage = ""
                            route = Route.ADMIN
                        } else if (result.success) {
                            authMessage = "Akun ini bukan admin"
                        } else {
                            authMessage = result.message
                        }
                    }
                },
                onBack = { route = Route.PROFILE },
                message = authMessage
            )

            Route.ADMIN -> if (!isAdmin) {
                AdminLoginScreen(
                    onLogin = { email, password ->
                        scope.launch {
                            val result = authRepository.login(email, password)
                            if (result.success && result.role == "admin") {
                                isLoggedIn = true
                                currentUser = result.user
                                route = Route.ADMIN
                            } else {
                                authMessage = if (result.success) "Akun ini bukan admin" else result.message
                            }
                        }
                    },
                    onBack = { route = Route.PROFILE },
                    message = authMessage
                )
            } else AdminDashboardScreen(
                bookings = bookings,
                destinationCount = destinations.size,
                onApproveBooking = { booking ->
                    scope.launch {
                        runCatching { bookingRepository.updateStatus(booking.id, "Approved") }
                            .onSuccess { updated ->
                                bookings = bookings.map { if (it.id == booking.id) updated else it }
                                showMessage("Booking ${booking.destination} disetujui")
                            }
                            .onFailure { showMessage(it.message ?: "Gagal menyetujui booking") }
                    }
                },
                onRejectBooking = { booking ->
                    scope.launch {
                        runCatching { bookingRepository.updateStatus(booking.id, "Rejected") }
                            .onSuccess { updated ->
                                bookings = bookings.map { if (it.id == booking.id) updated else it }
                                showMessage("Booking ${booking.destination} ditolak")
                            }
                            .onFailure { showMessage(it.message ?: "Gagal menolak booking") }
                    }
                },
                onAddDestination = { route = Route.ADD_DESTINATION },
                onManageDestinations = { route = Route.MANAGE_DESTINATION },
                onManageBookings = { route = Route.MANAGE_BOOKING },
                onManageUsers = { route = Route.MANAGE_USERS },
                onBack = { route = Route.PROFILE }
            )

            Route.ADD_DESTINATION -> AddDestinationScreen(
                onSave = { name, city, category ->
                    scope.launch {
                        runCatching { destinationRepository.create(DestinationRequest(name, city, category)) }
                            .onSuccess {
                                loadDestinations()
                                route = Route.MANAGE_DESTINATION
                                showMessage("Destinasi $name ditambahkan")
                            }
                            .onFailure { showMessage(it.message ?: "Gagal menambah destinasi") }
                    }
                },
                onBack = { route = Route.MANAGE_DESTINATION }
            )

            Route.EDIT_DESTINATION -> {
                val target = editTarget
                if (target == null) {
                    LaunchedEffect(Unit) { route = Route.MANAGE_DESTINATION }
                } else EditDestinationScreen(
                    destination = target,
                    onSave = { updated ->
                        scope.launch {
                            runCatching {
                                destinationRepository.update(
                                    updated.id,
                                    DestinationRequest(
                                        name = updated.name,
                                        city = updated.city,
                                        category = updated.category,
                                        description = updated.description.orEmpty(),
                                        price = updated.price
                                    )
                                )
                            }.onSuccess {
                                loadDestinations()
                                route = Route.MANAGE_DESTINATION
                                showMessage("Destinasi diperbarui")
                            }.onFailure { showMessage(it.message ?: "Gagal memperbarui destinasi") }
                        }
                    },
                    onBack = { route = Route.MANAGE_DESTINATION }
                )
            }

            Route.MANAGE_DESTINATION -> ManageDestinationScreen(
                destinations = destinations,
                onAdd = { route = Route.ADD_DESTINATION },
                onEdit = { editTarget = it; route = Route.EDIT_DESTINATION },
                onDelete = { destination ->
                    scope.launch {
                        runCatching { destinationRepository.delete(destination.id) }
                            .onSuccess {
                                destinations = destinations.filterNot { it.id == destination.id }
                                showMessage("Destinasi ${destination.name} dihapus")
                            }
                            .onFailure { showMessage(it.message ?: "Gagal menghapus destinasi") }
                    }
                },
                onBack = { route = Route.ADMIN }
            )

            Route.MANAGE_BOOKING -> ManageBookingScreen(
                bookings = bookings,
                onStatusChange = { booking, status ->
                    scope.launch {
                        runCatching { bookingRepository.updateStatus(booking.id, status) }
                            .onSuccess { updated ->
                                bookings = bookings.map { if (it.id == booking.id) updated else it }
                            }
                            .onFailure { showMessage(it.message ?: "Gagal mengubah status") }
                    }
                },
                onBack = { route = Route.ADMIN }
            )

            Route.MANAGE_USERS -> ManageUserScreen(
                users = users,
                onBack = { route = Route.ADMIN }
            )
        }
        }
    }

    // Dialog pemilihan tanggal saat menambahkan destinasi ke booking.
    bookingTarget?.let { destination ->
        var date by remember(destination.id) { mutableStateOf<String?>(null) }
        AlertDialog(
            onDismissRequest = { bookingTarget = null },
            title = { Text("Tambah ke booking") },
            text = {
                Column {
                    Text("${destination.name} • ${destination.city}")
                    Spacer(Modifier.height(12.dp))
                    DateField("Tanggal perjalanan (opsional)", date, { date = it })
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    bookingTarget = null
                    scope.launch {
                        runCatching {
                            bookingRepository.create(
                                BookingRequest(
                                    destinationId = destination.id,
                                    bookingDate = date,
                                    status = "Draft",
                                    totalPrice = destination.price
                                )
                            )
                        }.onSuccess {
                            loadBookings()
                            route = Route.BOOKINGS
                            showMessage("${destination.name} ditambahkan ke booking")
                        }.onFailure { showMessage(it.message ?: "Gagal membuat booking") }
                    }
                }) { Text("Simpan") }
            },
            dismissButton = { TextButton({ bookingTarget = null }) { Text("Batal") } }
        )
    }
}

@Composable
private fun DetailScreen(
    item: Destination,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onBooking: () -> Unit,
    onFavorite: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
        Text(item.name, style = MaterialTheme.typography.headlineMedium)
        Text("${item.city} • ${item.category}", color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(20.dp))
        DestinationImage(
            imageUrl = item.imageUrl,
            contentDescription = item.name,
            modifier = Modifier.fillMaxWidth().height(200.dp),
            cornerRadius = 16.dp,
            iconSize = 72.dp
        )
        Spacer(Modifier.height(20.dp))
        Text(item.description.orEmpty())
        Spacer(Modifier.height(12.dp))
        Text("Harga tiket mulai Rp${item.price}", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(20.dp))
        Button(onBooking, Modifier.fillMaxWidth()) { Text("Tambah ke Booking") }
        Spacer(Modifier.height(10.dp))
        OutlinedButton(onFavorite, Modifier.fillMaxWidth()) {
            Text(if (isFavorite) "Sudah ada di favorit" else "Simpan ke Favorit")
        }
    }
}
