package com.mvlchain.domain.usecase

import javax.inject.Inject

class GeneratePriceUseCase @Inject constructor() {

    operator fun invoke(): Double {
        return (500..5000).random() + listOf(0.0, 0.25, 0.50, 0.75).random()
    }
}