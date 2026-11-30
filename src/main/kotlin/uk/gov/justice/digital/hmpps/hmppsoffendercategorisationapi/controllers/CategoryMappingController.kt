package uk.gov.justice.digital.hmpps.hmppsoffendercategorisationapi.controllers

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.ArraySchema
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.MediaType
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import uk.gov.justice.digital.hmpps.hmppsoffendercategorisationapi.config.ErrorResponse
import uk.gov.justice.digital.hmpps.hmppsoffendercategorisationapi.model.response.CategoryCode
import uk.gov.justice.digital.hmpps.hmppsoffendercategorisationapi.model.response.CategoryCodeMapping

@RestController
@Tag(name = "Categories", description = "Category code mapping data")
@PreAuthorize("hasAnyRole('SYSTEM_USER')")
@Validated
@RequestMapping("/categories", produces = [MediaType.APPLICATION_JSON_VALUE])
class CategoryMappingController {
  @GetMapping("/mappings")
  @Operation(
    summary = "Get category code mappings",
    description = """Returns category code to display text mappings.""",
  )
  @ApiResponses(
    ApiResponse(
      responseCode = "200",
      description = "OK",
      content = [
        Content(
          mediaType = "application/json",
          array = ArraySchema(schema = Schema(implementation = CategoryCodeMapping::class)),
        ),
      ],
    ),
    ApiResponse(
      responseCode = "401",
      description = "Unauthorised, requires a valid OAuth2 token",
      content = [
        Content(
          mediaType = "application/json",
          schema = Schema(implementation = ErrorResponse::class),
        ),
      ],
    ),
    ApiResponse(
      responseCode = "500",
      description = "Error",
      content = [
        Content(
          mediaType = "application/json",
          schema = Schema(implementation = ErrorResponse::class),
        ),
      ],
    ),
  )
  fun getCategoryMappings(): List<CategoryCodeMapping> = listOf(
    CategoryCodeMapping(code = CategoryCode.A, displayText = "Cat A"),
    CategoryCodeMapping(code = CategoryCode.B, displayText = "Category B"),
    CategoryCodeMapping(code = CategoryCode.C, displayText = "Category C"),
    CategoryCodeMapping(code = CategoryCode.D, displayText = "Open"),
    CategoryCodeMapping(code = CategoryCode.E, displayText = "Cat A Ex"),
    CategoryCodeMapping(code = CategoryCode.H, displayText = "Cat A Hi"),
    CategoryCodeMapping(code = CategoryCode.I, displayText = "YOI closed"),
    CategoryCodeMapping(code = CategoryCode.J, displayText = "YOI open"),
    CategoryCodeMapping(code = CategoryCode.P, displayText = "Prov A"),
    CategoryCodeMapping(code = CategoryCode.Q, displayText = "Female restricted"),
    CategoryCodeMapping(code = CategoryCode.R, displayText = "Female closed"),
    CategoryCodeMapping(code = CategoryCode.T, displayText = "Female open"),
    CategoryCodeMapping(code = CategoryCode.U, displayText = "Unsentenced"),
    CategoryCodeMapping(code = CategoryCode.V, displayText = "YOI Restricted"),
    CategoryCodeMapping(code = CategoryCode.X, displayText = "X"),
    CategoryCodeMapping(code = CategoryCode.Z, displayText = "Unclass"),
  )
}
