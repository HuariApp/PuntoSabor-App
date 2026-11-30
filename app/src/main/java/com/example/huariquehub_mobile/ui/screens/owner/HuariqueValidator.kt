package com.example.huariquehub_mobile.ui.screens.owner

object HuariqueValidator {

    fun isValidPrice(price: String): Boolean {
        if (price.isBlank()) return true

        val value = price.replace(",", ".").toDoubleOrNull()
            ?: return false

        return value.isFinite() && value >= 0
    }

    fun isValidPhone(phone: String): Boolean {
        if (phone.isBlank()) return true

        return phone.replace(" ", "")
            .replace("-", "")
            .matches(Regex("\\+?[0-9]{7,15}"))
    }

    fun isValidTime(time: String): Boolean {
        if (time.isBlank()) return true

        return time.matches(
            Regex("([01][0-9]|2[0-3]):[0-5][0-9]")
        )
    }

    fun hasAvailableService(
        delivery: Boolean,
        takeaway: Boolean,
        dineIn: Boolean
    ): Boolean {
        return delivery || takeaway || dineIn
    }

    fun validate(
        name: String,
        category: String,
        district: String,
        price: String,
        phone: String,
        openAt: String,
        closeAt: String,
        delivery: Boolean,
        takeaway: Boolean,
        dineIn: Boolean
    ): String? {
        return when {
            name.isBlank() ->
                "El nombre es obligatorio."

            category.isBlank() ->
                "Selecciona una categoría."

            district.isBlank() ->
                "El distrito es obligatorio."

            !isValidPrice(price) ->
                "Ingresa un precio válido mayor o igual a cero."

            !isValidPhone(phone) ->
                "Ingresa un número de teléfono válido."

            !isValidTime(openAt) ->
                "Ingresa una hora de apertura válida (HH:mm)."

            !isValidTime(closeAt) ->
                "Ingresa una hora de cierre válida (HH:mm)."

            !hasAvailableService(delivery, takeaway, dineIn) ->
                "Selecciona al menos un servicio disponible."

            else -> null
        }
    }
}