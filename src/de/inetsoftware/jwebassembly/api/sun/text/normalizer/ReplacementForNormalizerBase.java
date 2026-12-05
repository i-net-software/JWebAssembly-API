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
package de.inetsoftware.jwebassembly.api.sun.text.normalizer;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement for the static initializers of the holder classes in sun.text.normalizer.NormalizerBase (Java 9 and
 * higher). The holders create the normalizers from the ICU data which can not be loaded in WebAssembly (see
 * {@link ReplacementForNorm2AllModesSingleton}). Because all static initializer run in the start function, this would
 * break every module which use for example java.util.regex.Pattern. The INSTANCE fields stay null, a Unicode
 * normalization is not supported.
 *
 * @author Volker Berlin
 */
class ReplacementForNormalizerBase {

    @Replace( "sun/text/normalizer/NormalizerBase$NFDModeImpl.<clinit>()V" )
    private static void nfd() {
        // nothing
    }

    @Replace( "sun/text/normalizer/NormalizerBase$NFKDModeImpl.<clinit>()V" )
    private static void nfkd() {
        // nothing
    }

    @Replace( "sun/text/normalizer/NormalizerBase$NFCModeImpl.<clinit>()V" )
    private static void nfc() {
        // nothing
    }

    @Replace( "sun/text/normalizer/NormalizerBase$NFKCModeImpl.<clinit>()V" )
    private static void nfkc() {
        // nothing
    }

    @Replace( "sun/text/normalizer/NormalizerBase$Unicode32.<clinit>()V" )
    private static void unicode32() {
        // nothing
    }

    @Replace( "sun/text/normalizer/NormalizerBase$NFD32ModeImpl.<clinit>()V" )
    private static void nfd32() {
        // nothing
    }

    @Replace( "sun/text/normalizer/NormalizerBase$NFKD32ModeImpl.<clinit>()V" )
    private static void nfkd32() {
        // nothing
    }

    @Replace( "sun/text/normalizer/NormalizerBase$NFC32ModeImpl.<clinit>()V" )
    private static void nfc32() {
        // nothing
    }

    @Replace( "sun/text/normalizer/NormalizerBase$NFKC32ModeImpl.<clinit>()V" )
    private static void nfkc32() {
        // nothing
    }
}
