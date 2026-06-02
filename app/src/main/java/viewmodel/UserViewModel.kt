package viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import model.User

class UserViewModel : ViewModel() {
    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    fun login(email: String, password: String) {

        viewModelScope.launch {

            try {

                if (email == "alvarez.carlos" && password == "1234") {

                    _user.value = User(
                        email = email,
                        name = "Administrador"
                    )

                    _isLoggedIn.value = true

                } else {

                    _user.value = null
                    _isLoggedIn.value = false
                }

            } catch (e: Exception) {

                _user.value = null
                _isLoggedIn.value = false
            }
        }
    }
    fun logout() {
        _user.value = null
        _isLoggedIn.value = false
    }
}