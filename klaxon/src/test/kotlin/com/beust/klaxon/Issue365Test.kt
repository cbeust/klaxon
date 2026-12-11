package com.beust.klaxon

import org.assertj.core.api.Assertions.assertThat
import org.testng.annotations.AfterMethod
import org.testng.annotations.BeforeMethod
import org.testng.annotations.Test
import java.util.Locale

/**
 * Canonical rendering of a floating point number must always use '.' as the
 * decimal separator, regardless of the default locale. Locales such as German
 * or Spanish use ',' and would otherwise produce invalid JSON.
 */
@Test
class Issue365Test {
    private var previousDefault: Locale? = null

    @BeforeMethod
    fun saveLocale() {
        previousDefault = Locale.getDefault()
    }

    @AfterMethod
    fun restoreLocale() {
        previousDefault?.let { Locale.setDefault(it) }
    }

    fun rendersDecimalDotInGermanLocale() {
        Locale.setDefault(Locale.GERMAN)
        val json = JsonObject(mutableMapOf<String, Any?>("number" to 1.1))

        val string = json.toJsonString(false, true)

        assertThat(string).isEqualTo("""{"number":1.1E0}""")
    }
}
