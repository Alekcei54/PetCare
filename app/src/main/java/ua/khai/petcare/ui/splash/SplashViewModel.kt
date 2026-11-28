package ua.khai.petcare.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ua.khai.petcare.data.UserPreferences

/**
 * Бізнес-логіка Splash Screen: відлік 1 секунди і вибір наступного екрана.
 * ViewModel переживає поворот екрана, тому відлік не починається заново.
 */
class SplashViewModel(private val prefs: UserPreferences) : ViewModel() {

    /** Куди перейти після Splash. */
    enum class Destination { MAIN, ONBOARDING, WELCOME }

    private val _destination = MutableStateFlow<Destination?>(null)

    /** null - відлік ще триває; інше значення - екран, який треба відкрити. */
    val destination: StateFlow<Destination?> = _destination.asStateFlow()

    init {
        viewModelScope.launch {
            delay(SPLASH_DURATION_MS)
            _destination.value = resolveDestination()
        }
    }

    private fun resolveDestination(): Destination = when {
        prefs.isLoggedIn -> Destination.MAIN
        !prefs.isOnboardingSeen -> Destination.ONBOARDING
        else -> Destination.WELCOME
    }

    companion object {
        const val SPLASH_DURATION_MS = 1000L

        /** Фабрика: ViewModel отримує UserPreferences через конструктор. */
        val Factory = viewModelFactory {
            initializer { SplashViewModel(UserPreferences(checkNotNull(this[APPLICATION_KEY]))) }
        }
    }
}
