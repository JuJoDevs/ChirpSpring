package com.jujodevs.chirp.user.infra.security

import com.jujodevs.chirp.testcommon.verifyOnce
import io.mockk.confirmVerified
import io.mockk.every
import io.mockk.mockk
import org.amshove.kluent.shouldBe
import org.amshove.kluent.shouldBeEqualTo
import org.junit.jupiter.api.Test
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder

class BCryptPasswordEncoderAdapterTest {

    private val bcrypt = mockk<BCryptPasswordEncoder>()
    private val encoder = BCryptPasswordEncoderAdapter(bcrypt)

    @Test
    fun `encode delegates to bcrypt`() {
        val rawValue = "1234"
        val expectedResult = "hashed"
        every { bcrypt.encode(rawValue) } returns expectedResult

        val result = encoder.encode(rawValue)

        result shouldBeEqualTo expectedResult
        verifyOnce { bcrypt.encode(rawValue) }
        confirmVerified(bcrypt)
    }

    @Test
    fun `matches delegates to bcrypt`() {
        val rawValue = "1234"
        val encodedValue = "hashed"
        val expectedResult = true
        every { bcrypt.matches(rawValue, encodedValue) } returns expectedResult

        val result = encoder.matches(rawValue, encodedValue)

        result shouldBe expectedResult
        verifyOnce { bcrypt.matches(rawValue, encodedValue) }
        confirmVerified(bcrypt)
    }
}
