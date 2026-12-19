package com.kotlin.generated

import com.expediagroup.graphql.generator.annotations.*

@GraphQLDescription("A description for MyType")
@GraphQLValidObjectLocations(locations = [GraphQLValidObjectLocations.Locations.OBJECT])
data class TypeThatShouldBeProperlyAnnotated(
    val field: String? = null,
    @param:GraphQLDescription("A description for fieldWithDescription")
    val fieldWithDescription: String? = null,
    @param:GraphQLDescription("A `weird` description for weirdDescription")
    val weirdDescription: String? = null,
    @Deprecated("Use something else instead")
    val deprecated1: String? = null,
    @Deprecated("")
    val deprecated2: String? = null,
    @Deprecated("Deprecated directive works too")
    val deprecated3: String? = null,
    @Deprecated("It only takes the first one")
    val deprecated4: String? = null,
    @Deprecated("It uses the GraphQLDescription annotation for union types")
    val deprecated5: UnionThatShouldBeProperlyAnnotated? = null,
    @Deprecated("It uses the GraphQLDescription annotation for union types")
    val deprecated6: UnionThatShouldBeProperlyAnnotated? = null,
    @param:GraphQLDescription("When there is a description")
    @Deprecated("It uses the @Deprecated annotation for the reason")
    val deprecated7: UnionThatShouldBeProperlyAnnotated? = null,
    @Deprecated("Multiline reason")
    val deprecated8: String? = null,
    @param:GraphQLDescription("(parenthesis) description.")
    val nonLetterDescription1: String? = null,
    @param:GraphQLDescription("`backtick` description.")
    val nonLetterDescription2: String? = null,
    @param:GraphQLDescription("42 numeric description.")
    val nonLetterDescription3: String? = null,
    @param:GraphQLDescription("Price in \$USD, see \${docs}.")
    val dollarSignDescription: String? = null,
    @Deprecated("Use \$newField instead")
    val dollarSignDeprecated: String? = null,
    @param:GraphQLDescription("(Deprecated) Use something else.")
    @Deprecated("(internal) replaced in v3")
    val nonLetterDeprecated: String? = null
) : UnionThatShouldBeProperlyAnnotated

interface UnionThatShouldBeProperlyAnnotated

@GraphQLValidObjectLocations(locations = [GraphQLValidObjectLocations.Locations.INPUT_OBJECT])
data class InputTypeThatShouldBeProperlyAnnotated(
    @Deprecated("this field is deprecated")
    val optionalField: String? = null,
    @param:GraphQLDescription("DEPRECATED: this field is deprecated")
    val requiredField: String
)
