/*
 * Copyright 2026 Volker Berlin (i-net software)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package de.inetsoftware.jwebassembly.api.java.util;

import java.util.Currency;
import java.util.Locale;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class java.util.Currency. The original loads the currency data from the resource file
 * "currency.data" in the static initializer. This is not possible in WebAssembly. Because all static initializer run in
 * the start function, this would break every module which use for example java.text.DecimalFormatSymbols. Currencies
 * are not supported.
 *
 * @author Volker Berlin
 */
class ReplacementForCurrency {

    /**
     * Replacement for the static initializer. Load no data.
     */
    @Replace( "java/util/Currency.<clinit>()V" )
    private static void init() {
        // nothing
    }

    /**
     * Replacement for {@link Currency#getInstance(Locale)}.
     *
     * @param locale
     *            the locale
     * @return ever null like for a country without currency
     */
    @Replace( "java/util/Currency.getInstance(Ljava/util/Locale;)Ljava/util/Currency;" )
    private static Currency getInstance( Locale locale ) {
        return null;
    }

    /**
     * Replacement for {@link Currency#getInstance(String)}.
     *
     * @param currencyCode
     *            the ISO 4217 code
     * @return ever null, the original would throw an IllegalArgumentException for an unknown currency
     */
    @Replace( "java/util/Currency.getInstance(Ljava/lang/String;)Ljava/util/Currency;" )
    private static Currency getInstance( String currencyCode ) {
        return null;
    }
}
