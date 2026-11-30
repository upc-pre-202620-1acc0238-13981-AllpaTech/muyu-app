package com.example.muyu_app.features.escrow_custody.presentation.payments

import com.example.muyu_app.features.plot_approval.domain.Plot
import org.junit.Assert.assertEquals
import org.junit.Test

class MerchantPaymentHistoryTest {
    @Test
    fun includesFundedPlotBeforeAnyMilestoneIsReleased() {
        val funded = plot(id = 1, status = "funded", fundedByEmail = "merchant@muyu.pe")
        val available = plot(id = 2, status = "available", fundedByEmail = null)
        val anotherMerchant = plot(id = 3, status = "funded", fundedByEmail = "other@muyu.pe")

        val result = merchantFundedPlots(
            listOf(funded, available, anotherMerchant),
            "MERCHANT@muyu.pe",
        )

        assertEquals(listOf(1), result.map(Plot::id))
    }

    private fun plot(id: Int, status: String, fundedByEmail: String?) = Plot(
        id = id,
        name = "Parcela $id",
        crop = "Camote",
        area = "1 ha",
        harvestDate = "30 Nov 2026",
        place = "Cusco",
        stage = "Planting",
        progress = 10,
        status = status,
        amount = "S/ 10 000",
        cycle = "6 months",
        milestones = "4",
        imageUri = null,
        ownerEmail = "farmer@muyu.pe",
        ownerName = "Agricultor",
        fundedByEmail = fundedByEmail,
    )
}
