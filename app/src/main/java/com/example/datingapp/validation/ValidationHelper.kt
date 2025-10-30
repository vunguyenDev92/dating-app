package com.example.datingapp.validation

object ValidationHelper {
    fun isValidPhone(phone: String): Boolean {
        // Phone: +84... or 0... (Vietnamese format)
        val phoneRegex = Regex("^(\\+84|0)[0-9]{9,10}$")
        return phoneRegex.matches(phone.trim())
    }

    fun isValidEmail(email: String): Boolean {
        val emailRegex = Regex("^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+)\\.[A-Z|a-z]{2,}$")
        return emailRegex.matches(email.trim())
    }

    fun isValidOTP(code: String): Boolean {
        // OTP must be exactly 6 digits
        return code.trim().length == 6 && code.all { it.isDigit() }
    }

    fun isValidName(name: String): Boolean {
        // Name must be 2-50 characters, letters, spaces, hyphens
        val nameRegex = Regex("^[a-zA-Z\\s\\-]{2,50}$")
        return nameRegex.matches(name.trim())
    }
}
