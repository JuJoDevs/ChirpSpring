package com.jujodevs.chirp.user.infra.security

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import java.util.Base64
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

private const val MAC_ALGORITHM = "HmacSHA256"

@Component
class DefaultRefreshTokenHasher(
    @Value($$"${security.refresh-token.secret}")
    private val secretBase64: String
): RefreshTokenHasher {

    override fun hash(token: String): String {
        val mac = Mac.getInstance(MAC_ALGORITHM)
        val key = SecretKeySpec(
            Base64.getDecoder().decode(secretBase64),
            MAC_ALGORITHM
        )

        mac.init(key)

        return Base64.getEncoder()
            .encodeToString(mac.doFinal(token.toByteArray()))
    }
}