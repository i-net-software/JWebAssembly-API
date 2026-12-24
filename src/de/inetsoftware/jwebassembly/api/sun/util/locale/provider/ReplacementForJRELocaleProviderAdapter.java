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
package de.inetsoftware.jwebassembly.api.sun.util.locale.provider;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class sun.util.locale.provider.JRELocaleProviderAdapter.
 *
 * @author Volker Berlin
 */
class ReplacementForJRELocaleProviderAdapter {

    /**
     * Replacement for isNonENLangSupported() in Java 8. The original code checks if the file localedata.jar exists in the
     * directory of the JRE.
     */
    @Replace( "sun/util/locale/provider/JRELocaleProviderAdapter.isNonENLangSupported()Z" )
    private static boolean isNonENLangSupported() {
        return false;
    }
}
