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
package de.inetsoftware.jwebassembly.api.jdk.internal.util;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement for the class jdk.internal.util.ByteArray in Java 21. It is used from DataInputStream, DataOutputStream and
 * others. The original use a VarHandle that views a byte[] as array of another primitive type. This is not possible in
 * WebAssembly. All values are big endian.
 *
 * @author Volker Berlin
 */
@Replace( "jdk/internal/util/ByteArray" )
class ReplacementForByteArray {

    public static boolean getBoolean( byte[] array, int offset ) {
        return array[offset] != 0;
    }

    public static char getChar( byte[] array, int offset ) {
        return (char)getUnsignedShort( array, offset );
    }

    public static short getShort( byte[] array, int offset ) {
        return (short)getUnsignedShort( array, offset );
    }

    public static int getUnsignedShort( byte[] array, int offset ) {
        return (array[offset] & 0xFF) << 8 | (array[offset + 1] & 0xFF);
    }

    public static int getInt( byte[] array, int offset ) {
        return getUnsignedShort( array, offset ) << 16 | getUnsignedShort( array, offset + 2 );
    }

    public static float getFloat( byte[] array, int offset ) {
        return Float.intBitsToFloat( getInt( array, offset ) );
    }

    public static float getFloatRaw( byte[] array, int offset ) {
        return Float.intBitsToFloat( getInt( array, offset ) );
    }

    public static long getLong( byte[] array, int offset ) {
        return (long)getInt( array, offset ) << 32 | (getInt( array, offset + 4 ) & 0xFFFFFFFFL);
    }

    public static double getDouble( byte[] array, int offset ) {
        return Double.longBitsToDouble( getLong( array, offset ) );
    }

    public static double getDoubleRaw( byte[] array, int offset ) {
        return Double.longBitsToDouble( getLong( array, offset ) );
    }

    public static void setBoolean( byte[] array, int offset, boolean value ) {
        array[offset] = (byte)(value ? 1 : 0);
    }

    public static void setChar( byte[] array, int offset, char value ) {
        setUnsignedShort( array, offset, value );
    }

    public static void setShort( byte[] array, int offset, short value ) {
        setUnsignedShort( array, offset, value );
    }

    public static void setUnsignedShort( byte[] array, int offset, int value ) {
        array[offset] = (byte)(value >> 8);
        array[offset + 1] = (byte)value;
    }

    public static void setInt( byte[] array, int offset, int value ) {
        setUnsignedShort( array, offset, value >> 16 );
        setUnsignedShort( array, offset + 2, value );
    }

    public static void setFloat( byte[] array, int offset, float value ) {
        setInt( array, offset, Float.floatToIntBits( value ) );
    }

    public static void setFloatRaw( byte[] array, int offset, float value ) {
        setInt( array, offset, Float.floatToRawIntBits( value ) );
    }

    public static void setLong( byte[] array, int offset, long value ) {
        setInt( array, offset, (int)(value >> 32) );
        setInt( array, offset + 4, (int)value );
    }

    public static void setDouble( byte[] array, int offset, double value ) {
        setLong( array, offset, Double.doubleToLongBits( value ) );
    }

    public static void setDoubleRaw( byte[] array, int offset, double value ) {
        setLong( array, offset, Double.doubleToRawLongBits( value ) );
    }
}
