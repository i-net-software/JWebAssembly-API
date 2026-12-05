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
package de.inetsoftware.jwebassembly.api.java.security.cert;

import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Arrays;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class java.security.cert.Certificate. The originals use
 * sun.security.x509.X509CertImpl.getEncodedInternal(). Because equals() and hashCode() are virtual methods this pulls
 * the complete X.509 and JCA provider implementation into every module which use for example a
 * java.security.CodeSource or a Permission. The static initializer of these classes need reflection and resources
 * which can not run in the start function.
 *
 * @author Volker Berlin
 */
class ReplacementForCertificate {

    /**
     * Replacement for {@link Certificate#equals(Object)} which compares the encoded form.
     *
     * @param this_
     *            the certificate
     * @param other
     *            the other object
     * @return true, if equals
     */
    @Replace( "java/security/cert/Certificate.equals(Ljava/lang/Object;)Z" )
    private static boolean equals( Certificate this_, Object other ) {
        if( this_ == other ) {
            return true;
        }
        if( !(other instanceof Certificate) ) {
            return false;
        }
        try {
            return Arrays.equals( this_.getEncoded(), ((Certificate)other).getEncoded() );
        } catch( CertificateException ex ) {
            return false;
        }
    }

    /**
     * Replacement for {@link Certificate#hashCode()} from the encoded form.
     *
     * @param this_
     *            the certificate
     * @return the hash code
     */
    @Replace( "java/security/cert/Certificate.hashCode()I" )
    private static int hashCode( Certificate this_ ) {
        try {
            return Arrays.hashCode( this_.getEncoded() );
        } catch( CertificateException ex ) {
            return 0;
        }
    }
}
