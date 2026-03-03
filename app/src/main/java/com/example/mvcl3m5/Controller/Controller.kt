package com.example.mvcl3m5.Controller

import com.example.mvcl3m5.Model.DonationModel

class Controller {


    private var model: DonationModel

    init {
        this.model = DonationModel()
    }

    fun saveDonation(donation: String): Boolean {
        return model.saveDonation(donation)
    }

    fun totalDonation(): Int {
        return model.getDonationAmount()
    }

}