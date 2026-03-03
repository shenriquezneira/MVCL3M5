package com.example.mvcl3m5.Model


class DonationModel {

    private var totalAmoun: Int = 0

    init {
        this.totalAmoun = 0
    }

    fun saveDonation(donation: String): Boolean {
        val amount = donation.toIntOrNull()
        if (amount != null && amount > 0) {
            totalAmoun += amount
            return true
        }
        return false
    }

fun getDonationAmount(): Int {
    return totalAmoun
}
}
