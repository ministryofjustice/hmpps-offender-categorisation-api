package uk.gov.justice.digital.hmpps.hmppsoffendercategorisationapi.integration

import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient

@DisplayName("/categories/mappings")
@AutoConfigureWebTestClient
class CategoryMappingsTest : IntegrationTestBase() {
  @Nested
  inner class GetCategoryMappings {
    @Test
    fun `returns 401 response when missing role`() {
      webTestClient.get().uri("/categories/mappings")
        .headers(setAuthorisation(roles = listOf("")))
        .exchange()
        .expectStatus().isUnauthorized
    }

    @Test
    fun `correctly returns 200 response with expected mappings`() {
      webTestClient.get().uri("/categories/mappings")
        .headers(setAuthorisation(roles = listOf("ROLE_SYSTEM_USER")))
        .exchange()
        .expectStatus().isOk
        .expectBody()
        .json(
          """
          [
            {"code":"A","displayText":"Cat A"},
            {"code":"B","displayText":"Category B"},
            {"code":"C","displayText":"Category C"},
            {"code":"D","displayText":"Open"},
            {"code":"E","displayText":"Cat A Ex"},
            {"code":"H","displayText":"Cat A Hi"},
            {"code":"I","displayText":"YOI closed"},
            {"code":"J","displayText":"YOI open"},
            {"code":"P","displayText":"Prov A"},
            {"code":"Q","displayText":"Female restricted"},
            {"code":"R","displayText":"Female closed"},
            {"code":"T","displayText":"Female open"},
            {"code":"U","displayText":"Unsentenced"},
            {"code":"V","displayText":"YOI Restricted"},
            {"code":"X","displayText":"X"},
            {"code":"Z","displayText":"Unclass"}
          ]
          """.trimIndent(),
        )
    }
  }
}
